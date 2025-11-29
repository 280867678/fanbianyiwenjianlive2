package com.cxw.hv_sgp.bean;

import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class ArticleEntity {
    public final List<Anchor> anchors;
    public final List<Column> columnist;
    public final String content;
    public final int date_number;
    public final List<Detail> detail;
    public final String ltype;
    public final String show_time;
    public final String subtitle;
    public final String title;

    /* loaded from: classes5.dex */
    public static final class Anchor {
        public final int anchors_id;
        public final String anchors_img;
        public final String anchors_name;
        public final String description;
        public final int library_count;

        public Anchor(int i, String str, String str2, String str3, int i2) {
            C1907tw.OooO0o0(str, "anchors_img");
            C1907tw.OooO0o0(str2, "anchors_name");
            C1907tw.OooO0o0(str3, "description");
            this.anchors_id = i;
            this.anchors_img = str;
            this.anchors_name = str2;
            this.description = str3;
            this.library_count = i2;
        }

        public static /* synthetic */ Anchor copy$default(Anchor anchor, int i, String str, String str2, String str3, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = anchor.anchors_id;
            }
            if ((i3 & 2) != 0) {
                str = anchor.anchors_img;
            }
            String str4 = str;
            if ((i3 & 4) != 0) {
                str2 = anchor.anchors_name;
            }
            String str5 = str2;
            if ((i3 & 8) != 0) {
                str3 = anchor.description;
            }
            String str6 = str3;
            if ((i3 & 16) != 0) {
                i2 = anchor.library_count;
            }
            return anchor.copy(i, str4, str5, str6, i2);
        }

        public final int component1() {
            return this.anchors_id;
        }

        public final String component2() {
            return this.anchors_img;
        }

        public final String component3() {
            return this.anchors_name;
        }

        public final String component4() {
            return this.description;
        }

        public final int component5() {
            return this.library_count;
        }

        public final Anchor copy(int i, String str, String str2, String str3, int i2) {
            C1907tw.OooO0o0(str, "anchors_img");
            C1907tw.OooO0o0(str2, "anchors_name");
            C1907tw.OooO0o0(str3, "description");
            return new Anchor(i, str, str2, str3, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Anchor)) {
                return false;
            }
            Anchor anchor = (Anchor) obj;
            return this.anchors_id == anchor.anchors_id && C1907tw.OooO00o(this.anchors_img, anchor.anchors_img) && C1907tw.OooO00o(this.anchors_name, anchor.anchors_name) && C1907tw.OooO00o(this.description, anchor.description) && this.library_count == anchor.library_count;
        }

        public final int getAnchors_id() {
            return this.anchors_id;
        }

        public final String getAnchors_img() {
            return this.anchors_img;
        }

        public final String getAnchors_name() {
            return this.anchors_name;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getLibrary_count() {
            return this.library_count;
        }

        public int hashCode() {
            int i = this.anchors_id * 31;
            String str = this.anchors_img;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.anchors_name;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.description;
            if (str3 != null) {
                i2 = str3.hashCode();
            }
            return ((hashCode2 + i2) * 31) + this.library_count;
        }

        public String toString() {
            return "Anchor(anchors_id=" + this.anchors_id + ", anchors_img=" + this.anchors_img + ", anchors_name=" + this.anchors_name + ", description=" + this.description + ", library_count=" + this.library_count + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Column {
        public final int columnist_id;
        public final String columnist_img;
        public final String columnist_name;
        public final String description;
        public final int library_count;

        public Column(int i, String str, String str2, String str3, int i2) {
            C1907tw.OooO0o0(str, "columnist_img");
            C1907tw.OooO0o0(str2, "columnist_name");
            C1907tw.OooO0o0(str3, "description");
            this.columnist_id = i;
            this.columnist_img = str;
            this.columnist_name = str2;
            this.description = str3;
            this.library_count = i2;
        }

        public static /* synthetic */ Column copy$default(Column column, int i, String str, String str2, String str3, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = column.columnist_id;
            }
            if ((i3 & 2) != 0) {
                str = column.columnist_img;
            }
            String str4 = str;
            if ((i3 & 4) != 0) {
                str2 = column.columnist_name;
            }
            String str5 = str2;
            if ((i3 & 8) != 0) {
                str3 = column.description;
            }
            String str6 = str3;
            if ((i3 & 16) != 0) {
                i2 = column.library_count;
            }
            return column.copy(i, str4, str5, str6, i2);
        }

        public final int component1() {
            return this.columnist_id;
        }

        public final String component2() {
            return this.columnist_img;
        }

        public final String component3() {
            return this.columnist_name;
        }

        public final String component4() {
            return this.description;
        }

        public final int component5() {
            return this.library_count;
        }

        public final Column copy(int i, String str, String str2, String str3, int i2) {
            C1907tw.OooO0o0(str, "columnist_img");
            C1907tw.OooO0o0(str2, "columnist_name");
            C1907tw.OooO0o0(str3, "description");
            return new Column(i, str, str2, str3, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Column)) {
                return false;
            }
            Column column = (Column) obj;
            return this.columnist_id == column.columnist_id && C1907tw.OooO00o(this.columnist_img, column.columnist_img) && C1907tw.OooO00o(this.columnist_name, column.columnist_name) && C1907tw.OooO00o(this.description, column.description) && this.library_count == column.library_count;
        }

        public final int getColumnist_id() {
            return this.columnist_id;
        }

        public final String getColumnist_img() {
            return this.columnist_img;
        }

        public final String getColumnist_name() {
            return this.columnist_name;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getLibrary_count() {
            return this.library_count;
        }

        public int hashCode() {
            int i = this.columnist_id * 31;
            String str = this.columnist_img;
            int i2 = 0;
            int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.columnist_name;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.description;
            if (str3 != null) {
                i2 = str3.hashCode();
            }
            return ((hashCode2 + i2) * 31) + this.library_count;
        }

        public String toString() {
            return "Column(columnist_id=" + this.columnist_id + ", columnist_img=" + this.columnist_img + ", columnist_name=" + this.columnist_name + ", description=" + this.description + ", library_count=" + this.library_count + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Detail {
        public final String content;
        public final String download_url;
        public final String encryption_url;

        /* renamed from: id */
        public final String f927id;
        public final String img_url;
        public final String movie_time;
        public final int play_count;
        public final String title;
        public final int type;
        public final String updated_at;
        public final String url;
        public final int video_id;

        public Detail(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, int i2, String str8, String str9, int i3) {
            C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str2, "download_url");
            C1907tw.OooO0o0(str3, "encryption_url");
            C1907tw.OooO0o0(str4, "id");
            C1907tw.OooO0o0(str5, "img_url");
            C1907tw.OooO0o0(str6, "movie_time");
            C1907tw.OooO0o0(str7, "title");
            C1907tw.OooO0o0(str8, "updated_at");
            C1907tw.OooO0o0(str9, "url");
            this.content = str;
            this.download_url = str2;
            this.encryption_url = str3;
            this.f927id = str4;
            this.img_url = str5;
            this.movie_time = str6;
            this.play_count = i;
            this.title = str7;
            this.type = i2;
            this.updated_at = str8;
            this.url = str9;
            this.video_id = i3;
        }

        public final String component1() {
            return this.content;
        }

        public final String component10() {
            return this.updated_at;
        }

        public final String component11() {
            return this.url;
        }

        public final int component12() {
            return this.video_id;
        }

        public final String component2() {
            return this.download_url;
        }

        public final String component3() {
            return this.encryption_url;
        }

        public final String component4() {
            return this.f927id;
        }

        public final String component5() {
            return this.img_url;
        }

        public final String component6() {
            return this.movie_time;
        }

        public final int component7() {
            return this.play_count;
        }

        public final String component8() {
            return this.title;
        }

        public final int component9() {
            return this.type;
        }

        public final Detail copy(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, int i2, String str8, String str9, int i3) {
            C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
            C1907tw.OooO0o0(str2, "download_url");
            C1907tw.OooO0o0(str3, "encryption_url");
            C1907tw.OooO0o0(str4, "id");
            C1907tw.OooO0o0(str5, "img_url");
            C1907tw.OooO0o0(str6, "movie_time");
            C1907tw.OooO0o0(str7, "title");
            C1907tw.OooO0o0(str8, "updated_at");
            C1907tw.OooO0o0(str9, "url");
            return new Detail(str, str2, str3, str4, str5, str6, i, str7, i2, str8, str9, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Detail)) {
                return false;
            }
            Detail detail = (Detail) obj;
            return C1907tw.OooO00o(this.content, detail.content) && C1907tw.OooO00o(this.download_url, detail.download_url) && C1907tw.OooO00o(this.encryption_url, detail.encryption_url) && C1907tw.OooO00o(this.f927id, detail.f927id) && C1907tw.OooO00o(this.img_url, detail.img_url) && C1907tw.OooO00o(this.movie_time, detail.movie_time) && this.play_count == detail.play_count && C1907tw.OooO00o(this.title, detail.title) && this.type == detail.type && C1907tw.OooO00o(this.updated_at, detail.updated_at) && C1907tw.OooO00o(this.url, detail.url) && this.video_id == detail.video_id;
        }

        public final String getContent() {
            return this.content;
        }

        public final String getDownload_url() {
            return this.download_url;
        }

        public final String getEncryption_url() {
            return this.encryption_url;
        }

        public final String getId() {
            return this.f927id;
        }

        public final String getImg_url() {
            return this.img_url;
        }

        public final String getMovie_time() {
            return this.movie_time;
        }

        public final int getPlay_count() {
            return this.play_count;
        }

        public final String getTitle() {
            return this.title;
        }

        public final int getType() {
            return this.type;
        }

        public final String getUpdated_at() {
            return this.updated_at;
        }

        public final String getUrl() {
            return this.url;
        }

        public final int getVideo_id() {
            return this.video_id;
        }

        public int hashCode() {
            String str = this.content;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.download_url;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.encryption_url;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f927id;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.img_url;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.movie_time;
            int hashCode6 = (((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.play_count) * 31;
            String str7 = this.title;
            int hashCode7 = (((hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.type) * 31;
            String str8 = this.updated_at;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.url;
            if (str9 != null) {
                i = str9.hashCode();
            }
            return ((hashCode8 + i) * 31) + this.video_id;
        }

        public String toString() {
            return "Detail(content=" + this.content + ", download_url=" + this.download_url + ", encryption_url=" + this.encryption_url + ", id=" + this.f927id + ", img_url=" + this.img_url + ", movie_time=" + this.movie_time + ", play_count=" + this.play_count + ", title=" + this.title + ", type=" + this.type + ", updated_at=" + this.updated_at + ", url=" + this.url + ", video_id=" + this.video_id + ")";
        }
    }

    public ArticleEntity(String str, List<Anchor> list, String str2, List<Detail> list2, List<Column> list3, String str3, String str4, String str5, int i) {
        C1907tw.OooO0o0(str, "ltype");
        C1907tw.OooO0o0(list, "anchors");
        C1907tw.OooO0o0(str2, DefaultDataSource.SCHEME_CONTENT);
        C1907tw.OooO0o0(list2, "detail");
        C1907tw.OooO0o0(list3, "columnist");
        C1907tw.OooO0o0(str3, "subtitle");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "show_time");
        this.ltype = str;
        this.anchors = list;
        this.content = str2;
        this.detail = list2;
        this.columnist = list3;
        this.subtitle = str3;
        this.title = str4;
        this.show_time = str5;
        this.date_number = i;
    }

    public final String component1() {
        return this.ltype;
    }

    public final List<Anchor> component2() {
        return this.anchors;
    }

    public final String component3() {
        return this.content;
    }

    public final List<Detail> component4() {
        return this.detail;
    }

    public final List<Column> component5() {
        return this.columnist;
    }

    public final String component6() {
        return this.subtitle;
    }

    public final String component7() {
        return this.title;
    }

    public final String component8() {
        return this.show_time;
    }

    public final int component9() {
        return this.date_number;
    }

    public final ArticleEntity copy(String str, List<Anchor> list, String str2, List<Detail> list2, List<Column> list3, String str3, String str4, String str5, int i) {
        C1907tw.OooO0o0(str, "ltype");
        C1907tw.OooO0o0(list, "anchors");
        C1907tw.OooO0o0(str2, DefaultDataSource.SCHEME_CONTENT);
        C1907tw.OooO0o0(list2, "detail");
        C1907tw.OooO0o0(list3, "columnist");
        C1907tw.OooO0o0(str3, "subtitle");
        C1907tw.OooO0o0(str4, "title");
        C1907tw.OooO0o0(str5, "show_time");
        return new ArticleEntity(str, list, str2, list2, list3, str3, str4, str5, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ArticleEntity)) {
            return false;
        }
        ArticleEntity articleEntity = (ArticleEntity) obj;
        return C1907tw.OooO00o(this.ltype, articleEntity.ltype) && C1907tw.OooO00o(this.anchors, articleEntity.anchors) && C1907tw.OooO00o(this.content, articleEntity.content) && C1907tw.OooO00o(this.detail, articleEntity.detail) && C1907tw.OooO00o(this.columnist, articleEntity.columnist) && C1907tw.OooO00o(this.subtitle, articleEntity.subtitle) && C1907tw.OooO00o(this.title, articleEntity.title) && C1907tw.OooO00o(this.show_time, articleEntity.show_time) && this.date_number == articleEntity.date_number;
    }

    public final List<Anchor> getAnchors() {
        return this.anchors;
    }

    public final List<Column> getColumnist() {
        return this.columnist;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getDate_number() {
        return this.date_number;
    }

    public final List<Detail> getDetail() {
        return this.detail;
    }

    public final String getLtype() {
        return this.ltype;
    }

    public final String getShow_time() {
        return this.show_time;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.ltype;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<Anchor> list = this.anchors;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.content;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<Detail> list2 = this.detail;
        int hashCode4 = (hashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<Column> list3 = this.columnist;
        int hashCode5 = (hashCode4 + (list3 != null ? list3.hashCode() : 0)) * 31;
        String str3 = this.subtitle;
        int hashCode6 = (hashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.title;
        int hashCode7 = (hashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.show_time;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return ((hashCode7 + i) * 31) + this.date_number;
    }

    public String toString() {
        return "ArticleEntity(ltype=" + this.ltype + ", anchors=" + this.anchors + ", content=" + this.content + ", detail=" + this.detail + ", columnist=" + this.columnist + ", subtitle=" + this.subtitle + ", title=" + this.title + ", show_time=" + this.show_time + ", date_number=" + this.date_number + ")";
    }
}
