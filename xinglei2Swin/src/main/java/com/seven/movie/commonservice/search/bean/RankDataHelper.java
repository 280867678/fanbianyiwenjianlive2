package com.seven.movie.commonservice.search.bean;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.alipay.sdk.util.l;
import com.common.use.util.TimeUtils;
import com.google.gson.Gson;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.content.bean.VideoDataBean;
import com.seven.movie.commonservice.content.bean.VodImgRsBean;
import com.seven.movie.commonservice.svideo.bean.SearchLongResultRep;
import com.slzhibo.library.utils.ConstantUtils;
import com.zzz.ipfssdk.CodeState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0013J\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017J\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0017J\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0017J\u0015\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u0004\u0018\u00010\u0004J\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00170%J\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0017J\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00172\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0017H\u0002J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00172\b\b\u0002\u0010)\u001a\u00020*J\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00172\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u0017J\u000e\u0010.\u001a\u00020/2\u0006\u0010\u0003\u001a\u00020\u0004J \u00100\u001a\u00020/2\u0018\u00101\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00170%J\u0014\u00102\u001a\u00020/2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u001f04R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u00065"}, d2 = {"Lcom/seven/movie/commonservice/search/bean/RankDataHelper;", "", "()V", "bundle", "Landroid/os/Bundle;", "imageShareKey", "", "getImageShareKey", "()Ljava/lang/String;", "setImageShareKey", "(Ljava/lang/String;)V", "layoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "setLayoutManager", "(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V", "checkPlayCount", "playNum", "", "checkPlayDuration", "duration", "convertEmptyRecommendResult", "", "Lcom/seven/movie/commonservice/content/bean/VideoDataBean;", "result", "Lcom/seven/movie/commonservice/search/bean/RankInfo;", "convertLongVideoSearchResult", "searchResult", "Lcom/seven/movie/commonservice/svideo/bean/SearchLongResultRep;", "convertRankInfoResult", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "formatCount", "count", "(Ljava/lang/Integer;)Ljava/lang/String;", "getBundle", "getRankInfo", "", "getRankInfoToLVideoInfo", "rankInfo", "getShortRankInfo", "shuffled", "", "getShortVideoToLVideoInfo", "searchResultShortVideops", "Lcom/seven/movie/commonservice/search/bean/SearchResultShortVideop;", "putBundle", "", "saveRankInfo", "map", "saveShortRankInfo", "rankInfos", "", "CommonService_release"}, k = 1, mv = {1, 4, 0})
public final class RankDataHelper {
    public static final RankDataHelper INSTANCE = new RankDataHelper();
    private static Bundle bundle;
    @Nullable
    private static String imageShareKey;
    @Nullable
    private static LayoutManager layoutManager;

    private RankDataHelper() {
    }

    public final void saveRankInfo(@NotNull Map<Integer, ? extends List<? extends RankInfo>> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        SessionManager.getDefault().putCommonCache(ApiConstant.RANK_INFO, new Gson().toJson(map));
    }

    public final void saveShortRankInfo(@NotNull List<LVideoPage> list) {
        Intrinsics.checkNotNullParameter(list, "rankInfos");
        SessionManager.getDefault().putCommonCache(ApiConstant.SHORT_RANK_INFO, new Gson().toJson(list));
    }

