package com.mif.mahmoudcv.data

import androidx.compose.runtime.Composable

/**
 * Every user-facing string, English and Arabic side by side. Copy matches the website's
 * tone; digits stay Latin in both languages, as on the site, the CV and the README.
 */
object Strings {

    // Latin runs inside Arabic text are wrapped in bidi isolates, so neutral characters
    // such as "+" or "/" stay with the Latin run they belong to ("10M+", "MVVM/MVI"),
    // and joined with no-break spaces so a name like "Jetpack Compose" never splits.
    private val latinRun: Regex = Regex("[A-Za-z0-9][A-Za-z0-9 ._+/&★:#%'()-]*[A-Za-z0-9+★%)]|[A-Za-z0-9]")

    fun isolateLatin(text: String): String =
        latinRun.replace(text) { "\u2066${it.value.replace(' ', '\u00A0')}\u2069" }

    @Composable
    private fun t(en: String, ar: String): String =
        if (LocalSettingsManager.current.isArabic()) isolateLatin(ar) else en

    // Navigation and settings
    @Composable fun navWork(): String = t("Work", "الأعمال")
    @Composable fun navExperience(): String = t("Experience", "الخبرة")
    @Composable fun navSkills(): String = t("Skills", "المهارات")
    @Composable fun navAbout(): String = t("About", "نبذة")
    @Composable fun settings(): String = t("Settings", "الإعدادات")
    @Composable fun theme(): String = t("Theme", "المظهر")
    @Composable fun themeLight(): String = t("Light", "فاتح")
    @Composable fun themeDark(): String = t("Dark", "داكن")
    @Composable fun language(): String = t("Language", "اللغة")
    @Composable fun back(): String = t("Back", "رجوع")

    // Work
    @Composable fun roleLine(): String =
        t("Senior Mobile Engineer · Android · iOS · KMP", "مهندس برمجيات أول لتطبيقات الجوال · Android · iOS · KMP")
    @Composable fun headline(): String =
        t("I build production-ready mobile apps.", "أبني تطبيقات جوال بأداء يعتمد عليه.")
    @Composable fun promise(): String = t(
        "I take apps from architecture to store release for teams in the US, UAE and Egypt.",
        "أتولى تطوير التطبيقات من تصميم بنيتها حتى نشرها على المتاجر، لفرق في الولايات المتحدة والإمارات ومصر."
    )
    @Composable fun ctaEmail(): String = t("Email me", "راسلني")
    @Composable fun ctaViewCv(): String = t("View CV", "عرض السيرة الذاتية")
    @Composable fun location(): String = t("Cairo, Egypt", "القاهرة، مصر")
    @Composable fun proofYearsLabel(): String = t("Years of experience", "سنوات خبرة")
    @Composable fun proofAppsLabel(): String = t("Apps shipped", "تطبيقات أطلقتها")
    @Composable fun sectionMyProducts(): String = t("My products", "منتجاتي")
    @Composable fun sectionMyProductsLede(): String =
        t("I built these apps with Kotlin Multiplatform.", "طوّرت هذه التطبيقات باستخدام Kotlin Multiplatform.")
    @Composable fun sectionTeamWork(): String = t("Built with teams", "أعمال ضمن فرق")
    @Composable fun sectionTeamWorkLede(): String = t("Android apps I helped build.", "تطبيقات Android شاركت في تطويرها.")
    @Composable fun labelGooglePlay(): String = t("Google Play", "Google Play")
    @Composable fun labelInternal(): String = t("Internal", "داخلي")
    @Composable fun labelComingSoon(): String = t("Coming soon", "قريبًا")
    @Composable fun watch(duration: String): String = t("Watch · $duration", "شاهد · $duration")

