package com.mif.mahmoudcv.data

import androidx.compose.runtime.Composable
import com.mif.mahmoudcv.domain.model.Certificate
import com.mif.mahmoudcv.domain.model.CertificateTrack
import com.mif.mahmoudcv.domain.model.Skill
import mahmoudibrahimcv.composeapp.generated.resources.*
import com.mif.mahmoudcv.domain.model.Experience
import com.mif.mahmoudcv.domain.model.JobType
import com.mif.mahmoudcv.domain.model.Product
import com.mif.mahmoudcv.domain.model.SkillGroup
import com.mif.mahmoudcv.domain.model.TeamProject
import kotlinx.datetime.TimeZone
import kotlinx.datetime.todayIn
import kotlin.time.Clock

object CvDataProvider {

    private const val CAREER_START_YEAR: Int = 2020

    // Stable ids. Icons, posters and the story route key off these, not off the
    // display name, which is localised.
    const val NASHRA_ID: Int = 1
    const val RIFQA_ID: Int = 2
    const val DAFTAR_ID: Int = 3
    const val WEIGHTWATCHERS_ID: Int = 4
    const val SGS_ID: Int = 5
    const val SMART_MENTOR_ID: Int = 6
    const val WE_ATTEND_ID: Int = 7
    const val WE_HR_ID: Int = 8
    const val MYSTERY_SHOPPER_ID: Int = 9
    const val DATA_CLEANSING_ID: Int = 10

    const val DISPLAY_NAME: String = "Mahmoud I. Khalil"
    const val EMAIL: String = "mahmoudibrahimabdulfattah@gmail.com"
    const val LINKEDIN_URL: String = "https://www.linkedin.com/in/mahmoudibrahimabdulfattah/"
    const val GITHUB_URL: String = "https://github.com/mahmoudibrahimabdulfattah"
    const val CV_URL: String = "https://drive.google.com/file/d/1g8x3L1k8qIyDf0mvE_T95kmL15_VCRdp/view"
    const val APPS_SHIPPED: String = "10+"

    private const val WEIGHTWATCHERS_APP_URL: String = "https://play.google.com/store/apps/details?id=com.weightwatchers.mobile"
    private const val SGS_APP_URL: String = "https://play.google.com/store/apps/details?id=com.ispace.sgs.app"
    private const val WE_ATTEND_URL: String = "https://play.google.com/store/apps/details?id=com.we.weAttend"
    private const val WE_HR_URL: String = "https://play.google.com/store/apps/details?id=com.we.teamcare"
    private const val SMART_MENTOR_URL: String = "https://play.google.com/store/apps/details?id=com.ispace.mentorship.app"

    fun yearsOfExperience(): Int =
        Clock.System.todayIn(TimeZone.currentSystemDefault()).year - CAREER_START_YEAR

    /** Rifqa leads: its sync story is the strongest proof of seniority. Nashra, not yet on a store, goes last. */
    @Composable
    fun products(): List<Product> {
        val ar: Boolean = LocalSettingsManager.current.isArabic()
        return listOf(
            Product(RIFQA_ID, if (ar) "رفقة" else "Rifqa", ProjectStories.localize(ProjectStories.rifqa(ar), ar)),
            Product(DAFTAR_ID, if (ar) "دفتر" else "Daftar", ProjectStories.localize(ProjectStories.daftar(ar), ar)),
            Product(NASHRA_ID, if (ar) "نشرة" else "Nashra", ProjectStories.localize(ProjectStories.nashra(ar), ar))
        )
    }

    @Composable
    fun teamProjects(): List<TeamProject> = listOf(
        TeamProject(WEIGHTWATCHERS_ID, "WeightWatchers", Strings.projWeightWatchers(), WEIGHTWATCHERS_APP_URL),
        TeamProject(SGS_ID, "SGS Super App", Strings.projSgs(), SGS_APP_URL),
        TeamProject(SMART_MENTOR_ID, "Smart Mentor", Strings.projSmartMentor(), SMART_MENTOR_URL),
        TeamProject(WE_ATTEND_ID, "WE Attend", Strings.projWeAttend(), WE_ATTEND_URL),
        TeamProject(WE_HR_ID, "WE HR", Strings.projWeHr(), WE_HR_URL),
        TeamProject(MYSTERY_SHOPPER_ID, "Mystery Shopper", Strings.projMysteryShopper()),
        TeamProject(DATA_CLEANSING_ID, "Data Cleansing", Strings.projDataCleansing())
    )

