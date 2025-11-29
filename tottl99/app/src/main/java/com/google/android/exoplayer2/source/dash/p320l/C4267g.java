package com.google.android.exoplayer2.source.dash.p320l;

import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.g */
/* loaded from: classes.dex */
public class C4267g {

    /* renamed from: a */
    public final String f16078a;

    /* renamed from: b */
    public final String f16079b;

    /* renamed from: c */
    public final String f16080c;

    /* renamed from: d */
    public final String f16081d;

    /* renamed from: e */
    public final String f16082e;

    public C4267g(String str, String str2, String str3, String str4, String str5) {
        this.f16078a = str;
        this.f16079b = str2;
        this.f16080c = str3;
        this.f16081d = str4;
        this.f16082e = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4267g.class != obj.getClass()) {
            return false;
        }
        C4267g c4267g = (C4267g) obj;
        return C2458p0.m11948b(this.f16078a, c4267g.f16078a) && C2458p0.m11948b(this.f16079b, c4267g.f16079b) && C2458p0.m11948b(this.f16080c, c4267g.f16080c) && C2458p0.m11948b(this.f16081d, c4267g.f16081d) && C2458p0.m11948b(this.f16082e, c4267g.f16082e);
    }

    public int hashCode() {
        String str = this.f16078a;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f16079b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f16080c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f16081d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f16082e;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }
}