    @Composable fun projWeightWatchers(): String = t(
        "Millions of people worldwide use WeightWatchers to track food, activity and weight.",
        "يتابع ملايين الأشخاص حول العالم طعامهم ونشاطهم ووزنهم عبر WeightWatchers."
    )
    @Composable fun projSgs(): String = t(
        "Thousands of Saudi Ground Services employees can access self-service tools with help from a chat assistant.",
        "يستطيع آلاف الموظفين في Saudi Ground Services استخدام الخدمات الذاتية بمساعدة المحادثة الذكية."
    )
    @Composable fun projSmartMentor(): String = t(
        "Book a mentoring session, meet by video or chat in real time.",
        "احجز جلسة إرشاد، أو تواصل مع مرشدك بالفيديو أو بالمحادثة الفورية."
    )
    @Composable fun projWeAttend(): String = t(
        "Tracks attendance for 2,000+ Telecom Egypt employees.",
        "يتابع حضور 2,000 موظف على الأقل في Telecom Egypt."
    )
    @Composable fun projWeHr(): String = t(
        "Employees can submit HR requests and view their payslips.",
        "يقدّم الموظفون طلباتهم للموارد البشرية ويطّلعون على كشوف رواتبهم."
    )
    @Composable fun projMysteryShopper(): String = t(
        "Record branch visits and save evaluation answers offline.",
        "سجّل زيارات الفروع واحفظ إجابات التقييم دون اتصال."
    )
    @Composable fun projDataCleansing(): String = t(
        "Telecom Egypt technicians scan and document network cabinets and boxes in the field.",
        "يمسح فنّيو Telecom Egypt كبائن الشبكة وصناديقها ضوئيًا ويوثّقونها في الموقع."
    )

    // Product story
    @Composable fun storyWatchInBrowser(duration: String): String =
        t("Watch in browser · $duration", "شاهد في المتصفح · $duration")
    @Composable fun storyEnablesHeading(): String = t("What it enables", "ما الذي يتيحه التطبيق؟")
    @Composable fun storyHowBuiltHeading(): String = t("How I built it", "كيف طوّرت التطبيق")
    @Composable fun storyStackHeading(): String = t("Stack", "التقنيات")
    @Composable fun storyViewOnPlay(): String = t("Open Google Play", "فتح Google Play")
    @Composable fun storyComingSoon(): String = t("Store release coming soon", "قريبًا على المتجر")
    @Composable fun storyContactTitle(): String = t("What are you building?", "ما التطبيق الذي تعمل عليه؟")

    // Experience and education
    @Composable fun sectionExperience(): String = t("Experience", "الخبرة العملية")
    @Composable fun present(): String = t("Present", "حتى الآن")
    @Composable fun jobFullTime(): String = t("Full-time", "دوام كامل")
    @Composable fun jobPartTime(): String = t("Part-time", "دوام جزئي")
    @Composable fun jobContract(): String = t("Contract", "تعاقد")
    @Composable fun jobIntern(): String = t("Internship", "تدريب")
    @Composable fun showMore(count: Int): String = t("Show $count more", "عرض $count أخرى")
    @Composable fun showLess(): String = t("Show less", "عرض أقل")

