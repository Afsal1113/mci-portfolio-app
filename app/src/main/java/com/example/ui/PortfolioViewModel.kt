package com.example.ui

import androidx.lifecycle.ViewModel
import com.example.data.AppDestination
import com.example.data.PortfolioCategory
import com.example.data.PortfolioProject
import com.example.data.PortfolioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

enum class InquiryTimeline(val label: String) {
    URGENT("Urgent (24–48 hrs)"),
    THIS_WEEK("This Week"),
    FLEXIBLE("Flexible")
}

data class InquiryFormState(
    val clientName: String = "",
    val clientContact: String = "",
    val selectedService: String = PortfolioRepository.services.first().title,
    val timeline: InquiryTimeline = InquiryTimeline.THIS_WEEK,
    val message: String = "",
    val nameError: String? = null,
    val contactError: String? = null,
    val messageError: String? = null,
    val lastSentSummary: String? = null,
    val lastSentChannel: String? = null
) {
    fun buildFormattedMessage(): String = buildString {
        appendLine("Hi Afsal,")
        appendLine("New graphic design inquiry via MCI Portfolio App:")
        appendLine()
        appendLine("Name: ${clientName.trim()}")
        appendLine("Contact: ${clientContact.trim()}")
        appendLine("Service: $selectedService")
        appendLine("Timeline: ${timeline.label}")
        appendLine()
        appendLine("Project Details:")
        append(message.trim())
    }
}

data class PortfolioUiState(
    val currentTab: AppDestination = AppDestination.HOME,
    val selectedCategory: PortfolioCategory = PortfolioCategory.ALL,
    val searchQuery: String = "",
    val favoritesOnly: Boolean = false,
    val favoriteIds: Set<Int> = emptySet(),
    val selectedProject: PortfolioProject? = null,
    val isMenuOpen: Boolean = false,
    val isContactFormOpen: Boolean = false,
    val inquiryForm: InquiryFormState = InquiryFormState(),
    val projects: List<PortfolioProject> = PortfolioRepository.projects
) {
    val filteredProjects: List<PortfolioProject>
        get() = projects.filter { project ->
            val matchesCategory = selectedCategory == PortfolioCategory.ALL || project.category == selectedCategory
            val matchesFavorite = !favoritesOnly || favoriteIds.contains(project.id)
            val q = searchQuery.trim()
            val matchesQuery = q.isEmpty() ||
                project.title.contains(q, ignoreCase = true) ||
                project.subtitle.contains(q, ignoreCase = true) ||
                project.category.label.contains(q, ignoreCase = true) ||
                project.software.any { it.contains(q, ignoreCase = true) }
            matchesCategory && matchesFavorite && matchesQuery
        }
}

class PortfolioViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PortfolioUiState())
    val uiState: StateFlow<PortfolioUiState> = _uiState.asStateFlow()

    fun navigateTo(destination: AppDestination) {
        _uiState.update {
            it.copy(
                currentTab = destination,
                isMenuOpen = false,
                isContactFormOpen = false
            )
        }
    }

    fun selectCategory(category: PortfolioCategory) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun toggleFavoritesOnly() {
        _uiState.update { it.copy(favoritesOnly = !it.favoritesOnly) }
    }

    fun toggleFavorite(projectId: Int) {
        _uiState.update { state ->
            val updated = if (state.favoriteIds.contains(projectId)) {
                state.favoriteIds - projectId
            } else {
                state.favoriteIds + projectId
            }
            state.copy(favoriteIds = updated)
        }
    }

    fun openProject(project: PortfolioProject) {
        _uiState.update { it.copy(selectedProject = project) }
    }

    fun closeProject() {
        _uiState.update { it.copy(selectedProject = null) }
    }

    fun setMenuOpen(open: Boolean) {
        _uiState.update { it.copy(isMenuOpen = open) }
    }

    fun openPortfolioWithCategory(category: PortfolioCategory) {
        _uiState.update {
            it.copy(
                currentTab = AppDestination.WORK,
                selectedCategory = category,
                favoritesOnly = false,
                isMenuOpen = false,
                isContactFormOpen = false
            )
        }
    }

    fun openContactForm(preselectedService: String? = null) {
        _uiState.update { state ->
            state.copy(
                isContactFormOpen = true,
                isMenuOpen = false,
                selectedProject = null,
                inquiryForm = if (preselectedService != null) {
                    state.inquiryForm.copy(
                        selectedService = preselectedService,
                        lastSentSummary = null,
                        lastSentChannel = null
                    )
                } else {
                    state.inquiryForm
                }
            )
        }
    }

    fun closeContactForm() {
        _uiState.update { it.copy(isContactFormOpen = false) }
    }

    fun updateInquiryName(value: String) {
        _uiState.update {
            it.copy(inquiryForm = it.inquiryForm.copy(clientName = value, nameError = null))
        }
    }

    fun updateInquiryContact(value: String) {
        _uiState.update {
            it.copy(inquiryForm = it.inquiryForm.copy(clientContact = value, contactError = null))
        }
    }

    fun updateInquiryService(serviceTitle: String) {
        _uiState.update {
            it.copy(inquiryForm = it.inquiryForm.copy(selectedService = serviceTitle))
        }
    }

    fun updateInquiryTimeline(timeline: InquiryTimeline) {
        _uiState.update {
            it.copy(inquiryForm = it.inquiryForm.copy(timeline = timeline))
        }
    }

    fun updateInquiryMessage(value: String) {
        _uiState.update {
            it.copy(inquiryForm = it.inquiryForm.copy(message = value.take(600), messageError = null))
        }
    }

    fun validateAndPrepareInquiry(channel: String): String? {
        val current = _uiState.value.inquiryForm
        val nameErr = if (current.clientName.trim().length < 2) "Please enter your name" else null
        val contactErr = if (current.clientContact.trim().length < 5) {
            "Enter a valid phone number or email"
        } else {
            null
        }
        val msgErr = if (current.message.trim().length < 10) {
            "Share a brief note about your design (min. 10 characters)"
        } else {
            null
        }

        if (nameErr != null || contactErr != null || msgErr != null) {
            _uiState.update {
                it.copy(
                    inquiryForm = it.inquiryForm.copy(
                        nameError = nameErr,
                        contactError = contactErr,
                        messageError = msgErr
                    )
                )
            }
            return null
        }

        val formatted = current.buildFormattedMessage()
        _uiState.update {
            it.copy(
                inquiryForm = it.inquiryForm.copy(
                    lastSentSummary = formatted,
                    lastSentChannel = channel
                )
            )
        }
        return formatted
    }

    fun resetInquiryForm() {
        _uiState.update {
            it.copy(inquiryForm = InquiryFormState())
        }
    }
}
