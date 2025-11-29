package com.cxw.hv_mt.bean;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1766py;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0O0O;

/* loaded from: classes5.dex */
public final class OriginalSection implements oOO0O0O {
    public int contentId;
    public String contentName;
    public String coverImg;
    public String headImg;
    public String info;
    public String title;
    public int videoId;

    public OriginalSection() {
        this(0, null, null, null, 0, null, null, 127, null);
    }

    public OriginalSection(int i, String str, String str2, String str3, int i2, String str4, String str5) {
        C1907tw.OooO0o0(str, "contentName");
        C1907tw.OooO0o0(str2, "headImg");
        C1907tw.OooO0o0(str3, "info");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "coverImg");
        this.contentId = i;
        this.contentName = str;
        this.headImg = str2;
        this.info = str3;
        this.videoId = i2;
        this.title = str4;
        this.coverImg = str5;
    }

    public static /* synthetic */ OriginalSection copy$default(OriginalSection originalSection, int i, String str, String str2, String str3, int i2, String str4, String str5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = originalSection.contentId;
        }
        if ((i3 & 2) != 0) {
            str = originalSection.contentName;
        }
        String str6 = str;
        if ((i3 & 4) != 0) {
            str2 = originalSection.headImg;
        }
        String str7 = str2;
        if ((i3 & 8) != 0) {
            str3 = originalSection.info;
        }
        String str8 = str3;
        if ((i3 & 16) != 0) {
            i2 = originalSection.videoId;
        }
        int i4 = i2;
        if ((i3 & 32) != 0) {
            str4 = originalSection.title;
        }
        String str9 = str4;
        if ((i3 & 64) != 0) {
            str5 = originalSection.coverImg;
        }
        return originalSection.copy(i, str6, str7, str8, i4, str9, str5);
    }

    public final int component1() {
        return this.contentId;
    }

    public final String component2() {
        return this.contentName;
    }

    public final String component3() {
        return this.headImg;
    }

    public final String component4() {
        return this.info;
    }

    public final int component5() {
        return this.videoId;
    }

    public final String component6() {
        return this.title;
    }

    public final String component7() {
        return this.coverImg;
    }

    public final OriginalSection copy(int i, String str, String str2, String str3, int i2, String str4, String str5) {
        C1907tw.OooO0o0(str, "contentName");
        C1907tw.OooO0o0(str2, "headImg");
        C1907tw.OooO0o0(str3, "info");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "coverImg");
        return new OriginalSection(i, str, str2, str3, i2, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OriginalSection)) {
            return false;
        }
        OriginalSection originalSection = (OriginalSection) obj;
        return this.contentId == originalSection.contentId && C1907tw.OooO00o(this.contentName, originalSection.contentName) && C1907tw.OooO00o(this.headImg, originalSection.headImg) && C1907tw.OooO00o(this.info, originalSection.info) && this.videoId == originalSection.videoId && C1907tw.OooO00o(this.title, originalSection.title) && C1907tw.OooO00o(this.coverImg, originalSection.coverImg);
    }

    public final int getContentId() {
        return this.contentId;
    }

    public final String getContentName() {
        return this.contentName;
    }

    public final String getCoverImg() {
        return this.coverImg;
    }

    public final String getHeadImg() {
        return this.headImg;
    }

    public final String getInfo() {
        return this.info;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O0
    public int getItemType() {
        return oOO0O0O.OooO0O0.OooO00o(this);
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int i = this.contentId * 31;
        String str = this.contentName;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.headImg;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.info;
        int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.videoId) * 31;
        String str4 = this.title;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.coverImg;
        if (str5 != null) {
            i2 = str5.hashCode();
        }
        return hashCode4 + i2;
    }

    @Override // com.google.android.exoplayer2.util.oOO0O0O
    public boolean isHeader() {
        return !C1766py.OooOO0o(this.contentName);
    }

    public final void setContentId(int i) {
        this.contentId = i;
    }

    public final void setContentName(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.contentName = str;
    }

    public final void setCoverImg(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.coverImg = str;
    }

    public final void setHeadImg(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.headImg = str;
    }

    public final void setInfo(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.info = str;
    }

    public final void setTitle(String str) {
        C1907tw.OooO0o0(str, "<set-?>");
        this.title = str;
    }

    public final void setVideoId(int i) {
        this.videoId = i;
    }

    public String toString() {
        return "OriginalSection(contentId=" + this.contentId + ", contentName=" + this.contentName + ", headImg=" + this.headImg + ", info=" + this.info + ", videoId=" + this.videoId + ", title=" + this.title + ", coverImg=" + this.coverImg + ")";
    }

    public /* synthetic */ OriginalSection(int i, String str, String str2, String str3, int i2, String str4, String str5, int i3, C1728ow owVar) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3, (i3 & 16) == 0 ? i2 : 0, (i3 & 32) != 0 ? "" : str4, (i3 & 64) != 0 ? "" : str5);
    }
}
