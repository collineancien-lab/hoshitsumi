import java.time.LocalDate;

// 日記1件のデータをまとめるクラスです。
public class StarDiary {
    private final LocalDate date;
    private final String text;
    private final String mood;
    private final String starColor;

    public StarDiary(LocalDate date, String text, String mood, String starColor) {
        this.date = date;
        this.text = text;
        this.mood = mood;
        this.starColor = starColor;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getText() {
        return text;
    }

    public String getMood() {
        return mood;
    }

    public String getStarColor() {
        return starColor;
    }

    @Override
    public String toString() {
        return "日付：" + date + "\n"
                + "本文：" + text + "\n"
                + "気分：" + mood + "\n"
                + "星の色：" + starColor;
    }
}
