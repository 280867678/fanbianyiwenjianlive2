package com.hex.wanshiwu.v2.nidongde.avfan.api.model.response;

import com.hex.wanshiwu.v2.config.AppConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TJJZhuanTi.kt */
/* renamed from: com.hex.wanshiwu.v2.nidongde.avfan.api.model.response.TJJZhuanTi */
/* loaded from: classes2.dex */
public final class TJJZhuanTi {
    public final int choiceId;
    @NotNull
    public final String choiceTitle;
    @NotNull
    public final String stationImg;
    public final int videoNum;

    public TJJZhuanTi(int i, @NotNull String choiceTitle, @NotNull String stationImg, int i2) {
        Intrinsics.m3923c(choiceTitle, "choiceTitle");
        Intrinsics.m3923c(stationImg, "stationImg");
        this.choiceId = i;
        this.choiceTitle = choiceTitle;
        this.stationImg = stationImg;
        this.videoNum = i2;
    }

    public static /* synthetic */ TJJZhuanTi copy$default(TJJZhuanTi tJJZhuanTi, int i, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = tJJZhuanTi.choiceId;
        }
        if ((i3 & 2) != 0) {
            str = tJJZhuanTi.choiceTitle;
        }
        if ((i3 & 4) != 0) {
            str2 = tJJZhuanTi.stationImg;
        }
        if ((i3 & 8) != 0) {
            i2 = tJJZhuanTi.videoNum;
        }
        return tJJZhuanTi.copy(i, str, str2, i2);
    }

    public final int component1() {
        return this.choiceId;
    }

    @NotNull
    public final String component2() {
        return this.choiceTitle;
    }

    @NotNull
    public final String component3() {
        return this.stationImg;
    }

    public final int component4() {
        return this.videoNum;
    }

    @NotNull
    public final TJJZhuanTi copy(int i, @NotNull String choiceTitle, @NotNull String stationImg, int i2) {
        Intrinsics.m3923c(choiceTitle, "choiceTitle");
        Intrinsics.m3923c(stationImg, "stationImg");
        return new TJJZhuanTi(i, choiceTitle, stationImg, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TJJZhuanTi)) {
            return false;
        }
        TJJZhuanTi tJJZhuanTi = (TJJZhuanTi) obj;
        return this.choiceId == tJJZhuanTi.choiceId && Intrinsics.m3933a((Object) this.choiceTitle, (Object) tJJZhuanTi.choiceTitle) && Intrinsics.m3933a((Object) this.stationImg, (Object) tJJZhuanTi.stationImg) && this.videoNum == tJJZhuanTi.videoNum;
    }

    public final int getChoiceId() {
        return this.choiceId;
    }

    @NotNull
    public final String getChoiceTitle() {
        return this.choiceTitle;
    }

    @NotNull
    public final String getCoverImgUrl() {
        return "LSJ_IMG:" + ((Object) AppConst.AVFConfig.f28758f) + '/' + this.stationImg;
    }

    @NotNull
    public final String getStationImg() {
        return this.stationImg;
    }

    public final int getVideoNum() {
        return this.videoNum;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        hashCode = Integer.valueOf(this.choiceId).hashCode();
        hashCode2 = Integer.valueOf(this.videoNum).hashCode();
        return (((((hashCode * 31) + this.choiceTitle.hashCode()) * 31) + this.stationImg.hashCode()) * 31) + hashCode2;
    }

    @NotNull
    public String toString() {
        return "TJJZhuanTi(choiceId=" + this.choiceId + ", choiceTitle=" + this.choiceTitle + ", stationImg=" + this.stationImg + ", videoNum=" + this.videoNum + ')';
    }
}
