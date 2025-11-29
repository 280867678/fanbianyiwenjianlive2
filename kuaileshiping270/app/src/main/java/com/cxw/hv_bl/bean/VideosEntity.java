package com.cxw.hv_bl.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes3.dex */
public final class VideosEntity {
    public final int current_page;
    public final List<Video> data;
    public final String first_page_url;
    public final int from;
    public final int last_page;
    public final String last_page_url;
    public final String next_page_url;
    public final String path;
    public final int per_page;
    public final Object prev_page_url;

    /* renamed from: to */
    public final int f222to;
    public final int total;

    /* loaded from: classes3.dex */
    public static final class Video {
        public final Coverbase64 coverbase64;
        public final String created_at;

        /* renamed from: id */
        public final int f223id;
        public final String tag;
        public final String title;
        public final String updated_at;
        public final String url;
        public final String uuid;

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

        public Video(Coverbase64 coverbase64, String str, int i, String str2, String str3, String str4, String str5, String str6) {
            C1907tw.OooO0o0(coverbase64, "coverbase64");
            C1907tw.OooO0o0(str, "created_at");
            C1907tw.OooO0o0(str2, "tag");
            C1907tw.OooO0o0(str3, "url");
            C1907tw.OooO0o0(str4, "uuid");
            C1907tw.OooO0o0(str5, "title");
            C1907tw.OooO0o0(str6, "updated_at");
            this.coverbase64 = coverbase64;
            this.created_at = str;
            this.f223id = i;
            this.tag = str2;
            this.url = str3;
            this.uuid = str4;
            this.title = str5;
            this.updated_at = str6;
        }

        public final Coverbase64 component1() {
            return this.coverbase64;
        }

        public final String component2() {
            return this.created_at;
        }

        public final int component3() {
            return this.f223id;
        }

        public final String component4() {
            return this.tag;
        }

        public final String component5() {
            return this.url;
        }

        public final String component6() {
            return this.uuid;
        }

        public final String component7() {
            return this.title;
        }

        public final String component8() {
            return this.updated_at;
        }

        public final Video copy(Coverbase64 coverbase64, String str, int i, String str2, String str3, String str4, String str5, String str6) {
            C1907tw.OooO0o0(coverbase64, "coverbase64");
            C1907tw.OooO0o0(str, "created_at");
            C1907tw.OooO0o0(str2, "tag");
            C1907tw.OooO0o0(str3, "url");
            C1907tw.OooO0o0(str4, "uuid");
            C1907tw.OooO0o0(str5, "title");
            C1907tw.OooO0o0(str6, "updated_at");
            return new Video(coverbase64, str, i, str2, str3, str4, str5, str6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Video)) {
                return false;
            }
            Video video = (Video) obj;
            return C1907tw.OooO00o(this.coverbase64, video.coverbase64) && C1907tw.OooO00o(this.created_at, video.created_at) && this.f223id == video.f223id && C1907tw.OooO00o(this.tag, video.tag) && C1907tw.OooO00o(this.url, video.url) && C1907tw.OooO00o(this.uuid, video.uuid) && C1907tw.OooO00o(this.title, video.title) && C1907tw.OooO00o(this.updated_at, video.updated_at);
        }

        public final Coverbase64 getCoverbase64() {
            return this.coverbase64;
        }

        public final String getCreated_at() {
            return this.created_at;
        }

