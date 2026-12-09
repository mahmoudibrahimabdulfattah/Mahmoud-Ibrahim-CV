package com.mif.mahmoudcv.data

import com.mif.mahmoudcv.domain.model.ProjectStory

/**
 * The long form of his three own apps, in both languages. Videos are the ones the website
 * already serves, so the app ships no video; posters are bundled so the cards work offline.
 * Callers pass each story through localize() so Latin runs in Arabic get bidi isolates.
 */
internal object ProjectStories {

    private const val SITE: String = "https://mahmoudibrahimabdulfattah.github.io"

    const val RIFQA_STORE_URL: String = "https://play.google.com/store/apps/details?id=com.mk.rifqa"
    const val DAFTAR_STORE_URL: String = "https://play.google.com/store/apps/details?id=com.mk.daftar"

    fun rifqa(ar: Boolean): ProjectStory = ProjectStory(
        tagline = if (ar) "وردك اليومي من القرآن بصحبة مجموعة خاصة من الرفاق."
        else "Keep a daily Quran routine with a private circle of companions.",
        platforms = "Android · iOS · macOS · Windows",
        contribution = if (ar) "طوّرت الشاشات المشتركة وأدوات الشاشة الرئيسية التي تعرض تقدّمك."
        else "I built the shared screens and the native widgets that show your progress.",
        videoUrl = "$SITE/media/work/rifqa/story-720.mp4",
        videoDuration = if (ar) "53ث" else "53s",
        videoCaption = if (ar) "الصوت بالعربية. يمكنك تشغيل الترجمة الإنجليزية في مشغّل الفيديو على الموقع."
        else "Arabic audio. English captions are available in the website player.",
        enables = if (ar) "افتح المصحف على ورد اليوم وتابع تقدّم مجموعتك. يظلّ تقدّمك في الأذكار والعدّاد محفوظًا دون اتصال."
        else "Open the Quran at today's portion and see how your circle is doing. Your adhkar and counter progress stay available offline.",
        howBuilt = if (ar) "أحفظ التغييرات في Room KMP حتى تتزامن، ولو أُغلق التطبيق. أستخدم أرقامًا تسلسلية وكتابة مشروطة حتى لا يزيد العدّاد مرتين عند إعادة الإرسال. يقرأ كل من Glance وWidgetKit التقدّم المحفوظ على الجهاز. أختبر القواعد وأختبر المزامنة على المحاكي، وأجري فحوصًا آلية على Android وسطح المكتب وiOS."
        else "I save changes in Room KMP until they sync, even if the app closes. Sequence numbers and conditional writes keep a retry from counting twice. Glance and WidgetKit read progress from the device. I test the rules and run sync tests on an emulator, with CI checks on Android, desktop and iOS.",
        stack = listOf("Compose Multiplatform", "Room KMP", "Ktor", "Koin", "Navigation 3"),
        storeUrl = RIFQA_STORE_URL
    )