    @Composable fun exp0Title(): String = t("Senior Mobile Engineer (Android & iOS)", "مهندس برمجيات أول لتطبيقات Android وiOS")
    @Composable fun exp0Resp1(): String = t(
        "I ship Android features with Kotlin and Jetpack Compose, and iOS features with Swift and SwiftUI.",
        "أطوّر ميزات Android باستخدام Kotlin وJetpack Compose، وميزات iOS باستخدام Swift وSwiftUI، وأتابعها حتى الإصدار."
    )
    @Composable fun exp0Resp2(): String = t(
        "After 6 years on Android, I took on native iOS development. I now own features through release on both platforms.",
        "بعد 6 سنوات في تطوير تطبيقات Android، بدأت تطوير تطبيقات iOS الأصلية. أتولى الآن تطوير الميزات حتى إصدارها على المنصتين."
    )
    @Composable fun exp0Resp3(): String = t(
        "I use Clean Architecture and MVVM/MVI to keep the architecture consistent across both codebases.",
        "أستخدم Clean Architecture وMVVM/MVI للحفاظ على بنية متسقة في شيفرة التطبيقين."
    )
    @Composable fun exp0Resp4(): String = t(
        "I use Claude Code daily with MCP servers, custom skills and agent workflows.",
        "أستخدم Claude Code يوميًا مع خوادم MCP ومهارات مخصّصة ومسارات عمل للوكلاء البرمجيين."
    )
    @Composable fun seniorAndroid(): String = t("Senior Android Engineer", "مهندس Android أول")
    @Composable fun exp1Location(): String = t("Remote · New York, USA", "عن بُعد · نيويورك، الولايات المتحدة")
    @Composable fun exp1Resp1(): String = t(
        "I built and maintained the official WeightWatchers app for millions of people worldwide. It had 10M+ downloads and a 4.5★ rating on Google Play.",
        "طوّرت تطبيق WeightWatchers الرسمي وتولّيت صيانته لملايين المستخدمين حول العالم. بلغ عدد تنزيلاته 10M+ وكان تقييمه 4.5★ على Google Play."
    )
    @Composable fun exp1Resp2(): String = t(
        "I shipped new features and screens for food and activity tracking with Kotlin and Jetpack Compose.",
        "أطلقت ميزات وشاشات جديدة لتتبّع الطعام والنشاط باستخدام Kotlin وJetpack Compose."
    )
    @Composable fun exp1Resp3(): String = t(
        "I worked with product, design and backend teams so food and activity tracking could handle more users.",
        "عملت مع فرق المنتج والتصميم والخدمات الخلفية حتى يستوعب تتبّع الطعام والنشاط عددًا أكبر من المستخدمين."
    )
    @Composable fun exp1Resp4(): String = t(
        "I worked with Clean Architecture and MVI/MVVM. The unit and UI tests I added helped bring down the crash rate.",
        "عملت باستخدام Clean Architecture وMVI/MVVM. وساعدت اختبارات الوحدات والواجهات التي أضفتها في خفض معدل الأعطال."
    )
    @Composable fun exp2Location(): String = t("Remote · Dubai, UAE", "عن بُعد · دبي، الإمارات")
    @Composable fun exp2Resp1(): String = t(
        "I designed the architecture for SGS Super App and added conversational AI through the Labiba SDK.",
        "صمّمت بنية SGS Super App وأضفت ميزات المحادثة بالذكاء الاصطناعي باستخدام Labiba SDK."
    )
    @Composable fun exp2Resp2(): String = t(
        "I led performance improvements and third-party SDK integrations across several Android apps.",
        "قدت العمل على تحسين الأداء ودمج حزم تطوير خارجية في عدة تطبيقات Android."
    )
    @Composable fun exp2Resp3(): String = t(
        "I used multi-module Clean Architecture with Kotlin Flow, reducing repeat bugs by 25%.",
        "استخدمت Clean Architecture متعددة الوحدات مع Kotlin Flow، فانخفض تكرار الأخطاء بنسبة 25%."
    )
    @Composable fun smartVillage(): String = t("Smart Village, Egypt", "القرية الذكية، مصر")
    @Composable fun exp3Resp1(): String = t(
        "I led development of 5+ internal Android apps for 2,000+ employees in field operations and HR.",
        "قدت تطوير 5 تطبيقات Android داخلية على الأقل، تخدم 2,000 موظف على الأقل في العمليات الميدانية والموارد البشرية."
    )
    @Composable fun exp3Resp2(): String = t(
        "I worked with product, backend and QA. We completed at least 95% of the planned work each sprint.",
        "عملت مع فرق المنتج والخدمات الخلفية وضمان الجودة. أنجزنا ما لا يقل عن 95% من العمل المخطط له في كل دورة تطوير."
    )
    @Composable fun exp3Resp3(): String = t(
        "I split the apps into modules using Clean Architecture. We delivered features 30% faster.",
        "قسّمت التطبيقات إلى وحدات باستخدام Clean Architecture، فأصبح تسليم الميزات أسرع بنسبة 30%."
    )
    @Composable fun exp3Resp4(): String = t(
        "I used Claude Code to increase test coverage, cutting manual testing effort by 25%.",
        "استخدمت Claude Code لزيادة تغطية الاختبارات، فانخفض الجهد اللازم للاختبار اليدوي بنسبة 25%."
    )
    @Composable fun exp4Title(): String = t("Android Engineer", "مهندس Android")
    @Composable fun exp4Location(): String = t("Nasr City, Egypt", "مدينة نصر، مصر")
    @Composable fun exp4Resp1(): String =
        t("I took 3+ Android apps from concept to production.", "طوّرت 3 تطبيقات Android على الأقل من الفكرة حتى الإطلاق.")
    @Composable fun exp4Resp2(): String = t(
        "I owned Smart Sales from development through release. I fixed critical bugs and improved user satisfaction.",
        "تولّيت تطوير Smart Sales حتى إصداره، وعالجت أخطاء حرجة وحسّنت رضا المستخدمين."
    )
    @Composable fun exp4Resp3(): String = t(
        "I connected the apps to SAP through C# WCF so data stayed in sync across platforms in real time.",
        "ربطت التطبيقات بأنظمة SAP عبر C# WCF لمزامنة البيانات لحظيًا بين المنصات."
    )
    @Composable fun exp5Title(): String = t("Android Developer Intern", "مطوّر Android متدرّب")
    @Composable fun exp5Resp1(): String = t("I built 3 Android apps during the internship.", "طوّرت 3 تطبيقات Android خلال التدريب.")
    @Composable fun exp5Resp2(): String = t(
        "I developed WE Home (My WE) with Java, the Android SDK and Retrofit 2, following Material Design guidelines.",
        "طوّرت WE Home (My WE) باستخدام Java وAndroid SDK وRetrofit 2، وطبّقت إرشادات Material Design."
    )
    @Composable fun exp5Resp3(): String = t(
        "I rebuilt 3AL-MASHY with Java, SQLite, ListView and Google Maps.",
        "أعدت تطوير 3AL-MASHY باستخدام Java وSQLite وListView وGoogle Maps."
    )
    @Composable fun exp5Resp4(): String = t(
        "I worked with REST APIs and Google services, including Google Maps and Firebase.",
        "استخدمت واجهات REST وخدمات Google، ومنها Google Maps وFirebase."
    )
    @Composable fun sectionEducation(): String = t("Education", "التعليم")
    @Composable fun eduDegree(): String = t("Bachelor of Computer Science", "بكالوريوس علوم الحاسب")
    @Composable fun eduUniversity(): String = t("Misr University for Science and Technology", "جامعة مصر للعلوم والتكنولوجيا")
    @Composable fun eduLocation(): String = t("6th of October City, Egypt", "مدينة السادس من أكتوبر، مصر")
    @Composable fun gpaLabel(gpa: String): String = t("GPA $gpa · Very Good", "المعدل التراكمي $gpa · جيد جدًا")
    @Composable fun sectionCertificates(): String = t("Certificates", "الشهادات")
    @Composable fun certFilterAll(): String = t("All", "الكل")
    @Composable fun certFilterOther(): String = t("Other", "أخرى")
    @Composable fun certIssued(date: String): String = t("Issued $date", "صدرت في $date")
    @Composable fun certVerify(): String = t("Verify credential", "التحقق من الشهادة")
    @Composable fun certClose(): String = t("Close", "إغلاق")

