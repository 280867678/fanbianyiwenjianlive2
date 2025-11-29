package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TJJHomeContentResponse.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJHomeContentModel */
/* loaded from: classes2.dex */
public final class TJJHomeContentModel {
    @Nullable
    public final List<AVFVideo> slideVideoList;
    @Nullable
    public final List<AVFVideo> squareVideoList;
    public final int stationId;
    @NotNull
    public final String stationName;
    public final int type;
    @Nullable
    public final List<TJJZhuanTi> videoChoiceList;
    @Nullable
    public final List<AVFVideo> videoList;

    public TJJHomeContentModel(int i, @NotNull String stationName, int i2, @Nullable List<TJJZhuanTi> list, @Nullable List<AVFVideo> list2, @Nullable List<AVFVideo> list3, @Nullable List<AVFVideo> list4) {
        Intrinsics.m3923c(stationName, "stationName");
        this.stationId = i;
        this.stationName = stationName;
        this.type = i2;
        this.videoChoiceList = list;
        this.squareVideoList = list2;
        this.slideVideoList = list3;
        this.videoList = list4;
    }

    public static /* synthetic */ TJJHomeContentModel copy$default(TJJHomeContentModel tJJHomeContentModel, int i, String str, int i2, List list, List list2, List list3, List list4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = tJJHomeContentModel.stationId;
        }
        if ((i3 & 2) != 0) {
            str = tJJHomeContentModel.stationName;
        }
        String str2 = str;
        if ((i3 & 4) != 0) {
            i2 = tJJHomeContentModel.type;
        }
        int i4 = i2;
        List<TJJZhuanTi> list5 = list;
        if ((i3 & 8) != 0) {
            list5 = tJJHomeContentModel.videoChoiceList;
        }
        List list6 = list5;
        List<AVFVideo> list7 = list2;
        if ((i3 & 16) != 0) {
            list7 = tJJHomeContentModel.squareVideoList;
        }
        List list8 = list7;
        List<AVFVideo> list9 = list3;
        if ((i3 & 32) != 0) {
            list9 = tJJHomeContentModel.slideVideoList;
        }
        List list10 = list9;
        List<AVFVideo> list11 = list4;
        if ((i3 & 64) != 0) {
            list11 = tJJHomeContentModel.videoList;
        }
        return tJJHomeContentModel.copy(i, str2, i4, list6, list8, list10, list11);
    }

    public final int component1() {
        return this.stationId;
    }

    @NotNull
    public final String component2() {
        return this.stationName;
    }

    public final int component3() {
        return this.type;
    }

    @Nullable
    public final List<TJJZhuanTi> component4() {
        return this.videoChoiceList;
    }

    @Nullable
    public final List<AVFVideo> component5() {
        return this.squareVideoList;
    }

    @Nullable
    public final List<AVFVideo> component6() {
        return this.slideVideoList;
    }

    @Nullable
    public final List<AVFVideo> component7() {
        return this.videoList;
    }

    @NotNull
    public final TJJHomeContentModel copy(int i, @NotNull String stationName, int i2, @Nullable List<TJJZhuanTi> list, @Nullable List<AVFVideo> list2, @Nullable List<AVFVideo> list3, @Nullable List<AVFVideo> list4) {
        Intrinsics.m3923c(stationName, "stationName");
        return new TJJHomeContentModel(i, stationName, i2, list, list2, list3, list4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TJJHomeContentModel)) {
            return false;
        }
        TJJHomeContentModel tJJHomeContentModel = (TJJHomeContentModel) obj;
        return this.stationId == tJJHomeContentModel.stationId && Intrinsics.m3933a((Object) this.stationName, (Object) tJJHomeContentModel.stationName) && this.type == tJJHomeContentModel.type && Intrinsics.m3933a(this.videoChoiceList, tJJHomeContentModel.videoChoiceList) && Intrinsics.m3933a(this.squareVideoList, tJJHomeContentModel.squareVideoList) && Intrinsics.m3933a(this.slideVideoList, tJJHomeContentModel.slideVideoList) && Intrinsics.m3933a(this.videoList, tJJHomeContentModel.videoList);
    }

    @Nullable
    public final List<AVFVideo> getSlideVideoList() {
        return this.slideVideoList;
    }

    @Nullable
    public final List<AVFVideo> getSquareVideoList() {
        return this.squareVideoList;
    }

    public final int getStationId() {
        return this.stationId;
    }

    @NotNull
    public final String getStationName() {
        return this.stationName;
    }

    public final int getType() {
        return this.type;
    }

    @Nullable
    public final List<TJJZhuanTi> getVideoChoiceList() {
        return this.videoChoiceList;
    }

    @Nullable
    public final List<AVFVideo> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.stationId).hashCode();
        hashCode2 = Integer.valueOf(this.type).hashCode();
        int hashCode3 = ((((hashCode * 31) + this.stationName.hashCode()) * 31) + hashCode2) * 31;
        List<TJJZhuanTi> list = this.videoChoiceList;
        int i = 0;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<AVFVideo> list2 = this.squareVideoList;
        int hashCode5 = (hashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AVFVideo> list3 = this.slideVideoList;
        int hashCode6 = (hashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<AVFVideo> list4 = this.videoList;
        if (list4 != null) {
            i = list4.hashCode();
        }
        return hashCode6 + i;
    }

    @NotNull
    public String toString() {
        return "TJJHomeContentModel(stationId=" + this.stationId + ", stationName=" + this.stationName + ", type=" + this.type + ", videoChoiceList=" + this.videoChoiceList + ", squareVideoList=" + this.squareVideoList + ", slideVideoList=" + this.slideVideoList + ", videoList=" + this.videoList + ')';
    }
}
