package com.cxw.hv_sgp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class FindEntity {
    public final List<HotTag> hotTag;
    public final NewHot newHot;
    public final List<Recommend> recommend;

    /* loaded from: classes5.dex */
    public static final class HotTag {
        public final int tag_id;
        public final String tag_title;

        public HotTag(int i, String str) {
            C1907tw.OooO0o0(str, "tag_title");
            this.tag_id = i;
            this.tag_title = str;
        }

        public static /* synthetic */ HotTag copy$default(HotTag hotTag, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = hotTag.tag_id;
            }
            if ((i2 & 2) != 0) {
                str = hotTag.tag_title;
            }
            return hotTag.copy(i, str);
        }

        public final int component1() {
            return this.tag_id;
        }

        public final String component2() {
            return this.tag_title;
        }

        public final HotTag copy(int i, String str) {
            C1907tw.OooO0o0(str, "tag_title");
            return new HotTag(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HotTag)) {
                return false;
            }
            HotTag hotTag = (HotTag) obj;
            return this.tag_id == hotTag.tag_id && C1907tw.OooO00o(this.tag_title, hotTag.tag_title);
        }

        public final int getTag_id() {
            return this.tag_id;
        }

        public final String getTag_title() {
            return this.tag_title;
        }

        public int hashCode() {
            int i = this.tag_id * 31;
            String str = this.tag_title;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "HotTag(tag_id=" + this.tag_id + ", tag_title=" + this.tag_title + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class NewHot {
        public final int current_page;
        public final List<Data> data;
        public final int from;
        public final int per_page;

        /* renamed from: to */
        public final int f928to;

        /* loaded from: classes5.dex */
        public static final class Data {
            public final String created_at;
            public final int date_number;

            /* renamed from: id */
            public final int f929id;
            public final String img_url;
            public final String love_number;
            public final String ltype;
            public final String movie_time;
            public final int play_time_num_hand;
            public final int play_time_num_self;
            public final int play_time_num_total;
            public final int play_time_sgin;
            public final String show_time;
            public final String subtitle;
            public final String title;

            public Data(String str, int i, int i2, String str2, String str3, String str4, String str5, int i3, int i4, int i5, int i6, String str6, String str7, String str8) {
                C1907tw.OooO0o0(str, "created_at");
                C1907tw.OooO0o0(str2, "img_url");
                C1907tw.OooO0o0(str3, "love_number");
                C1907tw.OooO0o0(str4, "ltype");
                C1907tw.OooO0o0(str5, "movie_time");
                C1907tw.OooO0o0(str6, "show_time");
                C1907tw.OooO0o0(str7, "subtitle");
                C1907tw.OooO0o0(str8, "title");
                this.created_at = str;
                this.date_number = i;
                this.f929id = i2;
                this.img_url = str2;
                this.love_number = str3;
                this.ltype = str4;
                this.movie_time = str5;
                this.play_time_num_hand = i3;
                this.play_time_num_self = i4;
                this.play_time_num_total = i5;
                this.play_time_sgin = i6;
                this.show_time = str6;
                this.subtitle = str7;
                this.title = str8;
            }

            public final String component1() {
                return this.created_at;
            }

            public final int component10() {
                return this.play_time_num_total;
            }

            public final int component11() {
                return this.play_time_sgin;
            }

            public final String component12() {
                return this.show_time;
            }

            public final String component13() {
                return this.subtitle;
            }

            public final String component14() {
                return this.title;
            }

            public final int component2() {
                return this.date_number;
            }

            public final int component3() {
                return this.f929id;
            }

            public final String component4() {
                return this.img_url;
            }

            public final String component5() {
                return this.love_number;
            }

            public final String component6() {
                return this.ltype;
            }

            public final String component7() {
                return this.movie_time;
            }

            public final int component8() {
                return this.play_time_num_hand;
            }

            public final int component9() {
                return this.play_time_num_self;
            }

            public final Data copy(String str, int i, int i2, String str2, String str3, String str4, String str5, int i3, int i4, int i5, int i6, String str6, String str7, String str8) {
                C1907tw.OooO0o0(str, "created_at");
                C1907tw.OooO0o0(str2, "img_url");
                C1907tw.OooO0o0(str3, "love_number");
                C1907tw.OooO0o0(str4, "ltype");
                C1907tw.OooO0o0(str5, "movie_time");
                C1907tw.OooO0o0(str6, "show_time");
                C1907tw.OooO0o0(str7, "subtitle");
                C1907tw.OooO0o0(str8, "title");
                return new Data(str, i, i2, str2, str3, str4, str5, i3, i4, i5, i6, str6, str7, str8);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Data)) {
                    return false;
                }
                Data data = (Data) obj;
                return C1907tw.OooO00o(this.created_at, data.created_at) && this.date_number == data.date_number && this.f929id == data.f929id && C1907tw.OooO00o(this.img_url, data.img_url) && C1907tw.OooO00o(this.love_number, data.love_number) && C1907tw.OooO00o(this.ltype, data.ltype) && C1907tw.OooO00o(this.movie_time, data.movie_time) && this.play_time_num_hand == data.play_time_num_hand && this.play_time_num_self == data.play_time_num_self && this.play_time_num_total == data.play_time_num_total && this.play_time_sgin == data.play_time_sgin && C1907tw.OooO00o(this.show_time, data.show_time) && C1907tw.OooO00o(this.subtitle, data.subtitle) && C1907tw.OooO00o(this.title, data.title);
            }

            public final String getCreated_at() {
                return this.created_at;
            }

            public final int getDate_number() {
                return this.date_number;
            }

            public final int getId() {
                return this.f929id;
            }

            public final String getImg_url() {
                return this.img_url;
            }

            public final String getLove_number() {
                return this.love_number;
            }

            public final String getLtype() {
                return this.ltype;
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
                String str = this.created_at;
                int i = 0;
                int hashCode = (((((str != null ? str.hashCode() : 0) * 31) + this.date_number) * 31) + this.f929id) * 31;
                String str2 = this.img_url;
                int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                String str3 = this.love_number;
                int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                String str4 = this.ltype;
                int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
                String str5 = this.movie_time;
                int hashCode5 = (((((((((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.play_time_num_hand) * 31) + this.play_time_num_self) * 31) + this.play_time_num_total) * 31) + this.play_time_sgin) * 31;
                String str6 = this.show_time;
                int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
                String str7 = this.subtitle;
                int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
                String str8 = this.title;
                if (str8 != null) {
                    i = str8.hashCode();
                }
                return hashCode7 + i;
            }

            public String toString() {
                return "Data(created_at=" + this.created_at + ", date_number=" + this.date_number + ", id=" + this.f929id + ", img_url=" + this.img_url + ", love_number=" + this.love_number + ", ltype=" + this.ltype + ", movie_time=" + this.movie_time + ", play_time_num_hand=" + this.play_time_num_hand + ", play_time_num_self=" + this.play_time_num_self + ", play_time_num_total=" + this.play_time_num_total + ", play_time_sgin=" + this.play_time_sgin + ", show_time=" + this.show_time + ", subtitle=" + this.subtitle + ", title=" + this.title + ")";
            }
        }

        public NewHot(int i, List<Data> list, int i2, int i3, int i4) {
            C1907tw.OooO0o0(list, "data");
            this.current_page = i;
            this.data = list;
            this.from = i2;
            this.per_page = i3;
            this.f928to = i4;
        }

        public static /* synthetic */ NewHot copy$default(NewHot newHot, int i, List list, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = newHot.current_page;
            }
            List<Data> list2 = list;
            if ((i5 & 2) != 0) {
                list2 = newHot.data;
            }
            List list3 = list2;
            if ((i5 & 4) != 0) {
                i2 = newHot.from;
            }
            int i6 = i2;
            if ((i5 & 8) != 0) {
                i3 = newHot.per_page;
            }
            int i7 = i3;
            if ((i5 & 16) != 0) {
                i4 = newHot.f928to;
            }
            return newHot.copy(i, list3, i6, i7, i4);
        }

        public final int component1() {
            return this.current_page;
        }

        public final List<Data> component2() {
            return this.data;
        }

        public final int component3() {
            return this.from;
        }

        public final int component4() {
            return this.per_page;
        }

        public final int component5() {
            return this.f928to;
        }

        public final NewHot copy(int i, List<Data> list, int i2, int i3, int i4) {
            C1907tw.OooO0o0(list, "data");
            return new NewHot(i, list, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NewHot)) {
                return false;
            }
            NewHot newHot = (NewHot) obj;
            return this.current_page == newHot.current_page && C1907tw.OooO00o(this.data, newHot.data) && this.from == newHot.from && this.per_page == newHot.per_page && this.f928to == newHot.f928to;
        }

        public final int getCurrent_page() {
            return this.current_page;
        }

        public final List<Data> getData() {
            return this.data;
        }

        public final int getFrom() {
            return this.from;
        }

        public final int getPer_page() {
            return this.per_page;
        }

        public final int getTo() {
            return this.f928to;
        }

        public int hashCode() {
            int i = this.current_page * 31;
            List<Data> list = this.data;
            return ((((((i + (list != null ? list.hashCode() : 0)) * 31) + this.from) * 31) + this.per_page) * 31) + this.f928to;
        }

        public String toString() {
            return "NewHot(current_page=" + this.current_page + ", data=" + this.data + ", from=" + this.from + ", per_page=" + this.per_page + ", to=" + this.f928to + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Recommend {
        public final String img_url;
        public final int library_id;
        public final String ltype;
        public final String movie_time;
        public final int play_time_num_hand;
        public final int play_time_num_self;
        public final int play_time_num_total;
        public final int play_time_sgin;
        public final String subtitle;
        public final String title;

        public Recommend(String str, int i, String str2, String str3, int i2, int i3, int i4, int i5, String str4, String str5) {
            C1907tw.OooO0o0(str, "img_url");
            C1907tw.OooO0o0(str2, "ltype");
            C1907tw.OooO0o0(str3, "movie_time");
            C1907tw.OooO0o0(str4, "subtitle");
            C1907tw.OooO0o0(str5, "title");
            this.img_url = str;
            this.library_id = i;
            this.ltype = str2;
            this.movie_time = str3;
            this.play_time_num_hand = i2;
            this.play_time_num_self = i3;
            this.play_time_num_total = i4;
            this.play_time_sgin = i5;
            this.subtitle = str4;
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
            return this.ltype;
        }

        public final String component4() {
            return this.movie_time;
        }

        public final int component5() {
            return this.play_time_num_hand;
        }

        public final int component6() {
            return this.play_time_num_self;
        }

        public final int component7() {
            return this.play_time_num_total;
        }

        public final int component8() {
            return this.play_time_sgin;
        }

        public final String component9() {
            return this.subtitle;
        }

        public final Recommend copy(String str, int i, String str2, String str3, int i2, int i3, int i4, int i5, String str4, String str5) {
            C1907tw.OooO0o0(str, "img_url");
            C1907tw.OooO0o0(str2, "ltype");
            C1907tw.OooO0o0(str3, "movie_time");
            C1907tw.OooO0o0(str4, "subtitle");
            C1907tw.OooO0o0(str5, "title");
            return new Recommend(str, i, str2, str3, i2, i3, i4, i5, str4, str5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Recommend)) {
                return false;
            }
            Recommend recommend = (Recommend) obj;
            return C1907tw.OooO00o(this.img_url, recommend.img_url) && this.library_id == recommend.library_id && C1907tw.OooO00o(this.ltype, recommend.ltype) && C1907tw.OooO00o(this.movie_time, recommend.movie_time) && this.play_time_num_hand == recommend.play_time_num_hand && this.play_time_num_self == recommend.play_time_num_self && this.play_time_num_total == recommend.play_time_num_total && this.play_time_sgin == recommend.play_time_sgin && C1907tw.OooO00o(this.subtitle, recommend.subtitle) && C1907tw.OooO00o(this.title, recommend.title);
        }

        public final String getImg_url() {
            return this.img_url;
        }

        public final int getLibrary_id() {
            return this.library_id;
        }

        public final String getLtype() {
            return this.ltype;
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

        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.img_url;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.library_id) * 31;
            String str2 = this.ltype;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.movie_time;
            int hashCode3 = (((((((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.play_time_num_hand) * 31) + this.play_time_num_self) * 31) + this.play_time_num_total) * 31) + this.play_time_sgin) * 31;
            String str4 = this.subtitle;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.title;
            if (str5 != null) {
                i = str5.hashCode();
            }
            return hashCode4 + i;
        }

        public String toString() {
            return "Recommend(img_url=" + this.img_url + ", library_id=" + this.library_id + ", ltype=" + this.ltype + ", movie_time=" + this.movie_time + ", play_time_num_hand=" + this.play_time_num_hand + ", play_time_num_self=" + this.play_time_num_self + ", play_time_num_total=" + this.play_time_num_total + ", play_time_sgin=" + this.play_time_sgin + ", subtitle=" + this.subtitle + ", title=" + this.title + ")";
        }
    }

    public FindEntity(List<HotTag> list, NewHot newHot, List<Recommend> list2) {
        C1907tw.OooO0o0(list, "hotTag");
        C1907tw.OooO0o0(newHot, "newHot");
        C1907tw.OooO0o0(list2, "recommend");
        this.hotTag = list;
        this.newHot = newHot;
        this.recommend = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FindEntity copy$default(FindEntity findEntity, List list, NewHot newHot, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = findEntity.hotTag;
        }
        if ((i & 2) != 0) {
            newHot = findEntity.newHot;
        }
        if ((i & 4) != 0) {
            list2 = findEntity.recommend;
        }
        return findEntity.copy(list, newHot, list2);
    }

    public final List<HotTag> component1() {
        return this.hotTag;
    }

    public final NewHot component2() {
        return this.newHot;
    }

    public final List<Recommend> component3() {
        return this.recommend;
    }

    public final FindEntity copy(List<HotTag> list, NewHot newHot, List<Recommend> list2) {
        C1907tw.OooO0o0(list, "hotTag");
        C1907tw.OooO0o0(newHot, "newHot");
        C1907tw.OooO0o0(list2, "recommend");
        return new FindEntity(list, newHot, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FindEntity)) {
            return false;
        }
        FindEntity findEntity = (FindEntity) obj;
        return C1907tw.OooO00o(this.hotTag, findEntity.hotTag) && C1907tw.OooO00o(this.newHot, findEntity.newHot) && C1907tw.OooO00o(this.recommend, findEntity.recommend);
    }

    public final List<HotTag> getHotTag() {
        return this.hotTag;
    }

    public final NewHot getNewHot() {
        return this.newHot;
    }

    public final List<Recommend> getRecommend() {
        return this.recommend;
    }

    public int hashCode() {
        List<HotTag> list = this.hotTag;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        NewHot newHot = this.newHot;
        int hashCode2 = (hashCode + (newHot != null ? newHot.hashCode() : 0)) * 31;
        List<Recommend> list2 = this.recommend;
        if (list2 != null) {
            i = list2.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "FindEntity(hotTag=" + this.hotTag + ", newHot=" + this.newHot + ", recommend=" + this.recommend + ")";
    }
}
