package com.cxw.hv_xj.bean;

import androidx.core.app.NotificationCompat;
import com.google.android.exoplayer2.extractor.flv.ScriptTagPayloadReader;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;

/* loaded from: classes5.dex */
public final class ClassifyEntity {
    public final String action;
    public final List<Area> areas;
    public final List<Category> categories;
    public final List<Definition> definitions;
    public final List<Duration> durations;
    public final List<Freetype> freetypes;
    public final List<Langvoice> langvoices;
    public final List<Mosaic> mosaics;
    public final int now;
    public final List<Order> orders;
    public final Pageinfo pageinfo;
    public final Params params;
    public final String sample_params;
    public final List<Vod> vodrows;
    public final List<Year> years;

    /* loaded from: classes5.dex */
    public static final class Area {
        public final String areaid;
        public final String areaname;
        public final String sortnum;

        public Area(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "areaid");
            C1907tw.OooO0o0(str2, "areaname");
            C1907tw.OooO0o0(str3, "sortnum");
            this.areaid = str;
            this.areaname = str2;
            this.sortnum = str3;
        }

        public static /* synthetic */ Area copy$default(Area area, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = area.areaid;
            }
            if ((i & 2) != 0) {
                str2 = area.areaname;
            }
            if ((i & 4) != 0) {
                str3 = area.sortnum;
            }
            return area.copy(str, str2, str3);
        }

        public final String component1() {
            return this.areaid;
        }

        public final String component2() {
            return this.areaname;
        }

        public final String component3() {
            return this.sortnum;
        }

        public final Area copy(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "areaid");
            C1907tw.OooO0o0(str2, "areaname");
            C1907tw.OooO0o0(str3, "sortnum");
            return new Area(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Area)) {
                return false;
            }
            Area area = (Area) obj;
            return C1907tw.OooO00o(this.areaid, area.areaid) && C1907tw.OooO00o(this.areaname, area.areaname) && C1907tw.OooO00o(this.sortnum, area.sortnum);
        }

        public final String getAreaid() {
            return this.areaid;
        }

        public final String getAreaname() {
            return this.areaname;
        }

        public final String getSortnum() {
            return this.sortnum;
        }

        public int hashCode() {
            String str = this.areaid;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.areaname;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.sortnum;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "Area(areaid=" + this.areaid + ", areaname=" + this.areaname + ", sortnum=" + this.sortnum + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Category {
        public final String cateid;
        public final String catename;
        public final String parentid;
        public final String uuid;

        public Category(String str, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, "cateid");
            C1907tw.OooO0o0(str2, "catename");
            C1907tw.OooO0o0(str3, "parentid");
            C1907tw.OooO0o0(str4, "uuid");
            this.cateid = str;
            this.catename = str2;
            this.parentid = str3;
            this.uuid = str4;
        }

        public static /* synthetic */ Category copy$default(Category category, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = category.cateid;
            }
            if ((i & 2) != 0) {
                str2 = category.catename;
            }
            if ((i & 4) != 0) {
                str3 = category.parentid;
            }
            if ((i & 8) != 0) {
                str4 = category.uuid;
            }
            return category.copy(str, str2, str3, str4);
        }

        public final String component1() {
            return this.cateid;
        }

        public final String component2() {
            return this.catename;
        }

        public final String component3() {
            return this.parentid;
        }

        public final String component4() {
            return this.uuid;
        }

        public final Category copy(String str, String str2, String str3, String str4) {
            C1907tw.OooO0o0(str, "cateid");
            C1907tw.OooO0o0(str2, "catename");
            C1907tw.OooO0o0(str3, "parentid");
            C1907tw.OooO0o0(str4, "uuid");
            return new Category(str, str2, str3, str4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Category)) {
                return false;
            }
            Category category = (Category) obj;
            return C1907tw.OooO00o(this.cateid, category.cateid) && C1907tw.OooO00o(this.catename, category.catename) && C1907tw.OooO00o(this.parentid, category.parentid) && C1907tw.OooO00o(this.uuid, category.uuid);
        }

        public final String getCateid() {
            return this.cateid;
        }

        public final String getCatename() {
            return this.catename;
        }

        public final String getParentid() {
            return this.parentid;
        }

        public final String getUuid() {
            return this.uuid;
        }

        public int hashCode() {
            String str = this.cateid;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.catename;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.parentid;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.uuid;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return hashCode3 + i;
        }

        public String toString() {
            return "Category(cateid=" + this.cateid + ", catename=" + this.catename + ", parentid=" + this.parentid + ", uuid=" + this.uuid + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Definition {
        public final int keyid;
        public final String value;

        public Definition(int i, String str) {
            C1907tw.OooO0o0(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            this.keyid = i;
            this.value = str;
        }

        public static /* synthetic */ Definition copy$default(Definition definition, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = definition.keyid;
            }
            if ((i2 & 2) != 0) {
                str = definition.value;
            }
            return definition.copy(i, str);
        }

        public final int component1() {
            return this.keyid;
        }

        public final String component2() {
            return this.value;
        }

        public final Definition copy(int i, String str) {
            C1907tw.OooO0o0(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            return new Definition(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Definition)) {
                return false;
            }
            Definition definition = (Definition) obj;
            return this.keyid == definition.keyid && C1907tw.OooO00o(this.value, definition.value);
        }

        public final int getKeyid() {
            return this.keyid;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i = this.keyid * 31;
            String str = this.value;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Definition(keyid=" + this.keyid + ", value=" + this.value + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Duration {
        public final int keyid;
        public final String value;

        public Duration(int i, String str) {
            C1907tw.OooO0o0(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            this.keyid = i;
            this.value = str;
        }

        public static /* synthetic */ Duration copy$default(Duration duration, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = duration.keyid;
            }
            if ((i2 & 2) != 0) {
                str = duration.value;
            }
            return duration.copy(i, str);
        }

        public final int component1() {
            return this.keyid;
        }

        public final String component2() {
            return this.value;
        }

        public final Duration copy(int i, String str) {
            C1907tw.OooO0o0(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            return new Duration(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Duration)) {
                return false;
            }
            Duration duration = (Duration) obj;
            return this.keyid == duration.keyid && C1907tw.OooO00o(this.value, duration.value);
        }

        public final int getKeyid() {
            return this.keyid;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i = this.keyid * 31;
            String str = this.value;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Duration(keyid=" + this.keyid + ", value=" + this.value + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Freetype {
        public final int keyid;
        public final String value;

        public Freetype(int i, String str) {
            C1907tw.OooO0o0(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            this.keyid = i;
            this.value = str;
        }

        public static /* synthetic */ Freetype copy$default(Freetype freetype, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = freetype.keyid;
            }
            if ((i2 & 2) != 0) {
                str = freetype.value;
            }
            return freetype.copy(i, str);
        }

        public final int component1() {
            return this.keyid;
        }

        public final String component2() {
            return this.value;
        }

        public final Freetype copy(int i, String str) {
            C1907tw.OooO0o0(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            return new Freetype(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Freetype)) {
                return false;
            }
            Freetype freetype = (Freetype) obj;
            return this.keyid == freetype.keyid && C1907tw.OooO00o(this.value, freetype.value);
        }

        public final int getKeyid() {
            return this.keyid;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i = this.keyid * 31;
            String str = this.value;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Freetype(keyid=" + this.keyid + ", value=" + this.value + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Langvoice {
        public final int keyid;
        public final String value;

        public Langvoice(int i, String str) {
            C1907tw.OooO0o0(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            this.keyid = i;
            this.value = str;
        }

        public static /* synthetic */ Langvoice copy$default(Langvoice langvoice, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = langvoice.keyid;
            }
            if ((i2 & 2) != 0) {
                str = langvoice.value;
            }
            return langvoice.copy(i, str);
        }

        public final int component1() {
            return this.keyid;
        }

        public final String component2() {
            return this.value;
        }

        public final Langvoice copy(int i, String str) {
            C1907tw.OooO0o0(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            return new Langvoice(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Langvoice)) {
                return false;
            }
            Langvoice langvoice = (Langvoice) obj;
            return this.keyid == langvoice.keyid && C1907tw.OooO00o(this.value, langvoice.value);
        }

        public final int getKeyid() {
            return this.keyid;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i = this.keyid * 31;
            String str = this.value;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Langvoice(keyid=" + this.keyid + ", value=" + this.value + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Mosaic {
        public final int keyid;
        public final String value;

        public Mosaic(int i, String str) {
            C1907tw.OooO0o0(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            this.keyid = i;
            this.value = str;
        }

        public static /* synthetic */ Mosaic copy$default(Mosaic mosaic, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = mosaic.keyid;
            }
            if ((i2 & 2) != 0) {
                str = mosaic.value;
            }
            return mosaic.copy(i, str);
        }

        public final int component1() {
            return this.keyid;
        }

        public final String component2() {
            return this.value;
        }

        public final Mosaic copy(int i, String str) {
            C1907tw.OooO0o0(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            return new Mosaic(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Mosaic)) {
                return false;
            }
            Mosaic mosaic = (Mosaic) obj;
            return this.keyid == mosaic.keyid && C1907tw.OooO00o(this.value, mosaic.value);
        }

        public final int getKeyid() {
            return this.keyid;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i = this.keyid * 31;
            String str = this.value;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Mosaic(keyid=" + this.keyid + ", value=" + this.value + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Order {
        public final int keyid;
        public final String value;

        public Order(int i, String str) {
            C1907tw.OooO0o0(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            this.keyid = i;
            this.value = str;
        }

        public static /* synthetic */ Order copy$default(Order order, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = order.keyid;
            }
            if ((i2 & 2) != 0) {
                str = order.value;
            }
            return order.copy(i, str);
        }

        public final int component1() {
            return this.keyid;
        }

        public final String component2() {
            return this.value;
        }

        public final Order copy(int i, String str) {
            C1907tw.OooO0o0(str, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            return new Order(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Order)) {
                return false;
            }
            Order order = (Order) obj;
            return this.keyid == order.keyid && C1907tw.OooO00o(this.value, order.value);
        }

        public final int getKeyid() {
            return this.keyid;
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            int i = this.keyid * 31;
            String str = this.value;
            return i + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Order(keyid=" + this.keyid + ", value=" + this.value + ")";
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
            public final Object text;
            public final String url;

            public Plist(int i, String str, Object obj, String str2) {
                C1907tw.OooO0o0(str, "pos");
                C1907tw.OooO0o0(obj, "text");
                C1907tw.OooO0o0(str2, "url");
                this.page = i;
                this.pos = str;
                this.text = obj;
                this.url = str2;
            }

            public static /* synthetic */ Plist copy$default(Plist plist, int i, String str, Object obj, String str2, int i2, Object obj2) {
                if ((i2 & 1) != 0) {
                    i = plist.page;
                }
                if ((i2 & 2) != 0) {
                    str = plist.pos;
                }
                if ((i2 & 4) != 0) {
                    obj = plist.text;
                }
                if ((i2 & 8) != 0) {
                    str2 = plist.url;
                }
                return plist.copy(i, str, obj, str2);
            }

            public final int component1() {
                return this.page;
            }

            public final String component2() {
                return this.pos;
            }

            public final Object component3() {
                return this.text;
            }

            public final String component4() {
                return this.url;
            }

            public final Plist copy(int i, String str, Object obj, String str2) {
                C1907tw.OooO0o0(str, "pos");
                C1907tw.OooO0o0(obj, "text");
                C1907tw.OooO0o0(str2, "url");
                return new Plist(i, str, obj, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Plist)) {
                    return false;
                }
                Plist plist = (Plist) obj;
                return this.page == plist.page && C1907tw.OooO00o(this.pos, plist.pos) && C1907tw.OooO00o(this.text, plist.text) && C1907tw.OooO00o(this.url, plist.url);
            }

            public final int getPage() {
                return this.page;
            }

            public final String getPos() {
                return this.pos;
            }

            public final Object getText() {
                return this.text;
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                int i = this.page * 31;
                String str = this.pos;
                int i2 = 0;
                int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
                Object obj = this.text;
                int hashCode2 = (hashCode + (obj != null ? obj.hashCode() : 0)) * 31;
                String str2 = this.url;
                if (str2 != null) {
                    i2 = str2.hashCode();
                }
                return hashCode2 + i2;
            }

            public String toString() {
                return "Plist(page=" + this.page + ", pos=" + this.pos + ", text=" + this.text + ", url=" + this.url + ")";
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
        public final String areaid;
        public final String cateid;
        public final String definition;
        public final String duration;
        public final String freetype;
        public final String langvoice;
        public final String mosaic;
        public final String orderby;
        public final String page;
        public final String yearid;

        public Params(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
            C1907tw.OooO0o0(str, "areaid");
            C1907tw.OooO0o0(str2, "cateid");
            C1907tw.OooO0o0(str3, "definition");
            C1907tw.OooO0o0(str4, ScriptTagPayloadReader.KEY_DURATION);
            C1907tw.OooO0o0(str5, "freetype");
            C1907tw.OooO0o0(str6, "langvoice");
            C1907tw.OooO0o0(str7, "mosaic");
            C1907tw.OooO0o0(str8, "orderby");
            C1907tw.OooO0o0(str9, "page");
            C1907tw.OooO0o0(str10, "yearid");
            this.areaid = str;
            this.cateid = str2;
            this.definition = str3;
            this.duration = str4;
            this.freetype = str5;
            this.langvoice = str6;
            this.mosaic = str7;
            this.orderby = str8;
            this.page = str9;
            this.yearid = str10;
        }

        public final String component1() {
            return this.areaid;
        }

        public final String component10() {
            return this.yearid;
        }

        public final String component2() {
            return this.cateid;
        }

        public final String component3() {
            return this.definition;
        }

        public final String component4() {
            return this.duration;
        }

        public final String component5() {
            return this.freetype;
        }

        public final String component6() {
            return this.langvoice;
        }

        public final String component7() {
            return this.mosaic;
        }

        public final String component8() {
            return this.orderby;
        }

        public final String component9() {
            return this.page;
        }

        public final Params copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
            C1907tw.OooO0o0(str, "areaid");
            C1907tw.OooO0o0(str2, "cateid");
            C1907tw.OooO0o0(str3, "definition");
            C1907tw.OooO0o0(str4, ScriptTagPayloadReader.KEY_DURATION);
            C1907tw.OooO0o0(str5, "freetype");
            C1907tw.OooO0o0(str6, "langvoice");
            C1907tw.OooO0o0(str7, "mosaic");
            C1907tw.OooO0o0(str8, "orderby");
            C1907tw.OooO0o0(str9, "page");
            C1907tw.OooO0o0(str10, "yearid");
            return new Params(str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return C1907tw.OooO00o(this.areaid, params.areaid) && C1907tw.OooO00o(this.cateid, params.cateid) && C1907tw.OooO00o(this.definition, params.definition) && C1907tw.OooO00o(this.duration, params.duration) && C1907tw.OooO00o(this.freetype, params.freetype) && C1907tw.OooO00o(this.langvoice, params.langvoice) && C1907tw.OooO00o(this.mosaic, params.mosaic) && C1907tw.OooO00o(this.orderby, params.orderby) && C1907tw.OooO00o(this.page, params.page) && C1907tw.OooO00o(this.yearid, params.yearid);
        }

        public final String getAreaid() {
            return this.areaid;
        }

        public final String getCateid() {
            return this.cateid;
        }

        public final String getDefinition() {
            return this.definition;
        }

        public final String getDuration() {
            return this.duration;
        }

        public final String getFreetype() {
            return this.freetype;
        }

        public final String getLangvoice() {
            return this.langvoice;
        }

        public final String getMosaic() {
            return this.mosaic;
        }

        public final String getOrderby() {
            return this.orderby;
        }

        public final String getPage() {
            return this.page;
        }

        public final String getYearid() {
            return this.yearid;
        }

        public int hashCode() {
            String str = this.areaid;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.cateid;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.definition;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.duration;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.freetype;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.langvoice;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.mosaic;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.orderby;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.page;
            int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
            String str10 = this.yearid;
            if (str10 != null) {
                i = str10.hashCode();
            }
            return hashCode9 + i;
        }

        public String toString() {
            return "Params(areaid=" + this.areaid + ", cateid=" + this.cateid + ", definition=" + this.definition + ", duration=" + this.duration + ", freetype=" + this.freetype + ", langvoice=" + this.langvoice + ", mosaic=" + this.mosaic + ", orderby=" + this.orderby + ", page=" + this.page + ", yearid=" + this.yearid + ")";
        }
    }

    /* loaded from: classes5.dex */
    public static final class Year {
        public final String sortnum;
        public final String yearid;
        public final String yearname;

        public Year(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "sortnum");
            C1907tw.OooO0o0(str2, "yearid");
            C1907tw.OooO0o0(str3, "yearname");
            this.sortnum = str;
            this.yearid = str2;
            this.yearname = str3;
        }

        public static /* synthetic */ Year copy$default(Year year, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = year.sortnum;
            }
            if ((i & 2) != 0) {
                str2 = year.yearid;
            }
            if ((i & 4) != 0) {
                str3 = year.yearname;
            }
            return year.copy(str, str2, str3);
        }

        public final String component1() {
            return this.sortnum;
        }

        public final String component2() {
            return this.yearid;
        }

        public final String component3() {
            return this.yearname;
        }

        public final Year copy(String str, String str2, String str3) {
            C1907tw.OooO0o0(str, "sortnum");
            C1907tw.OooO0o0(str2, "yearid");
            C1907tw.OooO0o0(str3, "yearname");
            return new Year(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Year)) {
                return false;
            }
            Year year = (Year) obj;
            return C1907tw.OooO00o(this.sortnum, year.sortnum) && C1907tw.OooO00o(this.yearid, year.yearid) && C1907tw.OooO00o(this.yearname, year.yearname);
        }

        public final String getSortnum() {
            return this.sortnum;
        }

        public final String getYearid() {
            return this.yearid;
        }

        public final String getYearname() {
            return this.yearname;
        }

        public int hashCode() {
            String str = this.sortnum;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.yearid;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.yearname;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return hashCode2 + i;
        }

        public String toString() {
            return "Year(sortnum=" + this.sortnum + ", yearid=" + this.yearid + ", yearname=" + this.yearname + ")";
        }
    }

    public ClassifyEntity(String str, List<Area> list, List<Category> list2, List<Definition> list3, List<Duration> list4, List<Freetype> list5, List<Langvoice> list6, List<Mosaic> list7, int i, List<Order> list8, Pageinfo pageinfo, Params params, String str2, List<Vod> list9, List<Year> list10) {
        C1907tw.OooO0o0(str, "action");
        C1907tw.OooO0o0(list, "areas");
        C1907tw.OooO0o0(list2, "categories");
        C1907tw.OooO0o0(list3, "definitions");
        C1907tw.OooO0o0(list4, "durations");
        C1907tw.OooO0o0(list5, "freetypes");
        C1907tw.OooO0o0(list6, "langvoices");
        C1907tw.OooO0o0(list7, "mosaics");
        C1907tw.OooO0o0(list8, "orders");
        C1907tw.OooO0o0(pageinfo, "pageinfo");
        C1907tw.OooO0o0(params, "params");
        C1907tw.OooO0o0(str2, "sample_params");
        C1907tw.OooO0o0(list9, "vodrows");
        C1907tw.OooO0o0(list10, "years");
        this.action = str;
        this.areas = list;
        this.categories = list2;
        this.definitions = list3;
        this.durations = list4;
        this.freetypes = list5;
        this.langvoices = list6;
        this.mosaics = list7;
        this.now = i;
        this.orders = list8;
        this.pageinfo = pageinfo;
        this.params = params;
        this.sample_params = str2;
        this.vodrows = list9;
        this.years = list10;
    }

    public final String component1() {
        return this.action;
    }

    public final List<Order> component10() {
        return this.orders;
    }

    public final Pageinfo component11() {
        return this.pageinfo;
    }

    public final Params component12() {
        return this.params;
    }

    public final String component13() {
        return this.sample_params;
    }

    public final List<Vod> component14() {
        return this.vodrows;
    }

    public final List<Year> component15() {
        return this.years;
    }

    public final List<Area> component2() {
        return this.areas;
    }

    public final List<Category> component3() {
        return this.categories;
    }

    public final List<Definition> component4() {
        return this.definitions;
    }

    public final List<Duration> component5() {
        return this.durations;
    }

    public final List<Freetype> component6() {
        return this.freetypes;
    }

    public final List<Langvoice> component7() {
        return this.langvoices;
    }

    public final List<Mosaic> component8() {
        return this.mosaics;
    }

    public final int component9() {
        return this.now;
    }

    public final ClassifyEntity copy(String str, List<Area> list, List<Category> list2, List<Definition> list3, List<Duration> list4, List<Freetype> list5, List<Langvoice> list6, List<Mosaic> list7, int i, List<Order> list8, Pageinfo pageinfo, Params params, String str2, List<Vod> list9, List<Year> list10) {
        C1907tw.OooO0o0(str, "action");
        C1907tw.OooO0o0(list, "areas");
        C1907tw.OooO0o0(list2, "categories");
        C1907tw.OooO0o0(list3, "definitions");
        C1907tw.OooO0o0(list4, "durations");
        C1907tw.OooO0o0(list5, "freetypes");
        C1907tw.OooO0o0(list6, "langvoices");
        C1907tw.OooO0o0(list7, "mosaics");
        C1907tw.OooO0o0(list8, "orders");
        C1907tw.OooO0o0(pageinfo, "pageinfo");
        C1907tw.OooO0o0(params, "params");
        C1907tw.OooO0o0(str2, "sample_params");
        C1907tw.OooO0o0(list9, "vodrows");
        C1907tw.OooO0o0(list10, "years");
        return new ClassifyEntity(str, list, list2, list3, list4, list5, list6, list7, i, list8, pageinfo, params, str2, list9, list10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassifyEntity)) {
            return false;
        }
        ClassifyEntity classifyEntity = (ClassifyEntity) obj;
        return C1907tw.OooO00o(this.action, classifyEntity.action) && C1907tw.OooO00o(this.areas, classifyEntity.areas) && C1907tw.OooO00o(this.categories, classifyEntity.categories) && C1907tw.OooO00o(this.definitions, classifyEntity.definitions) && C1907tw.OooO00o(this.durations, classifyEntity.durations) && C1907tw.OooO00o(this.freetypes, classifyEntity.freetypes) && C1907tw.OooO00o(this.langvoices, classifyEntity.langvoices) && C1907tw.OooO00o(this.mosaics, classifyEntity.mosaics) && this.now == classifyEntity.now && C1907tw.OooO00o(this.orders, classifyEntity.orders) && C1907tw.OooO00o(this.pageinfo, classifyEntity.pageinfo) && C1907tw.OooO00o(this.params, classifyEntity.params) && C1907tw.OooO00o(this.sample_params, classifyEntity.sample_params) && C1907tw.OooO00o(this.vodrows, classifyEntity.vodrows) && C1907tw.OooO00o(this.years, classifyEntity.years);
    }

    public final String getAction() {
        return this.action;
    }

    public final List<Area> getAreas() {
        return this.areas;
    }

    public final List<Category> getCategories() {
        return this.categories;
    }

    public final List<Definition> getDefinitions() {
        return this.definitions;
    }

    public final List<Duration> getDurations() {
        return this.durations;
    }

    public final List<Freetype> getFreetypes() {
        return this.freetypes;
    }

    public final List<Langvoice> getLangvoices() {
        return this.langvoices;
    }

    public final List<Mosaic> getMosaics() {
        return this.mosaics;
    }

    public final int getNow() {
        return this.now;
    }

    public final List<Order> getOrders() {
        return this.orders;
    }

    public final Pageinfo getPageinfo() {
        return this.pageinfo;
    }

    public final Params getParams() {
        return this.params;
    }

    public final String getSample_params() {
        return this.sample_params;
    }

    public final List<Vod> getVodrows() {
        return this.vodrows;
    }

    public final List<Year> getYears() {
        return this.years;
    }

    public int hashCode() {
        String str = this.action;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<Area> list = this.areas;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        List<Category> list2 = this.categories;
        int hashCode3 = (hashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<Definition> list3 = this.definitions;
        int hashCode4 = (hashCode3 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List<Duration> list4 = this.durations;
        int hashCode5 = (hashCode4 + (list4 != null ? list4.hashCode() : 0)) * 31;
        List<Freetype> list5 = this.freetypes;
        int hashCode6 = (hashCode5 + (list5 != null ? list5.hashCode() : 0)) * 31;
        List<Langvoice> list6 = this.langvoices;
        int hashCode7 = (hashCode6 + (list6 != null ? list6.hashCode() : 0)) * 31;
        List<Mosaic> list7 = this.mosaics;
        int hashCode8 = (((hashCode7 + (list7 != null ? list7.hashCode() : 0)) * 31) + this.now) * 31;
        List<Order> list8 = this.orders;
        int hashCode9 = (hashCode8 + (list8 != null ? list8.hashCode() : 0)) * 31;
        Pageinfo pageinfo = this.pageinfo;
        int hashCode10 = (hashCode9 + (pageinfo != null ? pageinfo.hashCode() : 0)) * 31;
        Params params = this.params;
        int hashCode11 = (hashCode10 + (params != null ? params.hashCode() : 0)) * 31;
        String str2 = this.sample_params;
        int hashCode12 = (hashCode11 + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<Vod> list9 = this.vodrows;
        int hashCode13 = (hashCode12 + (list9 != null ? list9.hashCode() : 0)) * 31;
        List<Year> list10 = this.years;
        if (list10 != null) {
            i = list10.hashCode();
        }
        return hashCode13 + i;
    }

    public String toString() {
        return "ClassifyEntity(action=" + this.action + ", areas=" + this.areas + ", categories=" + this.categories + ", definitions=" + this.definitions + ", durations=" + this.durations + ", freetypes=" + this.freetypes + ", langvoices=" + this.langvoices + ", mosaics=" + this.mosaics + ", now=" + this.now + ", orders=" + this.orders + ", pageinfo=" + this.pageinfo + ", params=" + this.params + ", sample_params=" + this.sample_params + ", vodrows=" + this.vodrows + ", years=" + this.years + ")";
    }
}