        public final int getId() {
            return this.f223id;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getTitle() {
            return this.title;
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

        public int hashCode() {
            Coverbase64 coverbase64 = this.coverbase64;
            int i = 0;
            int hashCode = (coverbase64 != null ? coverbase64.hashCode() : 0) * 31;
            String str = this.created_at;
            int hashCode2 = (((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f223id) * 31;
            String str2 = this.tag;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.url;
            int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.uuid;
            int hashCode5 = (hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.title;
            int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.updated_at;
            if (str6 != null) {
                i = str6.hashCode();
            }
            return hashCode6 + i;
        }

        public String toString() {
            return "Video(coverbase64=" + this.coverbase64 + ", created_at=" + this.created_at + ", id=" + this.f223id + ", tag=" + this.tag + ", url=" + this.url + ", uuid=" + this.uuid + ", title=" + this.title + ", updated_at=" + this.updated_at + ")";
        }
    }

    public VideosEntity(int i, List<Video> list, String str, int i2, int i3, String str2, String str3, String str4, int i4, Object obj, int i5, int i6) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "first_page_url");
        C1907tw.OooO0o0(str2, "last_page_url");
        C1907tw.OooO0o0(str3, "next_page_url");
        C1907tw.OooO0o0(str4, "path");
        C1907tw.OooO0o0(obj, "prev_page_url");
        this.current_page = i;
        this.data = list;
        this.first_page_url = str;
        this.from = i2;
        this.last_page = i3;
        this.last_page_url = str2;
        this.next_page_url = str3;
        this.path = str4;
        this.per_page = i4;
        this.prev_page_url = obj;
        this.f222to = i5;
        this.total = i6;
    }

    public final int component1() {
        return this.current_page;
    }

    public final Object component10() {
        return this.prev_page_url;
    }

    public final int component11() {
        return this.f222to;
    }

    public final int component12() {
        return this.total;
    }

    public final List<Video> component2() {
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

    public final String component7() {
        return this.next_page_url;
    }

    public final String component8() {
        return this.path;
    }

    public final int component9() {
        return this.per_page;
    }

    public final VideosEntity copy(int i, List<Video> list, String str, int i2, int i3, String str2, String str3, String str4, int i4, Object obj, int i5, int i6) {
        C1907tw.OooO0o0(list, "data");
        C1907tw.OooO0o0(str, "first_page_url");
        C1907tw.OooO0o0(str2, "last_page_url");
        C1907tw.OooO0o0(str3, "next_page_url");
        C1907tw.OooO0o0(str4, "path");
        C1907tw.OooO0o0(obj, "prev_page_url");
        return new VideosEntity(i, list, str, i2, i3, str2, str3, str4, i4, obj, i5, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideosEntity)) {
            return false;
        }
        VideosEntity videosEntity = (VideosEntity) obj;
        return this.current_page == videosEntity.current_page && C1907tw.OooO00o(this.data, videosEntity.data) && C1907tw.OooO00o(this.first_page_url, videosEntity.first_page_url) && this.from == videosEntity.from && this.last_page == videosEntity.last_page && C1907tw.OooO00o(this.last_page_url, videosEntity.last_page_url) && C1907tw.OooO00o(this.next_page_url, videosEntity.next_page_url) && C1907tw.OooO00o(this.path, videosEntity.path) && this.per_page == videosEntity.per_page && C1907tw.OooO00o(this.prev_page_url, videosEntity.prev_page_url) && this.f222to == videosEntity.f222to && this.total == videosEntity.total;
    }

    public final int getCurrent_page() {
        return this.current_page;
    }

    public final List<Video> getData() {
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

    public final String getNext_page_url() {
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
        return this.f222to;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int i = this.current_page * 31;
        List<Video> list = this.data;
        int i2 = 0;
        int hashCode = (i + (list != null ? list.hashCode() : 0)) * 31;
        String str = this.first_page_url;
        int hashCode2 = (((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.from) * 31) + this.last_page) * 31;
        String str2 = this.last_page_url;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.next_page_url;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.path;
        int hashCode5 = (((hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.per_page) * 31;
        Object obj = this.prev_page_url;
        if (obj != null) {
            i2 = obj.hashCode();
        }
        return ((((hashCode5 + i2) * 31) + this.f222to) * 31) + this.total;
    }

    public String toString() {
        return "VideosEntity(current_page=" + this.current_page + ", data=" + this.data + ", first_page_url=" + this.first_page_url + ", from=" + this.from + ", last_page=" + this.last_page + ", last_page_url=" + this.last_page_url + ", next_page_url=" + this.next_page_url + ", path=" + this.path + ", per_page=" + this.per_page + ", prev_page_url=" + this.prev_page_url + ", to=" + this.f222to + ", total=" + this.total + ")";
    }
}
