package com.alians.quiz;

import java.util.ArrayList;
import java.util.List;

public class QuizData {
    public static final String CAT_MATH = "math";
    public static final String CAT_FOOTBALL = "football";
    public static final String CAT_CHESS = "chess";
    public static final String CAT_TECH = "tech";
    public static final String CAT_GEOGRAPHY = "geography";
    public static final String CAT_HISTORY = "history";
    public static final String CAT_SCIENCE = "science";
    public static final String CAT_CINEMA = "cinema";
    public static final String CAT_GENERAL = "general";
    public static final String CAT_DAILY = "daily";

    public static List<QuizQuestion> getQuestions(String category, String language) {
        boolean hy = LocaleHelper.ARMENIAN.equals(language);
        boolean ru = LocaleHelper.RUSSIAN.equals(language);
        switch (category) {
            case CAT_MATH: return hy ? mathHy() : ru ? mathRu() : mathEn();
            case CAT_FOOTBALL: return hy ? footballHy() : ru ? footballRu() : footballEn();
            case CAT_CHESS: return hy ? chessHy() : ru ? chessRu() : chessEn();
            case CAT_TECH: return hy ? techHy() : ru ? techRu() : techEn();
            case CAT_GEOGRAPHY: return hy ? geographyHy() : ru ? geographyRu() : geographyEn();
            case CAT_HISTORY: return hy ? historyHy() : ru ? historyRu() : historyEn();
            case CAT_SCIENCE: return hy ? scienceHy() : ru ? scienceRu() : scienceEn();
            case CAT_CINEMA: return hy ? cinemaHy() : ru ? cinemaRu() : cinemaEn();
            case CAT_GENERAL: return hy ? generalHy() : ru ? generalRu() : generalEn();
            case CAT_DAILY: return dailyChallenge(language);
            default: return new ArrayList<>();
        }
    }


    public static List<QuizQuestion> dailyChallenge(String language) {
        List<QuizQuestion> all = new ArrayList<>();
        all.addAll(getQuestions(CAT_MATH, language));
        all.addAll(getQuestions(CAT_FOOTBALL, language));
        all.addAll(getQuestions(CAT_CHESS, language));
        all.addAll(getQuestions(CAT_TECH, language));
        all.addAll(getQuestions(CAT_GEOGRAPHY, language));
        all.addAll(getQuestions(CAT_HISTORY, language));
        all.addAll(getQuestions(CAT_SCIENCE, language));
        all.addAll(getQuestions(CAT_CINEMA, language));
        all.addAll(getQuestions(CAT_GENERAL, language));
        return all;
    }

    private static QuizQuestion q(String question, String a, String b, String c, String d, int correct, String explanation, String fact) {
        return new QuizQuestion(question, new String[]{a,b,c,d}, correct, explanation, fact);
    }