    // Skills
    @Composable fun sectionSkills(): String = t("Skills", "المهارات")
    @Composable fun sectionSkillsLede(): String =
        t("The tools and practices I use day to day.", "الأدوات والممارسات التي أستخدمها يوميًا.")
    @Composable fun skillMostUsed(): String = t("What I use most", "الأكثر استخدامًا")
    @Composable fun skillMobile(): String = t("Mobile platforms", "منصات الجوال")
    @Composable fun skillMobileBody(): String = t("I build native apps and shared interfaces.", "أطوّر تطبيقات أصلية وواجهات مشتركة.")
    @Composable fun skillArchitecture(): String = t("Architecture", "البنية المعمارية")
    @Composable fun skillArchitectureBody(): String = t("I keep features in separate modules.", "أفصل الميزات في وحدات مستقلة.")
    @Composable fun skillQuality(): String = t("Quality and delivery", "الجودة والتسليم")
    @Composable fun skillQualityBody(): String = t("I test changes before they ship.", "أختبر التغييرات قبل إصدارها.")
    @Composable fun skillIntegrations(): String = t("Integrations", "التكاملات")
    @Composable fun skillIntegrationsBody(): String =
        t("I connect apps to the services they use.", "أربط التطبيقات بالخدمات التي تحتاج إليها.")
    @Composable fun chipMultiModule(): String = t("Multi-module systems", "أنظمة متعددة الوحدات")
    @Composable fun chipDi(): String = t("Dependency injection", "حقن الاعتماديات")
    @Composable fun chipUnitTesting(): String = t("Unit testing", "اختبارات الوحدات")
    @Composable fun chipUiTesting(): String = t("UI testing", "اختبارات الواجهات")
    @Composable fun chipPerformance(): String = t("Performance tuning", "تحسين الأداء")
    @Composable fun chipCodeReview(): String = t("Code review", "مراجعة الشيفرة")
    @Composable fun chipMentoring(): String = t("Mentoring", "الإرشاد التقني")
    @Composable fun chipOffline(): String = t("Offline-first data", "بيانات تعمل دون اتصال")
    @Composable fun chipPush(): String = t("Push notifications", "إشعارات فورية")
    @Composable fun chipAiSdks(): String = t("AI SDKs", "حزم تطوير الذكاء الاصطناعي")

