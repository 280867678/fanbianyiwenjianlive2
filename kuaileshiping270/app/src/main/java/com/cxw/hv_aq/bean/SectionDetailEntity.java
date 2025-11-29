package com.cxw.hv_aq.bean;

import com.google.android.exoplayer2.upstream.DefaultDataSource;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes3.dex */
public final class SectionDetailEntity {
    public final int classify_id;
    public final String content;
    public final String createtime;

    /* renamed from: id */
    public final int f180id;
    public final int list_style;
    public final List<Movy> movies;
    public final String name;
    public final int order_type;
    public final int recommend;
    public final int show_num;
    public final int sort;
    public final int status;
    public final String updatetime;

    /* loaded from: classes3.dex */
    public static final class Movy {
        public final String actor;
        public final int classify_id;
        public final String cover;

        /* renamed from: id */
        public final int f181id;
        public final String name;
        public final String video_url;

        public Movy(String str, int i, String str2, String str3, String str4, int i2) {
            C1907tw.OooO0o0(str, "cover");
            C1907tw.OooO0o0(str2, "name");
            C1907tw.OooO0o0(str3, "actor");
            C1907tw.OooO0o0(str4, "video_url");
            this.cover = str;
            this.f181id = i;
            this.name = str2;
            this.actor = str3;
            this.video_url = str4;
            this.classify_id = i2;
        }

        public static /* synthetic */ Movy copy$default(Movy movy, String str, int i, String str2, String str3, String str4, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = movy.cover;
            }
            if ((i3 & 2) != 0) {
                i = movy.f181id;
            }
            int i4 = i;
            if ((i3 & 4) != 0) {
                str2 = movy.name;
            }
            String str5 = str2;
            if ((i3 & 8) != 0) {
                str3 = movy.actor;
            }
            String str6 = str3;
            if ((i3 & 16) != 0) {
                str4 = movy.video_url;
            }
            String str7 = str4;
            if ((i3 & 32) != 0) {
                i2 = movy.classify_id;
            }
            return movy.copy(str, i4, str5, str6, str7, i2);
        }

        public final String component1() {
            return this.cover;
        }

        public final int component2() {
            return this.f181id;
        }

        public final String component3() {
            return this.name;
        }

        public final String component4() {
            return this.actor;
        }

        public final String component5() {
            return this.video_url;
        }

        public final int component6() {
            return this.classify_id;
        }

