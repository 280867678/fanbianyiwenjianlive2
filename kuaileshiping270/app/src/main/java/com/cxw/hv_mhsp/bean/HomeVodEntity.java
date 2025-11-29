package com.cxw.hv_mhsp.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;
import java.util.List;

/* loaded from: classes7.dex */
public final class HomeVodEntity {
    public final List<C1016Ad> ads;
    public final List<Start> start;
    public final List<Video> vodlist;

    /* renamed from: com.cxw.hv_mhsp.bean.HomeVodEntity$Ad */
    /* loaded from: classes7.dex */
    public static final class C1016Ad {
        public final String ads_content;
        public final int ads_id;
        public final String ads_name;
        public final int ads_navid;
        public final String ads_pic;
        public final int ads_place;
        public final int ads_state;
        public final int ads_status;
        public final int ads_time;
        public final String ads_url;
        public final int nav_cid;

        public C1016Ad(String str, int i, String str2, int i2, String str3, int i3, int i4, int i5, int i6, String str4, int i7) {
            C1907tw.OooO0o0(str, "ads_content");
            C1907tw.OooO0o0(str2, "ads_name");
            C1907tw.OooO0o0(str3, "ads_pic");
            C1907tw.OooO0o0(str4, "ads_url");
            this.ads_content = str;
            this.ads_id = i;
            this.ads_name = str2;
            this.ads_navid = i2;
            this.ads_pic = str3;
            this.ads_place = i3;
            this.ads_state = i4;
            this.ads_status = i5;
            this.ads_time = i6;
            this.ads_url = str4;
            this.nav_cid = i7;
        }

        public final String component1() {
            return this.ads_content;
        }

        public final String component10() {
            return this.ads_url;
        }

        public final int component11() {
            return this.nav_cid;
        }

        public final int component2() {
            return this.ads_id;
        }

        public final String component3() {
            return this.ads_name;
        }

        public final int component4() {
            return this.ads_navid;
        }

        public final String component5() {
            return this.ads_pic;
        }

        public final int component6() {
            return this.ads_place;
        }

        public final int component7() {
            return this.ads_state;
        }

        public final int component8() {
            return this.ads_status;
        }

        public final int component9() {
            return this.ads_time;
        }

