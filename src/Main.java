import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        // 日付・本文・気分・星の色を渡して、日記を1件作ります。
        StarDiary diary = new StarDiary(
                LocalDate.of(2026, 11, 16),
                "ほしつみの開発を始めました。星になる日記が楽しみです。",
                "うれしい",
                "#FFD66E"
        );

        // printlnにオブジェクトを渡すと、toStringの内容が表示されます。
        System.out.println(diary);
    }
}
