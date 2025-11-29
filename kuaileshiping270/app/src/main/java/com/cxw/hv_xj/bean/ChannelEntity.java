package com.cxw.hv_xj.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes5.dex */
public final class ChannelEntity {
    public final List<Actorrow> actorrows;
    public final Pageinfo pageinfo;
    public final Params params;
    public final List<Row> rows;
    public final String sample_params;

    /* loaded from: classes5.dex */
    public static final class Actorrow {
        public final String addtime;
        public final String age;
        public final String avatar;
        public final String coverpic;
        public final String cup;
        public final String downnum;
        public final String intro;
        public final String itemcount;
        public final String spid;
        public final String spname;
        public final String sptype;
        public final String updatetime;
        public final String upnum;

        public Actorrow(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
            C1907tw.OooO0o0(str, "addtime");
            C1907tw.OooO0o0(str2, "age");
            C1907tw.OooO0o0(str3, "avatar");
            C1907tw.OooO0o0(str4, "coverpic");
            C1907tw.OooO0o0(str5, "cup");
            C1907tw.OooO0o0(str6, "downnum");
            C1907tw.OooO0o0(str7, "intro");
            C1907tw.OooO0o0(str8, "itemcount");
            C1907tw.OooO0o0(str9, "spid");
            C1907tw.OooO0o0(str10, "spname");
            C1907tw.OooO0o0(str11, "sptype");
            C1907tw.OooO0o0(str12, "updatetime");
            C1907tw.OooO0o0(str13, "upnum");
            this.addtime = str;
            this.age = str2;
            this.avatar = str3;
            this.coverpic = str4;
            this.cup = str5;
            this.downnum = str6;
            this.intro = str7;
            this.itemcount = str8;
            this.spid = str9;
            this.spname = str10;
            this.sptype = str11;
            this.updatetime = str12;
            this.upnum = str13;
        }

        public final String component1() {
            return this.addtime;
        }

        public final String component10() {
            return this.spname;
        }

        public final String component11() {
            return this.sptype;
        }

        public final String component12() {
            return this.updatetime;
        }

        public final String component13() {
            return this.upnum;
        }

        public final String component2() {
            return this.age;
        }

        public final String component3() {
            return this.avatar;
        }

        public final String component4() {
            return this.coverpic;
        }

        public final String component5() {
            return this.cup;
        }

        public final String component6() {
            return this.downnum;
        }

        public final String component7() {
            return this.intro;
        }

        public final String component8() {
            return this.itemcount;
        }

        public final String component9() {
            return this.spid;
        }