        public final Movy copy(String str, int i, String str2, String str3, String str4, int i2) {
            C1907tw.OooO0o0(str, "cover");
            C1907tw.OooO0o0(str2, "name");
            C1907tw.OooO0o0(str3, "actor");
            C1907tw.OooO0o0(str4, "video_url");
            return new Movy(str, i, str2, str3, str4, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Movy)) {
                return false;
            }
            Movy movy = (Movy) obj;
            return C1907tw.OooO00o(this.cover, movy.cover) && this.f181id == movy.f181id && C1907tw.OooO00o(this.name, movy.name) && C1907tw.OooO00o(this.actor, movy.actor) && C1907tw.OooO00o(this.video_url, movy.video_url) && this.classify_id == movy.classify_id;
        }

        public final String getActor() {
            return this.actor;
        }

        public final int getClassify_id() {
            return this.classify_id;
        }

        public final String getCover() {
            return this.cover;
        }

        public final int getId() {
            return this.f181id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getVideo_url() {
            return this.video_url;
        }

        public int hashCode() {
            String str = this.cover;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.f181id) * 31;
            String str2 = this.name;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.actor;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.video_url;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return ((hashCode3 + i) * 31) + this.classify_id;
        }

        public String toString() {
            return "Movy(cover=" + this.cover + ", id=" + this.f181id + ", name=" + this.name + ", actor=" + this.actor + ", video_url=" + this.video_url + ", classify_id=" + this.classify_id + ")";
        }
    }

    public SectionDetailEntity(int i, String str, String str2, int i2, int i3, List<Movy> list, String str3, int i4, int i5, int i6, int i7, int i8, String str4) {
        C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
        C1907tw.OooO0o0(str2, "createtime");
        C1907tw.OooO0o0(list, "movies");
        C1907tw.OooO0o0(str3, "name");
        C1907tw.OooO0o0(str4, "updatetime");
        this.classify_id = i;
        this.content = str;
        this.createtime = str2;
        this.f180id = i2;
        this.list_style = i3;
        this.movies = list;
        this.name = str3;
        this.order_type = i4;
        this.recommend = i5;
        this.show_num = i6;
        this.sort = i7;
        this.status = i8;
        this.updatetime = str4;
    }

    public final int component1() {
        return this.classify_id;
    }

    public final int component10() {
        return this.show_num;
    }

    public final int component11() {
        return this.sort;
    }

    public final int component12() {
        return this.status;
    }

    public final String component13() {
        return this.updatetime;
    }

    public final String component2() {
        return this.content;
    }

    public final String component3() {
        return this.createtime;
    }

    public final int component4() {
        return this.f180id;
    }

    public final int component5() {
        return this.list_style;
    }

    public final List<Movy> component6() {
        return this.movies;
    }

    public final String component7() {
        return this.name;
    }

    public final int component8() {
        return this.order_type;
    }

    public final int component9() {
        return this.recommend;
    }

    public final SectionDetailEntity copy(int i, String str, String str2, int i2, int i3, List<Movy> list, String str3, int i4, int i5, int i6, int i7, int i8, String str4) {
        C1907tw.OooO0o0(str, DefaultDataSource.SCHEME_CONTENT);
        C1907tw.OooO0o0(str2, "createtime");
        C1907tw.OooO0o0(list, "movies");
        C1907tw.OooO0o0(str3, "name");
        C1907tw.OooO0o0(str4, "updatetime");
        return new SectionDetailEntity(i, str, str2, i2, i3, list, str3, i4, i5, i6, i7, i8, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SectionDetailEntity)) {
            return false;
        }
        SectionDetailEntity sectionDetailEntity = (SectionDetailEntity) obj;
        return this.classify_id == sectionDetailEntity.classify_id && C1907tw.OooO00o(this.content, sectionDetailEntity.content) && C1907tw.OooO00o(this.createtime, sectionDetailEntity.createtime) && this.f180id == sectionDetailEntity.f180id && this.list_style == sectionDetailEntity.list_style && C1907tw.OooO00o(this.movies, sectionDetailEntity.movies) && C1907tw.OooO00o(this.name, sectionDetailEntity.name) && this.order_type == sectionDetailEntity.order_type && this.recommend == sectionDetailEntity.recommend && this.show_num == sectionDetailEntity.show_num && this.sort == sectionDetailEntity.sort && this.status == sectionDetailEntity.status && C1907tw.OooO00o(this.updatetime, sectionDetailEntity.updatetime);
    }

    public final int getClassify_id() {
        return this.classify_id;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getCreatetime() {
        return this.createtime;
    }

    public final int getId() {
        return this.f180id;
    }

    public final int getList_style() {
        return this.list_style;
    }

    public final List<Movy> getMovies() {
        return this.movies;
    }

    public final String getName() {
        return this.name;
    }

    public final int getOrder_type() {
        return this.order_type;
    }

    public final int getRecommend() {
        return this.recommend;
    }

    public final int getShow_num() {
        return this.show_num;
    }

    public final int getSort() {
        return this.sort;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getUpdatetime() {
        return this.updatetime;
    }

    public int hashCode() {
        int i = this.classify_id * 31;
        String str = this.content;
        int i2 = 0;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.createtime;
        int hashCode2 = (((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f180id) * 31) + this.list_style) * 31;
        List<Movy> list = this.movies;
        int hashCode3 = (hashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        String str3 = this.name;
        int hashCode4 = (((((((((((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.order_type) * 31) + this.recommend) * 31) + this.show_num) * 31) + this.sort) * 31) + this.status) * 31;
        String str4 = this.updatetime;
        if (str4 != null) {
            i2 = str4.hashCode();
        }
        return hashCode4 + i2;
    }

    public String toString() {
        return "SectionDetailEntity(classify_id=" + this.classify_id + ", content=" + this.content + ", createtime=" + this.createtime + ", id=" + this.f180id + ", list_style=" + this.list_style + ", movies=" + this.movies + ", name=" + this.name + ", order_type=" + this.order_type + ", recommend=" + this.recommend + ", show_num=" + this.show_num + ", sort=" + this.sort + ", status=" + this.status + ", updatetime=" + this.updatetime + ")";
    }
}