    // About
    @Composable fun contactTitle(): String = t("Hiring for a senior mobile role?", "هل تبحث عن مهندس أول لتطبيقات الجوال؟")
    @Composable fun contactBody(): String = t(
        "I'm open to senior Android, iOS and KMP roles, remote or in Egypt and the UAE. I also take on selected freelance projects.",
        "أبحث عن فرص لمهندس أول في Android أو iOS أو KMP، عن بُعد أو في مصر أو الإمارات. وأعمل أيضًا على مشاريع مستقلة مختارة."
    )
    @Composable fun ctaCopyEmail(): String = t("Copy email", "نسخ البريد")
    @Composable fun emailCopied(): String = t("Email address copied", "تم نسخ عنوان البريد")
    @Composable fun aboutHeading(): String = t("How I work with teams", "كيف أعمل مع الفرق")
    @Composable fun aboutBody(): String = t(
        "I work with product, design, backend and QA from the first requirements through release. I've built consumer apps used by millions, internal tools for employees and Kotlin code shared across platforms.",
        "أعمل مع فرق المنتج والتصميم والخدمات الخلفية وضمان الجودة، من تحديد المتطلبات حتى الإصدار. طوّرت تطبيقات يستخدمها الملايين، وأدوات داخلية للموظفين، وشيفرة Kotlin مشتركة بين المنصات."
    )
    @Composable fun processHeading(): String = t("From handoff to launch", "من المتطلبات إلى الإطلاق")
    @Composable fun processLede(): String =
        t("How I take a product from your designs to the store.", "كيف أنقل المنتج من تصميماتك إلى المتجر.")
    @Composable fun processStep1Title(): String = t("Share the product", "شاركني تفاصيل المنتج")
    @Composable fun processStep1Body(): String = t(
        "Tell me who the app is for and what it needs to do. Share your requirements, Figma designs and APIs.",
        "أخبرني بمن سيستخدم التطبيق وما يحتاج إليه، وشاركني المتطلبات وتصميمات Figma وواجهات API."
    )
    @Composable fun processStep2Title(): String = t("Build the app", "تطوير التطبيق")
    @Composable fun processStep2Body(): String = t(
        "I choose the architecture with security and growth in mind, then build the features and show you what's ready to try.",
        "أراعي أمان التطبيق ونمو عدد مستخدميه عند اختيار بنيته، ثم أطوّر الميزات وأعرض عليك ما أصبح جاهزًا للتجربة."
    )
    @Composable fun processStep3Title(): String = t("Prepare to ship", "التجهيز للإطلاق")
    @Composable fun processStep3Body(): String = t(
        "I test the app, check its performance and prepare the store release before handing it over to your team.",
        "أختبر التطبيق وأراجع أداءه وأجهّزه للنشر على المتجر، ثم أسلّمه لفريقك."
    )
    @Composable fun sectionLanguages(): String = t("Languages", "اللغات")
    @Composable fun langArabic(): String = t("Arabic", "العربية")
    @Composable fun langEnglish(): String = t("English", "الإنجليزية")
    @Composable fun levelNative(): String = t("Native", "اللغة الأم")
    @Composable fun levelProfessional(): String = t("Professional", "مستوى مهني")
}
