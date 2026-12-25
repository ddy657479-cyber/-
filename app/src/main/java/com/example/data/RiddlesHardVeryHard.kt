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

val hardRiddles: List<QuizQuestion> = listOf(
    // Stage 1 (3 visual + 3 classic)
    riddle(
        "rh_1_1", Difficulty.HARD, 1, RiddleKind.VISUAL,
        "كم عدد المربعات الكلي في شبكة 4×4 التالية؟",
        listOf("16", "24", "30", "32"), 2,
        "16 مربعاً (1×1) + 9 (2×2) + 4 (3×3) + 1 (4×4) = 30 مربعاً.",
        VisualPuzzleSpec.NestedSquaresGrid(4, "عدّ كل المربعات من 1×1 إلى 4×4")
    ),
    riddle(
        "rh_1_2", Difficulty.HARD, 1, RiddleKind.VISUAL,
        "ما الزاوية الصغرى بين عقربي الساعة عند الساعة 3:30؟",
        listOf("60°", "75°", "80°", "90°"), 1,
        "عقرب الدقائق عند 180°، وعقرب الساعات في منتصف الطريق بين 3 و4 أي 105°، والفرق 75°.",
        VisualPuzzleSpec.ClockHands(hour = 3, minute = 30)
    ),
    riddle(
        "rh_1_3", Difficulty.HARD, 1, RiddleKind.VISUAL,
        "ما الرقم الناقص في عجلة الأعداد بحيث يكون مجموع كل رقمين متقابلين متساوياً؟",
        listOf("11", "12", "13", "14"), 2,
        "الأزواج المتقابلة: (4 + 16 = 20)، (9 + 11 = 20)، (15 + 5 = 20)، إذن مقابل 7 هو 13.",
        VisualPuzzleSpec.NumberWheel(
            values = listOf("4", "9", "15", "7", "16", "11", "5", "؟"),
            centerLabel = "20",
            tone = PuzzleTone.RUBY
        )
    ),
    riddle(
        "rh_1_4", Difficulty.HARD, 1, RiddleKind.LOGIC,
        "تقف أمام بابين: أحدهما يؤدي للنجاة والآخر للخطر. أمامهما حارسان؛ أحدهما صادق دوماً والآخر كاذب دوماً. ما السؤال الواحد الذي يضمن لك النجاة؟",
        listOf(
            "إلى أي باب سيشير الحارس الآخر لو سألته عن النجاة؟",
            "هل أنت صادق أم كاذب؟",
            "هل الباب الأول يؤدي للنجاة؟",
            "كم عدد الأبواب المفتوحة؟"
        ), 0,
        "كلا الحارسين سيشير إلى باب الخطر عند هذا السؤال، فتختار الباب المعاكس تماماً."
    ),
    riddle(
        "rh_1_5", Difficulty.HARD, 1, RiddleKind.MATH,
        "بركة تتضاعف فيها زنابق الماء كل يوم. إذا غطّت البركة بالكامل في اليوم 30، ففي أي يوم غطّت نصفها؟",
        listOf("اليوم 15", "اليوم 20", "اليوم 28", "اليوم 29"), 3,
        "لأنها تتضاعف كل يوم، فالنصف في اليوم 29 يصبح الكل في اليوم 30!"
    ),
    riddle(
        "rh_1_6", Difficulty.HARD, 1, RiddleKind.WORDPLAY,
        "ما الشيء الذي تملكه أنت، لكن غيرك يستخدمه أكثر منك بكثير؟",
        listOf("اسمك", "هاتفك", "مفتاحك", "ظلّك"), 0,
        "اسمك يخصّك وحدك لكن الآخرين ينادونك به أكثر مما تذكره أنت."
    ),

    // Stage 2 (3 visual + 3 classic)
    riddle(
        "rh_2_1", Difficulty.HARD, 2, RiddleKind.VISUAL,
        "كم عدد المثلثات الكلي في هذا المثلث المقسوم إلى 3 شرائح رأسية وطابقين؟",
        listOf("9", "10", "12", "15"), 2,
        "كل طابق يحوي 3×4÷2 = 6 مثلثات، وبوجود طابقين: 6 × 2 = 12 مثلثاً.",
        VisualPuzzleSpec.DividedTriangle(verticalSlices = 3, horizontalLevels = 2)
    ),
    riddle(
        "rh_2_2", Difficulty.HARD, 2, RiddleKind.VISUAL,
        "ما الرقم المفقود في التسلسل التالي؟",
        listOf("22", "24", "26", "28"), 1,
        "كل رقم يساوي ضعف الرقم السابق له: 3، 6، 12، 24، 48.",
        VisualPuzzleSpec.NumberSequence(listOf("3", "6", "12", "؟", "48"), PuzzleTone.RUBY)
    ),
    riddle(
        "rh_2_3", Difficulty.HARD, 2, RiddleKind.VISUAL,
        "إذا نظرت لهذه الساعة في مرآة عمودية أمامك، فما الوقت الذي ستقرؤه؟",
        listOf("8:40", "9:40", "9:20", "10:40"), 1,
        "الوقت المرآتي يُحسب بطرح الوقت من 12:00 (أي 11:60 - 2:20 = 9:40).",
        VisualPuzzleSpec.ClockHands(hour = 2, minute = 20, caption = "تخيّل صورتها في المرآة")
    ),
    riddle(
        "rh_2_4", Difficulty.HARD, 2, RiddleKind.LOGIC,
        "رجل ينظر إلى صورة ويقول: ليس لي إخوة ولا أخوات، لكن والد هذا الرجل هو ابن والدي. من في الصورة؟",
        listOf("والده", "ابنه", "عمّه", "جده"), 1,
        "بما أنه بلا إخوة، فإن «ابن والدي» يعني «أنا»، إذن والد الشخص في الصورة هو الرجل نفسه، فالصورة لابنه."
    ),
    riddle(
        "rh_2_5", Difficulty.HARD, 2, RiddleKind.MATH,
        "5 آلات تصنع 5 قطع في 5 دقائق. كم دقيقة تحتاج 100 آلة لصنع 100 قطعة؟",
        listOf("5 دقائق", "20 دقيقة", "50 دقيقة", "100 دقيقة"), 0,
        "كل آلة تصنع قطعة واحدة كل 5 دقائق، لذا 100 آلة معاً تصنع 100 قطعة في 5 دقائق أيضاً."
    ),
    riddle(
        "rh_2_6", Difficulty.HARD, 2, RiddleKind.LOGIC,
        "عندك ميزان ذو كفتين و9 كرات متطابقة، إحداها أثقل قليلاً. ما أقل عدد من الوزنات لضمان اكتشافها؟",
        listOf("وزنتان", "3 وزنات", "4 وزنات", "5 وزنات"), 0,
        "تقسّمها 3-3-3: الوزنة الأولى تحدد المجموعة الثقيلة، والثانية تحدد الكرة الثقيلة من الثلاث."
    ),

    // Stage 3 (3 visual + 3 classic)
    riddle(
        "rh_3_1", Difficulty.HARD, 3, RiddleKind.VISUAL,
        "في الهرم العددي كل خانة = مجموع الخانتين تحتها. ما قيمة القمة (؟)؟",
        listOf("28", "30", "32", "34"), 2,
        "الصف الأوسط: 7+5=12 و5+15=20، إذن القمة تساوي 12+20 = 32.",
        VisualPuzzleSpec.NumberPyramid(
            rows = listOf(
                listOf("؟"),
                listOf("12", "20"),
                listOf("7", "5", "15")
            ),
            tone = PuzzleTone.RUBY
        )
    ),
    riddle(
        "rh_3_2", Difficulty.HARD, 3, RiddleKind.VISUAL,
        "أي بطاقة تختلف عن البقية في اتجاه الدوران؟",
        listOf("1", "2", "3", "4"), 1,
        "البطاقات 1 و3 و4 متجهة لأعلى (0°)، بينما البطاقة 2 مقلوبة لأسفل (180°).",
        VisualPuzzleSpec.OddOneOut(
            columns = 2,
            tiles = listOf(
                PatternTile(PuzzleShape.TRIANGLE, PuzzleTone.RUBY, rotationDeg = 0f),
                PatternTile(PuzzleShape.TRIANGLE, PuzzleTone.RUBY, rotationDeg = 180f),
                PatternTile(PuzzleShape.TRIANGLE, PuzzleTone.RUBY, rotationDeg = 0f),
                PatternTile(PuzzleShape.TRIANGLE, PuzzleTone.RUBY, rotationDeg = 0f)
            )
        )
    ),
    riddle(
        "rh_3_3", Difficulty.HARD, 3, RiddleKind.VISUAL,
        "إذا كانت دائرة = مربعين، ومربع = 3 مثلثات، فكم مثلثاً يساوي دائرة ومربعاً معاً؟",
        listOf("6", "7", "8", "9"), 3,
        "دائرة = مربعين = 6 مثلثات، زائد مربع واحد (3 مثلثات) = 9 مثلثات.",
        VisualPuzzleSpec.BalanceScale(
            listOf(
                ScaleEquation(
                    left = listOf(ScaleItem(PuzzleShape.CIRCLE, PuzzleTone.GOLD)),
                    right = listOf(
                        ScaleItem(PuzzleShape.SQUARE, PuzzleTone.SAPPHIRE),
                        ScaleItem(PuzzleShape.SQUARE, PuzzleTone.SAPPHIRE)
                    )
                ),
                ScaleEquation(
                    left = listOf(ScaleItem(PuzzleShape.SQUARE, PuzzleTone.SAPPHIRE)),
                    right = listOf(
                        ScaleItem(PuzzleShape.TRIANGLE, PuzzleTone.RUBY),
                        ScaleItem(PuzzleShape.TRIANGLE, PuzzleTone.RUBY),
                        ScaleItem(PuzzleShape.TRIANGLE, PuzzleTone.RUBY)
                    )
                ),
                ScaleEquation(
                    left = listOf(
                        ScaleItem(PuzzleShape.CIRCLE, PuzzleTone.GOLD),
                        ScaleItem(PuzzleShape.SQUARE, PuzzleTone.SAPPHIRE)
                    ),
                    right = listOf(ScaleItem(PuzzleShape.TRIANGLE, PuzzleTone.RUBY, label = "؟")),
                    isQuestion = true
                )
            )
        )
    ),
    riddle(
        "rh_3_4", Difficulty.HARD, 3, RiddleKind.LOGIC,
        "ما الشيء الذي إذا ذكرتَ اسمه كسرتَه؟",
        listOf("الصمت", "الزجاج", "الوعد", "السرّ"), 0,
        "الصمت ينكسر فور نطق اسمه أو أي كلمة."
    ),
    riddle(
        "rh_3_5", Difficulty.HARD, 3, RiddleKind.MATH,
        "حلزون يتسلّق بئراً عمقه 10 أمتار؛ يصعد 3 أمتار نهاراً وينزلق مترين ليلاً. في أي يوم يصل لحافة البئر؟",
        listOf("اليوم 7", "اليوم 8", "اليوم 9", "اليوم 10"), 1,
        "بعد 7 أيام يصل إلى 7 أمتار، وفي نهار اليوم الثامن يصعد 3 أمتار فيصل إلى 10 أمتار ولا ينزلق."
    ),
    riddle(
        "rh_3_6", Difficulty.HARD, 3, RiddleKind.LOGIC,
        "أمامك 3 صناديق مغلقة ملصقة بأسماء خاطئة تماماً: (تفاح)، (برتقال)، (مختلط). كم ثمرة تحتاج لسحبها لتعرف محتوى كل الصناديق؟",
        listOf("ثمرة واحدة", "ثمرتان", "3 ثمرات", "4 ثمرات"), 0,
        "اسحب ثمرة واحدة من الصندوق المكتوب عليه (مختلط)؛ لأنه خاطئ فلابد أن يحوي نوعاً واحداً، ومنه تُكشف بقية الصناديق."
    )
)

