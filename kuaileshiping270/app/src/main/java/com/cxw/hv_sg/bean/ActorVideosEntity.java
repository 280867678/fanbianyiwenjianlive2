package com.cxw.hv_sg.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class ActorVideosEntity {
    public final String artist;
    public final String birthday;
    public final String country;
    public final String cup;
    public final String desc;
    public final int height;

    /* renamed from: id */
    public final int f888id;
    public final String image;
    public final Imagebase64 imagebase64;
    public final String measurement;
    public final VideoList videoList;

    /* loaded from: classes5.dex */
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

    /* loaded from: classes5.dex */
    public static final class VideoList {
        public final int current_page;
        public final List<Data> data;
        public final String first_page_url;
        public final int from;
        public final int last_page;
        public final String last_page_url;
        public final Object next_page_url;
        public final String path;
        public final int per_page;
        public final Object prev_page_url;

        /* renamed from: to */
        public final int f889to;
        public final int total;

        /* loaded from: classes5.dex */
        public static final class Data {
            public final int artist;
            public final String auther;
            public final String auther_no;
            public final String authername;
            public final String cover;
            public final Coverbase64 coverbase64;
            public final String coverpath;
            public final String created_at;
            public final Object deleted_at;
            public final String ext;

            /* renamed from: id */
            public final int f890id;
            public final String introduction;
            public final int is_vip;
            public final int pageviews;
            public final String playtimes;
            public final int recommend;
            public final String short_video_path;
            public final int sort_id;
            public final int status;
            public final int sync_status;
            public final String title;
            public final int ts_time;
            public final String updated_at;
            public final String uuid;
            public final String videopath;

            /* loaded from: classes5.dex */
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

            public Data(int i, String str, String str2, String str3, String str4, Coverbase64 coverbase64, String str5, String str6, Object obj, String str7, int i2, String str8, int i3, int i4, String str9, int i5, String str10, int i6, int i7, int i8, String str11, int i9, String str12, String str13, String str14) {
                C1907tw.OooO0o0(str, "auther");
                C1907tw.OooO0o0(str2, "auther_no");
                C1907tw.OooO0o0(str3, "authername");
                C1907tw.OooO0o0(str4, "cover");
                C1907tw.OooO0o0(coverbase64, "coverbase64");
                C1907tw.OooO0o0(str5, "coverpath");
                C1907tw.OooO0o0(str6, "created_at");
                C1907tw.OooO0o0(obj, "deleted_at");
                C1907tw.OooO0o0(str7, "ext");
                C1907tw.OooO0o0(str8, "introduction");
                C1907tw.OooO0o0(str9, "playtimes");
                C1907tw.OooO0o0(str10, "short_video_path");
                C1907tw.OooO0o0(str11, "title");
                C1907tw.OooO0o0(str12, "updated_at");
                C1907tw.OooO0o0(str13, "uuid");
                C1907tw.OooO0o0(str14, "videopath");
                this.artist = i;
                this.auther = str;
                this.auther_no = str2;
                this.authername = str3;
                this.cover = str4;
                this.coverbase64 = coverbase64;
                this.coverpath = str5;
                this.created_at = str6;
                this.deleted_at = obj;
                this.ext = str7;
                this.f890id = i2;
                this.introduction = str8;
                this.is_vip = i3;
                this.pageviews = i4;
                this.playtimes = str9;
                this.recommend = i5;
                this.short_video_path = str10;
                this.sort_id = i6;
                this.status = i7;
                this.sync_status = i8;
                this.title = str11;
                this.ts_time = i9;
                this.updated_at = str12;
                this.uuid = str13;
                this.videopath = str14;
            }

            public final int component1() {
                return this.artist;
            }

            public final String component10() {
                return this.ext;
            }

            public final int component11() {
                return this.f890id;
            }

            public final String component12() {
                return this.introduction;
            }

            public final int component13() {
                return this.is_vip;
            }

            public final int component14() {
                return this.pageviews;
            }

            public final String component15() {
                return this.playtimes;
            }

            public final int component16() {
                return this.recommend;
            }

            public final String component17() {
                return this.short_video_path;
            }

            public final int component18() {
                return this.sort_id;
            }

            public final int component19() {
                return this.status;
            }

            public final String component2() {
                return this.auther;
            }

            public final int component20() {
                return this.sync_status;
            }

            public final String component21() {
                return this.title;
            }

            public final int component22() {
                return this.ts_time;
            }

            public final String component23() {
                return this.updated_at;
            }

            public final String component24() {
                return this.uuid;
            }

            public final String component25() {
                return this.videopath;
            }

            public final String component3() {
                return this.auther_no;
            }

            public final String component4() {
                return this.authername;
            }

            public final String component5() {
                return this.cover;
            }

            public final Coverbase64 component6() {
                return this.coverbase64;
            }

            public final String component7() {
                return this.coverpath;
            }

            public final String component8() {
                return this.created_at;
            }

            public final Object component9() {
                return this.deleted_at;
            }

            public final Data copy(int i, String str, String str2, String str3, String str4, Coverbase64 coverbase64, String str5, String str6, Object obj, String str7, int i2, String str8, int i3, int i4, String str9, int i5, String str10, int i6, int i7, int i8, String str11, int i9, String str12, String str13, String str14) {
                C1907tw.OooO0o0(str, "auther");
                C1907tw.OooO0o0(str2, "auther_no");
                C1907tw.OooO0o0(str3, "authername");
                C1907tw.OooO0o0(str4, "cover");
                C1907tw.OooO0o0(coverbase64, "coverbase64");
                C1907tw.OooO0o0(str5, "coverpath");
                C1907tw.OooO0o0(str6, "created_at");
                C1907tw.OooO0o0(obj, "deleted_at");
                C1907tw.OooO0o0(str7, "ext");
                C1907tw.OooO0o0(str8, "introduction");
                C1907tw.OooO0o0(str9, "playtimes");
                C1907tw.OooO0o0(str10, "short_video_path");
                C1907tw.OooO0o0(str11, "title");
                C1907tw.OooO0o0(str12, "updated_at");
                C1907tw.OooO0o0(str13, "uuid");
                C1907tw.OooO0o0(str14, "videopath");
                return new Data(i, str, str2, str3, str4, coverbase64, str5, str6, obj, str7, i2, str8, i3, i4, str9, i5, str10, i6, i7, i8, str11, i9, str12, str13, str14);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Data)) {
                    return false;
                }
                Data data = (Data) obj;
                return this.artist == data.artist && C1907tw.OooO00o(this.auther, data.auther) && C1907tw.OooO00o(this.auther_no, data.auther_no) && C1907tw.OooO00o(this.authername, data.authername) && C1907tw.OooO00o(this.cover, data.cover) && C1907tw.OooO00o(this.coverbase64, data.coverbase64) && C1907tw.OooO00o(this.coverpath, data.coverpath) && C1907tw.OooO00o(this.created_at, data.created_at) && C1907tw.OooO00o(this.deleted_at, data.deleted_at) && C1907tw.OooO00o(this.ext, data.ext) && this.f890id == data.f890id && C1907tw.OooO00o(this.introduction, data.introduction) && this.is_vip == data.is_vip && this.pageviews == data.pageviews && C1907tw.OooO00o(this.playtimes, data.playtimes) && this.recommend == data.recommend && C1907tw.OooO00o(this.short_video_path, data.short_video_path) && this.sort_id == data.sort_id && this.status == data.status && this.sync_status == data.sync_status && C1907tw.OooO00o(this.title, data.title) && this.ts_time == data.ts_time && C1907tw.OooO00o(this.updated_at, data.updated_at) && C1907tw.OooO00o(this.uuid, data.uuid) && C1907tw.OooO00o(this.videopath, data.videopath);
            }

            public final int getArtist() {
                return this.artist;
            }

            public final String getAuther() {
                return this.auther;
            }

            public final String getAuther_no() {
                return this.auther_no;
            }

            public final String getAuthername() {
                return this.authername;
            }

            public final String getCover() {
                return this.cover;
            }

            public final Coverbase64 getCoverbase64() {
                return this.coverbase64;
            }

            public final String getCoverpath() {
                return this.coverpath;
            }

            public final String getCreated_at() {
                return this.created_at;
            }

            public final Object getDeleted_at() {
                return this.deleted_at;
            }

            public final String getExt() {
                return this.ext;
            }

            public final int getId() {
                return this.f890id;
            }

            public final String getIntroduction() {
                return this.introduction;
            }

            public final int getPageviews() {
                return this.pageviews;
            }

            public final String getPlaytimes() {
                return this.playtimes;
            }

            public final int getRecommend() {
                return this.recommend;
            }

            public final String getShort_video_path() {
                return this.short_video_path;
            }

            public final int getSort_id() {
                return this.sort_id;
            }

            public final int getStatus() {
                return this.status;
            }

            public final int getSync_status() {
                return this.sync_status;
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

            public final String getUuid() {
                return this.uuid;
            }

            public final String getVideopath() {
                return this.videopath;
            }

            public int hashCode() {
                int i = this.artist * 31;
                String str = this.auther;
                int i2 = 0;
                int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
                String str2 = this.auther_no;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.authername;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.cover;
                int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
                Coverbase64 coverbase64 = this.coverbase64;
                int hashCode5 = (hashCode4 + (coverbase64 != null ? coverbase64.hashCode() : 0)) * 31;
                String str5 = this.coverpath;
                int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
                String str6 = this.created_at;
                int hashCode7 = (hashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
                Object obj = this.deleted_at;
                int hashCode8 = (hashCode7 + (obj != null ? obj.hashCode() : 0)) * 31;
                String str7 = this.ext;
                int hashCode9 = (((hashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.f890id) * 31;
                String str8 = this.introduction;
                int hashCode10 = (((((hashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.is_vip) * 31) + this.pageviews) * 31;
                String str9 = this.playtimes;
                int hashCode11 = (((hashCode10 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.recommend) * 31;
                String str10 = this.short_video_path;
                int hashCode12 = (((((((hashCode11 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.sort_id) * 31) + this.status) * 31) + this.sync_status) * 31;
                String str11 = this.title;
                int hashCode13 = (((hashCode12 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.ts_time) * 31;
                String str12 = this.updated_at;
                int hashCode14 = (hashCode13 + (str12 != null ? str12.hashCode() : 0)) * 31;
                String str13 = this.uuid;
                int hashCode15 = (hashCode14 + (str13 != null ? str13.hashCode() : 0)) * 31;
                String str14 = this.videopath;
                if (str14 != null) {
                    i2 = str14.hashCode();
                }
                return hashCode15 + i2;
            }

            public final int is_vip() {
                return this.is_vip;
            }

            public String toString() {
                return "Data(artist=" + this.artist + ", auther=" + this.auther + ", auther_no=" + this.auther_no + ", authername=" + this.authername + ", cover=" + this.cover + ", coverbase64=" + this.coverbase64 + ", coverpath=" + this.coverpath + ", created_at=" + this.created_at + ", deleted_at=" + this.deleted_at + ", ext=" + this.ext + ", id=" + this.f890id + ", introduction=" + this.introduction + ", is_vip=" + this.is_vip + ", pageviews=" + this.pageviews + ", playtimes=" + this.playtimes + ", recommend=" + this.recommend + ", short_video_path=" + this.short_video_path + ", sort_id=" + this.sort_id + ", status=" + this.status + ", sync_status=" + this.sync_status + ", title=" + this.title + ", ts_time=" + this.ts_time + ", updated_at=" + this.updated_at + ", uuid=" + this.uuid + ", videopath=" + this.videopath + ")";
            }
        }

        public VideoList(int i, List<Data> list, String str, int i2, int i3, String str2, Object obj, String str3, int i4, Object obj2, int i5, int i6) {
            C1907tw.OooO0o0(list, "data");
            C1907tw.OooO0o0(str, "first_page_url");
            C1907tw.OooO0o0(str2, "last_page_url");
            C1907tw.OooO0o0(obj, "next_page_url");
            C1907tw.OooO0o0(str3, "path");
            C1907tw.OooO0o0(obj2, "prev_page_url");
            this.current_page = i;
            this.data = list;
            this.first_page_url = str;
            this.from = i2;
            this.last_page = i3;
            this.last_page_url = str2;
            this.next_page_url = obj;
            this.path = str3;
            this.per_page = i4;
            this.prev_page_url = obj2;
            this.f889to = i5;
            this.total = i6;
        }

        public final int component1() {
            return this.current_page;
        }

        public final Object component10() {
            return this.prev_page_url;
        }

        public final int component11() {
            return this.f889to;
        }

        public final int component12() {
            return this.total;
        }

        public final List<Data> component2() {
            return this.data;
        }

        public final String component3() {
            return this.first_page_url;
        }

        public final int component4() {
            return this.from;
        }

        public final int component5() {
            return this.last_page;
        }

        public final String component6() {
            return this.last_page_url;
        }

        public final Object component7() {
            return this.next_page_url;
        }

        public final String component8() {
            return this.path;
        }

        public final int component9() {
            return this.per_page;
        }

        public final VideoList copy(int i, List<Data> list, String str, int i2, int i3, String str2, Object obj, String str3, int i4, Object obj2, int i5, int i6) {
            C1907tw.OooO0o0(list, "data");
            C1907tw.OooO0o0(str, "first_page_url");
            C1907tw.OooO0o0(str2, "last_page_url");
            C1907tw.OooO0o0(obj, "next_page_url");
            C1907tw.OooO0o0(str3, "path");
            C1907tw.OooO0o0(obj2, "prev_page_url");
            return new VideoList(i, list, str, i2, i3, str2, obj, str3, i4, obj2, i5, i6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideoList)) {
                return false;
            }
            VideoList videoList = (VideoList) obj;
            return this.current_page == videoList.current_page && C1907tw.OooO00o(this.data, videoList.data) && C1907tw.OooO00o(this.first_page_url, videoList.first_page_url) && this.from == videoList.from && this.last_page == videoList.last_page && C1907tw.OooO00o(this.last_page_url, videoList.last_page_url) && C1907tw.OooO00o(this.next_page_url, videoList.next_page_url) && C1907tw.OooO00o(this.path, videoList.path) && this.per_page == videoList.per_page && C1907tw.OooO00o(this.prev_page_url, videoList.prev_page_url) && this.f889to == videoList.f889to && this.total == videoList.total;
        }

        public final int getCurrent_page() {
            return this.current_page;
        }

        public final List<Data> getData() {
            return this.data;
        }

        public final String getFirst_page_url() {
            return this.first_page_url;
        }

        public final int getFrom() {
            return this.from;
        }

        public final int getLast_page() {
            return this.last_page;
        }

        public final String getLast_page_url() {
            return this.last_page_url;
        }

        public final Object getNext_page_url() {
            return this.next_page_url;
        }

        public final String getPath() {
            return this.path;
        }

        public final int getPer_page() {
            return this.per_page;
        }

        public final Object getPrev_page_url() {
            return this.prev_page_url;
        }

        public final int getTo() {
            return this.f889to;
        }

        public final int getTotal() {
            return this.total;
        }

        public int hashCode() {
            int i = this.current_page * 31;
            List<Data> list = this.data;
            int i2 = 0;
            int hashCode = (i + (list != null ? list.hashCode() : 0)) * 31;
            String str = this.first_page_url;
            int hashCode2 = (((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.from) * 31) + this.last_page) * 31;
            String str2 = this.last_page_url;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            Object obj = this.next_page_url;
            int hashCode4 = (hashCode3 + (obj != null ? obj.hashCode() : 0)) * 31;
            String str3 = this.path;
            int hashCode5 = (((hashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.per_page) * 31;
            Object obj2 = this.prev_page_url;
            if (obj2 != null) {
                i2 = obj2.hashCode();
            }
            return ((((hashCode5 + i2) * 31) + this.f889to) * 31) + this.total;
        }

        public String toString() {
            return "VideoList(current_page=" + this.current_page + ", data=" + this.data + ", first_page_url=" + this.first_page_url + ", from=" + this.from + ", last_page=" + this.last_page + ", last_page_url=" + this.last_page_url + ", next_page_url=" + this.next_page_url + ", path=" + this.path + ", per_page=" + this.per_page + ", prev_page_url=" + this.prev_page_url + ", to=" + this.f889to + ", total=" + this.total + ")";
        }
    }

    public ActorVideosEntity(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, Imagebase64 imagebase64, String str7, VideoList videoList) {
        C1907tw.OooO0o0(str, "artist");
        C1907tw.OooO0o0(str2, "birthday");
        C1907tw.OooO0o0(str3, "country");
        C1907tw.OooO0o0(str4, "cup");
        C1907tw.OooO0o0(str5, "desc");
        C1907tw.OooO0o0(str6, TtmlNode.TAG_IMAGE);
        C1907tw.OooO0o0(imagebase64, "imagebase64");
        C1907tw.OooO0o0(str7, "measurement");
        C1907tw.OooO0o0(videoList, "videoList");
        this.artist = str;
        this.birthday = str2;
        this.country = str3;
        this.cup = str4;
        this.desc = str5;
        this.height = i;
        this.f888id = i2;
        this.image = str6;
        this.imagebase64 = imagebase64;
        this.measurement = str7;
        this.videoList = videoList;
    }

    public final String component1() {
        return this.artist;
    }

    public final String component10() {
        return this.measurement;
    }

    public final VideoList component11() {
        return this.videoList;
    }

    public final String component2() {
        return this.birthday;
    }

    public final String component3() {
        return this.country;
    }

    public final String component4() {
        return this.cup;
    }

    public final String component5() {
        return this.desc;
    }

    public final int component6() {
        return this.height;
    }

    public final int component7() {
        return this.f888id;
    }

    public final String component8() {
        return this.image;
    }

    public final Imagebase64 component9() {
        return this.imagebase64;
    }

    public final ActorVideosEntity copy(String str, String str2, String str3, String str4, String str5, int i, int i2, String str6, Imagebase64 imagebase64, String str7, VideoList videoList) {
        C1907tw.OooO0o0(str, "artist");
        C1907tw.OooO0o0(str2, "birthday");
        C1907tw.OooO0o0(str3, "country");
        C1907tw.OooO0o0(str4, "cup");
        C1907tw.OooO0o0(str5, "desc");
        C1907tw.OooO0o0(str6, TtmlNode.TAG_IMAGE);
        C1907tw.OooO0o0(imagebase64, "imagebase64");
        C1907tw.OooO0o0(str7, "measurement");
        C1907tw.OooO0o0(videoList, "videoList");
        return new ActorVideosEntity(str, str2, str3, str4, str5, i, i2, str6, imagebase64, str7, videoList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActorVideosEntity)) {
            return false;
        }
        ActorVideosEntity actorVideosEntity = (ActorVideosEntity) obj;
        return C1907tw.OooO00o(this.artist, actorVideosEntity.artist) && C1907tw.OooO00o(this.birthday, actorVideosEntity.birthday) && C1907tw.OooO00o(this.country, actorVideosEntity.country) && C1907tw.OooO00o(this.cup, actorVideosEntity.cup) && C1907tw.OooO00o(this.desc, actorVideosEntity.desc) && this.height == actorVideosEntity.height && this.f888id == actorVideosEntity.f888id && C1907tw.OooO00o(this.image, actorVideosEntity.image) && C1907tw.OooO00o(this.imagebase64, actorVideosEntity.imagebase64) && C1907tw.OooO00o(this.measurement, actorVideosEntity.measurement) && C1907tw.OooO00o(this.videoList, actorVideosEntity.videoList);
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
        return this.f888id;
    }

    public final String getImage() {
        return this.image;
    }

    public final Imagebase64 getImagebase64() {
        return this.imagebase64;
    }

    public final String getMeasurement() {
        return this.measurement;
    }

    public final VideoList getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        String str = this.artist;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.birthday;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.country;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.cup;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.desc;
        int hashCode5 = (((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.height) * 31) + this.f888id) * 31;
        String str6 = this.image;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Imagebase64 imagebase64 = this.imagebase64;
        int hashCode7 = (hashCode6 + (imagebase64 != null ? imagebase64.hashCode() : 0)) * 31;
        String str7 = this.measurement;
        int hashCode8 = (hashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        VideoList videoList = this.videoList;
        if (videoList != null) {
            i = videoList.hashCode();
        }
        return hashCode8 + i;
    }

    public String toString() {
        return "ActorVideosEntity(artist=" + this.artist + ", birthday=" + this.birthday + ", country=" + this.country + ", cup=" + this.cup + ", desc=" + this.desc + ", height=" + this.height + ", id=" + this.f888id + ", image=" + this.image + ", imagebase64=" + this.imagebase64 + ", measurement=" + this.measurement + ", videoList=" + this.videoList + ")";
    }
}
