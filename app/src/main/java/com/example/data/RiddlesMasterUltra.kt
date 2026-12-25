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

val masterRiddles: List<QuizQuestion> = listOf(
    // Stage 1 (3 visual + 3 classic)
    riddle(
        "rms_1_1", Difficulty.MASTER, 1, RiddleKind.VISUAL,
        "ما الزاوية الصغرى بين عقربي الساعة عند الساعة 10:10 تماماً؟",
        listOf("105°", "110°", "115°", "120°"), 2,
        "الدقائق: 10×6 = 60°. الساعات: 10×30 + 10×0.5 = 305°. الفرق 245°، والزاوية الصغرى 360 - 245 = 115°.",
        VisualPuzzleSpec.ClockHands(hour = 10, minute = 10)
    ),
    riddle(
        "rms_1_2", Difficulty.MASTER, 1, RiddleKind.VISUAL,
        "كم مثلثاً يوجد في المثلث المقسوم إلى 4 أجزاء رأسية و3 طوابق أفقية؟",
        listOf("24", "28", "30", "36"), 2,
        "كل طابق يحوي 4×5÷2 = 10 مثلثات، وبوجود 3 طوابق: 10 × 3 = 30 مثلثاً.",
        VisualPuzzleSpec.DividedTriangle(verticalSlices = 4, horizontalLevels = 3)
    ),
    riddle(
        "rms_1_3", Difficulty.MASTER, 1, RiddleKind.VISUAL,
        "في عجلة الأعداد: حاصل ضرب كل رقمين متقابلين يساوي 72. ما قيمة (؟)؟",
        listOf("6", "8", "9", "12"), 2,
        "الأزواج: 4×18=72، 6×12=72، 3×24=72، إذن مقابل 8 هو 72÷8 = 9.",
        VisualPuzzleSpec.NumberWheel(
            values = listOf("4", "6", "3", "8", "18", "12", "24", "؟"),
            centerLabel = "×72",
            tone = PuzzleTone.GOLD
        )
    ),
    riddle(
        "rms_1_4", Difficulty.MASTER, 1, RiddleKind.LOGIC,
        "في معضلة مونت هول: 3 أبواب، خلف أحدها سيارة وخلف البابين ماعز. اخترت باباً، ففتح المضيف باباً آخر به ماعز. ما احتمال فوزك إذا غيّرت اختيارك؟",
        listOf("1/3", "1/2", "2/3", "3/4"), 2,
        "احتمال أن يكون اختيارك الأول خاطئاً هو 2/3، وعند كشف باب خاطئ ينتقل هذا الاحتمال كاملاً للباب المتبقي عند التبديل."
    ),
    riddle(
        "rms_1_5", Difficulty.MASTER, 1, RiddleKind.MATH,
        "في غرفة 23 شخصاً، ما الاحتمال التقريبي أن يشترك اثنان منهم على الأقل في نفس يوم الميلاد؟",
        listOf("حوالي 6%", "حوالي 25%", "حوالي 50%", "حوالي 80%"), 2,
        "هذه «مفارقة عيد الميلاد» الشهيرة: عند 23 شخصاً يتجاوز الاحتمال 50.7%!"
    ),
    riddle(
        "rms_1_6", Difficulty.MASTER, 1, RiddleKind.LOGIC,
        "ساعة تدق 6 دقات في 5 ثوانٍ (الفترة بين كل دقة وأخرى متساوية). في كم ثانية تدق 12 دقة؟",
        listOf("10 ثوانٍ", "11 ثانية", "12 ثانية", "15 ثانية"), 1,
        "6 دقات تعني 5 فواصل زمنية (فاصل = ثانية واحدة). 12 دقة تعني 11 فاصلاً = 11 ثانية."
    ),

    // Stage 2 (3 visual + 3 classic)
    riddle(
        "rms_2_1", Difficulty.MASTER, 2, RiddleKind.VISUAL,
        "اكتشف قاعدة الصفوف في المصفوفة التالية: ما قيمة (؟)؟",
        listOf("21", "23", "25", "27"), 1,
        "في كل صف: (الأول² - الثاني). تحقق: 4²-1=15، 5²-4=21، 6²-13=23.",
        VisualPuzzleSpec.LogicMatrix(
            columns = 3,
            cells = listOf(
                "4", "1", "15",
                "5", "4", "21",
                "6", "13", "؟"
            ),
            questionIndex = 8,
            tone = PuzzleTone.GOLD,
            caption = "فكّر في تربيع العمود الأول"
        )
    ),
    riddle(
        "rms_2_2", Difficulty.MASTER, 2, RiddleKind.VISUAL,
        "إذا رأيت هذه الساعة في المرآة، فما الوقت الحقيقي؟",
        listOf("2:10", "3:10", "3:20", "4:10"), 1,
        "الوقت الحقيقي = 11:60 - 8:50 = 3:10.",
        VisualPuzzleSpec.ClockHands(hour = 8, minute = 50, caption = "قراءة الساعة داخل المرآة")
    ),
    riddle(
        "rms_2_3", Difficulty.MASTER, 2, RiddleKind.VISUAL,
        "ما الرقم التالي في التسلسل المثير التالي؟",
        listOf("60", "63", "65", "68"), 1,
        "الفروق تتضاعف: 3 (+4) 7 (+8) 15 (+16) 31 (+32) 63 (أو 2ⁿ - 1).",
        VisualPuzzleSpec.NumberSequence(listOf("3", "7", "15", "31", "؟"), PuzzleTone.GOLD)
    ),
    riddle(
        "rms_2_4", Difficulty.MASTER, 2, RiddleKind.LOGIC,
        "أقل عدد من الكرات التي يجب سحبها (وأنت معصوب العينين) من صندوق به 10 كرات حمراء و10 زرقاء و10 خضراء لضمان وجود 3 كرات من نفس اللون هو:",
        listOf("5", "6", "7", "9"), 2,
        "بمبدأ برج الحمام: أسوأ حالة أن تسحب 2 من كل لون (6 كرات)، فالكرة السابعة تضمن ثلاثياً."
    ),
    riddle(
        "rms_2_5", Difficulty.MASTER, 2, RiddleKind.MATH,
        "اشترى تاجر سلعة بـ 60، وباعها بـ 70، ثم أعاد شراءها بـ 80، ثم باعها بـ 90. كم صافي ربحه الكلي؟",
        listOf("10", "20", "30", "40"), 1,
        "في الصفقة الأولى ربح 10 (70-60)، وفي الثانية ربح 10 (90-80)، فصافي الربح الكلي 20."
    ),
    riddle(
        "rms_2_6", Difficulty.MASTER, 2, RiddleKind.LOGIC,
        "إذا كان 12 شخصاً يستغرقون 12 يوماً لبناء 12 منزلاً، فكم يوماً يحتاج شخص واحد لبناء منزل واحد؟",
        listOf("يوم واحد", "6 أيام", "12 يوماً", "24 يوماً"), 2,
        "بالتناسب: كل شخص يبني منزله الخاص خلال 12 يوماً بالتوازي."
    ),

    // Stage 3 (3 visual + 3 classic)
    riddle(
        "rms_3_1", Difficulty.MASTER, 3, RiddleKind.VISUAL,
        "ما الكسر المفقود (الجزء غير الملوّن) معبّراً عنه بزاوية بالدرجات؟",
        listOf("90°", "105°", "120°", "135°"), 3,
        "المقسّم 8 أجزاء متساوية (كل جزء = 45°)، الملوّن 5 أجزاء، المتبقي غير الملوّن 3 × 45° = 135°.",
        VisualPuzzleSpec.FractionPie(totalSlices = 8, filledSlices = 5, tone = PuzzleTone.GOLD, caption = "احسب زاوية الجزء غير الملوّن")
    ),
    riddle(
        "rms_3_2", Difficulty.MASTER, 3, RiddleKind.VISUAL,
        "في الهرم: كل خانة تساوي (حاصل جمع الاثنتين تحتها + 1). ما قيمة القمة (؟)؟",
        listOf("18", "19", "20", "21"), 2,
        "الوسط الأيسر: 2+5+1=8، الأوسط الأيمن: 5+5+1=11، القمة: 8+11+1 = 20!",
        VisualPuzzleSpec.NumberPyramid(
            rows = listOf(
                listOf("؟"),
                listOf("8", "11"),
                listOf("2", "5", "5")
            ),
            tone = PuzzleTone.GOLD,
            caption = "القاعدة: المجموع + 1"
        )
    ),
    riddle(
        "rms_3_3", Difficulty.MASTER, 3, RiddleKind.VISUAL,
        "كم محيط الشكل الملوّن إذا كان طول ضلع كل مربع صغير يساوي 1 سم؟",
        listOf("12 سم", "14 سم", "16 سم", "18 سم"), 1,
        "الشكل على حرف L: 4 مربعات عمودياً باليسار + 2 مربعان أفقياً بالأسفل (مجموعها 6). حساب الحواف الخارجية: 4 (يسار) + 1 (أعلى) + 3 (يمين العلوي) + 2 (أعلى الذراع) + 1 (يمين الذراع) + 3 (أسفل) = 14 سم!",
        VisualPuzzleSpec.ShadedGrid(
            cols = 4, rows = 4,
            shaded = listOf(
                0 to 0,
                0 to 1,
                0 to 2,
                0 to 3, 1 to 3, 2 to 3
            ),
            tone = PuzzleTone.GOLD,
            caption = "طول ضلع المربع الصغير = 1 سم"
        )
    ),
    riddle(
        "rms_3_4", Difficulty.MASTER, 3, RiddleKind.MATH,
        "عدد إذا قسمته على 2 أو 3 أو 4 أو 5 يبقى 1، وإذا قسمته على 7 لا يبقى شيء. ما أصغر عدد يحقق ذلك؟",
        listOf("121", "241", "301", "421"), 2,
        "المضاعف المشترك لـ (2,3,4,5) هو 60. نختبر 60ك+1: عند ك=5 نحصل على 301، و301 = 7×43."
    ),
    riddle(
        "rms_3_5", Difficulty.MASTER, 3, RiddleKind.LOGIC,
        "مربع سحري 3×3 يضم الأرقام 1 إلى 9 دون تكرار، ومجموع كل صف وعمود وقطر يساوي 15. ما الرقم الذي لا بد أن يكون في المركز دائماً؟",
        listOf("4", "5", "6", "9"), 1,
        "الرقم الأوسط 5 يمر به 4 خطوط (أفقي، عمودي، وقطران)، ولذلك لا يستقيم المربع السحري إلا به في المركز."
    ),
    riddle(
        "rms_3_6", Difficulty.MASTER, 3, RiddleKind.LOGIC,
        "إذا تحوّل كل من يعيش في جزيرة إما إلى صادق دائماً أو كاذب دائماً، وقال لك أحدهم: «أنا كاذب». هل يمكن أن يكون من سكان الجزيرة؟",
        listOf("نعم، صادق", "نعم، كاذب", "مستحيل منطقياً", "يعتمد على اليوم"), 2,
        "مفارقة الكاذب: إن كان صادقاً فقوله كاذب (تناقض)، وإن كان كاذباً فقوله صادق (تناقض)."
    )
)

