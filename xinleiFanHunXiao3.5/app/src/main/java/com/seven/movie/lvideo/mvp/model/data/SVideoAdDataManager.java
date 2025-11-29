package com.seven.movie.lvideo.mvp.model.data;

import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007\b\u0016¢\u0006\u0002\u0010\u0002J$\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\nj\b\u0012\u0004\u0012\u00020\u001c`\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0!2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0!J\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0!2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ$\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\nj\b\u0012\u0004\u0012\u00020\u001c`\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ$\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\nj\b\u0012\u0004\u0012\u00020\u001c`\f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0015R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R.\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R.\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/model/data/SVideoAdDataManager;", "", "()V", "adService", "Lcom/seven/movie/commonservice/ad/service/ADBizService;", "getAdService", "()Lcom/seven/movie/commonservice/ad/service/ADBizService;", "adService$delegate", "Lkotlin/Lazy;", "pBootADsVideo", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonservice/ad/bean/PBootADs;", "Lkotlin/collections/ArrayList;", "getPBootADsVideo", "()Ljava/util/ArrayList;", "setPBootADsVideo", "(Ljava/util/ArrayList;)V", "pBootAdsText", "getPBootAdsText", "setPBootAdsText", "textAdPage", "", "getTextAdPage", "()I", "setTextAdPage", "(I)V", "videoAdPage", "getFirstVideoData", "Lcom/seven/movie/lvideo/mvp/model/data/MultiTypeData;", "datas", "", "Lcom/seven/movie/commonservice/content/bean/LVideoPage;", "getLVideoAdsVideoData", "", "getLVideoAdsVideoDatas", "getNoAdsVideoData", "getVideoData", "setVideoAdPage", "", "mVideoAdPage", "Companion", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes14.dex */
public final class SVideoAdDataManager {
    public static final Companion Companion = new Companion(null);
    @NotNull
    public static final String SHORT_VIDEO_AD_KEY = "SHORT_VIDEO_AD";
    @NotNull
    public static final String SHORT_VIDEO_TEXT_AD_KEY = "SHORT_VIDEO_TEXT_AD";
    @NotNull
    private final Lazy adService$delegate;
    private int textAdPage;
    private int videoAdPage;
    @Nullable
    private ArrayList<PBootADs> pBootAdsText = (ArrayList) getAdService().fetchADByKey(SHORT_VIDEO_TEXT_AD_KEY);
    @Nullable
    private ArrayList<PBootADs> pBootADsVideo = (ArrayList) getAdService().fetchADByKey(SHORT_VIDEO_AD_KEY);

    @NotNull
    public final ADBizService getAdService() {
        return (ADBizService) this.adService$delegate.getValue();
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/model/data/SVideoAdDataManager$Companion;", "", "()V", "SHORT_VIDEO_AD_KEY", "", "SHORT_VIDEO_TEXT_AD_KEY", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes14.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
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

    public SVideoAdDataManager() {
        Lazy lazy;
        lazy = LazyKt__LazyJVMKt.lazy(SVideoAdDataManager$adService$2.INSTANCE);
        this.adService$delegate = lazy;
    }

    @NotNull
    public final ArrayList<MultiTypeData> getVideoData(@NotNull List<? extends LVideoPage> datas) {
        PBootADs pBootADs;
        ArrayList<PBootADs> arrayList;
        Intrinsics.checkNotNullParameter(datas, "datas");
        ArrayList<MultiTypeData> arrayList2 = new ArrayList<>();
        double d = 3;
        double random = Math.random();
        double d2 = 4;
        Double.isNaN(d2);
        Double.isNaN(d);
        int i = (int) (d + (random * d2));
        Iterator<T> it2 = datas.iterator();
        while (true) {
            pBootADs = null;
            if (!it2.hasNext()) {
                break;
            }
            LVideoPage lVideoPage = (LVideoPage) it2.next();
            MultiTypeData multiTypeData = new MultiTypeData();
            ArrayList<PBootADs> arrayList3 = this.pBootAdsText;
            if (!(arrayList3 == null || arrayList3 == null || !(!arrayList3.isEmpty()))) {
                ArrayList<PBootADs> arrayList4 = this.pBootAdsText;
                if (arrayList4 != null) {
                    int i2 = this.textAdPage;
                    this.textAdPage = i2 + 1;
                    Intrinsics.checkNotNull(arrayList4);
                    pBootADs = arrayList4.get(i2 % arrayList4.size());
                }
                lVideoPage.setpBootADs(pBootADs);
            }
            multiTypeData.setPosterType(1);
            multiTypeData.setData(lVideoPage);
            arrayList2.add(multiTypeData);
        }
        if (datas.size() >= i && (arrayList = this.pBootADsVideo) != null && (arrayList == null || !arrayList.isEmpty())) {
            MultiTypeData multiTypeData2 = new MultiTypeData();
            multiTypeData2.setPosterType(3);
            ArrayList<PBootADs> arrayList5 = this.pBootADsVideo;
            if (arrayList5 != null) {
                int i3 = this.videoAdPage;
                this.videoAdPage = i3 + 1;
                Intrinsics.checkNotNull(arrayList5);
                pBootADs = arrayList5.get(i3 % arrayList5.size());
            }
            multiTypeData2.setData(pBootADs);
            arrayList2.add(i - 1, multiTypeData2);
        }
        return arrayList2;
    }

    @NotNull
    public final ArrayList<MultiTypeData> getFirstVideoData(@NotNull List<? extends LVideoPage> datas) {
        PBootADs pBootADs;
        Intrinsics.checkNotNullParameter(datas, "datas");
        ArrayList<MultiTypeData> arrayList = new ArrayList<>();
        for (LVideoPage lVideoPage : datas) {
            MultiTypeData multiTypeData = new MultiTypeData();
            ArrayList<PBootADs> arrayList2 = this.pBootAdsText;
            if (arrayList2 != null && arrayList2 != null && (!arrayList2.isEmpty()) && lVideoPage.getpBootADs() == null) {
                ArrayList<PBootADs> arrayList3 = this.pBootAdsText;
                if (arrayList3 != null) {
                    int i = this.textAdPage;
                    this.textAdPage = i + 1;
                    Intrinsics.checkNotNull(arrayList3);
                    pBootADs = arrayList3.get(i % arrayList3.size());
                } else {
                    pBootADs = null;
                }
                lVideoPage.setpBootADs(pBootADs);
                multiTypeData.setPosterType(1);
                multiTypeData.setData(lVideoPage);
            } else if (lVideoPage.getpBootADs() == null) {
                multiTypeData.setPosterType(1);
                multiTypeData.setData(lVideoPage);
            } else {
                multiTypeData.setPosterType(3);
                multiTypeData.setData(lVideoPage.getpBootADs());
                this.videoAdPage++;
            }
            arrayList.add(multiTypeData);
        }
        return arrayList;
    }

    @NotNull
    public final ArrayList<MultiTypeData> getNoAdsVideoData(@NotNull List<? extends LVideoPage> datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        ArrayList<MultiTypeData> arrayList = new ArrayList<>();
        for (LVideoPage lVideoPage : datas) {
            MultiTypeData multiTypeData = new MultiTypeData();
            multiTypeData.setPosterType(1);
            multiTypeData.setData(lVideoPage);
            arrayList.add(multiTypeData);
        }
        return arrayList;
    }

    @NotNull
    public final List<LVideoPage> getLVideoAdsVideoData(@NotNull List<LVideoPage> datas) {
        ArrayList<PBootADs> arrayList;
        PBootADs pBootADs;
        Intrinsics.checkNotNullParameter(datas, "datas");
        double d = 3;
        double random = Math.random();
        double d2 = 4;
        Double.isNaN(d2);
        Double.isNaN(d);
        int i = (int) (d + (random * d2));
        if (datas.size() >= i && (arrayList = this.pBootADsVideo) != null && (arrayList == null || !arrayList.isEmpty())) {
            LVideoPage lVideoPage = new LVideoPage();
            lVideoPage.setShowState(3);
            ArrayList<PBootADs> arrayList2 = this.pBootADsVideo;
            if (arrayList2 != null) {
                int i2 = this.videoAdPage;
                this.videoAdPage = i2 + 1;
                Intrinsics.checkNotNull(arrayList2);
                pBootADs = arrayList2.get(i2 % arrayList2.size());
            } else {
                pBootADs = null;
            }
            lVideoPage.setpBootADs(pBootADs);
            datas.add(i - 1, lVideoPage);
        }
        return datas;
    }

    @NotNull
    public final List<LVideoPage> getLVideoAdsVideoDatas(@NotNull List<? extends LVideoPage> datas) {
        ArrayList<PBootADs> arrayList;
        PBootADs pBootADs;
        Intrinsics.checkNotNullParameter(datas, "datas");
        ArrayList arrayList2 = new ArrayList();
        for (LVideoPage lVideoPage : datas) {
            arrayList2.add(lVideoPage);
        }
        double d = 3;
        double random = Math.random();
        double d2 = 4;
        Double.isNaN(d2);
        Double.isNaN(d);
        int i = (int) (d + (random * d2));
        if (datas.size() >= i && (arrayList = this.pBootADsVideo) != null && (arrayList == null || !arrayList.isEmpty())) {
            LVideoPage lVideoPage2 = new LVideoPage();
            lVideoPage2.setShowState(3);
            ArrayList<PBootADs> arrayList3 = this.pBootADsVideo;
            if (arrayList3 != null) {
                int i2 = this.videoAdPage;
                this.videoAdPage = i2 + 1;
                Intrinsics.checkNotNull(arrayList3);
                pBootADs = arrayList3.get(i2 % arrayList3.size());
            } else {
                pBootADs = null;
            }
            lVideoPage2.setpBootADs(pBootADs);
            arrayList2.add(i - 1, lVideoPage2);
        }
        return arrayList2;
    }

    public final void setVideoAdPage(int i) {
        this.videoAdPage = i;
    }
}
