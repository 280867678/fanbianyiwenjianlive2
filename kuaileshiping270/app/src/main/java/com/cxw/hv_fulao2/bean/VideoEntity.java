package com.cxw.hv_fulao2.bean;

import com.google.android.exoplayer2.util.C1907tw;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes4.dex */
public final class VideoEntity {
    public final List<String> actor;
    public final String cover;
    public final String cover_url;
    public final int is_vip;
    public final int open_date;
    public final int release_date;
    public final int status;
    public final String thumb;
    public final int total_like;
    public final int type;
    public final int upload_date;
    public final List<String> video_category;
    public final String video_description;
    public final int video_duration;
    public final String video_id;
    public final boolean video_like;
    public final String video_number;
    public final String video_publisher;
    public final List<String> video_tags;
    public final String video_title;
    public final VideoUrls video_urls;

    /* loaded from: classes4.dex */
    public static final class VideoUrls {
        public final String intro;
        @SerializedName("240")
        public final String p240;
        @SerializedName("480")
        public final String p480;

        public VideoUrls(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "p240");
            C1907tw.OooO0o0(str2, "p480");
            C1907tw.OooO0o0(str3, "intro");
            this.p240 = str;
            this.p480 = str2;
            this.intro = str3;
        }

        public static /* synthetic */ VideoUrls copy$default(VideoUrls videoUrls, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = videoUrls.p240;
            }
            if ((i & 2) != 0) {
                str2 = videoUrls.p480;
            }
            if ((i & 4) != 0) {
                str3 = videoUrls.intro;
            }
            return videoUrls.copy(str, str2, str3);
        }

        public final String component1() {
            return this.p240;
        }

        public final String component2() {
            return this.p480;
        }

        public final String component3() {
            return this.intro;
        }

        public final VideoUrls copy(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "p240");
            C1907tw.OooO0o0(str2, "p480");
            C1907tw.OooO0o0(str3, "intro");
            return new VideoUrls(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideoUrls)) {
                return false;
            }
            VideoUrls videoUrls = (VideoUrls) obj;
            return C1907tw.OooO00o(this.p240, videoUrls.p240) && C1907tw.OooO00o(this.p480, videoUrls.p480) && C1907tw.OooO00o(this.intro, videoUrls.intro);
        }

        public final String getIntro() {
            return this.intro;
        }

        public final String getP240() {
            return this.p240;
        }

        public final String getP480() {
            return this.p480;
        }

        public int hashCode() {
            String str = this.p240;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.p480;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.intro;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "VideoUrls(p240=" + this.p240 + ", p480=" + this.p480 + ", intro=" + this.intro + ")";
        }
    }

    public VideoEntity(List<String> list, String str, String str2, int i, int i2, int i3, int i4, String str3, int i5, int i6, int i7, List<String> list2, String str4, int i8, String str5, boolean z, String str6, String str7, List<String> list3, String str8, VideoUrls videoUrls) {
        C1907tw.OooO0o0(list, "actor");
        C1907tw.OooO0o0(str, "cover");
        C1907tw.OooO0o0(str2, "cover_url");
        C1907tw.OooO0o0(str3, "thumb");
        C1907tw.OooO0o0(list2, "video_category");
        C1907tw.OooO0o0(str4, "video_description");
        C1907tw.OooO0o0(str5, "video_id");
        C1907tw.OooO0o0(str6, "video_number");
        C1907tw.OooO0o0(str7, "video_publisher");
        C1907tw.OooO0o0(list3, "video_tags");
        C1907tw.OooO0o0(str8, "video_title");
        C1907tw.OooO0o0(videoUrls, "video_urls");
        this.actor = list;
        this.cover = str;
        this.cover_url = str2;
        this.is_vip = i;
        this.open_date = i2;
        this.release_date = i3;
        this.status = i4;
        this.thumb = str3;
        this.total_like = i5;
        this.type = i6;
        this.upload_date = i7;
        this.video_category = list2;
        this.video_description = str4;
        this.video_duration = i8;
        this.video_id = str5;
        this.video_like = z;
        this.video_number = str6;
        this.video_publisher = str7;
        this.video_tags = list3;
        this.video_title = str8;
        this.video_urls = videoUrls;
    }

    public final List<String> component1() {
        return this.actor;
    }

    public final int component10() {
        return this.type;
    }

    public final int component11() {
        return this.upload_date;
    }

    public final List<String> component12() {
        return this.video_category;
    }

    public final String component13() {
        return this.video_description;
    }

    public final int component14() {
        return this.video_duration;
    }

    public final String component15() {
        return this.video_id;
    }

    public final boolean component16() {
        return this.video_like;
    }

    public final String component17() {
        return this.video_number;
    }

    public final String component18() {
        return this.video_publisher;
    }

    public final List<String> component19() {
        return this.video_tags;
    }

    public final String component2() {
        return this.cover;
    }

    public final String component20() {
        return this.video_title;
    }

    public final VideoUrls component21() {
        return this.video_urls;
    }

    public final String component3() {
        return this.cover_url;
    }

    public final int component4() {
        return this.is_vip;
    }

    public final int component5() {
        return this.open_date;
    }

    public final int component6() {
        return this.release_date;
    }

    public final int component7() {
        return this.status;
    }

    public final String component8() {
        return this.thumb;
    }

    public final int component9() {
        return this.total_like;
    }

    public final VideoEntity copy(List<String> list, String str, String str2, int i, int i2, int i3, int i4, String str3, int i5, int i6, int i7, List<String> list2, String str4, int i8, String str5, boolean z, String str6, String str7, List<String> list3, String str8, VideoUrls videoUrls) {
        C1907tw.OooO0o0(list, "actor");
        C1907tw.OooO0o0(str, "cover");
        C1907tw.OooO0o0(str2, "cover_url");
        C1907tw.OooO0o0(str3, "thumb");
        C1907tw.OooO0o0(list2, "video_category");
        C1907tw.OooO0o0(str4, "video_description");
        C1907tw.OooO0o0(str5, "video_id");
        C1907tw.OooO0o0(str6, "video_number");
        C1907tw.OooO0o0(str7, "video_publisher");
        C1907tw.OooO0o0(list3, "video_tags");
        C1907tw.OooO0o0(str8, "video_title");
        C1907tw.OooO0o0(videoUrls, "video_urls");
        return new VideoEntity(list, str, str2, i, i2, i3, i4, str3, i5, i6, i7, list2, str4, i8, str5, z, str6, str7, list3, str8, videoUrls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoEntity)) {
            return false;
        }
        VideoEntity videoEntity = (VideoEntity) obj;
        return C1907tw.OooO00o(this.actor, videoEntity.actor) && C1907tw.OooO00o(this.cover, videoEntity.cover) && C1907tw.OooO00o(this.cover_url, videoEntity.cover_url) && this.is_vip == videoEntity.is_vip && this.open_date == videoEntity.open_date && this.release_date == videoEntity.release_date && this.status == videoEntity.status && C1907tw.OooO00o(this.thumb, videoEntity.thumb) && this.total_like == videoEntity.total_like && this.type == videoEntity.type && this.upload_date == videoEntity.upload_date && C1907tw.OooO00o(this.video_category, videoEntity.video_category) && C1907tw.OooO00o(this.video_description, videoEntity.video_description) && this.video_duration == videoEntity.video_duration && C1907tw.OooO00o(this.video_id, videoEntity.video_id) && this.video_like == videoEntity.video_like && C1907tw.OooO00o(this.video_number, videoEntity.video_number) && C1907tw.OooO00o(this.video_publisher, videoEntity.video_publisher) && C1907tw.OooO00o(this.video_tags, videoEntity.video_tags) && C1907tw.OooO00o(this.video_title, videoEntity.video_title) && C1907tw.OooO00o(this.video_urls, videoEntity.video_urls);
    }

    public final List<String> getActor() {
        return this.actor;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getCover_url() {
        return this.cover_url;
    }

    public final int getOpen_date() {
        return this.open_date;
    }

    public final int getRelease_date() {
        return this.release_date;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getThumb() {
        return this.thumb;
    }

    public final int getTotal_like() {
        return this.total_like;
    }

    public final int getType() {
        return this.type;
    }

    public final int getUpload_date() {
        return this.upload_date;
    }

    public final List<String> getVideo_category() {
        return this.video_category;
    }

    public final String getVideo_description() {
        return this.video_description;
    }

    public final int getVideo_duration() {
        return this.video_duration;
    }

    public final String getVideo_id() {
        return this.video_id;
    }

    public final boolean getVideo_like() {
        return this.video_like;
    }

    public final String getVideo_number() {
        return this.video_number;
    }

    public final String getVideo_publisher() {
        return this.video_publisher;
    }

    public final List<String> getVideo_tags() {
        return this.video_tags;
    }

    public final String getVideo_title() {
        return this.video_title;
    }

    public final VideoUrls getVideo_urls() {
        return this.video_urls;
    }

    public int hashCode() {
        List<String> list = this.actor;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        String str = this.cover;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.cover_url;
        int hashCode3 = (((((((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.is_vip) * 31) + this.open_date) * 31) + this.release_date) * 31) + this.status) * 31;
        String str3 = this.thumb;
        int hashCode4 = (((((((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.total_like) * 31) + this.type) * 31) + this.upload_date) * 31;
        List<String> list2 = this.video_category;
        int hashCode5 = (hashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str4 = this.video_description;
        int hashCode6 = (((hashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.video_duration) * 31;
        String str5 = this.video_id;
        int hashCode7 = (hashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        boolean z = this.video_like;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = (hashCode7 + i2) * 31;
        String str6 = this.video_number;
        int hashCode8 = (i4 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.video_publisher;
        int hashCode9 = (hashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
        List<String> list3 = this.video_tags;
        int hashCode10 = (hashCode9 + (list3 != null ? list3.hashCode() : 0)) * 31;
        String str8 = this.video_title;
        int hashCode11 = (hashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31;
        VideoUrls videoUrls = this.video_urls;
        if (videoUrls != null) {
            i = videoUrls.hashCode();
        }
        return hashCode11 + i;
    }

    public final int is_vip() {
        return this.is_vip;
    }

    public String toString() {
        return "VideoEntity(actor=" + this.actor + ", cover=" + this.cover + ", cover_url=" + this.cover_url + ", is_vip=" + this.is_vip + ", open_date=" + this.open_date + ", release_date=" + this.release_date + ", status=" + this.status + ", thumb=" + this.thumb + ", total_like=" + this.total_like + ", type=" + this.type + ", upload_date=" + this.upload_date + ", video_category=" + this.video_category + ", video_description=" + this.video_description + ", video_duration=" + this.video_duration + ", video_id=" + this.video_id + ", video_like=" + this.video_like + ", video_number=" + this.video_number + ", video_publisher=" + this.video_publisher + ", video_tags=" + this.video_tags + ", video_title=" + this.video_title + ", video_urls=" + this.video_urls + ")";
    }
}