    private static List<QuizQuestion> mathHy() { List<QuizQuestion> q = new ArrayList<>();
        q.add(q("Որն է π (պի) արժեքը՝ կլորացված 2 տասնորդական նիշի?","3.14","3.16","3.12","3.18",0,"π-ի մոտավոր արժեքը 3.14159 է, իսկ երկու տասնորդականով այն դառնում է 3.14։","Հիշիր՝ շրջանագծի երկարության բանաձևն է C = 2πr։"));
        q.add(q("Ինչ է 12 × 15-ը?","170","180","175","190",1,"12 × 15 = 12 × (10+5) = 120 + 60 = 180։","Թվերը բաժանելով մասերի՝ բազմապատկումը ավելի հեշտ է դառնում։"));
        q.add(q("Որն է 144-ի քառակուսի արմատը?","11","13","12","14",2,"Քանի որ 12 × 12 = 144, ապա √144 = 12։","Քառակուսի արմատը այն թիվն է, որը ինքն իր վրա բազմապատկելիս տալիս է տվյալ թիվը։"));
        q.add(q("Հետևյալ թվերից որն է պարզ թիվ?","91","87","77","97",3,"97-ը բաժանվում է միայն 1-ի և 97-ի վրա, ուստի պարզ թիվ է։","Պարզ թիվը ունի միայն երկու բաժանարար՝ 1 և ինքը։"));
        q.add(q("Ինչ է 200-ի 15%-ը?","25","30","35","40",1,"10%-ը 20 է, 5%-ը՝ 10, միասին 15%-ը՝ 30։","Տոկոսները կարելի է հաշվել մասերով՝ 10% + 5%։"));
        q.add(q("Եթե x + 7 = 15, ապա x-ը որքան է?","7","8","9","6",1,"Հավասարումից հանում ենք 7՝ x = 15 − 7 = 8։","Հավասարման երկու կողմերի վրա կարելի է կատարել նույն գործողությունը։"));
        q.add(q("Որն է 5 շառավղով շրջանի մակերեսը (π≈3.14)?","78.5","31.4","25","15.7",0,"Մակերեսը S = πr² = 3.14 × 25 = 78.5։","Շրջանի մակերեսում շառավիղը քառակուսի է բարձրացվում։"));
        q.add(q("Ինչ է 2⁸-ը?","128","512","256","64",2,"2⁸ = 2×2×2×2×2×2×2×2 = 256։","2-ի աստիճանները հաճախ օգտագործվում են համակարգչային գիտության մեջ։"));
        q.add(q("Քանի կողմ ունի յոթանկյունը?","5","6","8","7",3,"Յոթանկյունը ունի 7 կողմ։","Բառի առաջին մասը՝ «յոթ», արդեն հուշում է կողմերի թիվը։"));
        q.add(q("Ինչ է (3 + 5) × 2 − 4-ի արդյունքը?","14","16","12","10",2,"Սկզբում փակագիծն է՝ 8, հետո 8×2=16, վերջում 16−4=12։","Գործողությունների հերթականությունը շատ կարևոր է։"));
        return q; }
    private static List<QuizQuestion> mathEn() { List<QuizQuestion> q = new ArrayList<>();
        q.add(q("What is π rounded to 2 decimal places?","3.14","3.16","3.12","3.18",0,"π is approximately 3.14159, so rounded to two decimals it is 3.14.","Formula reminder: circle circumference is C = 2πr."));
        q.add(q("What is 12 × 15?","170","180","175","190",1,"12 × 15 = 12 × (10+5) = 120 + 60 = 180.","Splitting numbers into parts makes multiplication easier."));
        q.add(q("What is the square root of 144?","11","13","12","14",2,"Because 12 × 12 = 144, √144 = 12.","A square root is a number multiplied by itself."));
        q.add(q("Which number is prime?","91","87","77","97",3,"97 has no divisors except 1 and 97, so it is prime.","Prime numbers have exactly two divisors."));
        q.add(q("What is 15% of 200?","25","30","35","40",1,"10% of 200 is 20 and 5% is 10, so 15% is 30.","Percentages can be calculated in parts."));
        q.add(q("If x + 7 = 15, what is x?","7","8","9","6",1,"Subtract 7 from both sides: x = 15 − 7 = 8.","Keep equations balanced."));
        q.add(q("Area of a circle with radius 5 (π≈3.14)?","78.5","31.4","25","15.7",0,"A = πr² = 3.14 × 25 = 78.5.","Radius is squared in the area formula."));
        q.add(q("What is 2⁸?","128","512","256","64",2,"2⁸ equals 256.","Powers of 2 are common in computing."));
        q.add(q("How many sides does a heptagon have?","5","6","8","7",3,"A heptagon has 7 sides.","The prefix hepta- means seven."));
        q.add(q("What is (3 + 5) × 2 − 4?","14","16","12","10",2,"First brackets: 8, then 8×2=16, then 16−4=12.","Order of operations matters."));
        return q; }
    private static List<QuizQuestion> mathRu() { List<QuizQuestion> q = new ArrayList<>();
        q.add(q("Чему равно π, округлённое до двух знаков?","3.14","3.16","3.12","3.18",0,"π примерно равно 3.14159, поэтому до двух знаков получается 3.14.","Формула длины окружности: C = 2πr."));
        q.add(q("Сколько будет 12 × 15?","170","180","175","190",1,"12 × 15 = 12 × (10+5) = 120 + 60 = 180.","Разделение чисел на части упрощает умножение."));
        q.add(q("Чему равен квадратный корень из 144?","11","13","12","14",2,"12 × 12 = 144, значит √144 = 12.","Квадратный корень — число, которое при умножении на себя даёт исходное число."));
        q.add(q("Какое число является простым?","91","87","77","97",3,"97 делится только на 1 и на 97, значит это простое число.","Простое число имеет ровно два делителя."));
        q.add(q("Сколько будет 15% от 200?","25","30","35","40",1,"10% от 200 — 20, 5% — 10, вместе 30.","Проценты удобно считать частями."));
        q.add(q("Если x + 7 = 15, чему равен x?","7","8","9","6",1,"Вычитаем 7: x = 15 − 7 = 8.","В уравнении обе стороны должны оставаться равными."));
        q.add(q("Площадь круга с радиусом 5 (π≈3.14)?","78.5","31.4","25","15.7",0,"S = πr² = 3.14 × 25 = 78.5.","В формуле площади радиус возводится в квадрат."));
        q.add(q("Чему равно 2⁸?","128","512","256","64",2,"2⁸ = 256.","Степени двойки часто встречаются в информатике."));
        q.add(q("Сколько сторон у семиугольника?","5","6","8","7",3,"У семиугольника 7 сторон.","Название уже подсказывает число сторон."));
        q.add(q("Сколько будет (3 + 5) × 2 − 4?","14","16","12","10",2,"Сначала скобки: 8, затем 8×2=16, потом 16−4=12.","Важно соблюдать порядок действий."));
        return q; }

