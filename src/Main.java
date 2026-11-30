import java.io.IOException;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) throws IOException {
        DiaryBottle bottle = new DiaryBottle();

        System.out.println("最初にファイルから読み込みます。");
        bottle.loadFromFile();
        showDiaries(bottle);

        bottle.addDiary(new StarDiary(
                LocalDate.of(2026, 11, 24),
                "朝早く起きて、気持ちよく散歩しました。",
                "すっきり",
                "黄色"
        ));
        bottle.addDiary(new StarDiary(
                LocalDate.of(2026, 11, 25),
                "授業のあと、友だちとたくさん話しました。",
                "たのしい",
                "ピンク"
        ));
        bottle.addDiary(new StarDiary(
                LocalDate.of(2026, 11, 26),
                "好きな音楽を聴いてゆっくり過ごしました。",
                "おだやか",
                "水色"
        ));

        System.out.println("\n日記を3件追加して保存します。");
        bottle.saveToFile();

        System.out.println("\nファイルから読み込み直した結果");
        bottle.loadFromFile();
        showDiaries(bottle);
    }

    private static void showDiaries(DiaryBottle bottle) {
        System.out.println("瓶の日記（" + bottle.getDiaryCount() + "件）");
        for (StarDiary diary : bottle.getDiaries()) {
            System.out.println("---");
            System.out.println(diary);
        }
    }
}