package com.seven.movie.lvideo.mvp.model.data;

import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007\b\u0016¢\u0006\u0002\u0010\u0002J$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\nj\b\u0012\u0004\u0012\u00020\u001c`\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0!2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0!J\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0!2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ$\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\nj\b\u0012\u0004\u0012\u00020\u001c`\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ$\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\nj\b\u0012\u0004\u0012\u00020\u001c`\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0015R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R.\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R.\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/seven/movie/lvideo/mvp/model/data/SVideoAdDataManager;", "", "()V", "adService", "Lcom/seven/movie/commonservice/ad/service/ADBizService;", "getAdService", "()Lcom/seven/movie/commonservice/ad/service/ADBizService;", "adService$delegate", "Lkotlin/Lazy;", "pBootADsVideo", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/ad/bean/PBootADs;", "Lkotlin/collections/ArrayList;", "getPBootADsVideo", "()Ljava/util/ArrayList;", "setPBootADsVideo", "(Ljava/util/ArrayList;)V", "pBootAdsText", "getPBootAdsText", "setPBootAdsText", "textAdPage", "", "getTextAdPage", "()I", "setTextAdPage", "(I)V", "videoAdPage", "getFirstVideoData", "Lcom/seven/movie/lvideo/mvp/model/data/MultiTypeData;", "datas", "", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "getLVideoAdsVideoData", "", "getLVideoAdsVideoDatas", "getNoAdsVideoData", "getVideoData", "setVideoAdPage", "", "mVideoAdPage", "Companion", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SVideoAdDataManager {
    public static final Companion Companion = new Companion();
    @NotNull
    public static final String SHORT_VIDEO_AD_KEY = "SHORT_VIDEO_AD";
    @NotNull
    public static final String SHORT_VIDEO_TEXT_AD_KEY = "SHORT_VIDEO_TEXT_AD";
    @NotNull
    private final Lazy adService$delegate = LazyKt.lazy(SVideoAdDataManager$adService$2.INSTANCE);
    @Nullable
    private ArrayList<PBootADs> pBootADsVideo = ((ArrayList) getAdService().fetchADByKey(SHORT_VIDEO_AD_KEY));
    @Nullable
    private ArrayList<PBootADs> pBootAdsText = ((ArrayList) getAdService().fetchADByKey(SHORT_VIDEO_TEXT_AD_KEY));
    private int textAdPage;
    private int videoAdPage;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/lvideo/mvp/model/data/SVideoAdDataManager$Companion;", "", "()V", "SHORT_VIDEO_AD_KEY", "", "SHORT_VIDEO_TEXT_AD_KEY", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    @NotNull
    public final ADBizService getAdService() {
        return (ADBizService) this.adService$delegate.getValue();
    }

    @Nullable
    public final ArrayList<PBootADs> getPBootAdsText() {
        return this.pBootAdsText;
    }

    public final void setPBootAdsText(@Nullable ArrayList<PBootADs> arrayList) {
        this.pBootAdsText = arrayList;
    }

    @Nullable
    public final ArrayList<PBootADs> getPBootADsVideo() {
        return this.pBootADsVideo;
    }

    public final void setPBootADsVideo(@Nullable ArrayList<PBootADs> arrayList) {
        this.pBootADsVideo = arrayList;
    }

    public final int getTextAdPage() {
        return this.textAdPage;
    }

    public final void setTextAdPage(int i) {
        this.textAdPage = i;
    }

    @NotNull
    public final ArrayList<MultiTypeData> getVideoData(@NotNull List<? extends LVideoPage> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        ArrayList<MultiTypeData> arrayList = new ArrayList();
        double d = (double) 3;
        double random = Math.random();
        double d2 = (double) 4;
        Double.isNaN(d2);
        random *= d2;
        Double.isNaN(d);
        int i = (int) (d + random);
        Iterator it = list.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            LVideoPage lVideoPage = (LVideoPage) it.next();
            MultiTypeData multiTypeData = new MultiTypeData();
            Collection collection = this.pBootAdsText;
            if (!(collection == null || collection == null || (collection.isEmpty() ^ 1) != 1)) {
                PBootADs pBootADs;
                ArrayList arrayList2 = this.pBootAdsText;
                if (arrayList2 != null) {
                    int i2 = this.textAdPage;
                    this.textAdPage = i2 + 1;
                    Intrinsics.checkNotNull(arrayList2);
                    pBootADs = (PBootADs) arrayList2.get(i2 % arrayList2.size());
                }
                lVideoPage.setpBootADs(pBootADs);
            }
            multiTypeData.setPosterType(1);
            multiTypeData.setData(lVideoPage);
            arrayList.add(multiTypeData);
        }
        if (list.size() >= i) {
            list = this.pBootADsVideo;
            if (list != null) {
                if (list == null || list.isEmpty() != 1) {
                    list = new MultiTypeData();
                    list.setPosterType(3);
                    ArrayList arrayList3 = this.pBootADsVideo;
                    if (arrayList3 != null) {
                        int i3 = this.videoAdPage;
                        this.videoAdPage = i3 + 1;
                        Intrinsics.checkNotNull(arrayList3);
                        obj = (PBootADs) arrayList3.get(i3 % arrayList3.size());
                    }
                    list.setData(obj);
                    arrayList.add(i - 1, list);
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final ArrayList<MultiTypeData> getFirstVideoData(@NotNull List<? extends LVideoPage> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        ArrayList<MultiTypeData> arrayList = new ArrayList();
        for (LVideoPage lVideoPage : list) {
            MultiTypeData multiTypeData = new MultiTypeData();
            Collection collection = this.pBootAdsText;
            if (collection == null || collection == null || (collection.isEmpty() ^ 1) != 1 || lVideoPage.getpBootADs() != null) {
                multiTypeData.setPosterType(3);
                multiTypeData.setData(lVideoPage.getpBootADs());
                this.videoAdPage++;
            } else {
                PBootADs pBootADs;
                ArrayList arrayList2 = this.pBootAdsText;
                if (arrayList2 != null) {
                    int i = this.textAdPage;
                    this.textAdPage = i + 1;
                    Intrinsics.checkNotNull(arrayList2);
                    pBootADs = (PBootADs) arrayList2.get(i % arrayList2.size());
                } else {
                    pBootADs = null;
                }
                lVideoPage.setpBootADs(pBootADs);
                multiTypeData.setPosterType(1);
                multiTypeData.setData(lVideoPage);
            }
            arrayList.add(multiTypeData);
        }
        return arrayList;
    }

    @NotNull
    public final ArrayList<MultiTypeData> getNoAdsVideoData(@NotNull List<? extends LVideoPage> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        ArrayList<MultiTypeData> arrayList = new ArrayList();
        for (LVideoPage lVideoPage : list) {
            MultiTypeData multiTypeData = new MultiTypeData();
            multiTypeData.setPosterType(1);
            multiTypeData.setData(lVideoPage);
            arrayList.add(multiTypeData);
        }
        return arrayList;
    }

    @NotNull
    public final List<LVideoPage> getLVideoAdsVideoData(@NotNull List<LVideoPage> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        double d = (double) 3;
        double random = Math.random();
        double d2 = (double) 4;
        Double.isNaN(d2);
        random *= d2;
        Double.isNaN(d);
        int i = (int) (d + random);
        if (list.size() >= i) {
            ArrayList arrayList = this.pBootADsVideo;
            if (arrayList != null) {
                if (arrayList == null || !arrayList.isEmpty()) {
                    PBootADs pBootADs;
                    LVideoPage lVideoPage = new LVideoPage();
                    lVideoPage.setShowState(3);
                    ArrayList arrayList2 = this.pBootADsVideo;
                    if (arrayList2 != null) {
                        int i2 = this.videoAdPage;
                        this.videoAdPage = i2 + 1;
                        Intrinsics.checkNotNull(arrayList2);
                        pBootADs = (PBootADs) arrayList2.get(i2 % arrayList2.size());
                    } else {
                        pBootADs = null;
                    }
                    lVideoPage.setpBootADs(pBootADs);
                    list.add(i - 1, lVideoPage);
                }
            }
        }
        return list;
    }

    @NotNull
    public final List<LVideoPage> getLVideoAdsVideoDatas(@NotNull List<? extends LVideoPage> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        List<LVideoPage> arrayList = new ArrayList();
        for (LVideoPage add : list) {
            arrayList.add(add);
        }
        double d = (double) 3;
        double random = Math.random();
        double d2 = (double) 4;
        Double.isNaN(d2);
        random *= d2;
        Double.isNaN(d);
        int i = (int) (d + random);
        if (list.size() >= i) {
            list = this.pBootADsVideo;
            if (list != null) {
                if (list == null || list.isEmpty() != 1) {
                    PBootADs pBootADs;
                    list = new LVideoPage();
                    list.setShowState(3);
                    ArrayList arrayList2 = this.pBootADsVideo;
                    if (arrayList2 != null) {
                        int i2 = this.videoAdPage;
                        this.videoAdPage = i2 + 1;
                        Intrinsics.checkNotNull(arrayList2);
                        pBootADs = (PBootADs) arrayList2.get(i2 % arrayList2.size());
                    } else {
                        pBootADs = null;
                    }
                    list.setpBootADs(pBootADs);
                    arrayList.add(i - 1, list);
                }
            }
        }
        return arrayList;
    }

    public final void setVideoAdPage(int i) {
        this.videoAdPage = i;
    }
}