    private static List<QuizQuestion> footballHy(){ List<QuizQuestion> q=new ArrayList<>();
        q.add(q("Որ երկիրը հաղթեց 2022 թ. FIFA Աշխարհի Գավաթում?","Ֆրանսիա","Բրազիլիա","Արգենտինա","Գերմանիա",2,"2022-ի եզրափակիչում Արգենտինան հաղթեց Ֆրանսիային 11-մետրանոցներով։","Այդ մրցաշարը անցկացվեց Քաթարում։"));
        q.add(q("Ով ունի ամենաշատ Ballon d'Or մրցանակ?","Կրիշտիանու Ռոնալդու","Լիոնել Մեսսի","Ռոնալդո R9","Զիդան",1,"Լիոնել Մեսսին Ballon d'Or-ը ստացել է ամենաշատ անգամ։","Ballon d'Or-ը համարվում է ֆուտբոլիստի ամենահեղինակավոր անհատական մրցանակներից մեկը։"));
        q.add(q("Որ ակումբն ունի ամենաշատ Champions League տիտղոս?","Բարսելոնա","Բայերն","Լիվերպուլ","Ռեալ Մադրիդ",3,"Ռեալ Մադրիդը պատմության մեջ ամենաշատ անգամ է հաղթել Չեմպիոնների լիգան։","Ակումբը հայտնի է եվրոպական մրցաշարերում իր ուժեղ արդյունքներով։"));
        q.add(q("Քանի խաղացող է մեկ թիմից լինում դաշտում?","10","12","11","9",2,"Ֆուտբոլում յուրաքանչյուր թիմ սկսում է խաղը 11 խաղացողով։","Դրանցից մեկը դարպասապահն է։"));
        q.add(q("Սովորական ֆուտբոլային խաղը քանի րոպե է տևում?","80","100","90","120",2,"Խաղը բաղկացած է երկու խաղակեսից՝ 45+45 րոպե։","Ավելացված ժամանակը կարող է երկարացնել խաղը։"));
        q.add(q("Որ երկիրն ունի ամենաշատ Աշխարհի Գավաթներ?","Գերմանիա","Իտալիա","Բրազիլիա","Արգենտինա",2,"Բրազիլիան ամենաշատն է հաղթել FIFA Աշխարհի Գավաթը։","Բրազիլիան հայտնի է իր տեխնիկական ֆուտբոլով։"));
        q.add(q("Որ մարզադաշտն է կապված FC Barcelona-ի հետ?","Santiago Bernabéu","Camp Nou","Anfield","San Siro",1,"Camp Nou-ն Բարսելոնայի պատմական մարզադաշտն է։","Այն Եվրոպայի ամենահայտնի մարզադաշտերից է։"));
        q.add(q("Ով է հայտնի «Եգիպտական թագավոր» մականունով?","Մանե","Մահրեզ","Մոհամեդ Սալահ","Օբամեյանգ",2,"Մոհամեդ Սալահը հաճախ կոչվում է «Egyptian King»։","Նա հանդես է եկել Լիվերպուլում և Եգիպտոսի հավաքականում։"));
        q.add(q("Որ թիմում խաղաց Մեսսին Բարսելոնայից հետո?","Մանչեսթեր Սիթի","ՓՍԺ","Չելսի","Յուվենտուս",1,"2021-ին Մեսսին տեղափոխվեց Paris Saint-Germain։","Դա մեծ փոփոխություն էր ֆուտբոլային աշխարհի համար։"));
        q.add(q("2026-ի Աշխարհի Գավաթը որտեղ է անցկացվելու?","Քաթար","Ավստրալիա","ԱՄՆ, Կանադա և Մեքսիկա","Ճապոնիա",2,"2026-ի մրցաշարը կհյուրընկալեն ԱՄՆ-ը, Կանադան և Մեքսիկան։","Առաջին անգամ այն կունենա 48 թիմ։"));
        return q;}
    private static List<QuizQuestion> footballEn(){ List<QuizQuestion> q=footballHy(); return translateFootballEn(); }
    private static List<QuizQuestion> translateFootballEn(){ List<QuizQuestion> q=new ArrayList<>();
        q.add(q("Which country won the 2022 FIFA World Cup?","France","Brazil","Argentina","Germany",2,"Argentina defeated France on penalties in the 2022 final.","The tournament was held in Qatar."));
        q.add(q("Who has the most Ballon d'Or awards?","Cristiano Ronaldo","Lionel Messi","Ronaldo R9","Zidane",1,"Lionel Messi has won the Ballon d'Or the most times.","It is one of football's most prestigious individual awards."));
        q.add(q("Which club has the most Champions League titles?","Barcelona","Bayern","Liverpool","Real Madrid",3,"Real Madrid has won the Champions League more than any other club.","The club is famous for European success."));
        q.add(q("How many players from one team are on the field?","10","12","11","9",2,"A team starts with 11 players on the pitch.","One of them is the goalkeeper."));
        q.add(q("How long is a normal football match?","80","100","90","120",2,"A match has two halves of 45 minutes: 90 minutes total.","Added time can extend the match."));
        q.add(q("Which country has won the most World Cups?","Germany","Italy","Brazil","Argentina",2,"Brazil has won the FIFA World Cup the most times.","Brazil is known for technical football."));
        q.add(q("Which stadium is associated with FC Barcelona?","Santiago Bernabéu","Camp Nou","Anfield","San Siro",1,"Camp Nou is Barcelona's historic stadium.","It is one of Europe's most famous stadiums."));
        q.add(q("Who is called the Egyptian King?","Mané","Mahrez","Mohamed Salah","Aubameyang",2,"Mohamed Salah is widely known as the Egyptian King.","He played for Liverpool and Egypt."));
        q.add(q("Which club did Messi join after Barcelona?","Manchester City","PSG","Chelsea","Juventus",1,"In 2021 Messi joined Paris Saint-Germain.","It was one of football's biggest transfers."));
        q.add(q("Where will the 2026 World Cup be hosted?","Qatar","Australia","USA, Canada and Mexico","Japan",2,"The 2026 tournament will be hosted by USA, Canada and Mexico.","It will be the first 48-team World Cup."));
        return q;}
    private static List<QuizQuestion> footballRu(){ List<QuizQuestion> q=new ArrayList<>();
        q.add(q("Какая страна выиграла ЧМ-2022?","Франция","Бразилия","Аргентина","Германия",2,"Аргентина победила Францию в финале по пенальти.","Турнир проходил в Катаре."));
        q.add(q("У кого больше всего наград Ballon d'Or?","Криштиану Роналду","Лионель Месси","Роналдо R9","Зидан",1,"Лионель Месси получал Ballon d'Or больше всех.","Это одна из самых престижных индивидуальных наград."));
        q.add(q("Какой клуб чаще всего выигрывал Лигу чемпионов?","Барселона","Бавария","Ливерпуль","Реал Мадрид",3,"Реал Мадрид — рекордсмен по победам в Лиге чемпионов.","Клуб известен успехами в Европе."));
        q.add(q("Сколько игроков одной команды на поле?","10","12","11","9",2,"Команда начинает матч с 11 игроками.","Один из них — вратарь."));
        q.add(q("Сколько длится обычный футбольный матч?","80","100","90","120",2,"Матч состоит из двух таймов по 45 минут.","Добавленное время может увеличить длительность."));
        q.add(q("Какая страна чаще всех выигрывала ЧМ?","Германия","Италия","Бразилия","Аргентина",2,"Бразилия выиграла больше всего чемпионатов мира.","Бразилия известна техничным футболом."));
        q.add(q("Какой стадион связан с FC Barcelona?","Santiago Bernabéu","Camp Nou","Anfield","San Siro",1,"Camp Nou — исторический стадион Барселоны.","Это один из самых известных стадионов Европы."));
        q.add(q("Кого называют Египетским королём?","Мане","Махрез","Мохамед Салах","Обамеянг",2,"Мохамед Салах известен как Egyptian King.","Он играл за Ливерпуль и сборную Египта."));
        q.add(q("В какой клуб перешёл Месси после Барселоны?","Манчестер Сити","ПСЖ","Челси","Ювентус",1,"В 2021 году Месси перешёл в Paris Saint-Germain.","Это был один из самых обсуждаемых трансферов."));
        q.add(q("Где пройдёт ЧМ-2026?","Катар","Австралия","США, Канада и Мексика","Япония",2,"ЧМ-2026 примут США, Канада и Мексика.","Впервые будет 48 команд."));
        return q;}

