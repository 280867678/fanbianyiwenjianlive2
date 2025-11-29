package com.cxw.hv_mhsp.bean;

import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class Video {
    public final String Designation;
    public final int vod_cid;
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

    public Video(String str, int i, int i2, int i3, int i4, int i5, String str2, String str3, String str4, String str5, String str6, int i6, int i7, String str7) {
        C1907tw.OooO0o0(str, "Designation");
        C1907tw.OooO0o0(str2, "vod_keywords");
        C1907tw.OooO0o0(str3, "vod_length");
        C1907tw.OooO0o0(str4, "vod_name");
        C1907tw.OooO0o0(str5, "vod_pic");
        C1907tw.OooO0o0(str6, "vod_pic_slide");
        C1907tw.OooO0o0(str7, "vod_url");
        this.Designation = str;
        this.vod_cid = i;
        this.vod_down = i2;
        this.vod_hits = i3;
        this.vod_id = i4;
        this.vod_ispay = i5;
        this.vod_keywords = str2;
        this.vod_length = str3;
        this.vod_name = str4;
        this.vod_pic = str5;
        this.vod_pic_slide = str6;
        this.vod_price = i6;
        this.vod_up = i7;
        this.vod_url = str7;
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

    public final int component2() {
        return this.vod_cid;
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

    public final Video copy(String str, int i, int i2, int i3, int i4, int i5, String str2, String str3, String str4, String str5, String str6, int i6, int i7, String str7) {
        C1907tw.OooO0o0(str, "Designation");
        C1907tw.OooO0o0(str2, "vod_keywords");
        C1907tw.OooO0o0(str3, "vod_length");
        C1907tw.OooO0o0(str4, "vod_name");
        C1907tw.OooO0o0(str5, "vod_pic");
        C1907tw.OooO0o0(str6, "vod_pic_slide");
        C1907tw.OooO0o0(str7, "vod_url");
        return new Video(str, i, i2, i3, i4, i5, str2, str3, str4, str5, str6, i6, i7, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Video)) {
            return false;
        }
        Video video = (Video) obj;
        return C1907tw.OooO00o(this.Designation, video.Designation) && this.vod_cid == video.vod_cid && this.vod_down == video.vod_down && this.vod_hits == video.vod_hits && this.vod_id == video.vod_id && this.vod_ispay == video.vod_ispay && C1907tw.OooO00o(this.vod_keywords, video.vod_keywords) && C1907tw.OooO00o(this.vod_length, video.vod_length) && C1907tw.OooO00o(this.vod_name, video.vod_name) && C1907tw.OooO00o(this.vod_pic, video.vod_pic) && C1907tw.OooO00o(this.vod_pic_slide, video.vod_pic_slide) && this.vod_price == video.vod_price && this.vod_up == video.vod_up && C1907tw.OooO00o(this.vod_url, video.vod_url);
    }

    public final String getDesignation() {
        return this.Designation;
    }

    public final int getVod_cid() {
        return this.vod_cid;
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
        int hashCode = (((((((((((str != null ? str.hashCode() : 0) * 31) + this.vod_cid) * 31) + this.vod_down) * 31) + this.vod_hits) * 31) + this.vod_id) * 31) + this.vod_ispay) * 31;
        String str2 = this.vod_keywords;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.vod_length;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.vod_name;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.vod_pic;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.vod_pic_slide;
        int hashCode6 = (((((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.vod_price) * 31) + this.vod_up) * 31;
        String str7 = this.vod_url;
        if (str7 != null) {
            i = str7.hashCode();
        }
        return hashCode6 + i;
    }

    public String toString() {
        return "Video(Designation=" + this.Designation + ", vod_cid=" + this.vod_cid + ", vod_down=" + this.vod_down + ", vod_hits=" + this.vod_hits + ", vod_id=" + this.vod_id + ", vod_ispay=" + this.vod_ispay + ", vod_keywords=" + this.vod_keywords + ", vod_length=" + this.vod_length + ", vod_name=" + this.vod_name + ", vod_pic=" + this.vod_pic + ", vod_pic_slide=" + this.vod_pic_slide + ", vod_price=" + this.vod_price + ", vod_up=" + this.vod_up + ", vod_url=" + this.vod_url + ")";
    }
}
