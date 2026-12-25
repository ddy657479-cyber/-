package com.example.data

private fun riddle(
    id: String,
    diff: Difficulty,
    stage: Int,
    kind: RiddleKind,
    text: String,
    options: List<String>,
    correctIndex: Int,
    fact: String,
    visual: VisualPuzzleSpec? = null
) = QuizQuestion(
    id = id,
    difficulty = diff,
    stageNumber = stage,
    category = QuizCategory.ARTS,
    text = text,
    options = options,
    correctIndex = correctIndex,
    fact = fact,
    visualPuzzle = visual,
    riddleKind = kind
)

val easyRiddles: List<QuizQuestion> = listOf(
    // Stage 1 (3 visual + 3 classic)
    riddle(
        "re_1_1", Difficulty.EASY, 1, RiddleKind.VISUAL,
        "كم عدد المثلثات الخضراء فقط في الشبكة التالية؟",
        listOf("4", "5", "6", "7"), 1,
        "بعدّ المثلثات ذات اللون الأخضر فقط نجد 5 مثلثات في مواضع متفرقة.",
        VisualPuzzleSpec.ShapeCountGrid(
            columns = 4,
            items = listOf(
                ShapeToken(PuzzleShape.TRIANGLE, PuzzleTone.EMERALD),
                ShapeToken(PuzzleShape.CIRCLE, PuzzleTone.GOLD),
                ShapeToken(PuzzleShape.TRIANGLE, PuzzleTone.RUBY),
                ShapeToken(PuzzleShape.TRIANGLE, PuzzleTone.EMERALD),
                ShapeToken(PuzzleShape.SQUARE, PuzzleTone.SAPPHIRE),
                ShapeToken(PuzzleShape.TRIANGLE, PuzzleTone.EMERALD),
                ShapeToken(PuzzleShape.CIRCLE, PuzzleTone.EMERALD),
                ShapeToken(PuzzleShape.DIAMOND, PuzzleTone.GOLD),
                ShapeToken(PuzzleShape.TRIANGLE, PuzzleTone.EMERALD),
                ShapeToken(PuzzleShape.TRIANGLE, PuzzleTone.SAPPHIRE),
                ShapeToken(PuzzleShape.STAR, PuzzleTone.GOLD),
                ShapeToken(PuzzleShape.TRIANGLE, PuzzleTone.EMERALD)
            ),
            caption = "عدّ المثلثات الخضراء فقط"
        )
    ),
    riddle(
        "re_1_2", Difficulty.EASY, 1, RiddleKind.VISUAL,
        "ما الرقم المفقود في التسلسل التالي؟",
        listOf("10", "12", "14", "16"), 1,
        "كل حدّ يزيد بمقدار 3 عن السابق: 3، 6، 9، 12، 15.",
        VisualPuzzleSpec.NumberSequence(listOf("3", "6", "9", "؟", "15"), PuzzleTone.EMERALD)
    ),
    riddle(
        "re_1_3", Difficulty.EASY, 1, RiddleKind.VISUAL,
        "كم مجموع النقاط الظاهرة على حجري النرد؟",
        listOf("7", "8", "9", "10"), 2,
        "الحجر الأول يظهر 4 نقاط والثاني 5 نقاط، ومجموعهما 9.",
        VisualPuzzleSpec.DiceRow(listOf(4, 5), PuzzleTone.GOLD)
    ),
    riddle(
        "re_1_4", Difficulty.EASY, 1, RiddleKind.WORDPLAY,
        "ما الشيء الذي له أسنان كثيرة لكنه لا يعضّ أبداً؟",
        listOf("المشط", "المنشار الورقي", "الفرشاة الناعمة", "المقراض"), 0,
        "المشط يملك أسناناً لتسريح الشعر ولا يعضّ إطلاقاً."
    ),
    riddle(
        "re_1_5", Difficulty.EASY, 1, RiddleKind.LOGIC,
        "ما الشيء الذي كلما أخذت منه كبر؟",
        listOf("الحفرة", "البالون", "النهر", "القمر"), 0,
        "كلما حفرت وأخذت التراب من الحفرة اتسع حجمها وكبرت."
    ),
    riddle(
        "re_1_6", Difficulty.EASY, 1, RiddleKind.WORDPLAY,
        "ما الشيء الذي يكتب ولا يقرأ؟",
        listOf("الكتاب", "القلم", "الدفتر", "السبورة"), 1,
        "القلم هو أداة الكتابة لكنه لا يقرأ ما يكتبه."
    ),

    // Stage 2 (3 visual + 3 classic)
    riddle(
        "re_2_1", Difficulty.EASY, 2, RiddleKind.VISUAL,
        "كم عدد المربعات الكلي (الصغيرة والكبير) في هذا الشكل؟",
        listOf("4", "5", "6", "8"), 1,
        "هناك 4 مربعات صغيرة ومربع واحد كبير يضمها كلها = 5 مربعات.",
        VisualPuzzleSpec.NestedSquaresGrid(2, "احسب المربعات الصغيرة والكبيرة")
    ),
    riddle(
        "re_2_2", Difficulty.EASY, 2, RiddleKind.VISUAL,
        "أي بطاقة مختلفة عن البقية في الشكل؟",
        listOf("1", "2", "3", "4"), 2,
        "البطاقات 1 و2 و4 تحتوي دوائر، بينما البطاقة 3 تحتوي معيّناً.",
        VisualPuzzleSpec.OddOneOut(
            columns = 2,
            tiles = listOf(
                PatternTile(PuzzleShape.CIRCLE, PuzzleTone.EMERALD),
                PatternTile(PuzzleShape.CIRCLE, PuzzleTone.EMERALD),
                PatternTile(PuzzleShape.DIAMOND, PuzzleTone.EMERALD),
                PatternTile(PuzzleShape.CIRCLE, PuzzleTone.EMERALD)
            )
        )
    ),
    riddle(
        "re_2_3", Difficulty.EASY, 2, RiddleKind.VISUAL,
        "ما الكسر الذي يمثّله الجزء الملوّن من الدائرة؟",
        listOf("1/2", "1/3", "1/4", "3/4"), 3,
        "الدائرة مقسّمة إلى 4 أجزاء متساوية وتم تلوين 3 منها، أي 3/4.",
        VisualPuzzleSpec.FractionPie(totalSlices = 4, filledSlices = 3, tone = PuzzleTone.EMERALD)
    ),
    riddle(
        "re_2_4", Difficulty.EASY, 2, RiddleKind.LOGIC,
        "ما الشيء الذي يجري ولا يمشي؟",
        listOf("الماء", "الحصان", "السيارة", "الساعة"), 0,
        "يُقال يجري الماء في النهر لأنه يتدفق بلا أرجل."
    ),
    riddle(
        "re_2_5", Difficulty.EASY, 2, RiddleKind.WORDPLAY,
        "ما الشيء الذي له عين واحدة لكنه لا يرى بها؟",
        listOf("الإبرة", "الكاميرا", "النافذة", "المرآة"), 0,
        "الإبرة لها ثقب يُسمّى عين الإبرة ولا تُبصر به."
    ),
    riddle(
        "re_2_6", Difficulty.EASY, 2, RiddleKind.MATH,
        "إذا كان معك 3 تفاحات وأخذت منها تفاحتين، فكم تفاحة معك الآن؟",
        listOf("1", "2", "3", "5"), 1,
        "اللغز يعتمد على التركيز: أنت «أخذت» تفاحتين، لذا معك الآن تفاحتان."
    ),

    // Stage 3 (3 visual + 3 classic)
    riddle(
        "re_3_1", Difficulty.EASY, 3, RiddleKind.VISUAL,
        "ما الزاوية الصغرى بين عقربي الساعة عندما تشير إلى الثالثة تماماً؟",
        listOf("60°", "90°", "120°", "180°"), 1,
        "كل ساعة تمثّل 30°، وعند الساعة 3:00 تكون الزاوية 3 × 30° = 90°.",
        VisualPuzzleSpec.ClockHands(hour = 3, minute = 0)
    ),
    riddle(
        "re_3_2", Difficulty.EASY, 3, RiddleKind.VISUAL,
        "كم مثلثاً يظهر في هذا المثلث المقسوم من المنتصف؟",
        listOf("2", "3", "4", "5"), 1,
        "هناك مثلثان صغيران متجاوران بالإضافة إلى المثلث الكبير = 3 مثلثات.",
        VisualPuzzleSpec.DividedTriangle(verticalSlices = 2, horizontalLevels = 1)
    ),
    riddle(
        "re_3_3", Difficulty.EASY, 3, RiddleKind.VISUAL,
        "في الميزان الأول: الدائرة تساوي مربعين. كم مربعاً تعادل دائرتان؟",
        listOf("2", "3", "4", "6"), 2,
        "بما أن دائرة = مربعين، فإن دائرتين = 2 × 2 = 4 مربعات.",
        VisualPuzzleSpec.BalanceScale(
            listOf(
                ScaleEquation(
                    left = listOf(ScaleItem(PuzzleShape.CIRCLE, PuzzleTone.GOLD)),
                    right = listOf(
                        ScaleItem(PuzzleShape.SQUARE, PuzzleTone.EMERALD),
                        ScaleItem(PuzzleShape.SQUARE, PuzzleTone.EMERALD)
                    )
                ),
                ScaleEquation(
                    left = listOf(
                        ScaleItem(PuzzleShape.CIRCLE, PuzzleTone.GOLD),
                        ScaleItem(PuzzleShape.CIRCLE, PuzzleTone.GOLD)
                    ),
                    right = listOf(ScaleItem(PuzzleShape.SQUARE, PuzzleTone.EMERALD, label = "؟")),
                    isQuestion = true
                )
            )
        )
    ),
    riddle(
        "re_3_4", Difficulty.EASY, 3, RiddleKind.WORDPLAY,
        "ما الشيء الذي يتكلم جميع لغات العالم دون أن يدرسها؟",
        listOf("الصدى", "المذياع", "الكتاب", "القمر"), 0,
        "الصدى يردّد أي صوت بأي لغة يُنطق بها."
    ),
    riddle(
        "re_3_5", Difficulty.EASY, 3, RiddleKind.LOGIC,
        "ما الشيء الذي يدخل الماء ولا يبتلّ؟",
        listOf("الضوء", "الإسفنج", "الورق", "القماش"), 0,
        "الضوء ينفذ إلى الماء دون أن يبتلّ."
    ),
    riddle(
        "re_3_6", Difficulty.EASY, 3, RiddleKind.MATH,
        "سبقت المتسابق الثاني في سباق الجري، فما ترتيبك الآن؟",
        listOf("الأول", "الثاني", "الثالث", "الأخير"), 1,
        "عندما تسبق المتسابق الثاني تأخذ مكانه وتصبح أنت الثاني!"
    )
)

