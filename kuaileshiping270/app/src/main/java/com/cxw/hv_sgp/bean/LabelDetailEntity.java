package com.cxw.hv_sgp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class LabelDetailEntity {
    public final String currentPage;
    public final int hasNextPage;
    public final List<C1026T> list;
    public final String ltype;
    public final String tag_title;
    public final int totalPage;

    /* renamed from: com.cxw.hv_sgp.bean.LabelDetailEntity$T */
    /* loaded from: classes5.dex */
    public static final class C1026T {
        public final String img_url;
        public final int library_id;
        public final String movie_time;
        public final int play_time_num_hand;
        public final int play_time_num_self;
        public final int play_time_num_total;
        public final int play_time_sgin;
        public final String subtitle;
        public final String tag_title;
        public final String title;

        public C1026T(String str, int i, String str2, int i2, int i3, int i4, int i5, String str3, String str4, String str5) {
            C1907tw.OooO0o0(str, "img_url");
            C1907tw.OooO0o0(str2, "movie_time");
            C1907tw.OooO0o0(str3, "subtitle");
            C1907tw.OooO0o0(str4, "tag_title");
            C1907tw.OooO0o0(str5, "title");
            this.img_url = str;
            this.library_id = i;
            this.movie_time = str2;
            this.play_time_num_hand = i2;
            this.play_time_num_self = i3;
            this.play_time_num_total = i4;
            this.play_time_sgin = i5;
            this.subtitle = str3;
            this.tag_title = str4;
            this.title = str5;
        }

        public final String component1() {
            return this.img_url;
        }

        public final String component10() {
            return this.title;
        }

        public final int component2() {
            return this.library_id;
        }

        public final String component3() {
            return this.movie_time;
        }

        public final int component4() {
            return this.play_time_num_hand;
        }

        public final int component5() {
            return this.play_time_num_self;
        }

        public final int component6() {
            return this.play_time_num_total;
        }

        public final int component7() {
            return this.play_time_sgin;
        }

        public final String component8() {
            return this.subtitle;
        }

        public final String component9() {
            return this.tag_title;
        }

        public final C1026T copy(String str, int i, String str2, int i2, int i3, int i4, int i5, String str3, String str4, String str5) {
            C1907tw.OooO0o0(str, "img_url");
            C1907tw.OooO0o0(str2, "movie_time");
            C1907tw.OooO0o0(str3, "subtitle");
            C1907tw.OooO0o0(str4, "tag_title");
            C1907tw.OooO0o0(str5, "title");
            return new C1026T(str, i, str2, i2, i3, i4, i5, str3, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1026T)) {
                return false;
            }
            C1026T t = (C1026T) obj;
            return C1907tw.OooO00o(this.img_url, t.img_url) && this.library_id == t.library_id && C1907tw.OooO00o(this.movie_time, t.movie_time) && this.play_time_num_hand == t.play_time_num_hand && this.play_time_num_self == t.play_time_num_self && this.play_time_num_total == t.play_time_num_total && this.play_time_sgin == t.play_time_sgin && C1907tw.OooO00o(this.subtitle, t.subtitle) && C1907tw.OooO00o(this.tag_title, t.tag_title) && C1907tw.OooO00o(this.title, t.title);
        }

        public final String getImg_url() {
            return this.img_url;
        }

        public final int getLibrary_id() {
            return this.library_id;
        }

        public final String getMovie_time() {
            return this.movie_time;
        }

        public final int getPlay_time_num_hand() {
            return this.play_time_num_hand;
        }

        public final int getPlay_time_num_self() {
            return this.play_time_num_self;
        }

        public final int getPlay_time_num_total() {
            return this.play_time_num_total;
        }

        public final int getPlay_time_sgin() {
            return this.play_time_sgin;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTag_title() {
            return this.tag_title;
        }

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.img_url;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.library_id) * 31;
            String str2 = this.movie_time;
            int hashCode2 = (((((((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.play_time_num_hand) * 31) + this.play_time_num_self) * 31) + this.play_time_num_total) * 31) + this.play_time_sgin) * 31;
            String str3 = this.subtitle;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.tag_title;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.title;
            if (str5 != null) {
                i = str5.hashCode();
            }
            return hashCode4 + i;
        }

        public String toString() {
            return "T(img_url=" + this.img_url + ", library_id=" + this.library_id + ", movie_time=" + this.movie_time + ", play_time_num_hand=" + this.play_time_num_hand + ", play_time_num_self=" + this.play_time_num_self + ", play_time_num_total=" + this.play_time_num_total + ", play_time_sgin=" + this.play_time_sgin + ", subtitle=" + this.subtitle + ", tag_title=" + this.tag_title + ", title=" + this.title + ")";
        }
    }

    public LabelDetailEntity(String str, int i, List<C1026T> list, String str2, String str3, int i2) {
        C1907tw.OooO0o0(str, "currentPage");
        C1907tw.OooO0o0(list, "list");
        C1907tw.OooO0o0(str2, "ltype");
        C1907tw.OooO0o0(str3, "tag_title");
        this.currentPage = str;
        this.hasNextPage = i;
        this.list = list;
        this.ltype = str2;
        this.tag_title = str3;
        this.totalPage = i2;
    }

    public static /* synthetic */ LabelDetailEntity copy$default(LabelDetailEntity labelDetailEntity, String str, int i, List list, String str2, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = labelDetailEntity.currentPage;
        }
        if ((i3 & 2) != 0) {
            i = labelDetailEntity.hasNextPage;
        }
        int i4 = i;
        List<C1026T> list2 = list;
        if ((i3 & 4) != 0) {
            list2 = labelDetailEntity.list;
        }
        List list3 = list2;
        if ((i3 & 8) != 0) {
            str2 = labelDetailEntity.ltype;
        }
        String str4 = str2;
        if ((i3 & 16) != 0) {
            str3 = labelDetailEntity.tag_title;
        }
        String str5 = str3;
        if ((i3 & 32) != 0) {
            i2 = labelDetailEntity.totalPage;
        }
        return labelDetailEntity.copy(str, i4, list3, str4, str5, i2);
    }

    public final String component1() {
        return this.currentPage;
    }

    public final int component2() {
        return this.hasNextPage;
    }

    public final List<C1026T> component3() {
        return this.list;
    }

    public final String component4() {
        return this.ltype;
    }

    public final String component5() {
        return this.tag_title;
    }

    public final int component6() {
        return this.totalPage;
    }

    public final LabelDetailEntity copy(String str, int i, List<C1026T> list, String str2, String str3, int i2) {
        C1907tw.OooO0o0(str, "currentPage");
        C1907tw.OooO0o0(list, "list");
        C1907tw.OooO0o0(str2, "ltype");
        C1907tw.OooO0o0(str3, "tag_title");
        return new LabelDetailEntity(str, i, list, str2, str3, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabelDetailEntity)) {
            return false;
        }
        LabelDetailEntity labelDetailEntity = (LabelDetailEntity) obj;
        return C1907tw.OooO00o(this.currentPage, labelDetailEntity.currentPage) && this.hasNextPage == labelDetailEntity.hasNextPage && C1907tw.OooO00o(this.list, labelDetailEntity.list) && C1907tw.OooO00o(this.ltype, labelDetailEntity.ltype) && C1907tw.OooO00o(this.tag_title, labelDetailEntity.tag_title) && this.totalPage == labelDetailEntity.totalPage;
    }

    public final String getCurrentPage() {
        return this.currentPage;
    }

    public final int getHasNextPage() {
        return this.hasNextPage;
    }

    public final List<C1026T> getList() {
        return this.list;
    }

    public final String getLtype() {
        return this.ltype;
    }

    public final String getTag_title() {
        return this.tag_title;
    }

    public final int getTotalPage() {
        return this.totalPage;
    }

    public int hashCode() {
        String str = this.currentPage;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.hasNextPage) * 31;
        List<C1026T> list = this.list;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str2 = this.ltype;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.tag_title;
        if (str3 != null) {
            i = str3.hashCode();
        }
        return ((hashCode3 + i) * 31) + this.totalPage;
    }

    public String toString() {
        return "LabelDetailEntity(currentPage=" + this.currentPage + ", hasNextPage=" + this.hasNextPage + ", list=" + this.list + ", ltype=" + this.ltype + ", tag_title=" + this.tag_title + ", totalPage=" + this.totalPage + ")";
    }
}
