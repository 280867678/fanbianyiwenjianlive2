package com.qq.ssw.v2.nidongde.avfan.api.model.response;

import tencent.p127dc.AppConst;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: TJJZhuanTi.kt */
/* renamed from: com.qq.ssw.v2.nidongde.avfan.api.model.response.TJJZhuanTi */
/* loaded from: classes.dex */
public final class TJJZhuanTi {
    private final int choiceId;
    private final String choiceTitle;
    private final String stationImg;
    private final int videoNum;

    public TJJZhuanTi(int i, String str, String str2, int i2) {
        C5964j.m2153e(str, "choiceTitle");
        C5964j.m2153e(str2, "stationImg");
        this.choiceId = i;
        this.choiceTitle = str;
        this.stationImg = str2;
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

    public final String component2() {
        return this.choiceTitle;
    }

    public final String component3() {
        return this.stationImg;
    }

    public final int component4() {
        return this.videoNum;
    }

    public final TJJZhuanTi copy(int i, String str, String str2, int i2) {
        C5964j.m2153e(str, "choiceTitle");
        C5964j.m2153e(str2, "stationImg");
        return new TJJZhuanTi(i, str, str2, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TJJZhuanTi)) {
            return false;
        }
        TJJZhuanTi tJJZhuanTi = (TJJZhuanTi) obj;
        return this.choiceId == tJJZhuanTi.choiceId && C5964j.m2157a(this.choiceTitle, tJJZhuanTi.choiceTitle) && C5964j.m2157a(this.stationImg, tJJZhuanTi.stationImg) && this.videoNum == tJJZhuanTi.videoNum;
    }

    public final int getChoiceId() {
        return this.choiceId;
    }

    public final String getChoiceTitle() {
        return this.choiceTitle;
    }

    public final String getCoverImgUrl() {
        StringBuilder T = outline.m3646T("LSJ_IMG:");
        T.append((Object) AppConst.f7506f);
        T.append('/');
        T.append(this.stationImg);
        return T.toString();
    }

    public final String getStationImg() {
        return this.stationImg;
    }

    public final int getVideoNum() {
        return this.videoNum;
    }

    public int hashCode() {
        return Integer.hashCode(this.videoNum) + outline.m3647S(this.stationImg, outline.m3647S(this.choiceTitle, Integer.hashCode(this.choiceId) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("TJJZhuanTi(choiceId=");
        T.append(this.choiceId);
        T.append(", choiceTitle=");
        T.append(this.choiceTitle);
        T.append(", stationImg=");
        T.append(this.stationImg);
        T.append(", videoNum=");
        return outline.m3658H(T, this.videoNum, ')');
    }
}