val mediumRiddles: List<QuizQuestion> = listOf(
    // Stage 1 (3 visual + 3 classic)
    riddle(
        "rm_1_1", Difficulty.MEDIUM, 1, RiddleKind.VISUAL,
        "كم عدد المربعات الكلي في شبكة 3×3 التالية؟",
        listOf("9", "12", "13", "14"), 3,
        "9 مربعات (1×1) + 4 مربعات (2×2) + مربع واحد (3×3) = 14 مربعاً.",
        VisualPuzzleSpec.NestedSquaresGrid(3, "احسب المربعات بجميع الأحجام")
    ),
    riddle(
        "rm_1_2", Difficulty.MEDIUM, 1, RiddleKind.VISUAL,
        "في الهرم العددي كل خانة تساوي مجموع الخانتين تحتها. ما قيمة (؟)؟",
        listOf("11", "12", "13", "14"), 2,
        "القمة 24 والخانة اليمنى في الوسط 11، إذن اليسرى = 24 - 11 = 13 (وكذلك 6 + 7 = 13).",
        VisualPuzzleSpec.NumberPyramid(
            rows = listOf(
                listOf("24"),
                listOf("؟", "11"),
                listOf("6", "7", "4")
            ),
            tone = PuzzleTone.SAPPHIRE
        )
    ),
    riddle(
        "rm_1_3", Difficulty.MEDIUM, 1, RiddleKind.VISUAL,
        "كم مربعاً ملوّناً يوجد داخل الشبكة التالية؟",
        listOf("8", "9", "10", "11"), 2,
        "الصف الأول 3 + الثاني 2 + الثالث 3 + الرابع 2 = 10 مربعات ملوّنة.",
        VisualPuzzleSpec.ShadedGrid(
            cols = 4, rows = 4,
            shaded = listOf(
                0 to 0, 1 to 0, 3 to 0,
                1 to 1, 2 to 1,
                0 to 2, 2 to 2, 3 to 2,
                0 to 3, 3 to 3
            ),
            tone = PuzzleTone.SAPPHIRE
        )
    ),
    riddle(
        "rm_1_4", Difficulty.MEDIUM, 1, RiddleKind.WORDPLAY,
        "ما الشيء الذي تراه في الليل ثلاث مرات وفي النهار مرة واحدة؟",
        listOf("حرف اللام", "القمر", "النجم", "الظلام"), 0,
        "كلمة «الليل» فيها 3 لامات، وكلمة «النهار» فيها لام واحدة فقط."
    ),
    riddle(
        "rm_1_5", Difficulty.MEDIUM, 1, RiddleKind.LOGIC,
        "أيهما أثقل: كيلوغرام من الحديد أم كيلوغرام من القطن؟",
        listOf("الحديد", "القطن", "متساويان في الوزن", "يعتمد على الحرارة"), 2,
        "كلاهما يزن كيلوغراماً واحداً تماماً؛ الفارق فقط في الحجم لا الوزن."
    ),
    riddle(
        "rm_1_6", Difficulty.MEDIUM, 1, RiddleKind.MATH,
        "لدى أب 4 بنات ولكل بنت أخ واحد، فكم عدد أولاده وبناته جميعاً؟",
        listOf("5", "6", "8", "9"), 0,
        "الأخ الواحد هو أخ لجميع البنات الأربع، فالمجموع 4 بنات + ولد واحد = 5."
    ),

    // Stage 2 (3 visual + 3 classic)
    riddle(
        "rm_2_1", Difficulty.MEDIUM, 2, RiddleKind.VISUAL,
        "ما الرقم المفقود في الشبكة المنطقية؟",
        listOf("10", "11", "12", "13"), 2,
        "في كل صف: الرقم الثالث يساوي حاصل ضرب الأول في الثاني (2×3=6، 4×2=8، 3×4=12).",
        VisualPuzzleSpec.LogicMatrix(
            columns = 3,
            cells = listOf(
                "2", "3", "6",
                "4", "2", "8",
                "3", "4", "؟"
            ),
            questionIndex = 8,
            tone = PuzzleTone.SAPPHIRE,
            caption = "اكتشف العلاقة بين أرقام كل صف"
        )
    ),
    riddle(
        "rm_2_2", Difficulty.MEDIUM, 2, RiddleKind.VISUAL,
        "ما الزاوية الصغرى بين عقربي الساعة عند الثانية تماماً؟",
        listOf("30°", "45°", "60°", "75°"), 2,
        "المسافة بين 12 و2 هي ساعتان: 2 × 30° = 60°.",
        VisualPuzzleSpec.ClockHands(hour = 2, minute = 0)
    ),
    riddle(
        "rm_2_3", Difficulty.MEDIUM, 2, RiddleKind.VISUAL,
        "في الميزانين: مثلث واحد = دائرتين، ودائرة واحدة = نجمتين. كم نجمة تعادل مثلثاً واحداً؟",
        listOf("2", "3", "4", "6"), 2,
        "مثلث = دائرتان = 2 × نجمتين = 4 نجمات.",
        VisualPuzzleSpec.BalanceScale(
            listOf(
                ScaleEquation(
                    left = listOf(ScaleItem(PuzzleShape.TRIANGLE, PuzzleTone.SAPPHIRE)),
                    right = listOf(
                        ScaleItem(PuzzleShape.CIRCLE, PuzzleTone.GOLD),
                        ScaleItem(PuzzleShape.CIRCLE, PuzzleTone.GOLD)
                    )
                ),
                ScaleEquation(
                    left = listOf(ScaleItem(PuzzleShape.CIRCLE, PuzzleTone.GOLD)),
                    right = listOf(
                        ScaleItem(PuzzleShape.STAR, PuzzleTone.EMERALD),
                        ScaleItem(PuzzleShape.STAR, PuzzleTone.EMERALD)
                    )
                ),
                ScaleEquation(
                    left = listOf(ScaleItem(PuzzleShape.TRIANGLE, PuzzleTone.SAPPHIRE)),
                    right = listOf(ScaleItem(PuzzleShape.STAR, PuzzleTone.EMERALD, label = "؟")),
                    isQuestion = true
                )
            )
        )
    ),
    riddle(
        "rm_2_4", Difficulty.MEDIUM, 2, RiddleKind.WORDPLAY,
        "ما الشيء الذي يمشي ويقف وليس له أرجل؟",
        listOf("الساعة", "الظل", "القارب", "الغيم"), 0,
        "الساعة تمشي عقاربها وتقف إذا فرغت بطاريتها دون أرجل."
    ),
    riddle(
        "rm_2_5", Difficulty.MEDIUM, 2, RiddleKind.LOGIC,
        "كم شهراً في السنة الميلادية يحتوي على 28 يوماً؟",
        listOf("شهر واحد", "6 أشهر", "11 شهراً", "جميع الأشهر الـ 12"), 3,
        "كل شهر من الأشهر الـ 12 يمرّ بيوم 28، لا فبراير وحده!"
    ),
    riddle(
        "rm_2_6", Difficulty.MEDIUM, 2, RiddleKind.WORDPLAY,
        "ما الشيء الذي له أوراق كثيرة لكنه ليس شجرة ولا نباتاً؟",
        listOf("الكتاب", "القلم", "المروحة", "المنشفة"), 0,
        "الكتاب يتكون من أوراق مطبوعة ولكنه ليس نباتاً."
    ),

    // Stage 3 (3 visual + 3 classic)
    riddle(
        "rm_3_1", Difficulty.MEDIUM, 3, RiddleKind.VISUAL,
        "كم عدد المثلثات الكلي في هذا الشكل المقسوم إلى 3 أجزاء رأسية؟",
        listOf("4", "5", "6", "7"), 2,
        "الصيغة: n(n+1)/2 حيث n=3 → 3×4÷2 = 6 مثلثات.",
        VisualPuzzleSpec.DividedTriangle(verticalSlices = 3, horizontalLevels = 1)
    ),
    riddle(
        "rm_3_2", Difficulty.MEDIUM, 3, RiddleKind.VISUAL,
        "أي بطاقة من البطاقات الأربع تختلف عن البقية؟",
        listOf("1", "2", "3", "4"), 3,
        "البطاقات 1 و2 و3 تحوي 3 نقاط داخل المربع، بينما البطاقة 4 تحوي 4 نقاط.",
        VisualPuzzleSpec.OddOneOut(
            columns = 2,
            tiles = listOf(
                PatternTile(PuzzleShape.SQUARE, PuzzleTone.SAPPHIRE, dotCount = 3),
                PatternTile(PuzzleShape.SQUARE, PuzzleTone.SAPPHIRE, dotCount = 3),
                PatternTile(PuzzleShape.SQUARE, PuzzleTone.SAPPHIRE, dotCount = 3),
                PatternTile(PuzzleShape.SQUARE, PuzzleTone.SAPPHIRE, dotCount = 4)
            )
        )
    ),
    riddle(
        "rm_3_3", Difficulty.MEDIUM, 3, RiddleKind.VISUAL,
        "ما الرقم المفقود في التسلسل التالي؟",
        listOf("14", "15", "16", "18"), 2,
        "هذه مربعات الأعداد الطبيعية: 1²=1، 2²=4، 3²=9، 4²=16، 5²=25.",
        VisualPuzzleSpec.NumberSequence(listOf("1", "4", "9", "؟", "25"), PuzzleTone.SAPPHIRE)
    ),
    riddle(
        "rm_3_4", Difficulty.MEDIUM, 3, RiddleKind.LOGIC,
        "إذا رميت حجر نرد عادياً فظهر الرقم 2 في الأعلى، ما الرقم الموجود في الجهة المقابلة بالأسفل؟",
        listOf("3", "4", "5", "6"), 2,
        "في النرد القياسي مجموع كل وجهين متقابلين يساوي 7، إذن 7 - 2 = 5."
    ),
    riddle(
        "rm_3_5", Difficulty.MEDIUM, 3, RiddleKind.MATH,
        "مضرب وكرة ثمنهما معاً 110 عملات. المضرب أغلى من الكرة بـ 100 عملة. كم ثمن الكرة؟",
        listOf("5 عملات", "10 عملات", "15 عملة", "20 عملة"), 0,
        "إذا كانت الكرة 5 عملات فالمضرب 105 عملات، ومجموعهما 110."
    ),
    riddle(
        "rm_3_6", Difficulty.MEDIUM, 3, RiddleKind.WORDPLAY,
        "ما الشيء الذي تشتريه وهو أسود، وعند استخدامه يصبح أحمر، وعند رميه يصبح رمادياً؟",
        listOf("الفحم", "القهوة", "الحبر", "الحديد"), 0,
        "الفحم أسود عند شرائه، يتوهّج أحمر عند اشتعاله، ويصير رماداً بعد احتراقه."
    )
)