    private static List<QuizQuestion> chessHy(){ List<QuizQuestion> q=new ArrayList<>();
        q.add(q("Քանի վանդակ ունի ստանդարտ շախմատի տախտակը?","32","48","64","72",2,"Շախմատի տախտակը 8×8 է, հետևաբար ունի 64 վանդակ։","Տախտակի վրա կա 32 բաց և 32 մուգ վանդակ։"));
        q.add(q("Որ խաղաքարն է շարժվում միայն անկյունագծով?","Նավակ","Ձի","Փիղ","Թագավոր",2,"Փիղը շարժվում է անկյունագծով՝ ցանկացած քանակի վանդակ։","Փիղը ամբողջ խաղի ընթացքում մնում է նույն գույնի վանդակների վրա։"));
        q.add(q("Ինչպես է շարժվում Ձին?","Ուղիղ","Անկյունագծով","Լ-ձևով","Մեկ վանդակ",2,"Ձին շարժվում է Լ-աձև՝ երկու վանդակ մի ուղղությամբ և մեկ վանդակ կողքի։","Ձին միակ խաղաքարն է, որը կարող է ցատկել մյուսների վրայով։"));
        q.add(q("Ինչ է ռոշիրովկան?","Թագուհու զոհաբերություն","Թագավորի և նավակի հատուկ քայլ","Զինվորի փոխակերպում","Շախ-մատ",1,"Ռոշիրովկայի ժամանակ Թագավորը և Նավակը շարժվում են նույն քայլում։","Այն օգնում է ապահովել Թագավորին և ակտիվացնել Նավակը։"));
        q.add(q("Ինչ է Փատը?","Շախ-մատ","Հաղթանակ","Ոչ-ոքի իրավիճակ","Խաղաքարի անվանում",2,"Փատ է, երբ խաղացողը քայլ չունի, բայց Թագավորը շախի մեջ չէ։ Խաղը ավարտվում է ոչ-ոքի։","Փատը կարող է փրկել պարտվող դիրքը։"));
        q.add(q("Որ խաղաքարը կարող է փոխակերպվել վերջին գծում?","Զինվոր","Ձի","Նավակ","Թագավոր",0,"Երբ զինվորը հասնում է վերջին գիծ, կարող է փոխակերպվել թագուհու, նավակի, փղի կամ ձիու։","Ամենից հաճախ ընտրում են թագուհի։"));
        q.add(q("Որ խաղաքարն է ամենաարժեքավորը խաղում?","Թագուհի","Թագավոր","Նավակ","Փիղ",1,"Թագավորը չի կարելի կորցնել․ շախ-մատը ավարտում է խաղը։","Թագուհին ամենաուժեղն է, բայց Թագավորը ամենակարևորն է։"));
        q.add(q("Որն է ամենաարագ շախ-մատի անվանումը?","Հիմարի մատ","Ուսանողի մատ","Օպերային մատ","Արագ մատ",0,"Հիմարի մատը հնարավոր է ընդամենը երկու քայլով վատ պաշտպանության դեպքում։","Այն սովորեցնում է բացման ժամանակ չթուլացնել Թագավորի պաշտպանությունը։"));
        q.add(q("Քանի նավակ ունի յուրաքանչյուր խաղացող սկզբում?","1","2","3","4",1,"Սկզբում յուրաքանչյուր խաղացող ունի երկու նավակ՝ անկյուններում։","Նավակը ուժեղ է բաց գծերի վրա։"));
        q.add(q("Որ հայ շախմատիստն է եղել Աշխարհի չեմպիոն?","Լևոն Արոնյան","Տիգրան Պետրոսյան","Ռաֆայել Վահանյան","Սմբատ Լպուտյան",1,"Տիգրան Պետրոսյանը դարձել է աշխարհի 9-րդ չեմպիոնը։","Նրան կոչում էին «Երկաթե Տիգրան»՝ պաշտպանական հիանալի խաղի համար։"));
        return q;}
    private static List<QuizQuestion> chessEn(){ List<QuizQuestion> q=new ArrayList<>();
        q.add(q("How many squares are on a chess board?","32","48","64","72",2,"A chess board is 8×8, so it has 64 squares.","There are 32 light and 32 dark squares."));
        q.add(q("Which piece moves only diagonally?","Rook","Knight","Bishop","King",2,"The bishop moves diagonally any number of squares.","A bishop always stays on the same color squares."));
        q.add(q("How does a knight move?","Straight","Diagonally","In an L-shape","One square",2,"A knight moves in an L-shape: two squares then one to the side.","It is the only piece that can jump over others."));
        q.add(q("What is castling?","Queen sacrifice","Special king and rook move","Pawn promotion","Checkmate",1,"Castling moves the king and rook in one move.","It helps protect the king and activate the rook."));
        q.add(q("What is stalemate?","Checkmate","Win","Draw situation","Piece name",2,"Stalemate means a player has no legal moves but is not in check; the game is drawn.","It can save a losing position."));
        q.add(q("Which piece can promote on the last rank?","Pawn","Knight","Rook","King",0,"A pawn reaching the last rank can promote to queen, rook, bishop, or knight.","Most players choose a queen."));
        q.add(q("Which piece is the most important?","Queen","King","Rook","Bishop",1,"The king cannot be lost; checkmate ends the game.","The queen is strongest, but the king is most important."));
        q.add(q("What is the fastest checkmate called?","Fool's Mate","Scholar's Mate","Opera Mate","Quick Mate",0,"Fool's Mate can happen in two moves if the king is badly defended.","It teaches opening safety."));
        q.add(q("How many rooks does each player start with?","1","2","3","4",1,"Each player starts with two rooks in the corners.","Rooks are strong on open files."));
        q.add(q("Which Armenian chess player was World Champion?","Levon Aronian","Tigran Petrosian","Rafael Vaganian","Smbat Lputian",1,"Tigran Petrosian was the 9th World Chess Champion.","He was called Iron Tigran for his defensive style."));
        return q;}
    private static List<QuizQuestion> chessRu(){ List<QuizQuestion> q=new ArrayList<>();
        q.add(q("Сколько клеток на шахматной доске?","32","48","64","72",2,"Доска 8×8, значит всего 64 клетки.","На доске 32 светлые и 32 тёмные клетки."));
        q.add(q("Какая фигура ходит только по диагонали?","Ладья","Конь","Слон","Король",2,"Слон ходит по диагонали на любое число клеток.","Слон всегда остаётся на клетках одного цвета."));
        q.add(q("Как ходит конь?","Прямо","По диагонали","Буквой Г","На одну клетку",2,"Конь ходит буквой Г: две клетки и одна в сторону.","Конь может перепрыгивать через фигуры."));
        q.add(q("Что такое рокировка?","Жертва ферзя","Особый ход короля и ладьи","Превращение пешки","Мат",1,"При рокировке король и ладья ходят одним ходом.","Рокировка помогает спрятать короля и активировать ладью."));
        q.add(q("Что такое пат?","Мат","Победа","Ничья","Название фигуры",2,"Пат — ходов нет, но король не под шахом; партия заканчивается ничьей.","Пат может спасти проигранную позицию."));
        q.add(q("Какая фигура превращается на последней линии?","Пешка","Конь","Ладья","Король",0,"Пешка может превратиться в ферзя, ладью, слона или коня.","Чаще всего выбирают ферзя."));
        q.add(q("Какая фигура самая важная?","Ферзь","Король","Ладья","Слон",1,"Короля нельзя потерять; мат заканчивает игру.","Ферзь сильнейший, но король важнейший."));
        q.add(q("Как называется самый быстрый мат?","Детский мат","Мат Легаля","Дурацкий мат","Быстрый мат",2,"Дурацкий мат возможен за два хода при плохой защите.","Он учит безопасности в дебюте."));
        q.add(q("Сколько ладей у игрока в начале?","1","2","3","4",1,"У каждого игрока две ладьи в углах.","Ладьи сильны на открытых линиях."));
        q.add(q("Какой армянский шахматист был чемпионом мира?","Левон Аронян","Тигран Петросян","Рафаэль Ваганян","Смбат Лпутян",1,"Тигран Петросян был 9-м чемпионом мира.","Его называли Железный Тигран."));
        return q;}

