package com.mif.mahmoudcv.domain.model

data class Experience(
    val id: Int,
    val title: String,
    val company: String,
    val location: String,
    val jobType: JobType,
    val startDate: String,
    val endDate: String,
    val platforms: String,
    val responsibilities: List<String>
)

enum class JobType { FULL_TIME, PART_TIME, CONTRACT, INTERN }

data class SkillGroup(
    val name: String,
    val body: String,
    val skills: List<Skill>
)

/** A skill with its icon. Brand marks keep their own colours; line icons take the app's blue. */
data class Skill(
    val label: String,
    val icon: org.jetbrains.compose.resources.DrawableResource,
    val brand: Boolean = false
)

/** One of the apps he shipped himself. Opens a story screen with the video. */
data class Product(
    val id: Int,
    val name: String,
    val story: ProjectStory
)

/**
 * The long form of one of his own apps: what it is, what he did, one video and one
 * engineering decision. Mirrors the story dialog on the website, cut to a phone screen.
 */
data class ProjectStory(
    val tagline: String,
    val platforms: String,
    val contribution: String,
    val videoUrl: String,
    /** Each language has its own cut, so each carries its own length. */
    val videoDuration: String,
    val videoCaption: String? = null,
    val enables: String,
    val howBuilt: String,
    val stack: List<String>,
    val availabilityNote: String? = null,
    val storeUrl: String? = null
)

/** An app he helped build inside a team: one row with a store link or an Internal label. */
data class TeamProject(
    val id: Int,
    val name: String,
    val description: String,
    val url: String? = null
)

/** Which platform a certificate is about; drives the filter above the list. */
enum class CertificateTrack { IOS, ANDROID, OTHER }

/**
 * A course or credential. Issue date, verification link, picture and skills are optional:
 * a certificate opens its sheet only when it has a picture or a link to show.
 */
data class Certificate(
    val name: String,
    val issuer: String,
    val track: CertificateTrack,
    val issued: String? = null,
    val url: String? = null,
    val image: org.jetbrains.compose.resources.DrawableResource? = null,
    val skills: List<String> = emptyList()
) {
    val hasDetails: Boolean get() = image != null || url != null
}