    @Composable
    fun experiences(): List<Experience> {
        val present: String = Strings.present()
        return listOf(
            Experience(
                1, Strings.exp0Title(), "Telecom Egypt", Strings.smartVillage(), JobType.FULL_TIME,
                "05/2026", present, "Android · iOS",
                listOf(Strings.exp0Resp1(), Strings.exp0Resp2(), Strings.exp0Resp3(), Strings.exp0Resp4())
            ),
            Experience(
                2, Strings.seniorAndroid(), "WeightWatchers", Strings.exp1Location(), JobType.CONTRACT,
                "08/2025", "05/2026", "Android",
                listOf(Strings.exp1Resp1(), Strings.exp1Resp2(), Strings.exp1Resp3(), Strings.exp1Resp4())
            ),
            Experience(
                3, Strings.seniorAndroid(), "iSpace Technology", Strings.exp2Location(), JobType.PART_TIME,
                "06/2024", "08/2025", "Android",
                listOf(Strings.exp2Resp1(), Strings.exp2Resp2(), Strings.exp2Resp3())
            ),
            Experience(
                4, Strings.seniorAndroid(), "Telecom Egypt", Strings.smartVillage(), JobType.FULL_TIME,
                "01/2023", "08/2025", "Android",
                listOf(Strings.exp3Resp1(), Strings.exp3Resp2(), Strings.exp3Resp3(), Strings.exp3Resp4())
            ),
            Experience(
                5, Strings.exp4Title(), "Spirit for Consultancy Services", Strings.exp4Location(), JobType.FULL_TIME,
                "12/2021", "01/2023", "Android",
                listOf(Strings.exp4Resp1(), Strings.exp4Resp2(), Strings.exp4Resp3())
            ),
            Experience(
                6, Strings.exp5Title(), "TE Data", Strings.smartVillage(), JobType.INTERN,
                "06/2018", "08/2018", "Android",
                listOf(Strings.exp5Resp1(), Strings.exp5Resp2(), Strings.exp5Resp3(), Strings.exp5Resp4())
            )
        )
    }

    /** Shown above the groups as large tiles, so "most used" is a label a reader can see, not a colour. */
    val mostUsedSkills: List<Skill> = listOf(
        Skill("Kotlin", Res.drawable.skill_kotlin, brand = true),
        Skill("Swift", Res.drawable.skill_swift, brand = true),
        Skill("Jetpack Compose", Res.drawable.skill_compose, brand = true),
        Skill("SwiftUI", Res.drawable.skill_swiftui, brand = true),
        Skill("Kotlin Multiplatform", Res.drawable.skill_kmp, brand = true),
        Skill("Clean Architecture", Res.drawable.skill_architecture)
    )

    // The groups leave out what the tiles above already show.
    @Composable
    fun skillGroups(): List<SkillGroup> = listOf(
        SkillGroup(
            Strings.skillMobile(), Strings.skillMobileBody(),
            listOf(Skill("Compose Multiplatform", Res.drawable.skill_compose, brand = true), Skill("Java", Res.drawable.skill_java))
        ),
        SkillGroup(
            Strings.skillArchitecture(), Strings.skillArchitectureBody(),
            listOf(
                Skill("MVI", Res.drawable.skill_mvi), Skill("MVVM", Res.drawable.skill_mvvm), Skill("SOLID", Res.drawable.skill_solid),
                Skill(Strings.chipMultiModule(), Res.drawable.skill_modules), Skill(Strings.chipDi(), Res.drawable.skill_di)
            )
        ),
        SkillGroup(
            Strings.skillQuality(), Strings.skillQualityBody(),
            listOf(
                Skill(Strings.chipUnitTesting(), Res.drawable.skill_unit_test), Skill(Strings.chipUiTesting(), Res.drawable.skill_ui_test),
                Skill("CI/CD", Res.drawable.skill_cicd), Skill(Strings.chipPerformance(), Res.drawable.skill_performance),
                Skill("Crashlytics", Res.drawable.skill_crash), Skill(Strings.chipCodeReview(), Res.drawable.skill_code_review),
                Skill(Strings.chipMentoring(), Res.drawable.skill_mentoring)
            )
        ),
        SkillGroup(
            Strings.skillIntegrations(), Strings.skillIntegrationsBody(),
            listOf(
                Skill("REST APIs", Res.drawable.skill_api), Skill(Strings.chipOffline(), Res.drawable.skill_offline),
                Skill("Firebase", Res.drawable.skill_firebase), Skill(Strings.chipPush(), Res.drawable.skill_push),
                Skill("Google Maps", Res.drawable.skill_maps), Skill("SAP WCF", Res.drawable.skill_enterprise),
                Skill(Strings.chipAiSdks(), Res.drawable.skill_ai)
            )
        )
    )