    private static List<QuizQuestion> techHy(){return tech(LocaleHelper.ARMENIAN);} private static List<QuizQuestion> techEn(){return tech(LocaleHelper.ENGLISH);} private static List<QuizQuestion> techRu(){return tech(LocaleHelper.RUSSIAN);} 
    private static List<QuizQuestion> geographyHy(){return simple("geo","hy");} private static List<QuizQuestion> geographyEn(){return simple("geo","en");} private static List<QuizQuestion> geographyRu(){return simple("geo","ru");}
    private static List<QuizQuestion> historyHy(){return simple("hist","hy");} private static List<QuizQuestion> historyEn(){return simple("hist","en");} private static List<QuizQuestion> historyRu(){return simple("hist","ru");}
    private static List<QuizQuestion> scienceHy(){return simple("sci","hy");} private static List<QuizQuestion> scienceEn(){return simple("sci","en");} private static List<QuizQuestion> scienceRu(){return simple("sci","ru");}
    private static List<QuizQuestion> cinemaHy(){return simple("cin","hy");} private static List<QuizQuestion> cinemaEn(){return simple("cin","en");} private static List<QuizQuestion> cinemaRu(){return simple("cin","ru");}
    private static List<QuizQuestion> generalHy(){return simple("gen","hy");} private static List<QuizQuestion> generalEn(){return simple("gen","en");} private static List<QuizQuestion> generalRu(){return simple("gen","ru");}

