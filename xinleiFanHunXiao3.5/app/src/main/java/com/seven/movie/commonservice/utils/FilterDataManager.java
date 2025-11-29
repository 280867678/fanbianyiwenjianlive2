package com.seven.movie.commonservice.utils;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.seven.movie.commonservice.cache.session.SessionManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010!\n\u0000\n\u0002\u0010 \n\u0002\b&\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010A\u001a\u00020BJ\u001c\u0010C\u001a\u00020\u00042\u0006\u0010D\u001a\u00020E2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u001bJ\u001e\u0010G\u001a\u0012\u0012\u0004\u0012\u00020E0Hj\b\u0012\u0004\u0012\u00020E`I2\u0006\u0010D\u001a\u00020EJ\u001c\u0010J\u001a\u00020B2\u0006\u0010D\u001a\u00020E2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u001bR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR>\u0010\u0018\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u001b0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR>\u0010 \u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u001b0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR>\u0010#\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u001b0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR>\u0010&\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u001b0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001fR>\u0010)\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u001b0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR>\u0010,\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u001b0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010\u001fR>\u0010/\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u001b0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR>\u00102\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u001b0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001d\"\u0004\b4\u0010\u001fR>\u00105\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u001b0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010\u001fR>\u00108\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u001b0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u001d\"\u0004\b:\u0010\u001fR>\u0010;\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u001b0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001d\"\u0004\b=\u0010\u001fR>\u0010>\u001a&\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004 \u001a*\u0012\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u001b0\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u001d\"\u0004\b@\u0010\u001f¨\u0006K"}, m104d2 = {"Lcom/seven/movie/commonservice/utils/FilterDataManager;", "", "()V", "KEY_APPLY_MOVIE", "", "getKEY_APPLY_MOVIE", "()Ljava/lang/String;", "setKEY_APPLY_MOVIE", "(Ljava/lang/String;)V", "KEY_ATTENTION", "getKEY_ATTENTION", "setKEY_ATTENTION", "KEY_MOVIE", "getKEY_MOVIE", "setKEY_MOVIE", "KEY_RECOMMEND", "getKEY_RECOMMEND", "setKEY_RECOMMEND", "KEY_UPDATE", "getKEY_UPDATE", "setKEY_UPDATE", "POINT", "getPOINT", "setPOINT", "aCity", "", "kotlin.jvm.PlatformType", "", "getACity", "()Ljava/util/List;", "setACity", "(Ljava/util/List;)V", "aSorts", "getASorts", "setASorts", "aStatus", "getAStatus", "setAStatus", "mCity", "getMCity", "setMCity", "mStatus", "getMStatus", "setMStatus", "pSorts", "getPSorts", "setPSorts", "pStatus", "getPStatus", "setPStatus", "rCity", "getRCity", "setRCity", "rSorts", "getRSorts", "setRSorts", "rStatus", "getRStatus", "setRStatus", "uCity", "getUCity", "setUCity", "uStatus", "getUStatus", "setUStatus", "clearData", "", "getData", "pageId", "", "datas", "getDatas", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "saveData", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class FilterDataManager {
    public static final FilterDataManager INSTANCE = new FilterDataManager();
    private static List<String> aStatus = Arrays.asList("全部", "图片", "影片", "分享长视频", "分享短视频");
    private static List<String> aCity = Arrays.asList("全部", "只看同城");
    private static List<String> aSorts = Arrays.asList("最新", "最热");
    private static List<String> rStatus = Arrays.asList("全部", "图片", "影片");
    private static List<String> rCity = Arrays.asList("全部", "只看同城");
    private static List<String> rSorts = Arrays.asList("最新", "最多点赞", "最多评论");
    private static List<String> uStatus = Arrays.asList("全部", "图片", "影片");
    private static List<String> uCity = Arrays.asList("全部", "只看同城");
    private static List<String> mStatus = Arrays.asList("全部", "分享长视频", "分享短视频");
    private static List<String> mCity = Arrays.asList("最新", "最多点赞", "最多评论");
    private static List<String> pStatus = Arrays.asList("全部", "已结束", "未结束");
    private static List<String> pSorts = Arrays.asList("最新发帖", "最后推片", "最高赏金");
    @NotNull
    private static String KEY_ATTENTION = "key_attention";
    @NotNull
    private static String KEY_RECOMMEND = "key_recommend";
    @NotNull
    private static String KEY_UPDATE = "key_update";
    @NotNull
    private static String KEY_MOVIE = "key_movie";
    @NotNull
    private static String KEY_APPLY_MOVIE = "key_apply_movie";
    @NotNull
    private static String POINT = "･";

    private FilterDataManager() {
    }

    public final List<String> getAStatus() {
        return aStatus;
    }

    public final void setAStatus(List<String> list) {
        aStatus = list;
    }

    public final List<String> getACity() {
        return aCity;
    }

    public final void setACity(List<String> list) {
        aCity = list;
    }

    public final List<String> getASorts() {
        return aSorts;
    }

    public final void setASorts(List<String> list) {
        aSorts = list;
    }

    public final List<String> getRStatus() {
        return rStatus;
    }

    public final void setRStatus(List<String> list) {
        rStatus = list;
    }

    public final List<String> getRCity() {
        return rCity;
    }

    public final void setRCity(List<String> list) {
        rCity = list;
    }

    public final List<String> getRSorts() {
        return rSorts;
    }

    public final void setRSorts(List<String> list) {
        rSorts = list;
    }

    public final List<String> getUStatus() {
        return uStatus;
    }

    public final void setUStatus(List<String> list) {
        uStatus = list;
    }

    public final List<String> getUCity() {
        return uCity;
    }

    public final void setUCity(List<String> list) {
        uCity = list;
    }

    public final List<String> getMStatus() {
        return mStatus;
    }

    public final void setMStatus(List<String> list) {
        mStatus = list;
    }

    public final List<String> getMCity() {
        return mCity;
    }

    public final void setMCity(List<String> list) {
        mCity = list;
    }

    public final List<String> getPStatus() {
        return pStatus;
    }

    public final void setPStatus(List<String> list) {
        pStatus = list;
    }

    public final List<String> getPSorts() {
        return pSorts;
    }

    public final void setPSorts(List<String> list) {
        pSorts = list;
    }

    @NotNull
    public final String getKEY_ATTENTION() {
        return KEY_ATTENTION;
    }

    public final void setKEY_ATTENTION(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        KEY_ATTENTION = str;
    }

    @NotNull
    public final String getKEY_RECOMMEND() {
        return KEY_RECOMMEND;
    }

    public final void setKEY_RECOMMEND(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        KEY_RECOMMEND = str;
    }

    @NotNull
    public final String getKEY_UPDATE() {
        return KEY_UPDATE;
    }

    public final void setKEY_UPDATE(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        KEY_UPDATE = str;
    }

    @NotNull
    public final String getKEY_MOVIE() {
        return KEY_MOVIE;
    }

    public final void setKEY_MOVIE(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        KEY_MOVIE = str;
    }

    @NotNull
    public final String getKEY_APPLY_MOVIE() {
        return KEY_APPLY_MOVIE;
    }

    public final void setKEY_APPLY_MOVIE(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        KEY_APPLY_MOVIE = str;
    }

    @NotNull
    public final String getPOINT() {
        return POINT;
    }

    public final void setPOINT(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        POINT = str;
    }

    public final void saveData(int i, @NotNull List<Integer> datas) {
        List listOf;
        Intrinsics.checkNotNullParameter(datas, "datas");
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{KEY_ATTENTION, KEY_RECOMMEND, KEY_UPDATE, KEY_MOVIE, KEY_APPLY_MOVIE});
        SessionManager.getDefault().putCommonCache((String) listOf.get(i), new Gson().toJson(datas));
    }

    @NotNull
    public final ArrayList<Integer> getDatas(int i) {
        List listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{KEY_ATTENTION, KEY_RECOMMEND, KEY_UPDATE, KEY_MOVIE, KEY_APPLY_MOVIE});
        ArrayList<Integer> arrayList = (ArrayList) new Gson().fromJson(SessionManager.getDefault().getCommonCache((String) listOf.get(i)), new TypeToken<ArrayList<Integer>>() { // from class: com.seven.movie.commonservice.utils.FilterDataManager$getDatas$datas$1
        }.getType());
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        arrayList2.add(0);
        arrayList2.add(0);
        arrayList2.add(0);
        return arrayList2;
    }

    public final void clearData() {
        List<String> listOf;
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{KEY_ATTENTION, KEY_RECOMMEND, KEY_UPDATE, KEY_MOVIE, KEY_APPLY_MOVIE});
        for (String str : listOf) {
            SessionManager.getDefault().clearCommonKey(str);
        }
    }

    @NotNull
    public final String getData(int i, @NotNull List<Integer> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        StringBuilder sb = new StringBuilder();
        if (i == 0) {
            int intValue = datas.get(0).intValue();
            int intValue2 = datas.get(1).intValue();
            int intValue3 = datas.get(2).intValue();
            if (intValue == 0 && intValue2 == 0 && intValue3 == 0) {
                return "筛选";
            }
            sb.append(aStatus.get(intValue));
            sb.append(POINT);
            sb.append(aCity.get(intValue2));
            sb.append(POINT);
            sb.append(aSorts.get(intValue3));
        } else if (i == 1) {
            int intValue4 = datas.get(0).intValue();
            int intValue5 = datas.get(1).intValue();
            int intValue6 = datas.get(2).intValue();
            if (intValue4 == 0 && intValue5 == 0 && intValue6 == 0) {
                return "筛选";
            }
            sb.append(rStatus.get(intValue4));
            sb.append(POINT);
            sb.append(rCity.get(intValue5));
            sb.append(POINT);
            sb.append(rSorts.get(intValue6));
        } else if (i == 2) {
            int intValue7 = datas.get(0).intValue();
            int intValue8 = datas.get(1).intValue();
            if (intValue7 == 0 && intValue8 == 0) {
                return "筛选";
            }
            sb.append(uStatus.get(intValue7));
            sb.append(POINT);
            sb.append(uCity.get(intValue8));
        } else if (i == 3) {
            int intValue9 = datas.get(0).intValue();
            int intValue10 = datas.get(1).intValue();
            if (intValue9 == 0 && intValue10 == 0) {
                return "筛选";
            }
            sb.append(mStatus.get(intValue9));
            sb.append(POINT);
            sb.append(mCity.get(intValue10));
        } else if (i == 4) {
            int intValue11 = datas.get(0).intValue();
            int intValue12 = datas.get(1).intValue();
            if (intValue11 == 0 && intValue12 == 0) {
                return "筛选";
            }
            sb.append(pStatus.get(intValue11));
            sb.append(POINT);
            sb.append(pSorts.get(intValue12));
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "text.toString()");
        return sb2;
    }
}