    @NotNull
    public final Map<Integer, List<RankInfo>> getRankInfo() {
        Object obj;
        Object commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.RANK_INFO);
        if (commonCache != null) {
            if (commonCache.length() != 0) {
                obj = null;
                if (obj == null) {
                    return new HashMap();
                }
                commonCache = new Gson().fromJson(commonCache, new RankDataHelper$getRankInfo$1().getType());
                Intrinsics.checkNotNullExpressionValue(commonCache, "Gson().fromJson(rankInfo…st<RankInfo>>>() {}.type)");
                return (Map) commonCache;
            }
        }
        obj = 1;
        if (obj == null) {
            return new HashMap();
        }
        commonCache = new Gson().fromJson(commonCache, new RankDataHelper$getRankInfo$1().getType());
        Intrinsics.checkNotNullExpressionValue(commonCache, "Gson().fromJson(rankInfo…st<RankInfo>>>() {}.type)");
        return (Map) commonCache;
    }

    public static /* synthetic */ List getShortRankInfo$default(RankDataHelper rankDataHelper, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return rankDataHelper.getShortRankInfo(z);
    }

    @NotNull
    public final List<LVideoPage> getShortRankInfo(boolean z) {
        Object obj;
        List<LVideoPage> list;
        Object commonCache = SessionManager.getDefault().getCommonCache(ApiConstant.SHORT_RANK_INFO);
        if (commonCache != null) {
            if (commonCache.length() != 0) {
                obj = null;
                if (obj == null) {
                    return new ArrayList();
                }
                commonCache = new Gson().fromJson(commonCache, new RankDataHelper$getShortRankInfo$list$1().getType());
                Intrinsics.checkNotNullExpressionValue(commonCache, "Gson().fromJson(rankInfo…t<LVideoPage>>() {}.type)");
                list = (List) commonCache;
                if (z) {
                    list = CollectionsKt.shuffled(list);
                }
                return list;
            }
        }
        obj = 1;
        if (obj == null) {
            return new ArrayList();
        }
        commonCache = new Gson().fromJson(commonCache, new RankDataHelper$getShortRankInfo$list$1().getType());
        Intrinsics.checkNotNullExpressionValue(commonCache, "Gson().fromJson(rankInfo…t<LVideoPage>>() {}.type)");
        list = (List) commonCache;
        if (z) {
            list = CollectionsKt.shuffled(list);
        }
        return list;
    }

    private final List<LVideoPage> getRankInfoToLVideoInfo(List<? extends RankInfo> list) {
        List arrayList = new ArrayList();
        for (RankInfo rankInfo : list) {
            LVideoPage lVideoPage = new LVideoPage();
            lVideoPage.setLikeCount(rankInfo.getFavoritesCount());
            lVideoPage.setPrice(rankInfo.getPrice());
            lVideoPage.setTitle(rankInfo.getName());
            VodImgRsBean vodImgRs = rankInfo.getVodImgRs();
            Intrinsics.checkNotNullExpressionValue(vodImgRs, "data.vodImgRs");
            lVideoPage.setCoverAddr(vodImgRs.getImgUrl());
            lVideoPage.setShowState(1);
            arrayList.add(lVideoPage);
        }
        return arrayList;
    }

    @NotNull
    public final List<LVideoPage> getRankInfoToLVideoInfo() {
        Map rankInfo = getRankInfo();
        Integer valueOf = Integer.valueOf(0);
        if (!rankInfo.containsKey(valueOf)) {
            return new ArrayList();
        }
        Object obj = rankInfo.get(valueOf);
        Intrinsics.checkNotNull(obj);
        return getRankInfoToLVideoInfo((List) obj);
    }

    @NotNull
    public final List<LVideoPage> getShortVideoToLVideoInfo(@NotNull List<SearchResultShortVideop> list) {
        Intrinsics.checkNotNullParameter(list, "searchResultShortVideops");
        List arrayList = new ArrayList();
        for (SearchResultShortVideop searchResultShortVideop : list) {
            LVideoPage lVideoPage = new LVideoPage();
            lVideoPage.setLikeCount(searchResultShortVideop.getLikeCount());
            lVideoPage.setPrice(searchResultShortVideop.getPrice());
            lVideoPage.setTitle(searchResultShortVideop.getTitle());
            VodImgRsBean vodImgRs = searchResultShortVideop.getVodImgRs();
            lVideoPage.setCoverAddr(vodImgRs != null ? vodImgRs.getImgUrl() : null);
            lVideoPage.setShowState(1);
            arrayList.add(lVideoPage);
        }
        return arrayList;
    }

    @Nullable
    public final LayoutManager getLayoutManager() {
        return layoutManager;
    }

    public final void setLayoutManager(@Nullable LayoutManager layoutManager) {
        layoutManager = layoutManager;
    }

    @Nullable
    public final String getImageShareKey() {
        return imageShareKey;
    }

    public final void setImageShareKey(@Nullable String str) {
        imageShareKey = str;
    }

    public final void putBundle(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle = bundle;
    }

    @Nullable
    public final Bundle getBundle() {
        return bundle;
    }

    @NotNull
    public final String formatCount(@Nullable Integer num) {
        if (num == null) {
            return "0";
        }
        if (num.intValue() <= CodeState.IPFSSDKCodeTimeout) {
            num = String.valueOf(num);
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArr = new Object[1];
            double intValue = (double) num.intValue();
            Double.isNaN(intValue);
            objArr[0] = Float.valueOf((float) (intValue / 10000.0d));
            num = String.format("%.1fw", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(num, "java.lang.String.format(format, *args)");
        }
        return num;
    }

    @NotNull
    public final String checkPlayCount(int i) {
        if (i <= CodeState.IPFSSDKCodeTimeout) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i);
            stringBuilder.append("次播放");
            return stringBuilder.toString();
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArr = new Object[1];
        double d = (double) i;
        Double.isNaN(d);
        objArr[0] = Float.valueOf((float) (d / 10000.0d));
        i = String.format("%.2f万次播放", Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(i, "java.lang.String.format(format, *args)");
        return i;
    }

    @NotNull
    public final String checkPlayDuration(int i) {
        i = TimeUtils.stringForTime(i * 1000);
        Intrinsics.checkNotNullExpressionValue(i, "TimeUtils.stringForTime(… ApiConstant.TIME.SECOND)");
        return i;
    }

    @NotNull
    public final List<VideoDataBean> convertLongVideoSearchResult(@NotNull List<SearchLongResultRep> list) {
        Intrinsics.checkNotNullParameter(list, ConstantUtils.SEARCH_RESULT);
        Object arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (SearchLongResultRep searchLongResultRep : list) {
            Object obj;
            VideoDataBean videoDataBean = new VideoDataBean();
            String name = searchLongResultRep.getName();
            String str = "";
            if (name == null) {
                name = str;
            }
            videoDataBean.setName(name);
            Integer price = searchLongResultRep.getPrice();
            int i = 0;
            videoDataBean.setPrice(price != null ? price.intValue() : 0);
            VodImgRsBean vodImgRs = searchLongResultRep.getVodImgRs();
            videoDataBean.setImgUrl(vodImgRs != null ? vodImgRs.getHorizontalLarge() : null);
            videoDataBean.setLikeNum(searchLongResultRep.getLikeNum());
            videoDataBean.setPlayNum(searchLongResultRep.getPlayNum());
            price = searchLongResultRep.getDuration();
            videoDataBean.setDuration(price != null ? price.intValue() : 0);
            CharSequence vodNumber = searchLongResultRep.getVodNumber();
            if (vodNumber != null) {
                if (vodNumber.length() != 0) {
                    obj = null;
                    if (obj != null) {
                        str = searchLongResultRep.getVodNumber();
                    }
                    videoDataBean.setVodNumber(str);
                    videoDataBean.setUpName(searchLongResultRep.getUpName());
                    videoDataBean.setVodIssuer(searchLongResultRep.getVodIssuer());
                    price = searchLongResultRep.getId();
                    videoDataBean.setId(price == null ? price.intValue() : 0);
                    videoDataBean.setTypeNameList(searchLongResultRep.getTypeNameList());
                    price = searchLongResultRep.getType();
                    if (price != null) {
                        i = price.intValue();
                    }
                    videoDataBean.setType(i);
                    videoDataBean.setCreateFlag(searchLongResultRep.getCreateFlag());
                    videoDataBean.setLabelUrl(searchLongResultRep.getLobelUrl());
                    videoDataBean.setShowPrice(searchLongResultRep.isShowPrice());
                    videoDataBean.setIsFree(searchLongResultRep.isFree());
                    arrayList.add(videoDataBean);
                }
            }
            obj = 1;
            if (obj != null) {
                str = searchLongResultRep.getVodNumber();
            }
            videoDataBean.setVodNumber(str);
            videoDataBean.setUpName(searchLongResultRep.getUpName());
            videoDataBean.setVodIssuer(searchLongResultRep.getVodIssuer());
            price = searchLongResultRep.getId();
            if (price == null) {
            }
            videoDataBean.setId(price == null ? price.intValue() : 0);
            videoDataBean.setTypeNameList(searchLongResultRep.getTypeNameList());
            price = searchLongResultRep.getType();
            if (price != null) {
                i = price.intValue();
            }
            videoDataBean.setType(i);
            videoDataBean.setCreateFlag(searchLongResultRep.getCreateFlag());
            videoDataBean.setLabelUrl(searchLongResultRep.getLobelUrl());
            videoDataBean.setShowPrice(searchLongResultRep.isShowPrice());
            videoDataBean.setIsFree(searchLongResultRep.isFree());
            arrayList.add(videoDataBean);
        }
        return arrayList;
    }

    @NotNull
    public final List<VideoDataBean> convertEmptyRecommendResult(@NotNull List<? extends RankInfo> list) {
        Intrinsics.checkNotNullParameter(list, l.c);
        Iterable arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RankInfo rankInfo : list) {
            Object obj;
            VideoDataBean videoDataBean = new VideoDataBean();
            String name = rankInfo.getName();
            if (name == null) {
                name = "";
            }
            videoDataBean.setName(name);
            videoDataBean.setPrice(rankInfo.getPrice());
            VodImgRsBean vodImgRs = rankInfo.getVodImgRs();
            videoDataBean.setImgUrl(vodImgRs != null ? vodImgRs.getHorizontalLarge() : null);
            videoDataBean.setLikeNum(rankInfo.getFavoritesCount());
            videoDataBean.setPlayNum(rankInfo.getPlayNum());
            videoDataBean.setDuration(rankInfo.getDuration());
            CharSequence vodNumber = rankInfo.getVodNumber();
            if (vodNumber != null) {
                if (vodNumber.length() != 0) {
                    obj = null;
                    videoDataBean.setVodNumber(obj == null ? "0" : rankInfo.getVodNumber());
                    videoDataBean.setUpName(rankInfo.getUpName());
                    videoDataBean.setVodIssuer(rankInfo.getVodIssuer());
                    videoDataBean.setId(rankInfo.getId());
                    videoDataBean.setType(rankInfo.getType());
                    videoDataBean.setTypeNameList(rankInfo.getTypeNameList());
                    videoDataBean.setCreateFlag(rankInfo.isCreateFlag());
                    videoDataBean.setLabelUrl(rankInfo.getLobelUrl());
                    videoDataBean.setShowPrice(rankInfo.isShowPrice());
                    videoDataBean.setIsFree(rankInfo.getIsFree());
                    arrayList.add(videoDataBean);
                }
            }
            obj = 1;
            if (obj == null) {
            }
            videoDataBean.setVodNumber(obj == null ? "0" : rankInfo.getVodNumber());
            videoDataBean.setUpName(rankInfo.getUpName());
            videoDataBean.setVodIssuer(rankInfo.getVodIssuer());
            videoDataBean.setId(rankInfo.getId());
            videoDataBean.setType(rankInfo.getType());
            videoDataBean.setTypeNameList(rankInfo.getTypeNameList());
            videoDataBean.setCreateFlag(rankInfo.isCreateFlag());
            videoDataBean.setLabelUrl(rankInfo.getLobelUrl());
            videoDataBean.setShowPrice(rankInfo.isShowPrice());
            videoDataBean.setIsFree(rankInfo.getIsFree());
            arrayList.add(videoDataBean);
        }
        return CollectionsKt.shuffled(arrayList);
    }

    @NotNull
    public final List<RankInfo> convertRankInfoResult(@NotNull List<? extends LVideoPage> list) {
        Intrinsics.checkNotNullParameter(list, l.c);
        Object arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (LVideoPage lVideoPage : list) {
            RankInfo rankInfo = new RankInfo();
            rankInfo.setName(lVideoPage.getTitle());
            arrayList.add(rankInfo);
        }
        return arrayList;
    }
}