    private static List<QuizQuestion> tech(String lang){ List<QuizQuestion> q=new ArrayList<>(); boolean hy="hy".equals(lang), ru="ru".equals(lang);
        q.add(q(hy?"Ինչ է HTTP-ի ամբողջ անվանումը?":ru?"Как расшифровывается HTTP?":"What does HTTP stand for?","HyperText Transfer Protocol","High Tech Transfer Program","HyperText Transmission Process","Hosting Transfer Text Protocol",0,hy?"HTTP-ը վեբում տվյալների փոխանցման հիմնական արձանագրություններից է։":ru?"HTTP — основной протокол передачи данных в вебе.":"HTTP is a core protocol for transferring web data.",hy?"Կայքերը հաճախ օգտագործում են HTTPS՝ անվտանգ տարբերակը։":ru?"Сайты часто используют HTTPS — защищённую версию.":"Websites often use HTTPS, the secure version."));
        q.add(q(hy?"Որ ընկերությունն է ստեղծել Android-ը?":ru?"Какая компания разработала Android?":"Which company developed Android?","Apple","Microsoft","Samsung","Google",3,hy?"Android-ը զարգացնում է Google-ը։":ru?"Android развивает компания Google.":"Android is developed by Google.",hy?"Android-ը բաց կոդով համակարգ է։":ru?"Android основан на открытом коде.":"Android is based on open source."));
        q.add(q(hy?"Ինչ է RAM-ը?":ru?"Что такое RAM?":"What is RAM?","Read Access Memory","Random Access Memory","Rapid App Module","Remote Access",1,hy?"RAM-ը արագ ժամանակավոր հիշողություն է, որտեղ ծրագիրը պահում է ընթացիկ տվյալները։":ru?"RAM — быстрая временная память для текущих данных.":"RAM is fast temporary memory for active data.",hy?"Հեռախոսում RAM-ը օգնում է արագ բացել հավելվածները։":ru?"В телефоне RAM помогает быстро переключаться между приложениями.":"RAM helps phones switch apps faster."));
        q.add(q(hy?"Որ լեզուն է հաճախ կոչվում վեբի լեզու?":ru?"Какой язык часто называют языком веба?":"Which language is called the language of the web?","Python","C++","JavaScript","Java",2,hy?"JavaScript-ը աշխատում է բրաուզերում և դարձնում կայքերը ինտերակտիվ։":ru?"JavaScript работает в браузере и делает сайты интерактивными.":"JavaScript runs in browsers and makes websites interactive.",hy?"HTML-ը կառուցվածքն է, CSS-ը՝ դիզայնը, JavaScript-ը՝ գործողությունը։":ru?"HTML — структура, CSS — дизайн, JavaScript — логика.":"HTML is structure, CSS is design, JavaScript is behavior."));
        q.add(q(hy?"Ինչ է CPU-ն?":ru?"Что такое CPU?":"What is CPU?","Central Processing Unit","Computer Personal Unit","Core Program Utility","Central Program Uploader",0,hy?"CPU-ն համակարգչի գլխավոր հաշվարկային միավորն է։":ru?"CPU — главный вычислительный блок компьютера.":"CPU is the main processing unit of a computer.",hy?"Այն հաճախ կոչում են համակարգչի «ուղեղ»։":ru?"Его часто называют «мозгом» компьютера.":"It is often called the computer's brain."));
        q.add(q(hy?"10 տասնորդական թիվը երկուականով ինչպես է գրվում?":ru?"Как число 10 записывается в двоичной системе?":"What is decimal 10 in binary?","1010","1100","0110","1001",0,hy?"Երկուականում 1010 = 8 + 2 = 10։":ru?"В двоичной системе 1010 = 8 + 2 = 10.":"In binary, 1010 = 8 + 2 = 10.",hy?"Համակարգիչները տվյալները պահում են 0-երով և 1-երով։":ru?"Компьютеры хранят данные нулями и единицами.":"Computers store data as 0s and 1s."));
        q.add(q(hy?"Ինչ է AI-ի ամբողջ անվանումը?":ru?"Как расшифровывается AI?":"What does AI stand for?","Automated Input","Artificial Intelligence","Advanced Internet","Algorithm Interface",1,hy?"AI-ն նշանակում է արհեստական բանականություն։":ru?"AI означает искусственный интеллект.":"AI means Artificial Intelligence.",hy?"AI-ն օգնում է վերլուծել տվյալները և առաջարկներ տալ։":ru?"AI помогает анализировать данные и давать рекомендации.":"AI helps analyze data and make recommendations."));
        q.add(q(hy?"Ով է համարվում Apple-ի հայտնի համահիմնադիրներից մեկը?":ru?"Кто считается известным сооснователем Apple?":"Who is a famous co-founder of Apple?","Bill Gates","Mark Zuckerberg","Steve Jobs","Elon Musk",2,hy?"Սթիվ Ջոբսը Apple-ի ամենահայտնի համահիմնադիրներից է։":ru?"Стив Джобс — один из самых известных сооснователей Apple.":"Steve Jobs is one of Apple's famous co-founders.",hy?"Apple-ը հայտնի է iPhone, iPad և Mac սարքերով։":ru?"Apple известна iPhone, iPad и Mac.":"Apple is known for iPhone, iPad and Mac."));
        q.add(q(hy?"Որ հարթակը ստեղծել է Մարկ Ցուկերբերգը 2004-ին?":ru?"Какую платформу создал Марк Цукерберг в 2004?":"Which platform did Mark Zuckerberg launch in 2004?","Twitter","Instagram","Facebook","LinkedIn",2,hy?"Facebook-ը ստեղծվել է 2004 թվականին։":ru?"Facebook был создан в 2004 году.":"Facebook was launched in 2004.",hy?"Այն դարձավ աշխարհի ամենամեծ սոցիալական ցանցերից մեկը։":ru?"Он стал одной из крупнейших социальных сетей.":"It became one of the largest social networks."));
        q.add(q(hy?"Ինչ է նշանակում UI?":ru?"Что означает UI?":"What does UI mean?","User Interface","Universal Internet","Unit Input","User Index",0,hy?"UI-ն այն է, ինչ օգտատերը տեսնում և օգտագործում է հավելվածում։":ru?"UI — это то, что пользователь видит и использует в приложении.":"UI is what the user sees and interacts with.",hy?"Լավ UI-ը դարձնում է հավելվածը հասկանալի և հաճելի։":ru?"Хороший UI делает приложение понятным и приятным.":"Good UI makes an app clear and pleasant."));
        return q;}

