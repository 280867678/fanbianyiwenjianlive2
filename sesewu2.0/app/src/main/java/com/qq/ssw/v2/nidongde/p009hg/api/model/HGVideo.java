package com.qq.ssw.v2.nidongde.p009hg.api.model;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HGVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hg.api.model.HGVideo */
/* loaded from: classes.dex */
public final class HGVideo {
    private final HGVideoAddress address;
    private final String cover;

    /* renamed from: id */
    private final int f2753id;
    private final String jCover;
    private final String jThumbnail;
    private final String mins;
    private final String movName;
    private final int movPackageId;
    private final String movScore;
    private final int playCnt;
    private final String thumbnail;
    private final int vipFlag;

    public HGVideo(int i, String str, String str2, String str3, String str4, int i2, String str5, int i3, HGVideoAddress hGVideoAddress, String str6, String str7, int i4) {
        C5964j.m2153e(str, "cover");
        C5964j.m2153e(str2, "jCover");
        C5964j.m2153e(str3, "thumbnail");
        C5964j.m2153e(str4, "jThumbnail");
        C5964j.m2153e(str5, "movName");
        C5964j.m2153e(hGVideoAddress, "address");
        C5964j.m2153e(str6, "mins");
        C5964j.m2153e(str7, "movScore");
        this.f2753id = i;
        this.cover = str;
        this.jCover = str2;
        this.thumbnail = str3;
        this.jThumbnail = str4;
        this.playCnt = i2;
        this.movName = str5;
        this.vipFlag = i3;
        this.address = hGVideoAddress;
        this.mins = str6;
        this.movScore = str7;
        this.movPackageId = i4;
    }

    public final int component1() {
        return this.f2753id;
    }

    public final String component10() {
        return this.mins;
    }

    public final String component11() {
        return this.movScore;
    }

    public final int component12() {
        return this.movPackageId;
    }

    public final String component2() {
        return this.cover;
    }

    public final String component3() {
        return this.jCover;
    }

    public final String component4() {
        return this.thumbnail;
    }

    public final String component5() {
        return this.jThumbnail;
    }

    public final int component6() {
        return this.playCnt;
    }

    public final String component7() {
        return this.movName;
    }

    public final int component8() {
        return this.vipFlag;
    }

    public final HGVideoAddress component9() {
        return this.address;
    }

    public final HGVideo copy(int i, String str, String str2, String str3, String str4, int i2, String str5, int i3, HGVideoAddress hGVideoAddress, String str6, String str7, int i4) {
        C5964j.m2153e(str, "cover");
        C5964j.m2153e(str2, "jCover");
        C5964j.m2153e(str3, "thumbnail");
        C5964j.m2153e(str4, "jThumbnail");
        C5964j.m2153e(str5, "movName");
        C5964j.m2153e(hGVideoAddress, "address");
        C5964j.m2153e(str6, "mins");
        C5964j.m2153e(str7, "movScore");
        return new HGVideo(i, str, str2, str3, str4, i2, str5, i3, hGVideoAddress, str6, str7, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGVideo)) {
            return false;
        }
        HGVideo hGVideo = (HGVideo) obj;
        return this.f2753id == hGVideo.f2753id && C5964j.m2157a(this.cover, hGVideo.cover) && C5964j.m2157a(this.jCover, hGVideo.jCover) && C5964j.m2157a(this.thumbnail, hGVideo.thumbnail) && C5964j.m2157a(this.jThumbnail, hGVideo.jThumbnail) && this.playCnt == hGVideo.playCnt && C5964j.m2157a(this.movName, hGVideo.movName) && this.vipFlag == hGVideo.vipFlag && C5964j.m2157a(this.address, hGVideo.address) && C5964j.m2157a(this.mins, hGVideo.mins) && C5964j.m2157a(this.movScore, hGVideo.movScore) && this.movPackageId == hGVideo.movPackageId;
    }

    public final HGVideoAddress getAddress() {
        return this.address;
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f2753id;
    }

    public final String getJCover() {
        return this.jCover;
    }

    public final String getJThumbnail() {
        return this.jThumbnail;
    }

    public final String getMins() {
        return this.mins;
    }

    public final String getMovName() {
        return this.movName;
    }

    public final int getMovPackageId() {
        return this.movPackageId;
    }

    public final String getMovScore() {
        return this.movScore;
    }

    public final int getPlayCnt() {
        return this.playCnt;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final int getVipFlag() {
        return this.vipFlag;
    }

    public int hashCode() {
        int b = outline.m3637b(this.vipFlag, outline.m3647S(this.movName, outline.m3637b(this.playCnt, outline.m3647S(this.jThumbnail, outline.m3647S(this.thumbnail, outline.m3647S(this.jCover, outline.m3647S(this.cover, Integer.hashCode(this.f2753id) * 31, 31), 31), 31), 31), 31), 31), 31);
        return Integer.hashCode(this.movPackageId) + outline.m3647S(this.movScore, outline.m3647S(this.mins, (this.address.hashCode() + b) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HGVideo(id=");
        T.append(this.f2753id);
        T.append(", cover=");
        T.append(this.cover);
        T.append(", jCover=");
        T.append(this.jCover);
        T.append(", thumbnail=");
        T.append(this.thumbnail);
        T.append(", jThumbnail=");
        T.append(this.jThumbnail);
        T.append(", playCnt=");
        T.append(this.playCnt);
        T.append(", movName=");
        T.append(this.movName);
        T.append(", vipFlag=");
        T.append(this.vipFlag);
        T.append(", address=");
        T.append(this.address);
        T.append(", mins=");
        T.append(this.mins);
        T.append(", movScore=");
        T.append(this.movScore);
        T.append(", movPackageId=");
        return outline.m3658H(T, this.movPackageId, ')');
    }
}
