package com.cxw.hv_zy.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes6.dex */
public final class Video {
    public final List<String> coverImg;

    /* renamed from: id */
    public final String f1138id;
    public final String title;
    public final int videoId;
    public final int videoType;
    public final String videoUrl;

    public Video(String str, int i, String str2, List<String> list, String str3, int i2) {
        C1907tw.OooO0o0(str, "id");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(list, "coverImg");
        C1907tw.OooO0o0(str3, "videoUrl");
        this.f1138id = str;
        this.videoId = i;
        this.title = str2;
        this.coverImg = list;
        this.videoUrl = str3;
        this.videoType = i2;
    }

    public static /* synthetic */ Video copy$default(Video video, String str, int i, String str2, List list, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = video.f1138id;
        }
        if ((i3 & 2) != 0) {
            i = video.videoId;
        }
        int i4 = i;
        if ((i3 & 4) != 0) {
            str2 = video.title;
        }
        String str4 = str2;
        List<String> list2 = list;
        if ((i3 & 8) != 0) {
            list2 = video.coverImg;
        }
        List list3 = list2;
        if ((i3 & 16) != 0) {
            str3 = video.videoUrl;
        }
        String str5 = str3;
        if ((i3 & 32) != 0) {
            i2 = video.videoType;
        }
        return video.copy(str, i4, str4, list3, str5, i2);
    }

    public final String component1() {
        return this.f1138id;
    }

    public final int component2() {
        return this.videoId;
    }

    public final String component3() {
        return this.title;
    }

    public final List<String> component4() {
        return this.coverImg;
    }

    public final String component5() {
        return this.videoUrl;
    }

    public final int component6() {
        return this.videoType;
    }

    public final Video copy(String str, int i, String str2, List<String> list, String str3, int i2) {
        C1907tw.OooO0o0(str, "id");
        C1907tw.OooO0o0(str2, "title");
        C1907tw.OooO0o0(list, "coverImg");
        C1907tw.OooO0o0(str3, "videoUrl");
        return new Video(str, i, str2, list, str3, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Video)) {
            return false;
        }
        Video video = (Video) obj;
        return C1907tw.OooO00o(this.f1138id, video.f1138id) && this.videoId == video.videoId && C1907tw.OooO00o(this.title, video.title) && C1907tw.OooO00o(this.coverImg, video.coverImg) && C1907tw.OooO00o(this.videoUrl, video.videoUrl) && this.videoType == video.videoType;
    }

    public final List<String> getCoverImg() {
        return this.coverImg;
    }

    public final String getId() {
        return this.f1138id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVideoId() {
        return this.videoId;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        String str = this.f1138id;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.videoId) * 31;
        String str2 = this.title;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<String> list = this.coverImg;
        int hashCode3 = (hashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        String str3 = this.videoUrl;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return ((hashCode3 + i) * 31) + this.videoType;
    }

    public String toString() {
        return "Video(id=" + this.f1138id + ", videoId=" + this.videoId + ", title=" + this.title + ", coverImg=" + this.coverImg + ", videoUrl=" + this.videoUrl + ", videoType=" + this.videoType + ")";
    }
}