    private static List<QuizQuestion> simple(String cat, String lang){ List<QuizQuestion> q=new ArrayList<>(); boolean hy="hy".equals(lang), ru="ru".equals(lang);
        if(cat.equals("geo")){
            q.add(q(hy?"Որն է Հայաստանի մայրաքաղաքը?":ru?"Какая столица Армении?":"What is the capital of Armenia?",hy?"Երևան":ru?"Ереван":"Yerevan",hy?"Գյումրի":ru?"Гюмри":"Gyumri",hy?"Վանաձոր":ru?"Ванадзор":"Vanadzor",hy?"Դիլիջան":ru?"Дилижан":"Dilijan",0,hy?"Հայաստանի մայրաքաղաքը Երևանն է։":ru?"Столица Армении — Ереван.":"The capital of Armenia is Yerevan.",hy?"Երևանը աշխարհի հնագույն մշտաբնակ քաղաքներից է։":ru?"Ереван — один из древнейших постоянно населённых городов.":"Yerevan is one of the oldest continuously inhabited cities."));
            q.add(q(hy?"Որն է աշխարհի ամենամեծ օվկիանոսը?":ru?"Какой океан самый большой?":"Which is the largest ocean?",hy?"Ատլանտյան":ru?"Атлантический":"Atlantic",hy?"Հնդկական":ru?"Индийский":"Indian",hy?"Խաղաղ":ru?"Тихий":"Pacific",hy?"Հյուսիսային Սառուցյալ":ru?"Северный Ледовитый":"Arctic",2,hy?"Խաղաղ օվկիանոսը ամենամեծն է։":ru?"Тихий океан — самый большой.":"The Pacific Ocean is the largest.",hy?"Այն զբաղեցնում է Երկրի մակերեսի մեծ մասը։":ru?"Он занимает огромную часть поверхности Земли.":"It covers a huge part of Earth's surface."));
            q.add(q(hy?"Որ երկիրն ունի ամենամեծ տարածքը?":ru?"Какая страна самая большая по площади?":"Which country is largest by area?",hy?"Կանադա":ru?"Канада":"Canada",hy?"Ռուսաստան":ru?"Россия":"Russia",hy?"Չինաստան":ru?"Китай":"China",hy?"ԱՄՆ":ru?"США":"USA",1,hy?"Ռուսաստանը տարածքով աշխարհի ամենամեծ երկիրն է։":ru?"Россия — самая большая страна по площади.":"Russia is the largest country by area.",hy?"Այն տարածվում է Եվրոպայում և Ասիայում։":ru?"Она расположена в Европе и Азии.":"It spans Europe and Asia."));
        } else if(cat.equals("hist")){
            q.add(q(hy?"Ով էր Հայաստանի առաջին Հանրապետության առաջին վարչապետը?":ru?"Кто был первым премьер-министром Первой Республики Армения?":"Who was the first prime minister of the First Republic of Armenia?",hy?"Արամ Մանուկյան":ru?"Арам Манукян":"Aram Manukyan",hy?"Հովհաննես Քաջազնունի":ru?"Ованес Каджазнуни":"Hovhannes Kajaznuni",hy?"Ալեքսանդր Խատիսյան":ru?"Александр Хатисов":"Alexander Khatisian",hy?"Սիմոն Վրացյան":ru?"Симон Врацян":"Simon Vratsian",1,hy?"Հովհաննես Քաջազնունին եղել է առաջին վարչապետը։":ru?"Первым премьер-министром был Ованес Каджазнуни.":"Hovhannes Kajaznuni was the first prime minister.",hy?"Առաջին Հանրապետությունը ստեղծվեց 1918 թվականին։":ru?"Первая Республика была создана в 1918 году.":"The First Republic was established in 1918."));
            q.add(q(hy?"Որ թվականին ավարտվեց Երկրորդ համաշխարհային պատերազմը?":ru?"В каком году закончилась Вторая мировая война?":"When did World War II end?","1943","1944","1945","1946",2,hy?"Պատերազմը ավարտվեց 1945 թվականին։":ru?"Война закончилась в 1945 году.":"World War II ended in 1945.",hy?"Այն 20-րդ դարի ամենամեծ պատերազմն էր։":ru?"Это была крупнейшая война XX века.":"It was the largest war of the 20th century."));
            q.add(q(hy?"Որ քաղաքն է եղել Ուրարտուի մայրաքաղաքներից մեկը?":ru?"Какой город был одной из столиц Урарту?":"Which city was one of Urartu's capitals?",hy?"Տուշպա":ru?"Тушпа":"Tushpa",hy?"Անի":ru?"Ани":"Ani",hy?"Դվին":ru?"Двин":"Dvin",hy?"Երևան":ru?"Ереван":"Yerevan",0,hy?"Տուշպան Ուրարտուի հայտնի մայրաքաղաքներից էր։":ru?"Тушпа была одной из известных столиц Урарту.":"Tushpa was one of Urartu's famous capitals.",hy?"Ուրարտուն կարևոր դեր ունի Հայկական լեռնաշխարհի պատմության մեջ։":ru?"Урарту важно для истории Армянского нагорья.":"Urartu is important in Armenian Highland history."));
        } else if(cat.equals("sci")){
            q.add(q(hy?"Որ մոլորակն է հայտնի որպես Կարմիր մոլորակ?":ru?"Какая планета известна как Красная планета?":"Which planet is the Red Planet?",hy?"Վեներա":ru?"Венера":"Venus",hy?"Մարս":ru?"Марс":"Mars",hy?"Յուպիտեր":ru?"Юпитер":"Jupiter",hy?"Սատուրն":ru?"Сатурн":"Saturn",1,hy?"Մարսը կոչվում է Կարմիր մոլորակ իր մակերեսի գույնի պատճառով։":ru?"Марс называют Красной планетой из-за цвета поверхности.":"Mars is called the Red Planet because of its surface color.",hy?"Գույնը կապված է երկաթի օքսիդի հետ։":ru?"Цвет связан с оксидом железа.":"The color is related to iron oxide."));
            q.add(q(hy?"Ինչ գազ է մեզ անհրաժեշտ շնչելու համար?":ru?"Какой газ нужен нам для дыхания?":"Which gas do we need to breathe?",hy?"Թթվածին":ru?"Кислород":"Oxygen",hy?"Ջրածին":ru?"Водород":"Hydrogen",hy?"Ազոտ":ru?"Азот":"Nitrogen",hy?"Հելիում":ru?"Гелий":"Helium",0,hy?"Մարդը շնչում է թթվածին, որը անհրաժեշտ է բջիջներին էներգիա ստանալու համար։":ru?"Человеку нужен кислород для получения энергии клетками.":"Humans need oxygen for cells to produce energy.",hy?"Օդում ամենաշատը ազոտն է, ոչ թե թթվածինը։":ru?"В воздухе больше всего азота, а не кислорода.":"Air contains more nitrogen than oxygen."));
            q.add(q(hy?"Որն է ջրի քիմիական բանաձևը?":ru?"Какая химическая формула воды?":"What is the chemical formula of water?","CO2","H2O","O2","NaCl",1,hy?"Ջուրը բաղկացած է երկու ջրածնի և մեկ թթվածնի ատոմից՝ H2O։":ru?"Вода состоит из двух атомов водорода и одного кислорода: H2O.":"Water has two hydrogen atoms and one oxygen atom: H2O.",hy?"Ջուրը կյանքի համար անհրաժեշտ նյութ է։":ru?"Вода необходима для жизни.":"Water is essential for life."));
        } else if(cat.equals("cin")){
            q.add(q(hy?"Որ ֆիլմում է հայտնի Ջեք Սփերոու կերպարը?":ru?"В каком фильме есть Джек Воробей?":"Which film series features Jack Sparrow?",hy?"Հարի Փոթեր":ru?"Гарри Поттер":"Harry Potter",hy?"Կարիբյան ծովի ծովահենները":ru?"Пираты Карибского моря":"Pirates of the Caribbean",hy?"Ավատար":ru?"Аватар":"Avatar",hy?"Տիտանիկ":ru?"Титаник":"Titanic",1,hy?"Ջեք Սփերոուն «Կարիբյան ծովի ծովահենները» ֆիլմաշարի կերպար է։":ru?"Джек Воробей — герой серии «Пираты Карибского моря».":"Jack Sparrow is from Pirates of the Caribbean.",hy?"Կերպարը խաղացել է Ջոնի Դեփը։":ru?"Персонажа сыграл Джонни Депп.":"The character was played by Johnny Depp."));
            q.add(q(hy?"Որ ֆիլմն է հայտնի Պանդորա մոլորակով?":ru?"Какой фильм известен планетой Пандора?":"Which film is known for planet Pandora?",hy?"Ավատար":ru?"Аватар":"Avatar",hy?"Սկիզբ":ru?"Начало":"Inception",hy?"Միջաստղային":ru?"Интерстеллар":"Interstellar",hy?"Ջոկեր":ru?"Джокер":"Joker",0,hy?"«Avatar»-ի գործողությունները տեղի են ունենում Պանդորա աշխարհում։":ru?"Действие «Аватара» происходит на Пандоре.":"Avatar takes place on Pandora.",hy?"Ֆիլմը հայտնի է իր վիզուալ էֆեկտներով։":ru?"Фильм известен визуальными эффектами.":"The film is known for visual effects."));
            q.add(q(hy?"Որ ֆիլմում է հերոսը ասում «I'll be back»?":ru?"В каком фильме звучит фраза «I'll be back»?":"Which movie has the line 'I'll be back'?",hy?"Տերմինատոր":ru?"Терминатор":"Terminator",hy?"Ռոկի":ru?"Рокки":"Rocky",hy?"Մատրիցա":ru?"Матрица":"Matrix",hy?"Գլադիատոր":ru?"Гладиатор":"Gladiator",0,hy?"Այս հայտնի արտահայտությունը «Terminator» ֆիլմից է։":ru?"Эта знаменитая фраза из фильма «Терминатор».":"The famous line is from Terminator.",hy?"Այն դարձել է կինոյի ամենահայտնի խոսքերից մեկը։":ru?"Фраза стала одной из самых известных в кино.":"It became one of cinema's most famous lines."));
        } else {
            q.add(q(hy?"Քանի օր ունի նահանջ տարին?":ru?"Сколько дней в високосном году?":"How many days are in a leap year?","365","366","364","367",1,hy?"Նահանջ տարին ունի 366 օր՝ փետրվարի 29-ի պատճառով։":ru?"В високосном году 366 дней из-за 29 февраля.":"A leap year has 366 days because of February 29.",hy?"Սովորաբար նահանջ տարին լինում է 4 տարին մեկ։":ru?"Обычно високосный год бывает раз в 4 года.":"Leap years usually occur every 4 years."));
            q.add(q(hy?"Որն է շաբաթվա առաջին աշխատանքային օրը Հայաստանում?":ru?"Какой первый рабочий день недели в Армении?":"What is the first working day of the week in Armenia?",hy?"Երկուշաբթի":ru?"Понедельник":"Monday",hy?"Կիրակի":ru?"Воскресенье":"Sunday",hy?"Շաբաթ":ru?"Суббота":"Saturday",hy?"Ուրբաթ":ru?"Пятница":"Friday",0,hy?"Հայաստանում աշխատանքային շաբաթը սովորաբար սկսվում է երկուշաբթիից։":ru?"В Армении рабочая неделя обычно начинается в понедельник.":"In Armenia the work week usually starts on Monday.",hy?"Օրերի հերթականությունը պետք է իմանալ պլանավորման համար։":ru?"Знание дней важно для планирования.":"Knowing days helps planning."));
            q.add(q(hy?"Որ սարքն է օգտագործվում ջերմաստիճան չափելու համար?":ru?"Какой прибор измеряет температуру?":"Which device measures temperature?",hy?"Բարոմետր":ru?"Барометр":"Barometer",hy?"Թերմոմետր":ru?"Термометр":"Thermometer",hy?"Կոմպաս":ru?"Компас":"Compass",hy?"Միկրոֆոն":ru?"Микрофон":"Microphone",1,hy?"Թերմոմետրը չափում է ջերմաստիճանը։":ru?"Термометр измеряет температуру.":"A thermometer measures temperature.",hy?"Կան սնդիկային, էլեկտրոնային և ինֆրակարմիր թերմոմետրեր։":ru?"Есть ртутные, электронные и инфракрасные термометры.":"There are mercury, digital and infrared thermometers."));
        }
        // Repeat to ensure quiz has enough shuffled questions
        q.addAll(new ArrayList<>(q)); q.addAll(new ArrayList<>(q)); q.addAll(new ArrayList<>(q));
        return q;
    }
}