    // Credential titles stay in their original English in both languages, as on the Arabic site.
    val certificates: List<Certificate> = listOf(
        Certificate(
            "Master Swift", "LinkedIn", CertificateTrack.IOS, issued = "10/2023",
            url = "https://www.linkedin.com/learning/certificates/dc4731aa5ea9cf032560c0285c73829b8acdd1c527a29d670e3c45b6255ab637",
            image = Res.drawable.cert_master_swift, skills = listOf("Swift", "iOS", "Mobile Application Development")
        ),
        Certificate(
            "iOS 15 and Swift 5", "LinkedIn", CertificateTrack.IOS, issued = "10/2023",
            url = "https://www.linkedin.com/learning/certificates/c79b642a4ce25ce9912134275a549fafe3b0223d6f392f8f3e83e58b757ed11e",
            image = Res.drawable.cert_ios15_swift5, skills = listOf("iOS Development")
        ),
        Certificate(
            "Advanced Android Kotlin Development Nanodegree", "Udacity", CertificateTrack.ANDROID, issued = "11/2022",
            url = "https://www.udacity.com/certificate/e/0a967dbc-f94c-11ec-ace7-f3732d23aff2",
            image = Res.drawable.cert_udacity_android
        ),
        Certificate(
            "Introduction to Software Testing Concepts & Techniques", "ITI", CertificateTrack.OTHER,
            url = "https://drive.google.com/file/d/1loNtrDB0k76-qxXvMeSfyvBGxEa-w6hM/view",
            image = Res.drawable.cert_iti_testing
        ),
        Certificate(
            "Kotlin Programming Language", "Udemy", CertificateTrack.ANDROID, issued = "04/2022",
            url = "https://www.udemy.com/certificate/UC-b719e912-7b83-47f0-acba-35c0fc3f1dde/",
            image = Res.drawable.cert_udemy_kotlin
        ),
        Certificate("Agile Scrum Master", "HR Academy", CertificateTrack.OTHER, issued = "05/2023", image = Res.drawable.cert_agile_scrum),
        Certificate(
            "SQL for Statistics Essential Training", "LinkedIn", CertificateTrack.OTHER, issued = "04/2021",
            url = "https://www.linkedin.com/learning/certificates/1e882fbdb5d2b078d64af8eb52c833d1fe01e86ebe4a8e7f9cf788902cdd7b60",
            image = Res.drawable.cert_sql_statistics, skills = listOf("Statistical Data Analysis", "SQL")
        ),
        Certificate(
            "Introduction to Graphic Design: XD", "LinkedIn", CertificateTrack.OTHER, issued = "03/2021",
            url = "https://www.linkedin.com/learning/certificates/dfeef29bf1cbac82e88cfa21d9fa3318415e3ff88ef42723c78aa415d87a58a7",
            image = Res.drawable.cert_xd_design, skills = listOf("Adobe XD")
        ),
        Certificate("Android Bootcamp with Kotlin", "IntelliMinds", CertificateTrack.ANDROID, issued = "10/2019", image = Res.drawable.cert_intelliminds),
        Certificate("Program Training Certificate", "Telecom Egypt", CertificateTrack.OTHER, issued = "09/2018", image = Res.drawable.cert_telecom_egypt)
    )

    const val EDU_YEARS: String = "2015 – 2019"
    const val EDU_GPA: String = "3.47 / 4.0"
}
