package com.cxw.hv_mhsp.bean;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.C1907tw;

/* loaded from: classes5.dex */
public final class InfoEntity {
    public final String api;
    public final String image;
    public final int is_encode;
    public final String key;
    public final String tran_domain;
    public final String up_top_api;
    public final int up_top_status;
    public final String video;

    public InfoEntity(String str, String str2, int i, String str3, String str4, String str5, int i2, String str6) {
        C1907tw.OooO0o0(str, "api");
        C1907tw.OooO0o0(str2, TtmlNode.TAG_IMAGE);
        C1907tw.OooO0o0(str3, "key");
        C1907tw.OooO0o0(str4, "tran_domain");
        C1907tw.OooO0o0(str5, "up_top_api");
        C1907tw.OooO0o0(str6, "video");
        this.api = str;
        this.image = str2;
        this.is_encode = i;
        this.key = str3;
        this.tran_domain = str4;
        this.up_top_api = str5;
        this.up_top_status = i2;
        this.video = str6;
    }

    public final String component1() {
        return this.api;
    }

    public final String component2() {
        return this.image;
    }

    public final int component3() {
        return this.is_encode;
    }

    public final String component4() {
        return this.key;
    }

    public final String component5() {
        return this.tran_domain;
    }

    public final String component6() {
        return this.up_top_api;
    }

    public final int component7() {
        return this.up_top_status;
    }

    public final String component8() {
        return this.video;
    }

    public final InfoEntity copy(String str, String str2, int i, String str3, String str4, String str5, int i2, String str6) {
        C1907tw.OooO0o0(str, "api");
        C1907tw.OooO0o0(str2, TtmlNode.TAG_IMAGE);
        C1907tw.OooO0o0(str3, "key");
        C1907tw.OooO0o0(str4, "tran_domain");
        C1907tw.OooO0o0(str5, "up_top_api");
        C1907tw.OooO0o0(str6, "video");
        return new InfoEntity(str, str2, i, str3, str4, str5, i2, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfoEntity)) {
            return false;
        }
        InfoEntity infoEntity = (InfoEntity) obj;
        return C1907tw.OooO00o(this.api, infoEntity.api) && C1907tw.OooO00o(this.image, infoEntity.image) && this.is_encode == infoEntity.is_encode && C1907tw.OooO00o(this.key, infoEntity.key) && C1907tw.OooO00o(this.tran_domain, infoEntity.tran_domain) && C1907tw.OooO00o(this.up_top_api, infoEntity.up_top_api) && this.up_top_status == infoEntity.up_top_status && C1907tw.OooO00o(this.video, infoEntity.video);
    }

    public final String getApi() {
        return this.api;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getTran_domain() {
        return this.tran_domain;
    }

    public final String getUp_top_api() {
        return this.up_top_api;
    }

    public final int getUp_top_status() {
        return this.up_top_status;
    }

    public final String getVideo() {
        return this.video;
    }

    public int hashCode() {
        String str = this.api;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.image;
        int hashCode2 = (((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.is_encode) * 31;
        String str3 = this.key;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.tran_domain;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.up_top_api;
        int hashCode5 = (((hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.up_top_status) * 31;
        String str6 = this.video;
        if (str6 != null) {
            i = str6.hashCode();
        }
        return hashCode5 + i;
    }

    public final int is_encode() {
        return this.is_encode;
    }

    public String toString() {
        return "InfoEntity(api=" + this.api + ", image=" + this.image + ", is_encode=" + this.is_encode + ", key=" + this.key + ", tran_domain=" + this.tran_domain + ", up_top_api=" + this.up_top_api + ", up_top_status=" + this.up_top_status + ", video=" + this.video + ")";
    }
}