val veryHardRiddles: List<QuizQuestion> = listOf(
    // Stage 1 (3 visual + 3 classic)
    riddle(
        "rv_1_1", Difficulty.VERY_HARD, 1, RiddleKind.VISUAL,
        "ما الزاوية الصغرى بين عقربي الساعة عند الساعة 4:30 تماماً؟",
        listOf("30°", "40°", "45°", "60°"), 2,
        "عقرب الدقائق عند 180°، وعقرب الساعات عند 4×30 + 30×0.5 = 135°، فالفرق 45°.",
        VisualPuzzleSpec.ClockHands(hour = 4, minute = 30)
    ),
    riddle(
        "rv_1_2", Difficulty.VERY_HARD, 1, RiddleKind.VISUAL,
        "كم مثلثاً يوجد في الشكل المقسوم إلى 4 أجزاء رأسية وطابقين أفقيين؟",
        listOf("16", "18", "20", "24"), 2,
        "عدد المثلثات في الطابق الواحد = 4×5÷2 = 10، وبوجود طابقين = 20 مثلثاً.",
        VisualPuzzleSpec.DividedTriangle(verticalSlices = 4, horizontalLevels = 2)
    ),
    riddle(
        "rv_1_3", Difficulty.VERY_HARD, 1, RiddleKind.VISUAL,
        "اكتشف العلاقة في المصفوفة التالية: ما قيمة (؟)؟",
        listOf("18", "20", "22", "24"), 1,
        "القاعدة في كل صف: العمود الثالث = (العمود الأول × العمود الثاني) + العمود الأول: 2×3+2=8، 3×4+3=15، 4×4+4=20.",
        VisualPuzzleSpec.LogicMatrix(
            columns = 3,
            cells = listOf(
                "2", "3", "8",
                "3", "4", "15",
                "4", "4", "؟"
            ),
            questionIndex = 8,
            tone = PuzzleTone.AMETHYST,
            caption = "جرّب الضرب ثم الجمع مع العمود الأول"
        )
    ),
    riddle(
        "rv_1_4", Difficulty.VERY_HARD, 1, RiddleKind.LOGIC,
        "مصافحات: في اجتماع حضره 10 أشخاص، صافح كل شخص الآخر مرة واحدة فقط. كم عدد المصافحات الكلي؟",
        listOf("40", "45", "50", "90"), 1,
        "الصيغة n(n-1)÷2 = 10×9÷2 = 45 مصافحة."
    ),
    riddle(
        "rv_1_5", Difficulty.VERY_HARD, 1, RiddleKind.MATH,
        "حبلان غير منتظمين يحترق كل منهما في ساعة كاملة بدقة، لكن بسرعات متفاوتة. كيف تقيس 45 دقيقة بدقة؟",
        listOf(
            "تشعل الأول من طرفيه والثاني من طرف واحد ثم تشعل طرفه الآخر فور انتهاء الأول",
            "تقطع أحدهما نصفين وتشعلهما",
            "تشعل الاثنين من طرف واحد",
            "تشعل الأول فقط وتنتظر ربعه"
        ), 0,
        "الأول ينتهي بعد 30 دقيقة، وعندها يتبقى 30 دقيقة في الثاني، فإشعاله من الطرف الآخر يحرقه في 15 دقيقة (30+15=45)."
    ),
    riddle(
        "rv_1_6", Difficulty.VERY_HARD, 1, RiddleKind.LOGIC,
        "ما أصغر عدد صحيح موجب يقبل القسمة على الأعداد من 1 إلى 6 معاً دون باقٍ؟",
        listOf("30", "45", "60", "120"), 2,
        "المضاعف المشترك الأصغر لـ (1,2,3,4,5,6) هو 2²×3×5 = 60."
    ),

    // Stage 2 (3 visual + 3 classic)
    riddle(
        "rv_2_1", Difficulty.VERY_HARD, 2, RiddleKind.VISUAL,
        "ما الرقم المفقود في التسلسل التالي؟",
        listOf("21", "23", "25", "27"), 0,
        "إنها متتالية فيبوناتشي (كل عدد مجموع سابقيه): 3، 5، 8، 13، 21، 34.",
        VisualPuzzleSpec.NumberSequence(listOf("3", "5", "8", "13", "؟", "34"), PuzzleTone.AMETHYST)
    ),
    riddle(
        "rv_2_2", Difficulty.VERY_HARD, 2, RiddleKind.VISUAL,
        "إذا رأيت هذه الساعة في المرآة، فما الوقت الحقيقي؟",
        listOf("7:35", "7:45", "8:45", "8:15"), 1,
        "11:60 - 4:15 = 7:45 بدقة.",
        VisualPuzzleSpec.ClockHands(hour = 4, minute = 15, caption = "الوقت الظاهر في المرآة")
    ),
    riddle(
        "rv_2_3", Difficulty.VERY_HARD, 2, RiddleKind.VISUAL,
        "ما مجموع الأوجه السفلية المخفية لحجارة النرد الثلاثة التالية (القاعدة القياسية: كل وجهين متقابلين مجموعهما 7)؟",
        listOf("9", "10", "11", "12"), 1,
        "الظاهر: 2 و4 و5 → المخفية بالأسفل: (7-2)+(7-4)+(7-5) = 5 + 3 + 2 = 10.",
        VisualPuzzleSpec.DiceRow(listOf(2, 4, 5), PuzzleTone.AMETHYST, "احسب مجموع الأوجه المخفية بالأسفل")
    ),
    riddle(
        "rv_2_4", Difficulty.VERY_HARD, 2, RiddleKind.LOGIC,
        "مجموعة من الأرانب والدجاج في مزرعة؛ عدد الرؤوس 20 وعدد الأرجل 56. كم عدد الأرانب؟",
        listOf("6", "8", "10", "12"), 1,
        "لو كان الكل دجاجاً لكانت الأرجل 40، والفائض 16 ÷ 2 = 8 أرانب (و12 دجاجة)."
    ),
    riddle(
        "rv_2_5", Difficulty.VERY_HARD, 2, RiddleKind.MATH,
        "قطار طوله 100 متر يسير بسرعة 100 متر/دقيقة ويعبر نفقاً طوله 100 متر. كم دقيقة يستغرق لعبور النفق كاملاً؟",
        listOf("دقيقة واحدة", "دقيقتان", "ثلاث دقائق", "نصف دقيقة"), 1,
        "ليخرج آخر القطار من النفق يجب أن يقطع طول النفق + طوله = 200 متر ÷ 100 = دقيقتان."
    ),
    riddle(
        "rv_2_6", Difficulty.VERY_HARD, 2, RiddleKind.LOGIC,
        "إذا كان عمر الأب الآن 3 أضعاف عمر ابنه، وبعد 10 سنوات سيصبح عمره ضعفي عمر ابنه، فكم عمر الابن الآن؟",
        listOf("8", "10", "12", "15"), 1,
        "3س + 10 = 2(س + 10) ⇒ 3س + 10 = 2س + 20 ⇒ س = 10 سنوات (والأب 30)."
    ),

    // Stage 3 (3 visual + 3 classic)
    riddle(
        "rv_3_1", Difficulty.VERY_HARD, 3, RiddleKind.VISUAL,
        "كم عدد المربعات الكلي في شبكة 5×5 التالية؟",
        listOf("45", "50", "55", "60"), 2,
        "1² + 2² + 3² + 4² + 5² = 1 + 4 + 9 + 16 + 25 = 55 مربعاً.",
        VisualPuzzleSpec.NestedSquaresGrid(5, "احسب مجموع المربعات من 1×1 حتى 5×5")
    ),
    riddle(
        "rv_3_2", Difficulty.VERY_HARD, 3, RiddleKind.VISUAL,
        "في الهرم العددي كل خانة تساوي حاصل ضرب الخانتين تحتها. ما قيمة (؟)؟",
        listOf("18", "20", "24", "36"), 2,
        "الصف الأوسط: 2×2=4 و2×3=6، إذن القمة تساوي 4×6 = 24.",
        VisualPuzzleSpec.NumberPyramid(
            rows = listOf(
                listOf("؟"),
                listOf("4", "6"),
                listOf("2", "2", "3")
            ),
            tone = PuzzleTone.AMETHYST,
            caption = "كل خانة = حاصل ضرب الاثنتين تحتها"
        )
    ),
    riddle(
        "rv_3_3", Difficulty.VERY_HARD, 3, RiddleKind.VISUAL,
        "في الشكل 6 بطاقات. أي بطاقة هي المختلفة تماماً عن البقية؟",
        listOf("2", "3", "4", "5"), 3,
        "البطاقة 5 تحوي شكلاً مجوّفاً (مفرغاً من الداخل) بينما جميع البطاقات الأخرى مصمتة.",
        VisualPuzzleSpec.OddOneOut(
            columns = 3,
            tiles = listOf(
                PatternTile(PuzzleShape.HEXAGON, PuzzleTone.AMETHYST),
                PatternTile(PuzzleShape.HEXAGON, PuzzleTone.AMETHYST),
                PatternTile(PuzzleShape.HEXAGON, PuzzleTone.AMETHYST),
                PatternTile(PuzzleShape.HEXAGON, PuzzleTone.AMETHYST),
                PatternTile(PuzzleShape.HEXAGON, PuzzleTone.AMETHYST, isHollow = true),
                PatternTile(PuzzleShape.HEXAGON, PuzzleTone.AMETHYST)
            )
        )
    ),
    riddle(
        "rv_3_4", Difficulty.VERY_HARD, 3, RiddleKind.LOGIC,
        "لديك 3 مصابيح داخل غرفة مغلقة و3 مفاتيح خارجها. يُسمح لك بدخول الغرفة مرة واحدة فقط. كيف تعرف كل مفتاح؟",
        listOf(
            "تشغل الأول 5 دقائق ثم تطفئه وتشغل الثاني وتدخل",
            "تشغل الثلاثة معاً ثم تطفئ واحداً",
            "تضغط على الأول بسرعة مرتين",
            "مستحيل دون دخول مرتين"
        ), 0,
        "المصباح المضيء للثاني، والمطفأ الدافئ للأول، والمطفأ البارد للثالث."
    ),
    riddle(
        "rv_3_5", Difficulty.VERY_HARD, 3, RiddleKind.MATH,
        "ما مجموع الأعداد الطبيعية من 1 إلى 100؟",
        listOf("4950", "5000", "5050", "5100"), 2,
        "بصيغة غاوس: n(n+1)÷2 = 100×101÷2 = 5050."
    ),
    riddle(
        "rv_3_6", Difficulty.VERY_HARD, 3, RiddleKind.LOGIC,
        "عدد مكون من رقمين: مجموع رقميه 9، وإذا عكسنا ترتيب الرقمين زاد العدد بمقدار 27. ما العدد؟",
        listOf("27", "36", "45", "54"), 1,
        "36: مجموع الرقمين 3+6=9، وعكسه 63، والفرق 63 - 36 = 27!"
    )
)
