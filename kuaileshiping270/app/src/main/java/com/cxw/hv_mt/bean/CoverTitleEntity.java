package com.cxw.hv_mt.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class CoverTitleEntity {
    public final List<String> coverImg;

    /* renamed from: id */
    public final String f824id;
    public final String title;
    public final int videoId;
    public final String videoUrl;

    public CoverTitleEntity(String str, int i, String str2, String str3, List<String> list) {
        C1907tw.OooO0o0(str, "id");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "videoUrl");
        C1907tw.OooO0o0(list, "coverImg");
        this.f824id = str;
        this.videoId = i;
        this.title = str2;
        this.videoUrl = str3;
        this.coverImg = list;
    }

    public static /* synthetic */ CoverTitleEntity copy$default(CoverTitleEntity coverTitleEntity, String str, int i, String str2, String str3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = coverTitleEntity.f824id;
        }
        if ((i2 & 2) != 0) {
            i = coverTitleEntity.videoId;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            str2 = coverTitleEntity.title;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            str3 = coverTitleEntity.videoUrl;
        }
        String str5 = str3;
        List<String> list2 = list;
        if ((i2 & 16) != 0) {
            list2 = coverTitleEntity.coverImg;
        }
        return coverTitleEntity.copy(str, i3, str4, str5, list2);
    }

    public final String component1() {
        return this.f824id;
    }

    public final int component2() {
        return this.videoId;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.videoUrl;
    }

    public final List<String> component5() {
        return this.coverImg;
    }

    public final CoverTitleEntity copy(String str, int i, String str2, String str3, List<String> list) {
        C1907tw.OooO0o0(str, "id");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(str3, "videoUrl");
        C1907tw.OooO0o0(list, "coverImg");
        return new CoverTitleEntity(str, i, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverTitleEntity)) {
            return false;
        }
        CoverTitleEntity coverTitleEntity = (CoverTitleEntity) obj;
        return C1907tw.OooO00o(this.f824id, coverTitleEntity.f824id) && this.videoId == coverTitleEntity.videoId && C1907tw.OooO00o(this.title, coverTitleEntity.title) && C1907tw.OooO00o(this.videoUrl, coverTitleEntity.videoUrl) && C1907tw.OooO00o(this.coverImg, coverTitleEntity.coverImg);
    }

    public final List<String> getCoverImg() {
        return this.coverImg;
    }

    public final String getId() {
        return this.f824id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        String str = this.f824id;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.videoId) * 31;
        String str2 = this.title;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.videoUrl;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List<String> list = this.coverImg;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode3 + i;
    }

    public String toString() {
        return "CoverTitleEntity(id=" + this.f824id + ", videoId=" + this.videoId + ", title=" + this.title + ", videoUrl=" + this.videoUrl + ", coverImg=" + this.coverImg + ")";
    }
}
