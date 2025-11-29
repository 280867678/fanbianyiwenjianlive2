package com.cxw.hv_fulao2.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes4.dex */
public final class Video {
    public final String actor;
    public final String cover;

    /* renamed from: id */
    public final int f327id;
    public final String name;
    public final String thumb;
    public final int type;
    public final int upload_date;
    public final int video_duration;
    public final String video_id;
    public final String video_title;
    public final int video_type;
    public final int views;

    public Video(String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3, int i4, int i5, int i6) {
        C1907tw.OooO0o0(str, "video_id");
        C1907tw.OooO0o0(str2, "video_title");
        C1907tw.OooO0o0(str3, "actor");
        C1907tw.OooO0o0(str4, "cover");
        C1907tw.OooO0o0(str5, "thumb");
        C1907tw.OooO0o0(str6, "name");
        this.video_id = str;
        this.video_title = str2;
        this.actor = str3;
        this.cover = str4;
        this.thumb = str5;
        this.name = str6;
        this.video_duration = i;
        this.type = i2;
        this.upload_date = i3;
        this.video_type = i4;
        this.views = i5;
        this.f327id = i6;
    }

    public final String component1() {
        return this.video_id;
    }

    public final int component10() {
        return this.video_type;
    }

    public final int component11() {
        return this.views;
    }

    public final int component12() {
        return this.f327id;
    }

    public final String component2() {
        return this.video_title;
    }

    public final String component3() {
        return this.actor;
    }

    public final String component4() {
        return this.cover;
    }

    public final String component5() {
        return this.thumb;
    }

    public final String component6() {
        return this.name;
    }

    public final int component7() {
        return this.video_duration;
    }

    public final int component8() {
        return this.type;
    }

    public final int component9() {
        return this.upload_date;
    }

    public final Video copy(String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, int i3, int i4, int i5, int i6) {
        C1907tw.OooO0o0(str, "video_id");
        C1907tw.OooO0o0(str2, "video_title");
        C1907tw.OooO0o0(str3, "actor");
        C1907tw.OooO0o0(str4, "cover");
        C1907tw.OooO0o0(str5, "thumb");
        C1907tw.OooO0o0(str6, "name");
        return new Video(str, str2, str3, str4, str5, str6, i, i2, i3, i4, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Video)) {
            return false;
        }
        Video video = (Video) obj;
        return C1907tw.OooO00o(this.video_id, video.video_id) && C1907tw.OooO00o(this.video_title, video.video_title) && C1907tw.OooO00o(this.actor, video.actor) && C1907tw.OooO00o(this.cover, video.cover) && C1907tw.OooO00o(this.thumb, video.thumb) && C1907tw.OooO00o(this.name, video.name) && this.video_duration == video.video_duration && this.type == video.type && this.upload_date == video.upload_date && this.video_type == video.video_type && this.views == video.views && this.f327id == video.f327id;
    }

    public final String getActor() {
        return this.actor;
    }

    public final String getCover() {
        return this.cover;
    }

    public final int getId() {
        return this.f327id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUpload_date() {
        return this.upload_date;
    }

    public final int getVideo_duration() {
        return this.video_duration;
    }

    public final String getVideo_id() {
        return this.video_id;
    }

    public final String getVideo_title() {
        return this.video_title;
    }

    public final int getVideo_type() {
        return this.video_type;
    }

    public final int getViews() {
        return this.views;
    }

    public int hashCode() {
        String str = this.video_id;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.video_title;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.actor;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.cover;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.thumb;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.name;
        if (str6 != null) {
            i = str6.hashCode();
        }
        return ((((((((((((hashCode5 + i) * 31) + this.video_duration) * 31) + this.type) * 31) + this.upload_date) * 31) + this.video_type) * 31) + this.views) * 31) + this.f327id;
    }

    public String toString() {
        return "Video(video_id=" + this.video_id + ", video_title=" + this.video_title + ", actor=" + this.actor + ", cover=" + this.cover + ", thumb=" + this.thumb + ", name=" + this.name + ", video_duration=" + this.video_duration + ", type=" + this.type + ", upload_date=" + this.upload_date + ", video_type=" + this.video_type + ", views=" + this.views + ", id=" + this.f327id + ")";
    }
}
