package com.cxw.hv_bl.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes3.dex */
public final class ActorVideosEntity {
    public final int actress;
    public final String artist;
    public final String birthday;
    public final String country;
    public final String created_at;
    public final String cup;
    public final String desc;
    public final int height;

    /* renamed from: id */
    public final int f217id;
    public final String image;
    public final Imagebase64 imagebase64;
    public final int isHot;
    public final String letter;
    public final String measurement;
    public final List<Video> videoList;

    /* loaded from: classes3.dex */
    public static final class Imagebase64 {
        public final String type;
        public final String url;

        public Imagebase64(String str, String str2) {
            C1907tw.OooO0o0(str, "type");
            C1907tw.OooO0o0(str2, "url");
            this.type = str;
            this.url = str2;
        }

        public static /* synthetic */ Imagebase64 copy$default(Imagebase64 imagebase64, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = imagebase64.type;
            }
            if ((i & 2) != 0) {
                str2 = imagebase64.url;
            }
            return imagebase64.copy(str, str2);
        }

        public final String component1() {
            return this.type;
        }

        public final String component2() {
            return this.url;
        }

        public final Imagebase64 copy(String str, String str2) {
            C1907tw.OooO0o0(str, "type");
            C1907tw.OooO0o0(str2, "url");
            return new Imagebase64(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Imagebase64)) {
                return false;
            }
            Imagebase64 imagebase64 = (Imagebase64) obj;
            return C1907tw.OooO00o(this.type, imagebase64.type) && C1907tw.OooO00o(this.url, imagebase64.url);
        }

        public final String getType() {
            return this.type;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.type;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.url;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }

        public String toString() {
            return "Imagebase64(type=" + this.type + ", url=" + this.url + ")";
        }
    }

    /* loaded from: classes3.dex */
    public static final class Video {
        public final String artist;
        public final int barrage;
        public final Object code;
        public final int comments;
        public final Coverbase64 coverbase64;
        public final String created_at;
        public final String desc;
        public final int downloads;

        /* renamed from: id */
        public final int f218id;
        public final String image;
        public final int is_recommend;
        public final String operator;
        public final String short_video_path;
        public final int sort;
        public final int status;
        public final int sync_status;
        public final String tag;
        public final String title;
        public final int ts_time;
        public final String updated_at;
        public final String url;
        public final String uuid;
        public final int views;
        public final int vip_only;
        public final int zans;

        /* loaded from: classes3.dex */
        public static final class Coverbase64 {
            public final String type;
            public final String url;

            public Coverbase64(String str, String str2) {
                C1907tw.OooO0o0(str, "type");
                C1907tw.OooO0o0(str2, "url");
                this.type = str;
                this.url = str2;
            }

            public static /* synthetic */ Coverbase64 copy$default(Coverbase64 coverbase64, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = coverbase64.type;
                }
                if ((i & 2) != 0) {
                    str2 = coverbase64.url;
                }
                return coverbase64.copy(str, str2);
            }

            public final String component1() {
                return this.type;
            }

            public final String component2() {
                return this.url;
            }

            public final Coverbase64 copy(String str, String str2) {
                C1907tw.OooO0o0(str, "type");
                C1907tw.OooO0o0(str2, "url");
                return new Coverbase64(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Coverbase64)) {
                    return false;
                }
                Coverbase64 coverbase64 = (Coverbase64) obj;
                return C1907tw.OooO00o(this.type, coverbase64.type) && C1907tw.OooO00o(this.url, coverbase64.url);
            }

            public final String getType() {
                return this.type;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                String str = this.type;
                int i = 0;
                int hashCode = (str != null ? str.hashCode() : 0) * 31;
                String str2 = this.url;
                if (str2 != null) {
                    i = str2.hashCode();
                }
                return hashCode + i;
            }

            public String toString() {
                return "Coverbase64(type=" + this.type + ", url=" + this.url + ")";
            }
        }

        public Video(String str, int i, Object obj, int i2, Coverbase64 coverbase64, String str2, String str3, int i3, int i4, String str4, int i5, String str5, String str6, int i6, int i7, int i8, String str7, String str8, int i9, String str9, String str10, String str11, int i10, int i11, int i12) {
            C1907tw.OooO0o0(str, "artist");
            C1907tw.OooO0o0(obj, "code");
            C1907tw.OooO0o0(coverbase64, "coverbase64");
            C1907tw.OooO0o0(str2, "created_at");
            C1907tw.OooO0o0(str3, "desc");
            C1907tw.OooO0o0(str4, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str5, "operator");
            C1907tw.OooO0o0(str6, "short_video_path");
            C1907tw.OooO0o0(str7, "tag");
            C1907tw.OooO0o0(str8, "title");
            C1907tw.OooO0o0(str9, "updated_at");
            C1907tw.OooO0o0(str10, "url");
            C1907tw.OooO0o0(str11, "uuid");
            this.artist = str;
            this.barrage = i;
            this.code = obj;
            this.comments = i2;
            this.coverbase64 = coverbase64;
            this.created_at = str2;
            this.desc = str3;
            this.downloads = i3;
            this.f218id = i4;
            this.image = str4;
            this.is_recommend = i5;
            this.operator = str5;
            this.short_video_path = str6;
            this.sort = i6;
            this.status = i7;
            this.sync_status = i8;
            this.tag = str7;
            this.title = str8;
            this.ts_time = i9;
            this.updated_at = str9;
            this.url = str10;
            this.uuid = str11;
            this.views = i10;
            this.vip_only = i11;
            this.zans = i12;
        }

        public final String component1() {
            return this.artist;
        }

        public final String component10() {
            return this.image;
        }

        public final int component11() {
            return this.is_recommend;
        }

        public final String component12() {
            return this.operator;
        }

        public final String component13() {
            return this.short_video_path;
        }

        public final int component14() {
            return this.sort;
        }

        public final int component15() {
            return this.status;
        }

        public final int component16() {
            return this.sync_status;
        }

        public final String component17() {
            return this.tag;
        }

        public final String component18() {
            return this.title;
        }

        public final int component19() {
            return this.ts_time;
        }

        public final int component2() {
            return this.barrage;
        }

        public final String component20() {
            return this.updated_at;
        }

        public final String component21() {
            return this.url;
        }

        public final String component22() {
            return this.uuid;
        }

        public final int component23() {
            return this.views;
        }

        public final int component24() {
            return this.vip_only;
        }

        public final int component25() {
            return this.zans;
        }

        public final Object component3() {
            return this.code;
        }

        public final int component4() {
            return this.comments;
        }

        public final Coverbase64 component5() {
            return this.coverbase64;
        }

        public final String component6() {
            return this.created_at;
        }

        public final String component7() {
            return this.desc;
        }

        public final int component8() {
            return this.downloads;
        }

        public final int component9() {
            return this.f218id;
        }

        public final Video copy(String str, int i, Object obj, int i2, Coverbase64 coverbase64, String str2, String str3, int i3, int i4, String str4, int i5, String str5, String str6, int i6, int i7, int i8, String str7, String str8, int i9, String str9, String str10, String str11, int i10, int i11, int i12) {
            C1907tw.OooO0o0(str, "artist");
            C1907tw.OooO0o0(obj, "code");
            C1907tw.OooO0o0(coverbase64, "coverbase64");
            C1907tw.OooO0o0(str2, "created_at");
            C1907tw.OooO0o0(str3, "desc");
            C1907tw.OooO0o0(str4, TtmlNode.TAG_IMAGE);
            C1907tw.OooO0o0(str5, "operator");
            C1907tw.OooO0o0(str6, "short_video_path");
            C1907tw.OooO0o0(str7, "tag");
            C1907tw.OooO0o0(str8, "title");
            C1907tw.OooO0o0(str9, "updated_at");
            C1907tw.OooO0o0(str10, "url");
            C1907tw.OooO0o0(str11, "uuid");
            return new Video(str, i, obj, i2, coverbase64, str2, str3, i3, i4, str4, i5, str5, str6, i6, i7, i8, str7, str8, i9, str9, str10, str11, i10, i11, i12);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Video)) {
                return false;
            }
            Video video = (Video) obj;
            return C1907tw.OooO00o(this.artist, video.artist) && this.barrage == video.barrage && C1907tw.OooO00o(this.code, video.code) && this.comments == video.comments && C1907tw.OooO00o(this.coverbase64, video.coverbase64) && C1907tw.OooO00o(this.created_at, video.created_at) && C1907tw.OooO00o(this.desc, video.desc) && this.downloads == video.downloads && this.f218id == video.f218id && C1907tw.OooO00o(this.image, video.image) && this.is_recommend == video.is_recommend && C1907tw.OooO00o(this.operator, video.operator) && C1907tw.OooO00o(this.short_video_path, video.short_video_path) && this.sort == video.sort && this.status == video.status && this.sync_status == video.sync_status && C1907tw.OooO00o(this.tag, video.tag) && C1907tw.OooO00o(this.title, video.title) && this.ts_time == video.ts_time && C1907tw.OooO00o(this.updated_at, video.updated_at) && C1907tw.OooO00o(this.url, video.url) && C1907tw.OooO00o(this.uuid, video.uuid) && this.views == video.views && this.vip_only == video.vip_only && this.zans == video.zans;
        }

        public final String getArtist() {
            return this.artist;
        }

        public final int getBarrage() {
            return this.barrage;
        }

        public final Object getCode() {
            return this.code;
        }

        public final int getComments() {
            return this.comments;
        }

        public final Coverbase64 getCoverbase64() {
            return this.coverbase64;
        }

        public final String getCreated_at() {
            return this.created_at;
        }

        public final String getDesc() {
            return this.desc;
        }

        public final int getDownloads() {
            return this.downloads;
        }

        public final int getId() {
            return this.f218id;
        }

        public final String getImage() {
            return this.image;
        }

        public final String getOperator() {
            return this.operator;
        }

        public final String getShort_video_path() {
            return this.short_video_path;
        }

        public final int getSort() {
            return this.sort;
        }

        public final int getStatus() {
            return this.status;
        }

        public final int getSync_status() {
            return this.sync_status;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getTs_time() {
            return this.ts_time;
        }

        public final String getUpdated_at() {
            return this.updated_at;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getUuid() {
            return this.uuid;
        }

        public final int getViews() {
            return this.views;
        }

        public final int getVip_only() {
            return this.vip_only;
        }

        public final int getZans() {
            return this.zans;
        }

        public int hashCode() {
            String str = this.artist;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.barrage) * 31;
            Object obj = this.code;
            int hashCode2 = (((hashCode + (obj != null ? obj.hashCode() : 0)) * 31) + this.comments) * 31;
            Coverbase64 coverbase64 = this.coverbase64;
            int hashCode3 = (hashCode2 + (coverbase64 != null ? coverbase64.hashCode() : 0)) * 31;
            String str2 = this.created_at;
            int hashCode4 = (hashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.desc;
            int hashCode5 = (((((hashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.downloads) * 31) + this.f218id) * 31;
            String str4 = this.image;
            int hashCode6 = (((hashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.is_recommend) * 31;
            String str5 = this.operator;
            int hashCode7 = (hashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.short_video_path;
            int hashCode8 = (((((((hashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.sort) * 31) + this.status) * 31) + this.sync_status) * 31;
            String str7 = this.tag;
            int hashCode9 = (hashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.title;
            int hashCode10 = (((hashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.ts_time) * 31;
            String str9 = this.updated_at;
            int hashCode11 = (hashCode10 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.url;
            int hashCode12 = (hashCode11 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.uuid;
            if (str11 != null) {
                i = str11.hashCode();
            }
            return ((((((hashCode12 + i) * 31) + this.views) * 31) + this.vip_only) * 31) + this.zans;
        }

        public final int is_recommend() {
            return this.is_recommend;
        }

        public String toString() {
            return "Video(artist=" + this.artist + ", barrage=" + this.barrage + ", code=" + this.code + ", comments=" + this.comments + ", coverbase64=" + this.coverbase64 + ", created_at=" + this.created_at + ", desc=" + this.desc + ", downloads=" + this.downloads + ", id=" + this.f218id + ", image=" + this.image + ", is_recommend=" + this.is_recommend + ", operator=" + this.operator + ", short_video_path=" + this.short_video_path + ", sort=" + this.sort + ", status=" + this.status + ", sync_status=" + this.sync_status + ", tag=" + this.tag + ", title=" + this.title + ", ts_time=" + this.ts_time + ", updated_at=" + this.updated_at + ", url=" + this.url + ", uuid=" + this.uuid + ", views=" + this.views + ", vip_only=" + this.vip_only + ", zans=" + this.zans + ")";
        }
    }

    public ActorVideosEntity(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, int i3, String str7, Imagebase64 imagebase64, int i4, String str8, String str9, List<Video> list) {
        C1907tw.OooO0o0(str, "artist");
        C1907tw.OooO0o0(str2, "birthday");
        C1907tw.OooO0o0(str3, "country");
        C1907tw.OooO0o0(str4, "created_at");
        C1907tw.OooO0o0(str5, "cup");
        C1907tw.OooO0o0(str6, "desc");
        C1907tw.OooO0o0(str7, TtmlNode.TAG_IMAGE);
        C1907tw.OooO0o0(imagebase64, "imagebase64");
        C1907tw.OooO0o0(str8, "letter");
        C1907tw.OooO0o0(str9, "measurement");
        C1907tw.OooO0o0(list, "videoList");
        this.actress = i;
        this.artist = str;
        this.birthday = str2;
        this.country = str3;
        this.created_at = str4;
        this.cup = str5;
        this.desc = str6;
        this.height = i2;
        this.f217id = i3;
        this.image = str7;
        this.imagebase64 = imagebase64;
        this.isHot = i4;
        this.letter = str8;
        this.measurement = str9;
        this.videoList = list;
    }

    public final int component1() {
        return this.actress;
    }

    public final String component10() {
        return this.image;
    }

    public final Imagebase64 component11() {
        return this.imagebase64;
    }

    public final int component12() {
        return this.isHot;
    }

    public final String component13() {
        return this.letter;
    }

    public final String component14() {
        return this.measurement;
    }

    public final List<Video> component15() {
        return this.videoList;
    }

    public final String component2() {
        return this.artist;
    }

    public final String component3() {
        return this.birthday;
    }

    public final String component4() {
        return this.country;
    }

    public final String component5() {
        return this.created_at;
    }

    public final String component6() {
        return this.cup;
    }

    public final String component7() {
        return this.desc;
    }

    public final int component8() {
        return this.height;
    }

    public final int component9() {
        return this.f217id;
    }

    public final ActorVideosEntity copy(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, int i3, String str7, Imagebase64 imagebase64, int i4, String str8, String str9, List<Video> list) {
        C1907tw.OooO0o0(str, "artist");
        C1907tw.OooO0o0(str2, "birthday");
        C1907tw.OooO0o0(str3, "country");
        C1907tw.OooO0o0(str4, "created_at");
        C1907tw.OooO0o0(str5, "cup");
        C1907tw.OooO0o0(str6, "desc");
        C1907tw.OooO0o0(str7, TtmlNode.TAG_IMAGE);
        C1907tw.OooO0o0(imagebase64, "imagebase64");
        C1907tw.OooO0o0(str8, "letter");
        C1907tw.OooO0o0(str9, "measurement");
        C1907tw.OooO0o0(list, "videoList");
        return new ActorVideosEntity(i, str, str2, str3, str4, str5, str6, i2, i3, str7, imagebase64, i4, str8, str9, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActorVideosEntity)) {
            return false;
        }
        ActorVideosEntity actorVideosEntity = (ActorVideosEntity) obj;
        return this.actress == actorVideosEntity.actress && C1907tw.OooO00o(this.artist, actorVideosEntity.artist) && C1907tw.OooO00o(this.birthday, actorVideosEntity.birthday) && C1907tw.OooO00o(this.country, actorVideosEntity.country) && C1907tw.OooO00o(this.created_at, actorVideosEntity.created_at) && C1907tw.OooO00o(this.cup, actorVideosEntity.cup) && C1907tw.OooO00o(this.desc, actorVideosEntity.desc) && this.height == actorVideosEntity.height && this.f217id == actorVideosEntity.f217id && C1907tw.OooO00o(this.image, actorVideosEntity.image) && C1907tw.OooO00o(this.imagebase64, actorVideosEntity.imagebase64) && this.isHot == actorVideosEntity.isHot && C1907tw.OooO00o(this.letter, actorVideosEntity.letter) && C1907tw.OooO00o(this.measurement, actorVideosEntity.measurement) && C1907tw.OooO00o(this.videoList, actorVideosEntity.videoList);
    }

    public final int getActress() {
        return this.actress;
    }

    public final String getArtist() {
        return this.artist;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getCreated_at() {
        return this.created_at;
    }

    public final String getCup() {
        return this.cup;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getId() {
        return this.f217id;
    }

    public final String getImage() {
        return this.image;
    }

    public final Imagebase64 getImagebase64() {
        return this.imagebase64;
    }

    public final String getLetter() {
        return this.letter;
    }

    public final String getMeasurement() {
        return this.measurement;
    }

    public final List<Video> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        int i = this.actress * 31;
        String str = this.artist;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.birthday;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.country;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.created_at;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.cup;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.desc;
        int hashCode6 = (((((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.height) * 31) + this.f217id) * 31;
        String str7 = this.image;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        Imagebase64 imagebase64 = this.imagebase64;
        int hashCode8 = (((hashCode7 + (imagebase64 != null ? imagebase64.hashCode() : 0)) * 31) + this.isHot) * 31;
        String str8 = this.letter;
        int hashCode9 = (hashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.measurement;
        int hashCode10 = (hashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
        List<Video> list = this.videoList;
        if (list != null) {
            i2 = list.hashCode();
        }
        return hashCode10 + i2;
    }

    public final int isHot() {
        return this.isHot;
    }

    public String toString() {
        return "ActorVideosEntity(actress=" + this.actress + ", artist=" + this.artist + ", birthday=" + this.birthday + ", country=" + this.country + ", created_at=" + this.created_at + ", cup=" + this.cup + ", desc=" + this.desc + ", height=" + this.height + ", id=" + this.f217id + ", image=" + this.image + ", imagebase64=" + this.imagebase64 + ", isHot=" + this.isHot + ", letter=" + this.letter + ", measurement=" + this.measurement + ", videoList=" + this.videoList + ")";
    }
}
