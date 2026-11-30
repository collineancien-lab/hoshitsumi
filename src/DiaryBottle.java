import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DiaryBottle {
    private static final Path DATA_FILE = Path.of("data.txt");

    private final List<StarDiary> diaries = new ArrayList<>();
    private final Random random = new Random();

    // 日記を1件、瓶に追加します。
    public void addDiary(StarDiary diary) {
        diaries.add(diary);
    }

    // 瓶に入っている日記の一覧を返します。
    public List<StarDiary> getDiaries() {
        return diaries;
    }

    // 瓶の中から日記をランダムに1件返します。
    public StarDiary getRandomDiary() {
        if (diaries.isEmpty()) {
            throw new IllegalStateException("瓶に日記が入っていません。");
        }
        return diaries.get(random.nextInt(diaries.size()));
    }

    // 瓶に今入っている日記の数を返します。
    public int getDiaryCount() {
        return diaries.size();
    }

    // 瓶の中の日記をdata.txtに保存します。
    public void saveToFile() throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(DATA_FILE, StandardCharsets.UTF_8)) {
            for (StarDiary diary : diaries) {
                writer.write(diary.getDate() + "|"
                        + diary.getText() + "|"
                        + diary.getMood() + "|"
                        + diary.getStarColor());
                writer.newLine();
            }
        }
    }

    // data.txtから日記を読み込み、瓶の中身を入れ替えます。
    public void loadFromFile() throws IOException {
        diaries.clear();
        if (Files.notExists(DATA_FILE)) {
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(DATA_FILE, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] fields = line.split("\\|", -1);
                if (fields.length != 4) {
                    throw new IOException("data.txtの行の形式が正しくありません。");
                }
                StarDiary diary = new StarDiary(
                        LocalDate.parse(fields[0]),
                        fields[1],
                        fields[2],
                        fields[3]
                );
                diaries.add(diary);
            }
        }
    }
}