        public final Actorrow copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13) {
            C1907tw.OooO0o0(str, "addtime");
            C1907tw.OooO0o0(str2, "age");
            C1907tw.OooO0o0(str3, "avatar");
            C1907tw.OooO0o0(str4, "coverpic");
            C1907tw.OooO0o0(str5, "cup");
            C1907tw.OooO0o0(str6, "downnum");
            C1907tw.OooO0o0(str7, "intro");
            C1907tw.OooO0o0(str8, "itemcount");
            C1907tw.OooO0o0(str9, "spid");
            C1907tw.OooO0o0(str10, "spname");
            C1907tw.OooO0o0(str11, "sptype");
            C1907tw.OooO0o0(str12, "updatetime");
            C1907tw.OooO0o0(str13, "upnum");
            return new Actorrow(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Actorrow)) {
                return false;
            }
            Actorrow actorrow = (Actorrow) obj;
            return C1907tw.OooO00o(this.addtime, actorrow.addtime) && C1907tw.OooO00o(this.age, actorrow.age) && C1907tw.OooO00o(this.avatar, actorrow.avatar) && C1907tw.OooO00o(this.coverpic, actorrow.coverpic) && C1907tw.OooO00o(this.cup, actorrow.cup) && C1907tw.OooO00o(this.downnum, actorrow.downnum) && C1907tw.OooO00o(this.intro, actorrow.intro) && C1907tw.OooO00o(this.itemcount, actorrow.itemcount) && C1907tw.OooO00o(this.spid, actorrow.spid) && C1907tw.OooO00o(this.spname, actorrow.spname) && C1907tw.OooO00o(this.sptype, actorrow.sptype) && C1907tw.OooO00o(this.updatetime, actorrow.updatetime) && C1907tw.OooO00o(this.upnum, actorrow.upnum);
        }

        public final String getAddtime() {
            return this.addtime;
        }

        public final String getAge() {
            return this.age;
        }

        public final String getAvatar() {
            return this.avatar;
        }

        public final String getCoverpic() {
            return this.coverpic;
        }

        public final String getCup() {
            return this.cup;
        }

        public final String getDownnum() {
            return this.downnum;
        }

        public final String getIntro() {
            return this.intro;
        }

        public final String getItemcount() {
            return this.itemcount;
        }

        public final String getSpid() {
            return this.spid;
        }

        public final String getSpname() {
            return this.spname;
        }

        public final String getSptype() {
            return this.sptype;
        }

        public final String getUpdatetime() {
            return this.updatetime;
        }

        public final String getUpnum() {
            return this.upnum;
        }

        public int hashCode() {
            String str = this.addtime;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.age;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.avatar;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.coverpic;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.cup;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.downnum;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.intro;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.itemcount;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.spid;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.spname;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.sptype;
            int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.updatetime;
            int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.upnum;
            if (str13 != null) {
                i = str13.hashCode();
            }
            return hashCode12 + i;
        }

        public String toString() {
            return "Actorrow(addtime=" + this.addtime + ", age=" + this.age + ", avatar=" + this.avatar + ", coverpic=" + this.coverpic + ", cup=" + this.cup + ", downnum=" + this.downnum + ", intro=" + this.intro + ", itemcount=" + this.itemcount + ", spid=" + this.spid + ", spname=" + this.spname + ", sptype=" + this.sptype + ", updatetime=" + this.updatetime + ", upnum=" + this.upnum + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Pageinfo {
        public final String curr_url;
        public final int end;
        public final String first_url;
        public final String last_url;
        public final int next;
        public final String next_url;
        public final int page;
        public final String page_url;
        public final List<Integer> pages;
        public final int pagesize;
        public final List<Plist> plist;
        public final int prev;
        public final String prev_url;
        public final int start;
        public final int total;
        public final int totalpage;

        /* loaded from: classes5.dex */
        public static final class Plist {
            public final int page;
            public final String pos;
            public final String url;

            public Plist(int i, String str, String str2) {
                C1907tw.OooO0o0(str, "pos");
                C1907tw.OooO0o0(str2, "url");
                this.page = i;
                this.pos = str;
                this.url = str2;
            }

            public static /* synthetic */ Plist copy$default(Plist plist, int i, String str, String str2, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = plist.page;
                }
                if ((i2 & 2) != 0) {
                    str = plist.pos;
                }
                if ((i2 & 4) != 0) {
                    str2 = plist.url;
                }
                return plist.copy(i, str, str2);
            }

            public final int component1() {
                return this.page;
            }

            public final String component2() {
                return this.pos;
            }

            public final String component3() {
                return this.url;
            }

            public final Plist copy(int i, String str, String str2) {
                C1907tw.OooO0o0(str, "pos");
                C1907tw.OooO0o0(str2, "url");
                return new Plist(i, str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Plist)) {
                    return false;
                }
                Plist plist = (Plist) obj;
                return this.page == plist.page && C1907tw.OooO00o(this.pos, plist.pos) && C1907tw.OooO00o(this.url, plist.url);
            }

            public final int getPage() {
                return this.page;
            }

            public final String getPos() {
                return this.pos;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                int i = this.page * 31;
                String str = this.pos;
                int i2 = 0;
                int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
                String str2 = this.url;
                if (str2 != null) {
                    i2 = str2.hashCode();
                }
                return hashCode + i2;
            }

            public String toString() {
                return "Plist(page=" + this.page + ", pos=" + this.pos + ", url=" + this.url + ")";
            }
        }

        public Pageinfo(String str, int i, String str2, String str3, int i2, String str4, int i3, String str5, List<Integer> list, int i4, List<Plist> list2, int i5, String str6, int i6, int i7, int i8) {
            C1907tw.OooO0o0(str, "curr_url");
            C1907tw.OooO0o0(str2, "first_url");
            C1907tw.OooO0o0(str3, "last_url");
            C1907tw.OooO0o0(str4, "next_url");
            C1907tw.OooO0o0(str5, "page_url");
            C1907tw.OooO0o0(list, NotificationCompat.WearableExtender.KEY_PAGES);
            C1907tw.OooO0o0(list2, "plist");
            C1907tw.OooO0o0(str6, "prev_url");
            this.curr_url = str;
            this.end = i;
            this.first_url = str2;
            this.last_url = str3;
            this.next = i2;
            this.next_url = str4;
            this.page = i3;
            this.page_url = str5;
            this.pages = list;
            this.pagesize = i4;
            this.plist = list2;
            this.prev = i5;
            this.prev_url = str6;
            this.start = i6;
            this.total = i7;
            this.totalpage = i8;
        }

        public final String component1() {
            return this.curr_url;
        }

        public final int component10() {
            return this.pagesize;
        }

        public final List<Plist> component11() {
            return this.plist;
        }

        public final int component12() {
            return this.prev;
        }

        public final String component13() {
            return this.prev_url;
        }

        public final int component14() {
            return this.start;
        }

        public final int component15() {
            return this.total;
        }

        public final int component16() {
            return this.totalpage;
        }

        public final int component2() {
            return this.end;
        }

        public final String component3() {
            return this.first_url;
        }

        public final String component4() {
            return this.last_url;
        }

        public final int component5() {
            return this.next;
        }

        public final String component6() {
            return this.next_url;
        }

        public final int component7() {
            return this.page;
        }

        public final String component8() {
            return this.page_url;
        }

        public final List<Integer> component9() {
            return this.pages;
        }

        public final Pageinfo copy(String str, int i, String str2, String str3, int i2, String str4, int i3, String str5, List<Integer> list, int i4, List<Plist> list2, int i5, String str6, int i6, int i7, int i8) {
            C1907tw.OooO0o0(str, "curr_url");
            C1907tw.OooO0o0(str2, "first_url");
            C1907tw.OooO0o0(str3, "last_url");
            C1907tw.OooO0o0(str4, "next_url");
            C1907tw.OooO0o0(str5, "page_url");
            C1907tw.OooO0o0(list, NotificationCompat.WearableExtender.KEY_PAGES);
            C1907tw.OooO0o0(list2, "plist");
            C1907tw.OooO0o0(str6, "prev_url");
            return new Pageinfo(str, i, str2, str3, i2, str4, i3, str5, list, i4, list2, i5, str6, i6, i7, i8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Pageinfo)) {
                return false;
            }
            Pageinfo pageinfo = (Pageinfo) obj;
            return C1907tw.OooO00o(this.curr_url, pageinfo.curr_url) && this.end == pageinfo.end && C1907tw.OooO00o(this.first_url, pageinfo.first_url) && C1907tw.OooO00o(this.last_url, pageinfo.last_url) && this.next == pageinfo.next && C1907tw.OooO00o(this.next_url, pageinfo.next_url) && this.page == pageinfo.page && C1907tw.OooO00o(this.page_url, pageinfo.page_url) && C1907tw.OooO00o(this.pages, pageinfo.pages) && this.pagesize == pageinfo.pagesize && C1907tw.OooO00o(this.plist, pageinfo.plist) && this.prev == pageinfo.prev && C1907tw.OooO00o(this.prev_url, pageinfo.prev_url) && this.start == pageinfo.start && this.total == pageinfo.total && this.totalpage == pageinfo.totalpage;
        }

        public final String getCurr_url() {
            return this.curr_url;
        }

        public final int getEnd() {
            return this.end;
        }

        public final String getFirst_url() {
            return this.first_url;
        }

        public final String getLast_url() {
            return this.last_url;
        }

        public final int getNext() {
            return this.next;
        }

        public final String getNext_url() {
            return this.next_url;
        }

        public final int getPage() {
            return this.page;
        }

        public final String getPage_url() {
            return this.page_url;
        }

        public final List<Integer> getPages() {
            return this.pages;
        }

        public final int getPagesize() {
            return this.pagesize;
        }

        public final List<Plist> getPlist() {
            return this.plist;
        }

        public final int getPrev() {
            return this.prev;
        }

        public final String getPrev_url() {
            return this.prev_url;
        }

        public final int getStart() {
            return this.start;
        }

        public final int getTotal() {
            return this.total;
        }

        public final int getTotalpage() {
            return this.totalpage;
        }

        public int hashCode() {
            String str = this.curr_url;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.end) * 31;
            String str2 = this.first_url;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.last_url;
            int hashCode3 = (((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.next) * 31;
            String str4 = this.next_url;
            int hashCode4 = (((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.page) * 31;
            String str5 = this.page_url;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            List<Integer> list = this.pages;
            int hashCode6 = (((hashCode5 + (list != null ? list.hashCode() : 0)) * 31) + this.pagesize) * 31;
            List<Plist> list2 = this.plist;
            int hashCode7 = (((hashCode6 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.prev) * 31;
            String str6 = this.prev_url;
            if (str6 != null) {
                i = str6.hashCode();
            }
            return ((((((hashCode7 + i) * 31) + this.start) * 31) + this.total) * 31) + this.totalpage;
        }

        public String toString() {
            return "Pageinfo(curr_url=" + this.curr_url + ", end=" + this.end + ", first_url=" + this.first_url + ", last_url=" + this.last_url + ", next=" + this.next + ", next_url=" + this.next_url + ", page=" + this.page + ", page_url=" + this.page_url + ", pages=" + this.pages + ", pagesize=" + this.pagesize + ", plist=" + this.plist + ", prev=" + this.prev + ", prev_url=" + this.prev_url + ", start=" + this.start + ", total=" + this.total + ", totalpage=" + this.totalpage + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Params {
        public final String orderby;
        public final String page;
        public final String sptype;

        public Params(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "orderby");
            C1907tw.OooO0o0(str2, "page");
            C1907tw.OooO0o0(str3, "sptype");
            this.orderby = str;
            this.page = str2;
            this.sptype = str3;
        }

        public static /* synthetic */ Params copy$default(Params params, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = params.orderby;
            }
            if ((i & 2) != 0) {
                str2 = params.page;
            }
            if ((i & 4) != 0) {
                str3 = params.sptype;
            }
            return params.copy(str, str2, str3);
        }

        public final String component1() {
            return this.orderby;
        }

        public final String component2() {
            return this.page;
        }

        public final String component3() {
            return this.sptype;
        }

        public final Params copy(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "orderby");
            C1907tw.OooO0o0(str2, "page");
            C1907tw.OooO0o0(str3, "sptype");
            return new Params(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return C1907tw.OooO00o(this.orderby, params.orderby) && C1907tw.OooO00o(this.page, params.page) && C1907tw.OooO00o(this.sptype, params.sptype);
        }

        public final String getOrderby() {
            return this.orderby;
        }

        public final String getPage() {
            return this.page;
        }

        public final String getSptype() {
            return this.sptype;
        }

        public int hashCode() {
            String str = this.orderby;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.page;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.sptype;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "Params(orderby=" + this.orderby + ", page=" + this.page + ", sptype=" + this.sptype + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Row {
        public final String addtime;
        public final String age;
        public final String avatar;
        public final String coverpic;
        public final String cup;
        public final String downnum;
        public final String intro;
        public final String itemcount;
        public final String spid;
        public final String spname;
        public final String sptype;
        public final String updatetime;
        public final String upnum;
        public final List<Vod> vodrows;

        public Row(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, List<Vod> list) {
            C1907tw.OooO0o0(str, "addtime");
            C1907tw.OooO0o0(str2, "age");
            C1907tw.OooO0o0(str3, "avatar");
            C1907tw.OooO0o0(str4, "coverpic");
            C1907tw.OooO0o0(str5, "cup");
            C1907tw.OooO0o0(str6, "downnum");
            C1907tw.OooO0o0(str7, "intro");
            C1907tw.OooO0o0(str8, "itemcount");
            C1907tw.OooO0o0(str9, "spid");
            C1907tw.OooO0o0(str10, "spname");
            C1907tw.OooO0o0(str11, "sptype");
            C1907tw.OooO0o0(str12, "updatetime");
            C1907tw.OooO0o0(str13, "upnum");
            C1907tw.OooO0o0(list, "vodrows");
            this.addtime = str;
            this.age = str2;
            this.avatar = str3;
            this.coverpic = str4;
            this.cup = str5;
            this.downnum = str6;
            this.intro = str7;
            this.itemcount = str8;
            this.spid = str9;
            this.spname = str10;
            this.sptype = str11;
            this.updatetime = str12;
            this.upnum = str13;
            this.vodrows = list;
        }

        public final String component1() {
            return this.addtime;
        }

        public final String component10() {
            return this.spname;
        }

        public final String component11() {
            return this.sptype;
        }

        public final String component12() {
            return this.updatetime;
        }

        public final String component13() {
            return this.upnum;
        }

        public final List<Vod> component14() {
            return this.vodrows;
        }

        public final String component2() {
            return this.age;
        }

        public final String component3() {
            return this.avatar;
        }

        public final String component4() {
            return this.coverpic;
        }

        public final String component5() {
            return this.cup;
        }

        public final String component6() {
            return this.downnum;
        }

        public final String component7() {
            return this.intro;
        }

        public final String component8() {
            return this.itemcount;
        }

        public final String component9() {
            return this.spid;
        }

        public final Row copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, List<Vod> list) {
            C1907tw.OooO0o0(str, "addtime");
            C1907tw.OooO0o0(str2, "age");
            C1907tw.OooO0o0(str3, "avatar");
            C1907tw.OooO0o0(str4, "coverpic");
            C1907tw.OooO0o0(str5, "cup");
            C1907tw.OooO0o0(str6, "downnum");
            C1907tw.OooO0o0(str7, "intro");
            C1907tw.OooO0o0(str8, "itemcount");
            C1907tw.OooO0o0(str9, "spid");
            C1907tw.OooO0o0(str10, "spname");
            C1907tw.OooO0o0(str11, "sptype");
            C1907tw.OooO0o0(str12, "updatetime");
            C1907tw.OooO0o0(str13, "upnum");
            C1907tw.OooO0o0(list, "vodrows");
            return new Row(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Row)) {
                return false;
            }
            Row row = (Row) obj;
            return C1907tw.OooO00o(this.addtime, row.addtime) && C1907tw.OooO00o(this.age, row.age) && C1907tw.OooO00o(this.avatar, row.avatar) && C1907tw.OooO00o(this.coverpic, row.coverpic) && C1907tw.OooO00o(this.cup, row.cup) && C1907tw.OooO00o(this.downnum, row.downnum) && C1907tw.OooO00o(this.intro, row.intro) && C1907tw.OooO00o(this.itemcount, row.itemcount) && C1907tw.OooO00o(this.spid, row.spid) && C1907tw.OooO00o(this.spname, row.spname) && C1907tw.OooO00o(this.sptype, row.sptype) && C1907tw.OooO00o(this.updatetime, row.updatetime) && C1907tw.OooO00o(this.upnum, row.upnum) && C1907tw.OooO00o(this.vodrows, row.vodrows);
        }

        public final String getAddtime() {
            return this.addtime;
        }

        public final String getAge() {
            return this.age;
        }

        public final String getAvatar() {
            return this.avatar;
        }

        public final String getCoverpic() {
            return this.coverpic;
        }

        public final String getCup() {
            return this.cup;
        }

        public final String getDownnum() {
            return this.downnum;
        }

        public final String getIntro() {
            return this.intro;
        }

        public final String getItemcount() {
            return this.itemcount;
        }

        public final String getSpid() {
            return this.spid;
        }

        public final String getSpname() {
            return this.spname;
        }

        public final String getSptype() {
            return this.sptype;
        }

        public final String getUpdatetime() {
            return this.updatetime;
        }

        public final String getUpnum() {
            return this.upnum;
        }

        public final List<Vod> getVodrows() {
            return this.vodrows;
        }

        public int hashCode() {
            String str = this.addtime;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.age;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.avatar;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.coverpic;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.cup;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.downnum;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.intro;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.itemcount;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.spid;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.spname;
            int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
            String str11 = this.sptype;
            int hashCode11 = (hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31;
            String str12 = this.updatetime;
            int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
            String str13 = this.upnum;
            int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
            List<Vod> list = this.vodrows;
            if (list != null) {
                i = list.hashCode();
            }
            return hashCode13 + i;
        }

        public String toString() {
            return "Row(addtime=" + this.addtime + ", age=" + this.age + ", avatar=" + this.avatar + ", coverpic=" + this.coverpic + ", cup=" + this.cup + ", downnum=" + this.downnum + ", intro=" + this.intro + ", itemcount=" + this.itemcount + ", spid=" + this.spid + ", spname=" + this.spname + ", sptype=" + this.sptype + ", updatetime=" + this.updatetime + ", upnum=" + this.upnum + ", vodrows=" + this.vodrows + ")";
        }
    }

    public ChannelEntity(List<Actorrow> list, Pageinfo pageinfo, Params params, List<Row> list2, String str) {
        C1907tw.OooO0o0(list, "actorrows");
        C1907tw.OooO0o0(pageinfo, "pageinfo");
        C1907tw.OooO0o0(params, "params");
        C1907tw.OooO0o0(list2, "rows");
        C1907tw.OooO0o0(str, "sample_params");
        this.actorrows = list;
        this.pageinfo = pageinfo;
        this.params = params;
        this.rows = list2;
        this.sample_params = str;
    }

    public static /* synthetic */ ChannelEntity copy$default(ChannelEntity channelEntity, List list, Pageinfo pageinfo, Params params, List list2, String str, int i, Object obj) {
        List<Actorrow> list3 = list;
        if ((i & 1) != 0) {
            list3 = channelEntity.actorrows;
        }
        if ((i & 2) != 0) {
            pageinfo = channelEntity.pageinfo;
        }
        Pageinfo pageinfo2 = pageinfo;
        if ((i & 4) != 0) {
            params = channelEntity.params;
        }
        Params params2 = params;
        List<Row> list4 = list2;
        if ((i & 8) != 0) {
            list4 = channelEntity.rows;
        }
        List list5 = list4;
        if ((i & 16) != 0) {
            str = channelEntity.sample_params;
        }
        return channelEntity.copy(list3, pageinfo2, params2, list5, str);
    }

    public final List<Actorrow> component1() {
        return this.actorrows;
    }

    public final Pageinfo component2() {
        return this.pageinfo;
    }

    public final Params component3() {
        return this.params;
    }

    public final List<Row> component4() {
        return this.rows;
    }

    public final String component5() {
        return this.sample_params;
    }

    public final ChannelEntity copy(List<Actorrow> list, Pageinfo pageinfo, Params params, List<Row> list2, String str) {
        C1907tw.OooO0o0(list, "actorrows");
        C1907tw.OooO0o0(pageinfo, "pageinfo");
        C1907tw.OooO0o0(params, "params");
        C1907tw.OooO0o0(list2, "rows");
        C1907tw.OooO0o0(str, "sample_params");
        return new ChannelEntity(list, pageinfo, params, list2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelEntity)) {
            return false;
        }
        ChannelEntity channelEntity = (ChannelEntity) obj;
        return C1907tw.OooO00o(this.actorrows, channelEntity.actorrows) && C1907tw.OooO00o(this.pageinfo, channelEntity.pageinfo) && C1907tw.OooO00o(this.params, channelEntity.params) && C1907tw.OooO00o(this.rows, channelEntity.rows) && C1907tw.OooO00o(this.sample_params, channelEntity.sample_params);
    }

    public final List<Actorrow> getActorrows() {
        return this.actorrows;
    }

    public final Pageinfo getPageinfo() {
        return this.pageinfo;
    }

    public final Params getParams() {
        return this.params;
    }

    public final List<Row> getRows() {
        return this.rows;
    }

    public final String getSample_params() {
        return this.sample_params;
    }

    public int hashCode() {
        List<Actorrow> list = this.actorrows;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        Pageinfo pageinfo = this.pageinfo;
        int hashCode2 = (hashCode + (pageinfo != null ? pageinfo.hashCode() : 0)) * 31;
        Params params = this.params;
        int hashCode3 = (hashCode2 + (params != null ? params.hashCode() : 0)) * 31;
        List<Row> list2 = this.rows;
        int hashCode4 = (hashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31;
        String str = this.sample_params;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode4 + i;
    }

    public String toString() {
        return "ChannelEntity(actorrows=" + this.actorrows + ", pageinfo=" + this.pageinfo + ", params=" + this.params + ", rows=" + this.rows + ", sample_params=" + this.sample_params + ")";
    }
}