        public final C1016Ad copy(String str, int i, String str2, int i2, String str3, int i3, int i4, int i5, int i6, String str4, int i7) {
            C1907tw.OooO0o0(str, "ads_content");
            C1907tw.OooO0o0(str2, "ads_name");
            C1907tw.OooO0o0(str3, "ads_pic");
            C1907tw.OooO0o0(str4, "ads_url");
            return new C1016Ad(str, i, str2, i2, str3, i3, i4, i5, i6, str4, i7);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1016Ad)) {
                return false;
            }
            C1016Ad ad = (C1016Ad) obj;
            return C1907tw.OooO00o(this.ads_content, ad.ads_content) && this.ads_id == ad.ads_id && C1907tw.OooO00o(this.ads_name, ad.ads_name) && this.ads_navid == ad.ads_navid && C1907tw.OooO00o(this.ads_pic, ad.ads_pic) && this.ads_place == ad.ads_place && this.ads_state == ad.ads_state && this.ads_status == ad.ads_status && this.ads_time == ad.ads_time && C1907tw.OooO00o(this.ads_url, ad.ads_url) && this.nav_cid == ad.nav_cid;
        }

        public final String getAds_content() {
            return this.ads_content;
        }

        public final int getAds_id() {
            return this.ads_id;
        }

        public final String getAds_name() {
            return this.ads_name;
        }

        public final int getAds_navid() {
            return this.ads_navid;
        }

        public final String getAds_pic() {
            return this.ads_pic;
        }

        public final int getAds_place() {
            return this.ads_place;
        }

        public final int getAds_state() {
            return this.ads_state;
        }

        public final int getAds_status() {
            return this.ads_status;
        }

        public final int getAds_time() {
            return this.ads_time;
        }

        public final String getAds_url() {
            return this.ads_url;
        }

        public final int getNav_cid() {
            return this.nav_cid;
        }

        public int hashCode() {
            String str = this.ads_content;
            int i = 0;
            int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.ads_id) * 31;
            String str2 = this.ads_name;
            int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.ads_navid) * 31;
            String str3 = this.ads_pic;
            int hashCode3 = (((((((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.ads_place) * 31) + this.ads_state) * 31) + this.ads_status) * 31) + this.ads_time) * 31;
            String str4 = this.ads_url;
            if (str4 != null) {
                i = str4.hashCode();
            }
            return ((hashCode3 + i) * 31) + this.nav_cid;
        }

        public String toString() {
            return "Ad(ads_content=" + this.ads_content + ", ads_id=" + this.ads_id + ", ads_name=" + this.ads_name + ", ads_navid=" + this.ads_navid + ", ads_pic=" + this.ads_pic + ", ads_place=" + this.ads_place + ", ads_state=" + this.ads_state + ", ads_status=" + this.ads_status + ", ads_time=" + this.ads_time + ", ads_url=" + this.ads_url + ", nav_cid=" + this.nav_cid + ")";
        }
    }

    /* loaded from: classes7.dex */
    public static final class Start {
        public final List<Video> fvod;
        public final int nav_amount;
        public final int nav_cid;
        public final int nav_id;
        public final int nav_number;
        public final int nav_oid;
        public final String nav_pic;
        public final int nav_pid;
        public final int nav_random;
        public final int nav_state;
        public final int nav_status;
        public final int nav_target;
        public final String nav_tips;
        public final String nav_title;
        public final int nav_type;
        public final int pageNum;
        public final int pageSize;

        public Start(List<Video> list, int i, int i2, int i3, int i4, int i5, String str, int i6, int i7, int i8, int i9, int i10, String str2, String str3, int i11, int i12, int i13) {
            C1907tw.OooO0o0(list, "fvod");
            C1907tw.OooO0o0(str, "nav_pic");
            C1907tw.OooO0o0(str2, "nav_tips");
            C1907tw.OooO0o0(str3, "nav_title");
            this.fvod = list;
            this.nav_amount = i;
            this.nav_cid = i2;
            this.nav_id = i3;
            this.nav_number = i4;
            this.nav_oid = i5;
            this.nav_pic = str;
            this.nav_pid = i6;
            this.nav_random = i7;
            this.nav_state = i8;
            this.nav_status = i9;
            this.nav_target = i10;
            this.nav_tips = str2;
            this.nav_title = str3;
            this.nav_type = i11;
            this.pageNum = i12;
            this.pageSize = i13;
        }

        public final List<Video> component1() {
            return this.fvod;
        }

        public final int component10() {
            return this.nav_state;
        }

        public final int component11() {
            return this.nav_status;
        }

        public final int component12() {
            return this.nav_target;
        }

        public final String component13() {
            return this.nav_tips;
        }

        public final String component14() {
            return this.nav_title;
        }

        public final int component15() {
            return this.nav_type;
        }

        public final int component16() {
            return this.pageNum;
        }

        public final int component17() {
            return this.pageSize;
        }

        public final int component2() {
            return this.nav_amount;
        }

        public final int component3() {
            return this.nav_cid;
        }

        public final int component4() {
            return this.nav_id;
        }

        public final int component5() {
            return this.nav_number;
        }

        public final int component6() {
            return this.nav_oid;
        }

        public final String component7() {
            return this.nav_pic;
        }

        public final int component8() {
            return this.nav_pid;
        }

        public final int component9() {
            return this.nav_random;
        }

        public final Start copy(List<Video> list, int i, int i2, int i3, int i4, int i5, String str, int i6, int i7, int i8, int i9, int i10, String str2, String str3, int i11, int i12, int i13) {
            C1907tw.OooO0o0(list, "fvod");
            C1907tw.OooO0o0(str, "nav_pic");
            C1907tw.OooO0o0(str2, "nav_tips");
            C1907tw.OooO0o0(str3, "nav_title");
            return new Start(list, i, i2, i3, i4, i5, str, i6, i7, i8, i9, i10, str2, str3, i11, i12, i13);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Start)) {
                return false;
            }
            Start start = (Start) obj;
            return C1907tw.OooO00o(this.fvod, start.fvod) && this.nav_amount == start.nav_amount && this.nav_cid == start.nav_cid && this.nav_id == start.nav_id && this.nav_number == start.nav_number && this.nav_oid == start.nav_oid && C1907tw.OooO00o(this.nav_pic, start.nav_pic) && this.nav_pid == start.nav_pid && this.nav_random == start.nav_random && this.nav_state == start.nav_state && this.nav_status == start.nav_status && this.nav_target == start.nav_target && C1907tw.OooO00o(this.nav_tips, start.nav_tips) && C1907tw.OooO00o(this.nav_title, start.nav_title) && this.nav_type == start.nav_type && this.pageNum == start.pageNum && this.pageSize == start.pageSize;
        }

        public final List<Video> getFvod() {
            return this.fvod;
        }

        public final int getNav_amount() {
            return this.nav_amount;
        }

        public final int getNav_cid() {
            return this.nav_cid;
        }

        public final int getNav_id() {
            return this.nav_id;
        }

        public final int getNav_number() {
            return this.nav_number;
        }

        public final int getNav_oid() {
            return this.nav_oid;
        }

        public final String getNav_pic() {
            return this.nav_pic;
        }

        public final int getNav_pid() {
            return this.nav_pid;
        }

        public final int getNav_random() {
            return this.nav_random;
        }

        public final int getNav_state() {
            return this.nav_state;
        }

        public final int getNav_status() {
            return this.nav_status;
        }

        public final int getNav_target() {
            return this.nav_target;
        }

        public final String getNav_tips() {
            return this.nav_tips;
        }

        public final String getNav_title() {
            return this.nav_title;
        }

        public final int getNav_type() {
            return this.nav_type;
        }

        public final int getPageNum() {
            return this.pageNum;
        }

        public final int getPageSize() {
            return this.pageSize;
        }

        public int hashCode() {
            List<Video> list = this.fvod;
            int i = 0;
            int hashCode = (((((((((((list != null ? list.hashCode() : 0) * 31) + this.nav_amount) * 31) + this.nav_cid) * 31) + this.nav_id) * 31) + this.nav_number) * 31) + this.nav_oid) * 31;
            String str = this.nav_pic;
            int hashCode2 = (((((((((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.nav_pid) * 31) + this.nav_random) * 31) + this.nav_state) * 31) + this.nav_status) * 31) + this.nav_target) * 31;
            String str2 = this.nav_tips;
            int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.nav_title;
            if (str3 != null) {
                i = str3.hashCode();
            }
            return ((((((hashCode3 + i) * 31) + this.nav_type) * 31) + this.pageNum) * 31) + this.pageSize;
        }

        public String toString() {
            return "Start(fvod=" + this.fvod + ", nav_amount=" + this.nav_amount + ", nav_cid=" + this.nav_cid + ", nav_id=" + this.nav_id + ", nav_number=" + this.nav_number + ", nav_oid=" + this.nav_oid + ", nav_pic=" + this.nav_pic + ", nav_pid=" + this.nav_pid + ", nav_random=" + this.nav_random + ", nav_state=" + this.nav_state + ", nav_status=" + this.nav_status + ", nav_target=" + this.nav_target + ", nav_tips=" + this.nav_tips + ", nav_title=" + this.nav_title + ", nav_type=" + this.nav_type + ", pageNum=" + this.pageNum + ", pageSize=" + this.pageSize + ")";
        }
    }

    public HomeVodEntity(List<Start> list, List<Video> list2, List<C1016Ad> list3) {
        C1907tw.OooO0o0(list, TtmlNode.START);
        C1907tw.OooO0o0(list2, "vodlist");
        C1907tw.OooO0o0(list3, "ads");
        this.start = list;
        this.vodlist = list2;
        this.ads = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HomeVodEntity copy$default(HomeVodEntity homeVodEntity, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = homeVodEntity.start;
        }
        if ((i & 2) != 0) {
            list2 = homeVodEntity.vodlist;
        }
        if ((i & 4) != 0) {
            list3 = homeVodEntity.ads;
        }
        return homeVodEntity.copy(list, list2, list3);
    }

    public final List<Start> component1() {
        return this.start;
    }

    public final List<Video> component2() {
        return this.vodlist;
    }

    public final List<C1016Ad> component3() {
        return this.ads;
    }

    public final HomeVodEntity copy(List<Start> list, List<Video> list2, List<C1016Ad> list3) {
        C1907tw.OooO0o0(list, TtmlNode.START);
        C1907tw.OooO0o0(list2, "vodlist");
        C1907tw.OooO0o0(list3, "ads");
        return new HomeVodEntity(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeVodEntity)) {
            return false;
        }
        HomeVodEntity homeVodEntity = (HomeVodEntity) obj;
        return C1907tw.OooO00o(this.start, homeVodEntity.start) && C1907tw.OooO00o(this.vodlist, homeVodEntity.vodlist) && C1907tw.OooO00o(this.ads, homeVodEntity.ads);
    }

    public final List<C1016Ad> getAds() {
        return this.ads;
    }

    public final List<Start> getStart() {
        return this.start;
    }

    public final List<Video> getVodlist() {
        return this.vodlist;
    }

    public int hashCode() {
        List<Start> list = this.start;
        int i = 0;
        int hashCode = (list != null ? list.hashCode() : 0) * 31;
        List<Video> list2 = this.vodlist;
        int hashCode2 = (hashCode + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<C1016Ad> list3 = this.ads;
        if (list3 != null) {
            i = list3.hashCode();
        }
        return hashCode2 + i;
    }

    public String toString() {
        return "HomeVodEntity(start=" + this.start + ", vodlist=" + this.vodlist + ", ads=" + this.ads + ")";
    }
}