val ultraRiddles: List<QuizQuestion> = listOf(
    // Stage 1 (3 visual + 3 classic)
    riddle(
        "ru_1_1", Difficulty.ULTRA, 1, RiddleKind.VISUAL,
        "ما الزاوية الصغرى بين عقربي الساعة عند الساعة 9:20 تماماً؟",
        listOf("150°", "155°", "160°", "165°"), 2,
        "عقرب الدقائق: 20×6 = 120°. عقرب الساعات: 9×30 + 20×0.5 = 280°. الفرق = 160°.",
        VisualPuzzleSpec.ClockHands(hour = 9, minute = 20)
    ),
    riddle(
        "ru_1_2", Difficulty.ULTRA, 1, RiddleKind.VISUAL,
        "كم مثلثاً يوجد في المثلث المقسوم إلى 5 أجزاء رأسية و3 طوابق أفقية؟",
        listOf("30", "36", "40", "45"), 3,
        "الطابق الواحد = 5×6÷2 = 15 مثلثاً، وفي 3 طوابق: 15 × 3 = 45 مثلثاً.",
        VisualPuzzleSpec.DividedTriangle(verticalSlices = 5, horizontalLevels = 3)
    ),
    riddle(
        "ru_1_3", Difficulty.ULTRA, 1, RiddleKind.VISUAL,
        "أكمل المصفوفة الحسابية الصعبة التالية: ما قيمة (؟)؟",
        listOf("22", "24", "26", "28"), 2,
        "القاعدة في كل صف: العمود الثالث = (العمود الأول²) + العمود الثاني: 2²+5=9، 3²+7=16، 4²+10=26.",
        VisualPuzzleSpec.LogicMatrix(
            columns = 3,
            cells = listOf(
                "2", "5", "9",
                "3", "7", "16",
                "4", "10", "؟"
            ),
            questionIndex = 8,
            tone = PuzzleTone.CYAN,
            caption = "العمود الأول مربّعاً مع العمود الثاني"
        )
    ),
    riddle(
        "ru_1_4", Difficulty.ULTRA, 1, RiddleKind.MATH,
        "ما آخر رقم (خانة الآحاد) في ناتج العملية 7^2025؟",
        listOf("1", "3", "7", "9"), 2,
        "آحاد قوى 7 تتكرر كل 4: (7، 9، 3، 1). وبما أن 2025 ÷ 4 باقيها 1، فالآحاد هو 7."
    ),
    riddle(
        "ru_1_5", Difficulty.ULTRA, 1, RiddleKind.LOGIC,
        "لغز الخاتم والأسرى: ما أقل عدد من الوزنات للتمييز بين 12 عملة (إحداها مزيفة إما أثقل أو أخف) باستخدام ميزان ذي كفتين؟",
        listOf("وزنتان", "3 وزنات", "4 وزنات", "5 وزنات"), 1,
        "3 وزنات كافية رياضياً لأن 3³ = 27 حالة ممكنة، وعدد الاحتمالات هنا 12×2 = 24."
    ),
    riddle(
        "ru_1_6", Difficulty.ULTRA, 1, RiddleKind.MATH,
        "بكم طريقة يمكن ترتيب 4 كتب مختلفة على رف واحد في صف مستقيم؟",
        listOf("12", "16", "24", "32"), 2,
        "مضروب العدد 4! = 4 × 3 × 2 × 1 = 24 ترتيباً مختلفاً."
    ),

    // Stage 2 (3 visual + 3 classic)
    riddle(
        "ru_2_1", Difficulty.ULTRA, 2, RiddleKind.VISUAL,
        "ما الزاوية الصغرى بين عقربي الساعة عند الساعة 11:25 تماماً؟",
        listOf("160°", "165°", "167.5°", "170°"), 2,
        "الدقائق: 25×6 = 150°. الساعات: 11×30 + 25×0.5 = 342.5°. الفرق 192.5° → الصغرى = 360 - 192.5 = 167.5°.",
        VisualPuzzleSpec.ClockHands(hour = 11, minute = 25)
    ),
    riddle(
        "ru_2_2", Difficulty.ULTRA, 2, RiddleKind.VISUAL,
        "ما الرقم المفقود في التسلسل التالي؟",
        listOf("10", "12", "14", "16"), 1,
        "القاعدة هي n² + n: 1²+1=2، 2²+2=6، 3²+3=12، 4²+4=20، 5²+5=30.",
        VisualPuzzleSpec.NumberSequence(listOf("2", "6", "؟", "20", "30"), PuzzleTone.CYAN)
    ),
    riddle(
        "ru_2_3", Difficulty.ULTRA, 2, RiddleKind.VISUAL,
        "في الميزان الثلاثي: معيّن = دائرتين + مربع. دائرة = مربعين. إذا أزلنا المربع، فكم مربعاً يساوي معيّنين معاً؟",
        listOf("8", "9", "10", "12"), 2,
        "دائرة = مربعين → دائرتان = 4 مربعات. إذن معيّن = 4 + 1 = 5 مربعات → معيّنان = 10 مربعات.",
        VisualPuzzleSpec.BalanceScale(
            listOf(
                ScaleEquation(
                    left = listOf(ScaleItem(PuzzleShape.DIAMOND, PuzzleTone.CYAN)),
                    right = listOf(
                        ScaleItem(PuzzleShape.CIRCLE, PuzzleTone.GOLD),
                        ScaleItem(PuzzleShape.CIRCLE, PuzzleTone.GOLD),
                        ScaleItem(PuzzleShape.SQUARE, PuzzleTone.AMETHYST)
                    )
                ),
                ScaleEquation(
                    left = listOf(ScaleItem(PuzzleShape.CIRCLE, PuzzleTone.GOLD)),
                    right = listOf(
                        ScaleItem(PuzzleShape.SQUARE, PuzzleTone.AMETHYST),
                        ScaleItem(PuzzleShape.SQUARE, PuzzleTone.AMETHYST)
                    )
                ),
                ScaleEquation(
                    left = listOf(
                        ScaleItem(PuzzleShape.DIAMOND, PuzzleTone.CYAN),
                        ScaleItem(PuzzleShape.DIAMOND, PuzzleTone.CYAN)
                    ),
                    right = listOf(ScaleItem(PuzzleShape.SQUARE, PuzzleTone.AMETHYST, label = "؟")),
                    isQuestion = true
                )
            )
        )
    ),
    riddle(
        "ru_2_4", Difficulty.ULTRA, 2, RiddleKind.LOGIC,
        "إذا كان 1=5، و2=25، و3=125، و4=625، فما قيمة 5 وفق أول جملة في اللغز؟",
        listOf("1", "3125", "15625", "625"), 0,
        "اللغز يختبر الانتباه: الجملة الأولى تقول صراحةً 1 = 5، إذن 5 = 1!"
    ),
    riddle(
        "ru_2_5", Difficulty.ULTRA, 2, RiddleKind.MATH,
        "كم صفراً في نهاية ناتج مضروب العدد 25 (أي 25!)؟",
        listOf("4", "5", "6", "7"), 2,
        "بصيغة ليجاندر: ⌊25/5⌋ + ⌊25/25⌋ = 5 + 1 = 6 أصفار متتالية في النهاية."
    ),
    riddle(
        "ru_2_6", Difficulty.ULTRA, 2, RiddleKind.LOGIC,
        "يمتلك حصان وزره أن يصل لنقطة تبعد 10 كم؛ إذا قطع نصف المسافة المتبقية في كل خطوة للأبد (مفارقة زينون)، فما مجموع السلسلة الهندسية 1/2 + 1/4 + 1/8 + ...؟",
        listOf("1", "1.5", "2", "ما لا نهاية"), 0,
        "مجموع المتسلسلة الهندسية اللانهائية a/(1-r) = (1/2)÷(1/2) = 1 تماماً."
    ),

    // Stage 3 (3 visual + 3 classic) — The Royal Ultra Finale
    riddle(
        "ru_3_1", Difficulty.ULTRA, 3, RiddleKind.VISUAL,
        "ما الزاوية الصغرى بين عقربي الساعة عند الساعة 7:40 تماماً؟",
        listOf("5°", "10°", "15°", "20°"), 1,
        "الدقائق: 40×6 = 240°. الساعات: 7×30 + 40×0.5 = 230°. الفرق 10° فقط!",
        VisualPuzzleSpec.ClockHands(hour = 7, minute = 40)
    ),
    riddle(
        "ru_3_2", Difficulty.ULTRA, 3, RiddleKind.VISUAL,
        "ما الرقم الناقص في عجلة الأعداد النجمية (اكتشف العلاقة بين المتقابلين)؟",
        listOf("49", "56", "64", "72"), 2,
        "كل رقم يقابل مربّعه: 3↔9، 5↔25، 7↔49، إذن مقابل 8 هو 8² = 64.",
        VisualPuzzleSpec.NumberWheel(
            values = listOf("3", "5", "7", "8", "9", "25", "49", "؟"),
            centerLabel = "n²",
            tone = PuzzleTone.CYAN
        )
    ),
    riddle(
        "ru_3_3", Difficulty.ULTRA, 3, RiddleKind.VISUAL,
        "تأمل البطاقات الـ 6 بدقة: أي بطاقة مختلفة عن البقية في وضعيتها؟",
        listOf("1", "3", "4", "6"), 2,
        "البطاقة 4 هي الوحيدة المدورة 45° (تظهر كمعيّن) بينما بقية المربعات الخمسة متوازية مع الإطار (0°).",
        VisualPuzzleSpec.OddOneOut(
            columns = 3,
            tiles = listOf(
                PatternTile(PuzzleShape.SQUARE, PuzzleTone.CYAN, rotationDeg = 0f),
                PatternTile(PuzzleShape.SQUARE, PuzzleTone.CYAN, rotationDeg = 0f),
                PatternTile(PuzzleShape.SQUARE, PuzzleTone.CYAN, rotationDeg = 0f),
                PatternTile(PuzzleShape.SQUARE, PuzzleTone.CYAN, rotationDeg = 45f),
                PatternTile(PuzzleShape.SQUARE, PuzzleTone.CYAN, rotationDeg = 0f),
                PatternTile(PuzzleShape.SQUARE, PuzzleTone.CYAN, rotationDeg = 0f)
            )
        )
    ),
    riddle(
        "ru_3_4", Difficulty.ULTRA, 3, RiddleKind.MATH,
        "ثلاثة أعداد صحيحة موجبة حاصل ضربها يساوي مجموعها تماماً (أ×ب×ج = أ+ب+ج). ما مجموعها؟",
        listOf("5", "6", "7", "9"), 1,
        "الأعداد هي 1 و2 و3: (1×2×3 = 6) و(1+2+3 = 6)."
    ),
    riddle(
        "ru_3_5", Difficulty.ULTRA, 3, RiddleKind.LOGIC,
        "في جسر ليلي يعبره 4 أشخاص بسرعة (1، 2، 5، 10) دقائق. يتسع لشخصين فقط ومعهم مصباح واحد. ما أقل زمن لعبور الأربعة؟",
        listOf("15 دقيقة", "17 دقيقة", "19 دقيقة", "21 دقيقة"), 1,
        "(1،2) يعبران (2)، (1) يعود (1)، (5،10) يعبران (10)، (2) يعود (2)، (1،2) يعبران (2) → المجموع 17 دقيقة!"
    ),
    riddle(
        "ru_3_6", Difficulty.ULTRA, 3, RiddleKind.MATH,
        "كم عدد الأقطار الكلي في مضلّع محدّب مكوّن من 8 أضلاع (مثمّن)؟",
        listOf("16", "18", "20", "24"), 2,
        "صيغة عدد الأقطار: n(n-3)÷2 = 8×5÷2 = 20 قطراً."
    )
)
