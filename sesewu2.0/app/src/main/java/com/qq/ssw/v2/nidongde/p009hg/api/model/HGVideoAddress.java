package com.qq.ssw.v2.nidongde.p009hg.api.model;

import tencent.p499pa.SerializedName;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: HGVideo.kt */
/* renamed from: com.qq.ssw.v2.nidongde.hg.api.model.HGVideoAddress */
/* loaded from: classes.dex */
public final class HGVideoAddress {
    @SerializedName("720P")

    /* renamed from: hv */
    private final String f2754hv;
    @SerializedName("360P")

    /* renamed from: lv */
    private final String f2755lv;
    @SerializedName("480P")

    /* renamed from: mv */
    private final String f2756mv;

    public HGVideoAddress(String str, String str2, String str3) {
        outline.m3612n0(str, "hv", str2, "mv", str3, "lv");
        this.f2754hv = str;
        this.f2756mv = str2;
        this.f2755lv = str3;
    }

    public static /* synthetic */ HGVideoAddress copy$default(HGVideoAddress hGVideoAddress, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hGVideoAddress.f2754hv;
        }
        if ((i & 2) != 0) {
            str2 = hGVideoAddress.f2756mv;
        }
        if ((i & 4) != 0) {
            str3 = hGVideoAddress.f2755lv;
        }
        return hGVideoAddress.copy(str, str2, str3);
    }

    public final String component1() {
        return this.f2754hv;
    }

    public final String component2() {
        return this.f2756mv;
    }

    public final String component3() {
        return this.f2755lv;
    }

    public final HGVideoAddress copy(String str, String str2, String str3) {
        C5964j.m2153e(str, "hv");
        C5964j.m2153e(str2, "mv");
        C5964j.m2153e(str3, "lv");
        return new HGVideoAddress(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HGVideoAddress)) {
            return false;
        }
        HGVideoAddress hGVideoAddress = (HGVideoAddress) obj;
        return C5964j.m2157a(this.f2754hv, hGVideoAddress.f2754hv) && C5964j.m2157a(this.f2756mv, hGVideoAddress.f2756mv) && C5964j.m2157a(this.f2755lv, hGVideoAddress.f2755lv);
    }

    public final String getHv() {
        return this.f2754hv;
    }

    public final String getLv() {
        return this.f2755lv;
    }

    public final String getMv() {
        return this.f2756mv;
    }

    public int hashCode() {
        return this.f2755lv.hashCode() + outline.m3647S(this.f2756mv, this.f2754hv.hashCode() * 31, 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("HGVideoAddress(hv=");
        T.append(this.f2754hv);
        T.append(", mv=");
        T.append(this.f2756mv);
        T.append(", lv=");
        return outline.m3654L(T, this.f2755lv, ')');
    }
}
