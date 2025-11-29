package com.cxw.hv_mhsp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public final class NavInRecEntity extends ArrayList<NavInRecEntityItem> {

    /* loaded from: classes5.dex */
    public static final class NavInRecEntityItem {
        public final String Designation;
        public final String actor_face;
        public final String vod_actor;
        public final int vod_beauty;
        public final int vod_cid;
        public final String vod_content;
        public final int vod_down;
        public final int vod_hits;
        public final int vod_id;
        public final int vod_ispay;
        public final String vod_keywords;
        public final String vod_length;
        public final int vod_money;
        public final String vod_name;
        public final String vod_pic;
        public final String vod_pic_slide;
        public final int vod_plot;
        public final int vod_price;
        public final String vod_scenario;
        public final int vod_up;
        public final String vod_url;

        public NavInRecEntityItem(String str, String str2, String str3, int i, int i2, String str4, int i3, int i4, int i5, int i6, String str5, String str6, int i7, String str7, String str8, String str9, int i8, int i9, String str10, int i10, String str11) {
            C1907tw.OooO0o0(str, "Designation");
            C1907tw.OooO0o0(str2, "actor_face");
            C1907tw.OooO0o0(str3, "vod_actor");
            C1907tw.OooO0o0(str4, "vod_content");
            C1907tw.OooO0o0(str5, "vod_keywords");
            C1907tw.OooO0o0(str6, "vod_length");
            C1907tw.OooO0o0(str7, "vod_name");
            C1907tw.OooO0o0(str8, "vod_pic");
            C1907tw.OooO0o0(str9, "vod_pic_slide");
            C1907tw.OooO0o0(str10, "vod_scenario");
            C1907tw.OooO0o0(str11, "vod_url");
            this.Designation = str;
            this.actor_face = str2;
            this.vod_actor = str3;
            this.vod_beauty = i;
            this.vod_cid = i2;
            this.vod_content = str4;
            this.vod_down = i3;
            this.vod_hits = i4;
            this.vod_id = i5;
            this.vod_ispay = i6;
            this.vod_keywords = str5;
            this.vod_length = str6;
            this.vod_money = i7;
            this.vod_name = str7;
            this.vod_pic = str8;
            this.vod_pic_slide = str9;
            this.vod_plot = i8;
            this.vod_price = i9;
            this.vod_scenario = str10;
            this.vod_up = i10;
            this.vod_url = str11;
        }

        public final String component1() {
            return this.Designation;
        }

        public final int component10() {
            return this.vod_ispay;
        }

        public final String component11() {
            return this.vod_keywords;
        }

        public final String component12() {
            return this.vod_length;
        }

        public final int component13() {
            return this.vod_money;
        }

        public final String component14() {
            return this.vod_name;
        }

        public final String component15() {
            return this.vod_pic;
        }

        public final String component16() {
            return this.vod_pic_slide;
        }

        public final int component17() {
            return this.vod_plot;
        }

        public final int component18() {
            return this.vod_price;
        }

        public final String component19() {
            return this.vod_scenario;
        }

        public final String component2() {
            return this.actor_face;
        }

        public final int component20() {
            return this.vod_up;
        }

        public final String component21() {
            return this.vod_url;
        }

        public final String component3() {
            return this.vod_actor;
        }

        public final int component4() {
            return this.vod_beauty;
        }

        public final int component5() {
            return this.vod_cid;
        }

        public final String component6() {
            return this.vod_content;
        }

        public final int component7() {
            return this.vod_down;
        }

        public final int component8() {
            return this.vod_hits;
        }

        public final int component9() {
            return this.vod_id;
        }

        public final NavInRecEntityItem copy(String str, String str2, String str3, int i, int i2, String str4, int i3, int i4, int i5, int i6, String str5, String str6, int i7, String str7, String str8, String str9, int i8, int i9, String str10, int i10, String str11) {
            C1907tw.OooO0o0(str, "Designation");
            C1907tw.OooO0o0(str2, "actor_face");
            C1907tw.OooO0o0(str3, "vod_actor");
            C1907tw.OooO0o0(str4, "vod_content");
            C1907tw.OooO0o0(str5, "vod_keywords");
            C1907tw.OooO0o0(str6, "vod_length");
            C1907tw.OooO0o0(str7, "vod_name");
            C1907tw.OooO0o0(str8, "vod_pic");
            C1907tw.OooO0o0(str9, "vod_pic_slide");
            C1907tw.OooO0o0(str10, "vod_scenario");
            C1907tw.OooO0o0(str11, "vod_url");
            return new NavInRecEntityItem(str, str2, str3, i, i2, str4, i3, i4, i5, i6, str5, str6, i7, str7, str8, str9, i8, i9, str10, i10, str11);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NavInRecEntityItem)) {
                return false;
            }
            NavInRecEntityItem navInRecEntityItem = (NavInRecEntityItem) obj;
            return C1907tw.OooO00o(this.Designation, navInRecEntityItem.Designation) && C1907tw.OooO00o(this.actor_face, navInRecEntityItem.actor_face) && C1907tw.OooO00o(this.vod_actor, navInRecEntityItem.vod_actor) && this.vod_beauty == navInRecEntityItem.vod_beauty && this.vod_cid == navInRecEntityItem.vod_cid && C1907tw.OooO00o(this.vod_content, navInRecEntityItem.vod_content) && this.vod_down == navInRecEntityItem.vod_down && this.vod_hits == navInRecEntityItem.vod_hits && this.vod_id == navInRecEntityItem.vod_id && this.vod_ispay == navInRecEntityItem.vod_ispay && C1907tw.OooO00o(this.vod_keywords, navInRecEntityItem.vod_keywords) && C1907tw.OooO00o(this.vod_length, navInRecEntityItem.vod_length) && this.vod_money == navInRecEntityItem.vod_money && C1907tw.OooO00o(this.vod_name, navInRecEntityItem.vod_name) && C1907tw.OooO00o(this.vod_pic, navInRecEntityItem.vod_pic) && C1907tw.OooO00o(this.vod_pic_slide, navInRecEntityItem.vod_pic_slide) && this.vod_plot == navInRecEntityItem.vod_plot && this.vod_price == navInRecEntityItem.vod_price && C1907tw.OooO00o(this.vod_scenario, navInRecEntityItem.vod_scenario) && this.vod_up == navInRecEntityItem.vod_up && C1907tw.OooO00o(this.vod_url, navInRecEntityItem.vod_url);
        }

        public final String getActor_face() {
            return this.actor_face;
        }

        public final String getDesignation() {
            return this.Designation;
        }

        public final String getVod_actor() {
            return this.vod_actor;
        }

        public final int getVod_beauty() {
            return this.vod_beauty;
        }

        public final int getVod_cid() {
            return this.vod_cid;
        }

        public final String getVod_content() {
            return this.vod_content;
        }

        public final int getVod_down() {
            return this.vod_down;
        }

        public final int getVod_hits() {
            return this.vod_hits;
        }

        public final int getVod_id() {
            return this.vod_id;
        }

        public final int getVod_ispay() {
            return this.vod_ispay;
        }

        public final String getVod_keywords() {
            return this.vod_keywords;
        }

        public final String getVod_length() {
            return this.vod_length;
        }

        public final int getVod_money() {
            return this.vod_money;
        }

        public final String getVod_name() {
            return this.vod_name;
        }

        public final String getVod_pic() {
            return this.vod_pic;
        }

        public final String getVod_pic_slide() {
            return this.vod_pic_slide;
        }

        public final int getVod_plot() {
            return this.vod_plot;
        }

        public final int getVod_price() {
            return this.vod_price;
        }

        public final String getVod_scenario() {
            return this.vod_scenario;
        }

        public final int getVod_up() {
            return this.vod_up;
        }

        public final String getVod_url() {
            return this.vod_url;
        }

        public int hashCode() {
            String str = this.Designation;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.actor_face;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.vod_actor;
            int hashCode3 = (((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.vod_beauty) * 31) + this.vod_cid) * 31;
            String str4 = this.vod_content;
            int hashCode4 = (((((((((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.vod_down) * 31) + this.vod_hits) * 31) + this.vod_id) * 31) + this.vod_ispay) * 31;
            String str5 = this.vod_keywords;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.vod_length;
            int hashCode6 = (((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.vod_money) * 31;
            String str7 = this.vod_name;
            int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
            String str8 = this.vod_pic;
            int hashCode8 = (hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31;
            String str9 = this.vod_pic_slide;
            int hashCode9 = (((((hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.vod_plot) * 31) + this.vod_price) * 31;
            String str10 = this.vod_scenario;
            int hashCode10 = (((hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.vod_up) * 31;
            String str11 = this.vod_url;
            if (str11 != null) {
                i = str11.hashCode();
            }
            return hashCode10 + i;
        }

        public String toString() {
            return "NavInRecEntityItem(Designation=" + this.Designation + ", actor_face=" + this.actor_face + ", vod_actor=" + this.vod_actor + ", vod_beauty=" + this.vod_beauty + ", vod_cid=" + this.vod_cid + ", vod_content=" + this.vod_content + ", vod_down=" + this.vod_down + ", vod_hits=" + this.vod_hits + ", vod_id=" + this.vod_id + ", vod_ispay=" + this.vod_ispay + ", vod_keywords=" + this.vod_keywords + ", vod_length=" + this.vod_length + ", vod_money=" + this.vod_money + ", vod_name=" + this.vod_name + ", vod_pic=" + this.vod_pic + ", vod_pic_slide=" + this.vod_pic_slide + ", vod_plot=" + this.vod_plot + ", vod_price=" + this.vod_price + ", vod_scenario=" + this.vod_scenario + ", vod_up=" + this.vod_up + ", vod_url=" + this.vod_url + ")";
        }
    }

    public /* bridge */ boolean contains(NavInRecEntityItem navInRecEntityItem) {
        return super.contains((Object) navInRecEntityItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(NavInRecEntityItem navInRecEntityItem) {
        return super.indexOf((Object) navInRecEntityItem);
    }

    public /* bridge */ int lastIndexOf(NavInRecEntityItem navInRecEntityItem) {
        return super.lastIndexOf((Object) navInRecEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ NavInRecEntityItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ NavInRecEntityItem removeAt(int i) {
        return (NavInRecEntityItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof NavInRecEntityItem) {
            return contains((NavInRecEntityItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof NavInRecEntityItem) {
            return indexOf((NavInRecEntityItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof NavInRecEntityItem) {
            return lastIndexOf((NavInRecEntityItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(NavInRecEntityItem navInRecEntityItem) {
        return super.remove((Object) navInRecEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof NavInRecEntityItem) {
            return remove((NavInRecEntityItem) obj);
        }
        return false;
    }
}
