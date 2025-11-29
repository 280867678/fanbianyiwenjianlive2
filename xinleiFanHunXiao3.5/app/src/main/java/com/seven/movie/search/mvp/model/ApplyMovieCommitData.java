package com.seven.movie.search.mvp.model;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0011J\u0006\u0010\u0014\u001a\u00020\u0011J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019J\u0006\u0010\u001d\u001a\u00020\u0017J\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001f2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001fJ\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001f2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001fJ\u000e\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u001aJ\u000e\u0010$\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u001cJ\u0016\u0010%\u001a\u00020\u00112\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010&J\u000e\u0010'\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u001aJ\u0014\u0010'\u001a\u00020\u00112\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\u0014\u0010'\u001a\u00020\u00112\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u001fJ\u000e\u0010(\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u001cJ\u0014\u0010(\u001a\u00020\u00112\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019J\u0014\u0010(\u001a\u00020\u00112\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006)"}, m104d2 = {"Lcom/seven/movie/search/mvp/model/ApplyMovieCommitData;", "", "()V", "KEY_ERROR_ID", "", "KEY_LONG_MOVIE", "KEY_SHORT_MOVIE", "longFirst", "", "getLongFirst", "()Z", "setLongFirst", "(Z)V", "shortFirst", "getShortFirst", "setShortFirst", "clearAllData", "", "clearErrorId", "clearLVideoData", "clearPVideoPageData", "getErrorId", "", "", "getLVideoPageData", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "getPVideoPageData", "Lcom/seven/movie/commonservice/svideo/bean/SearchLongResultRep;", "getTotalSize", "handleLVideoPageData", "", "datas", "handlePVideoPageData", "removeLVideoPageData", "data", "removePVideoPageData", "saveErrorIds", "", "saveLVideoPageData", "savePVideoPageData", "module_search_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class ApplyMovieCommitData {
    @NotNull
    public static final String KEY_ERROR_ID = "key_error_id";
    @NotNull
    public static final String KEY_LONG_MOVIE = "apply_l_movie_commit";
    @NotNull
    public static final String KEY_SHORT_MOVIE = "apply_s_movie_commit";
    public static final ApplyMovieCommitData INSTANCE = new ApplyMovieCommitData();
    private static boolean longFirst = true;
    private static boolean shortFirst = true;

    private ApplyMovieCommitData() {
    }

    public final boolean getLongFirst() {
        return longFirst;
    }

    public final void setLongFirst(boolean z) {
        longFirst = z;
    }

    public final boolean getShortFirst() {
        return shortFirst;
    }

    public final void setShortFirst(boolean z) {
        shortFirst = z;
    }

    public final void savePVideoPageData(@NotNull SearchLongResultRep data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList<SearchLongResultRep> pVideoPageData = getPVideoPageData();
        Iterator<SearchLongResultRep> it2 = pVideoPageData.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(it2.next().getId(), data.getId())) {
                return;
            }
        }
        pVideoPageData.add(data);
        SessionManager.getDefault().putCommonCache(KEY_LONG_MOVIE, new Gson().toJson(pVideoPageData));
    }

    public final void savePVideoPageData(@NotNull ArrayList<SearchLongResultRep> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        clearPVideoPageData();
        SessionManager.getDefault().putCommonCache(KEY_LONG_MOVIE, new Gson().toJson(datas));
    }

    public final void savePVideoPageData(@NotNull List<SearchLongResultRep> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        clearPVideoPageData();
        SessionManager.getDefault().putCommonCache(KEY_LONG_MOVIE, new Gson().toJson(datas));
    }

    public final void removePVideoPageData(@NotNull SearchLongResultRep data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList<SearchLongResultRep> pVideoPageData = getPVideoPageData();
        Iterator<SearchLongResultRep> it2 = pVideoPageData.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "pVideoPages.iterator()");
        while (it2.hasNext()) {
            SearchLongResultRep next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
            if (Intrinsics.areEqual(next.getId(), data.getId())) {
                it2.remove();
            }
        }
        savePVideoPageData(pVideoPageData);
    }

    @NotNull
    public final ArrayList<SearchLongResultRep> getPVideoPageData() {
        ArrayList<SearchLongResultRep> arrayList = (ArrayList) new Gson().fromJson(SessionManager.getDefault().getCommonCache(KEY_LONG_MOVIE), new TypeToken<ArrayList<SearchLongResultRep>>() { // from class: com.seven.movie.search.mvp.model.ApplyMovieCommitData$getPVideoPageData$1
        }.getType());
        return arrayList != null ? arrayList : new ArrayList<>();
    }

    public final void clearPVideoPageData() {
        SessionManager.getDefault().clearCommonKey(KEY_LONG_MOVIE);
    }

    public final void saveLVideoPageData(@NotNull LVideoPage data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList<LVideoPage> lVideoPageData = getLVideoPageData();
        Iterator<LVideoPage> it2 = lVideoPageData.iterator();
        while (it2.hasNext()) {
            LVideoPage lVideoPage = it2.next();
            Intrinsics.checkNotNullExpressionValue(lVideoPage, "lVideoPage");
            if (lVideoPage.getId() == data.getId()) {
                return;
            }
        }
        lVideoPageData.add(data);
        SessionManager.getDefault().putCommonCache(KEY_SHORT_MOVIE, new Gson().toJson(lVideoPageData));
    }

    public final void saveLVideoPageData(@NotNull ArrayList<LVideoPage> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        clearLVideoData();
        SessionManager.getDefault().putCommonCache(KEY_SHORT_MOVIE, new Gson().toJson(datas));
    }

    public final void saveLVideoPageData(@NotNull List<? extends LVideoPage> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        clearLVideoData();
        SessionManager.getDefault().putCommonCache(KEY_SHORT_MOVIE, new Gson().toJson(datas));
    }

    public final void removeLVideoPageData(@NotNull LVideoPage data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList<LVideoPage> lVideoPageData = getLVideoPageData();
        Iterator<LVideoPage> it2 = lVideoPageData.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "lVideoPages.iterator()");
        while (it2.hasNext()) {
            LVideoPage next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
            if (next.getId() == data.getId()) {
                it2.remove();
            }
        }
        saveLVideoPageData(lVideoPageData);
    }

    @NotNull
    public final ArrayList<LVideoPage> getLVideoPageData() {
        ArrayList<LVideoPage> arrayList = (ArrayList) new Gson().fromJson(SessionManager.getDefault().getCommonCache(KEY_SHORT_MOVIE), new TypeToken<ArrayList<LVideoPage>>() { // from class: com.seven.movie.search.mvp.model.ApplyMovieCommitData$getLVideoPageData$1
        }.getType());
        return arrayList != null ? arrayList : new ArrayList<>();
    }

    public final void clearLVideoData() {
        SessionManager.getDefault().clearCommonKey(KEY_SHORT_MOVIE);
    }

    public final void saveErrorIds(@Nullable List<Integer> list) {
        Set<Integer> errorId = getErrorId();
        if (list != null) {
            for (Number number : list) {
                int intValue = number.intValue();
                if (!errorId.contains(Integer.valueOf(intValue))) {
                    errorId.add(Integer.valueOf(intValue));
                }
            }
        }
        SessionManager.getDefault().putCommonCache(KEY_ERROR_ID, new Gson().toJson(errorId));
    }

    @NotNull
    public final Set<Integer> getErrorId() {
        Set<Integer> set = (Set) new Gson().fromJson(SessionManager.getDefault().getCommonCache(KEY_ERROR_ID), new TypeToken<Set<Integer>>() { // from class: com.seven.movie.search.mvp.model.ApplyMovieCommitData$getErrorId$1
        }.getType());
        return set != null ? set : new HashSet();
    }

    public final void clearErrorId() {
        SessionManager.getDefault().clearCommonKey(KEY_ERROR_ID);
    }

    @NotNull
    public final List<SearchLongResultRep> handlePVideoPageData(@Nullable List<SearchLongResultRep> list) {
        boolean contains;
        ArrayList<SearchLongResultRep> pVideoPageData = getPVideoPageData();
        if (pVideoPageData.size() == 0) {
            return list != null ? list : new ArrayList();
        }
        HashSet hashSet = new HashSet();
        Iterator<SearchLongResultRep> it2 = pVideoPageData.iterator();
        while (it2.hasNext()) {
            Integer id = it2.next().getId();
            hashSet.add(Integer.valueOf(id != null ? id.intValue() : 0));
        }
        if (list != null) {
            for (SearchLongResultRep searchLongResultRep : list) {
                contains = CollectionsKt___CollectionsKt.contains(hashSet, searchLongResultRep.getId());
                if (contains) {
                    searchLongResultRep.setSelect(true);
                }
            }
        }
        return list != null ? list : new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<LVideoPage> handleLVideoPageData(@Nullable List<? extends LVideoPage> list) {
        ArrayList<LVideoPage> lVideoPageData = getLVideoPageData();
        if (lVideoPageData.size() == 0) {
            return list != 0 ? list : new ArrayList();
        }
        HashSet hashSet = new HashSet();
        Iterator<LVideoPage> it2 = lVideoPageData.iterator();
        while (it2.hasNext()) {
            LVideoPage data = it2.next();
            Intrinsics.checkNotNullExpressionValue(data, "data");
            hashSet.add(Integer.valueOf(data.getId()));
        }
        if (list != 0) {
            for (LVideoPage lVideoPage : list) {
                if (hashSet.contains(Integer.valueOf(lVideoPage.getId()))) {
                    lVideoPage.setSelect(true);
                }
            }
        }
        return list != 0 ? list : new ArrayList();
    }

    public final int getTotalSize() {
        return getLVideoPageData().size() + getPVideoPageData().size();
    }

    public final void clearAllData() {
        longFirst = true;
        shortFirst = true;
        clearPVideoPageData();
        clearLVideoData();
    }
}
