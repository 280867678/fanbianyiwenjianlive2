package com.cxw.hv_lsj.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* renamed from: com.cxw.hv_lsj.bean.T */
/* loaded from: classes4.dex */
public final class C1005T {
    public final List<String> coverImg;

    /* renamed from: id */
    public final String f588id;
    public final boolean isAd;
    public final boolean isAttention;
    public final boolean isCurrentVideo;
    public final boolean isLike;
    public final boolean isOpenReward;
    public final boolean isSpecial;
    public final boolean isVideoSerial;
    public final String logo;
    public final String nickName;
    public final List<String> tagTitles;
    public final List<Integer> tags;
    public final String title;
    public final int userId;
    public final int videoId;
    public final int videoStatus;
    public final int videoType;
    public final String videoUrl;

    public C1005T(List<String> list, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str2, String str3, List<String> list2, List<Integer> list3, String str4, int i, int i2, int i3, int i4, String str5) {
        C1907tw.OooO0o0(list, "coverImg");
        C1907tw.OooO0o0(str, "id");
        C1907tw.OooO0o0(str2, "logo");
        C1907tw.OooO0o0(str3, "nickName");
        C1907tw.OooO0o0(list2, "tagTitles");
        C1907tw.OooO0o0(list3, "tags");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "videoUrl");
        this.coverImg = list;
        this.f588id = str;
        this.isAd = z;
        this.isAttention = z2;
        this.isCurrentVideo = z3;
        this.isLike = z4;
        this.isOpenReward = z5;
        this.isSpecial = z6;
        this.isVideoSerial = z7;
        this.logo = str2;
        this.nickName = str3;
        this.tagTitles = list2;
        this.tags = list3;
        this.title = str4;
        this.userId = i;
        this.videoId = i2;
        this.videoStatus = i3;
        this.videoType = i4;
        this.videoUrl = str5;
    }

    public final List<String> component1() {
        return this.coverImg;
    }

    public final String component10() {
        return this.logo;
    }

    public final String component11() {
        return this.nickName;
    }

    public final List<String> component12() {
        return this.tagTitles;
    }

    public final List<Integer> component13() {
        return this.tags;
    }

    public final String component14() {
        return this.title;
    }

    public final int component15() {
        return this.userId;
    }

    public final int component16() {
        return this.videoId;
    }

    public final int component17() {
        return this.videoStatus;
    }

    public final int component18() {
        return this.videoType;
    }

    public final String component19() {
        return this.videoUrl;
    }

    public final String component2() {
        return this.f588id;
    }

    public final boolean component3() {
        return this.isAd;
    }

    public final boolean component4() {
        return this.isAttention;
    }

    public final boolean component5() {
        return this.isCurrentVideo;
    }

    public final boolean component6() {
        return this.isLike;
    }

    public final boolean component7() {
        return this.isOpenReward;
    }

    public final boolean component8() {
        return this.isSpecial;
    }

    public final boolean component9() {
        return this.isVideoSerial;
    }

    public final C1005T copy(List<String> list, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str2, String str3, List<String> list2, List<Integer> list3, String str4, int i, int i2, int i3, int i4, String str5) {
        C1907tw.OooO0o0(list, "coverImg");
        C1907tw.OooO0o0(str, "id");
        C1907tw.OooO0o0(str2, "logo");
        C1907tw.OooO0o0(str3, "nickName");
        C1907tw.OooO0o0(list2, "tagTitles");
        C1907tw.OooO0o0(list3, "tags");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "videoUrl");
        return new C1005T(list, str, z, z2, z3, z4, z5, z6, z7, str2, str3, list2, list3, str4, i, i2, i3, i4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1005T)) {
            return false;
        }
        C1005T t = (C1005T) obj;
        return C1907tw.OooO00o(this.coverImg, t.coverImg) && C1907tw.OooO00o(this.f588id, t.f588id) && this.isAd == t.isAd && this.isAttention == t.isAttention && this.isCurrentVideo == t.isCurrentVideo && this.isLike == t.isLike && this.isOpenReward == t.isOpenReward && this.isSpecial == t.isSpecial && this.isVideoSerial == t.isVideoSerial && C1907tw.OooO00o(this.logo, t.logo) && C1907tw.OooO00o(this.nickName, t.nickName) && C1907tw.OooO00o(this.tagTitles, t.tagTitles) && C1907tw.OooO00o(this.tags, t.tags) && C1907tw.OooO00o(this.title, t.title) && this.userId == t.userId && this.videoId == t.videoId && this.videoStatus == t.videoStatus && this.videoType == t.videoType && C1907tw.OooO00o(this.videoUrl, t.videoUrl);
    }

    public final List<String> getCoverImg() {
        return this.coverImg;
    }

    public final String getId() {
        return this.f588id;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final List<String> getTagTitles() {
        return this.tagTitles;
    }

    public final List<Integer> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getUserId() {
        return this.userId;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public final int getVideoStatus() {
        return this.videoStatus;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        List<String> list = this.coverImg;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.f588id;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        boolean z = this.isAd;
        int i2 = 1;
        if (z) {
            z = true;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = (hashCode2 + i3) * 31;
        boolean z2 = this.isAttention;
        if (z2) {
            z2 = true;
        }
        int i6 = z2 ? 1 : 0;
        int i7 = z2 ? 1 : 0;
        int i8 = (i5 + i6) * 31;
        boolean z3 = this.isCurrentVideo;
        if (z3) {
            z3 = true;
        }
        int i9 = z3 ? 1 : 0;
        int i10 = z3 ? 1 : 0;
        int i11 = (i8 + i9) * 31;
        boolean z4 = this.isLike;
        if (z4) {
            z4 = true;
        }
        int i12 = z4 ? 1 : 0;
        int i13 = z4 ? 1 : 0;
        int i14 = (i11 + i12) * 31;
        boolean z5 = this.isOpenReward;
        if (z5) {
            z5 = true;
        }
        int i15 = z5 ? 1 : 0;
        int i16 = z5 ? 1 : 0;
        int i17 = (i14 + i15) * 31;
        boolean z6 = this.isSpecial;
        if (z6) {
            z6 = true;
        }
        int i18 = z6 ? 1 : 0;
        int i19 = z6 ? 1 : 0;
        int i20 = (i17 + i18) * 31;
        boolean z7 = this.isVideoSerial;
        if (!z7) {
            i2 = z7 ? 1 : 0;
        }
        int i21 = (i20 + i2) * 31;
        String str2 = this.logo;
        int hashCode3 = (i21 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.nickName;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<String> list2 = this.tagTitles;
        int hashCode5 = (hashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<Integer> list3 = this.tags;
        int hashCode6 = (hashCode5 + (list3 != null ? list3.hashCode() : 0)) * 31;
        String str4 = this.title;
        int hashCode7 = (((((((((hashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.userId) * 31) + this.videoId) * 31) + this.videoStatus) * 31) + this.videoType) * 31;
        String str5 = this.videoUrl;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode7 + i;
    }

    public final boolean isAd() {
        return this.isAd;
    }

    public final boolean isAttention() {
        return this.isAttention;
    }

    public final boolean isCurrentVideo() {
        return this.isCurrentVideo;
    }

    public final boolean isLike() {
        return this.isLike;
    }

    public final boolean isOpenReward() {
        return this.isOpenReward;
    }

    public final boolean isSpecial() {
        return this.isSpecial;
    }

    public final boolean isVideoSerial() {
        return this.isVideoSerial;
    }

    public String toString() {
        return "T(coverImg=" + this.coverImg + ", id=" + this.f588id + ", isAd=" + this.isAd + ", isAttention=" + this.isAttention + ", isCurrentVideo=" + this.isCurrentVideo + ", isLike=" + this.isLike + ", isOpenReward=" + this.isOpenReward + ", isSpecial=" + this.isSpecial + ", isVideoSerial=" + this.isVideoSerial + ", logo=" + this.logo + ", nickName=" + this.nickName + ", tagTitles=" + this.tagTitles + ", tags=" + this.tags + ", title=" + this.title + ", userId=" + this.userId + ", videoId=" + this.videoId + ", videoStatus=" + this.videoStatus + ", videoType=" + this.videoType + ", videoUrl=" + this.videoUrl + ")";
    }
}
