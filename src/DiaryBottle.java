import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DiaryBottle {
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
}
