package com.seven.movie.user.mvp.model.entity.data;

import com.seven.movie.user.mvp.model.entity.rep.QuestionTypeData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m104d2 = {"Lcom/seven/movie/user/mvp/model/entity/data/FeedBackGameDataHelper;", "", "()V", "GAME_OTHER", "", "GAME_UNDER_MONEY", "GAME_UP_MONEY", "names", "", "", "types", "getGameDatas", "Lcom/seven/movie/user/mvp/model/entity/rep/QuestionTypeData;", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class FeedBackGameDataHelper {
    public static final int GAME_OTHER = 40003;
    public static final int GAME_UNDER_MONEY = 40002;
    public static final int GAME_UP_MONEY = 40001;
    public static final FeedBackGameDataHelper INSTANCE = new FeedBackGameDataHelper();
    private static List<String> names;
    private static List<Integer> types;

    static {
        List<Integer> mutableListOf;
        List<String> mutableListOf2;
        mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(40001, 40002, 40003);
        types = mutableListOf;
        mutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf("上分未到帐", "下分未到帐", "其他");
        names = mutableListOf2;
    }

    private FeedBackGameDataHelper() {
    }

    @NotNull
    public final List<QuestionTypeData> getGameDatas() {
        ArrayList arrayList = new ArrayList();
        int size = types.size();
        for (int i = 0; i < size; i++) {
            QuestionTypeData questionTypeData = new QuestionTypeData();
            questionTypeData.setText(names.get(i));
            questionTypeData.setType(types.get(i).intValue());
            arrayList.add(questionTypeData);
        }
        return arrayList;
    }
}
