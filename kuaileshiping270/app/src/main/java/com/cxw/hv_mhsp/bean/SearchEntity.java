package com.cxw.hv_mhsp.bean;

import com.google.android.exoplayer2.util.C1907tw;
import java.util.ArrayList;

/* loaded from: classes5.dex */
public final class SearchEntity extends ArrayList<SearchEntityItem> {

    /* loaded from: classes5.dex */
    public static final class SearchEntityItem {
        public final String Designation;
        public final String vod_content;
        public final int vod_down;
        public final int vod_hits;
        public final int vod_id;
        public final int vod_ispay;
        public final String vod_keywords;
        public final String vod_length;
        public final String vod_name;
        public final String vod_pic;
        public final String vod_pic_slide;
        public final int vod_price;
        public final int vod_up;
        public final String vod_url;

        public SearchEntityItem(String str, String str2, int i, int i2, int i3, int i4, String str3, String str4, String str5, String str6, String str7, int i5, int i6, String str8) {
            C1907tw.OooO0o0(str, "Designation");
            C1907tw.OooO0o0(str2, "vod_content");
            C1907tw.OooO0o0(str3, "vod_keywords");
            C1907tw.OooO0o0(str4, "vod_length");
            C1907tw.OooO0o0(str5, "vod_name");
            C1907tw.OooO0o0(str6, "vod_pic");
            C1907tw.OooO0o0(str7, "vod_pic_slide");
            C1907tw.OooO0o0(str8, "vod_url");
            this.Designation = str;
            this.vod_content = str2;
            this.vod_down = i;
            this.vod_hits = i2;
            this.vod_id = i3;
            this.vod_ispay = i4;
            this.vod_keywords = str3;
            this.vod_length = str4;
            this.vod_name = str5;
            this.vod_pic = str6;
            this.vod_pic_slide = str7;
            this.vod_price = i5;
            this.vod_up = i6;
            this.vod_url = str8;
        }

        public final String component1() {
            return this.Designation;
        }

        public final String component10() {
            return this.vod_pic;
        }

        public final String component11() {
            return this.vod_pic_slide;
        }

        public final int component12() {
            return this.vod_price;
        }

        public final int component13() {
            return this.vod_up;
        }

        public final String component14() {
            return this.vod_url;
        }

        public final String component2() {
            return this.vod_content;
        }

        public final int component3() {
            return this.vod_down;
        }

        public final int component4() {
            return this.vod_hits;
        }

        public final int component5() {
            return this.vod_id;
        }

        public final int component6() {
            return this.vod_ispay;
        }

        public final String component7() {
            return this.vod_keywords;
        }

        public final String component8() {
            return this.vod_length;
        }

        public final String component9() {
            return this.vod_name;
        }

        public final SearchEntityItem copy(String str, String str2, int i, int i2, int i3, int i4, String str3, String str4, String str5, String str6, String str7, int i5, int i6, String str8) {
            C1907tw.OooO0o0(str, "Designation");
            C1907tw.OooO0o0(str2, "vod_content");
            C1907tw.OooO0o0(str3, "vod_keywords");
            C1907tw.OooO0o0(str4, "vod_length");
            C1907tw.OooO0o0(str5, "vod_name");
            C1907tw.OooO0o0(str6, "vod_pic");
            C1907tw.OooO0o0(str7, "vod_pic_slide");
            C1907tw.OooO0o0(str8, "vod_url");
            return new SearchEntityItem(str, str2, i, i2, i3, i4, str3, str4, str5, str6, str7, i5, i6, str8);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SearchEntityItem)) {
                return false;
            }
            SearchEntityItem searchEntityItem = (SearchEntityItem) obj;
            return C1907tw.OooO00o(this.Designation, searchEntityItem.Designation) && C1907tw.OooO00o(this.vod_content, searchEntityItem.vod_content) && this.vod_down == searchEntityItem.vod_down && this.vod_hits == searchEntityItem.vod_hits && this.vod_id == searchEntityItem.vod_id && this.vod_ispay == searchEntityItem.vod_ispay && C1907tw.OooO00o(this.vod_keywords, searchEntityItem.vod_keywords) && C1907tw.OooO00o(this.vod_length, searchEntityItem.vod_length) && C1907tw.OooO00o(this.vod_name, searchEntityItem.vod_name) && C1907tw.OooO00o(this.vod_pic, searchEntityItem.vod_pic) && C1907tw.OooO00o(this.vod_pic_slide, searchEntityItem.vod_pic_slide) && this.vod_price == searchEntityItem.vod_price && this.vod_up == searchEntityItem.vod_up && C1907tw.OooO00o(this.vod_url, searchEntityItem.vod_url);
        }

        public final String getDesignation() {
            return this.Designation;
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

        public final String getVod_name() {
            return this.vod_name;
        }

        public final String getVod_pic() {
            return this.vod_pic;
        }

        public final String getVod_pic_slide() {
            return this.vod_pic_slide;
        }

        public final int getVod_price() {
            return this.vod_price;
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
            String str2 = this.vod_content;
            int hashCode2 = (((((((((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.vod_down) * 31) + this.vod_hits) * 31) + this.vod_id) * 31) + this.vod_ispay) * 31;
            String str3 = this.vod_keywords;
            int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.vod_length;
            int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.vod_name;
            int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.vod_pic;
            int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.vod_pic_slide;
            int hashCode7 = (((((hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.vod_price) * 31) + this.vod_up) * 31;
            String str8 = this.vod_url;
            if (str8 != null) {
                i = str8.hashCode();
            }
            return hashCode7 + i;
        }

        public String toString() {
            return "SearchEntityItem(Designation=" + this.Designation + ", vod_content=" + this.vod_content + ", vod_down=" + this.vod_down + ", vod_hits=" + this.vod_hits + ", vod_id=" + this.vod_id + ", vod_ispay=" + this.vod_ispay + ", vod_keywords=" + this.vod_keywords + ", vod_length=" + this.vod_length + ", vod_name=" + this.vod_name + ", vod_pic=" + this.vod_pic + ", vod_pic_slide=" + this.vod_pic_slide + ", vod_price=" + this.vod_price + ", vod_up=" + this.vod_up + ", vod_url=" + this.vod_url + ")";
        }
    }

    public /* bridge */ boolean contains(SearchEntityItem searchEntityItem) {
        return super.contains((Object) searchEntityItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(SearchEntityItem searchEntityItem) {
        return super.indexOf((Object) searchEntityItem);
    }

    public /* bridge */ int lastIndexOf(SearchEntityItem searchEntityItem) {
        return super.lastIndexOf((Object) searchEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ SearchEntityItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ SearchEntityItem removeAt(int i) {
        return (SearchEntityItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof SearchEntityItem) {
            return contains((SearchEntityItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof SearchEntityItem) {
            return indexOf((SearchEntityItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof SearchEntityItem) {
            return lastIndexOf((SearchEntityItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(SearchEntityItem searchEntityItem) {
        return super.remove((Object) searchEntityItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof SearchEntityItem) {
            return remove((SearchEntityItem) obj);
        }
        return false;
    }
}
