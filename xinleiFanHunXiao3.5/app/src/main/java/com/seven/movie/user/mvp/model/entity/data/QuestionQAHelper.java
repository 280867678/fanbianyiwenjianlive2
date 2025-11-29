package com.seven.movie.user.mvp.model.entity.data;

import com.common.use.util.GsonUtils;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.user.bean.QuestionQAp;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0013\u001a\u00020\u00142\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\bJ\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\nR\u0014\u0010\u0011\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\n¨\u0006\u001b"}, m104d2 = {"Lcom/seven/movie/user/mvp/model/entity/data/QuestionQAHelper;", "", "()V", "KEY_CACHE_QUESTION_QA", "", "getKEY_CACHE_QUESTION_QA", "()Ljava/lang/String;", "QUESTION_LIVE", "", "getQUESTION_LIVE", "()I", "QUESTION_MOVIE", "getQUESTION_MOVIE", "QUESTION_PROMOTION", "getQUESTION_PROMOTION", "QUESTION_UPLOAD", "getQUESTION_UPLOAD", "QUESTION_WITHDRAW", "getQUESTION_WITHDRAW", "cacheQuestionQA", "", "lists", "", "Lcom/seven/movie/commonservice/user/bean/QuestionQAp;", "getMovieQA", "id", "getQuestionQA", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes6.dex */
public final class QuestionQAHelper {
    public static final QuestionQAHelper INSTANCE = new QuestionQAHelper();
    @NotNull
    private static final String KEY_CACHE_QUESTION_QA = "key_cache_question_qa";
    private static final int QUESTION_MOVIE = 7;
    private static final int QUESTION_WITHDRAW = 5;
    private static final int QUESTION_PROMOTION = 3;
    private static final int QUESTION_UPLOAD = 2;
    private static final int QUESTION_LIVE = 8;

    private QuestionQAHelper() {
    }

    @NotNull
    public final String getKEY_CACHE_QUESTION_QA() {
        return KEY_CACHE_QUESTION_QA;
    }

    public final int getQUESTION_MOVIE() {
        return QUESTION_MOVIE;
    }

    public final int getQUESTION_WITHDRAW() {
        return QUESTION_WITHDRAW;
    }

    public final int getQUESTION_PROMOTION() {
        return QUESTION_PROMOTION;
    }

    public final int getQUESTION_UPLOAD() {
        return QUESTION_UPLOAD;
    }

    public final int getQUESTION_LIVE() {
        return QUESTION_LIVE;
    }

    public final void cacheQuestionQA(@Nullable List<? extends QuestionQAp> list) {
        if (!(list == null || list.isEmpty())) {
            SessionManager.getDefault().putCommonCache(KEY_CACHE_QUESTION_QA, GsonUtils.toJson(list));
        }
    }

    @Nullable
    public final List<QuestionQAp> getQuestionQA() {
        List<QuestionQAp> list = (List) GsonUtils.fromJson(SessionManager.getDefault().getCommonCache(KEY_CACHE_QUESTION_QA), new TypeToken<ArrayList<QuestionQAp>>() { // from class: com.seven.movie.user.mvp.model.entity.data.QuestionQAHelper$getQuestionQA$1
        }.getType());
        return (list == null || !(list.isEmpty() ^ true)) ? new ArrayList() : list;
    }

    @Nullable
    public final QuestionQAp getMovieQA(int i) {
        List<QuestionQAp> questionQA = getQuestionQA();
        if (questionQA == null) {
            return null;
        }
        for (QuestionQAp questionQAp : questionQA) {
            if (questionQAp.getId() == i) {
                return questionQAp;
            }
        }
        return null;
    }
}
