import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        DiaryBottle bottle = new DiaryBottle();

        StarDiary diary1 = new StarDiary(
                LocalDate.of(2026, 11, 21),
                "人生初の学園祭でレモネード屋さん。売り切れ連続で、ほぼ昼なし立ちっぱなし。売上での焼肉は久しぶりでうまかったけど、あまり食べられず胃もたれ。打ち上げのあとカラオケに行きたかったけど、女子1人で22時からは危ないって言われて行けなかった。先輩たちは優しいし、夜の街では私がいることでキャッチ避けになってたのはちょっと面白かった。",
                "うれしい・モヤモヤ・つかれたのミックス",
                "黄色（うれしい）"
        );
        StarDiary diary2 = new StarDiary(
                LocalDate.of(2026, 11, 22),
                "放課後に友だちと寄り道をしました。",
                "たのしい",
                "ピンク"
        );
        StarDiary diary3 = new StarDiary(
                LocalDate.of(2026, 11, 23),
                "家でゆっくり本を読みました。",
                "おだやか",
                "水色"
        );

        bottle.addDiary(diary1);
        bottle.addDiary(diary2);
        bottle.addDiary(diary3);

        System.out.println("瓶の日記（" + bottle.getDiaryCount() + "件）");
        for (StarDiary diary : bottle.getDiaries()) {
            System.out.println("---");
            System.out.println(diary);
        }

        System.out.println("\nランダムに取り出した日記（1回目）");
        System.out.println(bottle.getRandomDiary());
        System.out.println("\nランダムに取り出した日記（2回目）");
        System.out.println(bottle.getRandomDiary());
    }
}