    fun daftar(ar: Boolean): ProjectStory = ProjectStory(
        tagline = if (ar) "اعرف ما تملك وقيمته في خزنة خاصة ومشفّرة."
        else "See what you own and what it's worth, in a private, encrypted vault.",
        platforms = "Android · iOS · macOS",
        contribution = if (ar) "طوّرت قواعد تقييم الممتلكات والتخزين المشفّر وآلية فتح الخزنة."
        else "I built the valuation rules, encrypted storage and vault unlock.",
        videoUrl = "$SITE/media/work/daftar/demo-720.mp4",
        videoDuration = "1:23",
        videoCaption = if (ar) "الأرصدة تجريبية. يظهر تسجيل الشاشة فارغًا على المنصات التي تدعم الحماية. لم أتحقق بعد من حماية الشاشة من الالتقاط على جهاز iOS فعلي."
        else "Demo balances. Screen recordings are blank on supported platforms. I haven't verified capture protection on a real iOS device yet.",
        enables = if (ar) "اعرف إجمالي قيمة الذهب والحسابات والنقد بالجنيه المصري. راجع مصدر كل سعر ووقت تحديثه، وتابع الزكاة بالتقويم الهجري، أو أخفِ المبالغ بلمسة."
        else "See gold, accounts and cash in one total in EGP. Check each price's source and update time, track zakat by the Hijri calendar or hide amounts with one tap.",
        howBuilt = if (ar) "أستخدم حسابات عشرية دقيقة للتقييم، وأسعارًا محفوظة أو مُدخلة يدويًا عند غياب الأسعار المباشرة. يشفّر SQLCipher البيانات على الجهاز. يمكن فتح الخزنة برمز PIN أو بالتحقق الحيوي، ويتحقق Android من مستوى حماية مخزن المفاتيح. أختبر التقييم والحماية، وأجري فحوصًا آلية على Android وسطح المكتب وiOS."
        else "I use exact decimals for valuation and cached or manual prices when live quotes are unavailable. SQLCipher encrypts local storage. The vault supports PIN and biometric unlock, and Android checks the keystore's security level. I test valuation and security, with CI checks on Android, desktop and iOS.",
        stack = listOf("Kotlin Multiplatform", "Compose Multiplatform", "Koin", "Room", "SQLCipher"),
        availabilityNote = if (ar) "إصدار Windows بانتظار دعم TPM." else "The Windows release awaits TPM support.",
        storeUrl = DAFTAR_STORE_URL
    )

    fun nashra(ar: Boolean): ProjectStory = ProjectStory(
        tagline = if (ar) "اعرف ما ترتديه وما تحمله في كل مشوار."
        else "Know what to wear and carry, trip by trip.",
        platforms = "Android · iOS",
        contribution = if (ar) "طوّرت فكرة نشرة وبنيت واجهتها المشتركة على Android وiOS."
        else "I shaped the product and built its shared interface for Android and iOS.",
        // The Arabic cut is its own video and its own length.
        videoUrl = "$SITE/media/work/nashra/story-${if (ar) "ar" else "en"}-720.mp4",
        videoDuration = if (ar) "49ث" else "51s",
        enables = if (ar) "اعرف ما يناسب كل مشوار من ملابس وما تحتاج إلى حمله، وما تتوقعه على الطريق وسبب كل نصيحة. يصلك تذكير قبل مشوارك التالي وتنبيه عند وجود أتربة."
        else "See what to wear and carry on each outing, what to expect on the road and why. Get a reminder before your next trip and an alert for dust.",
        howBuilt = if (ar) "كتبت قواعد بلغة Kotlin تربط الطقس بروتينك اليومي لتقدّم لك نصيحة، وتعمل أيضًا بالتوقعات المحفوظة. تحدّد القواعد الحقائق. أما الصياغة بالذكاء الاصطناعي فاختيارية، ويتحقق منها التطبيق ويميّزها بعلامة. أختبر القواعد بمعزل عن الإدخال والإخراج وساعة الجهاز. وتشمل فحوص Android الآلية اختبارات على جهاز التطوير وفحص lint وبناء نسخة للتصحيح."
        else "I wrote Kotlin rules that turn the weather and your routine into advice. They also work with cached forecasts. The rules supply the facts. The app labels and checks any optional AI wording. I test the rules independently of I/O and the clock. Android CI runs host tests, lint and a debug build.",
        stack = listOf("Kotlin Multiplatform", "Compose Multiplatform", "Koin", "Navigation 3")
    )

    fun localize(story: ProjectStory, ar: Boolean): ProjectStory = if (ar) story.localized() else story

    private fun ProjectStory.localized(): ProjectStory = copy(
        tagline = Strings.isolateLatin(tagline),
        contribution = Strings.isolateLatin(contribution),
        videoCaption = videoCaption?.let(Strings::isolateLatin),
        enables = Strings.isolateLatin(enables),
        howBuilt = Strings.isolateLatin(howBuilt),
        availabilityNote = availabilityNote?.let(Strings::isolateLatin)
    )
}
