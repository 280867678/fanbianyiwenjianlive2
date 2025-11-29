package com.google.android.exoplayer2.source.dash.p319l;

import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.g */
/* loaded from: classes.dex */
public class C4289g {

    /* renamed from: a */
    public final String f16091a;

    /* renamed from: b */
    public final String f16092b;

    /* renamed from: c */
    public final String f16093c;

    /* renamed from: d */
    public final String f16094d;

    /* renamed from: e */
    public final String f16095e;

    public C4289g(String str, String str2, String str3, String str4, String str5) {
        this.f16091a = str;
        this.f16092b = str2;
        this.f16093c = str3;
        this.f16094d = str4;
        this.f16095e = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4289g.class != obj.getClass()) {
            return false;
        }
        C4289g c4289g = (C4289g) obj;
        return C2476p0.m17401b(this.f16091a, c4289g.f16091a) && C2476p0.m17401b(this.f16092b, c4289g.f16092b) && C2476p0.m17401b(this.f16093c, c4289g.f16093c) && C2476p0.m17401b(this.f16094d, c4289g.f16094d) && C2476p0.m17401b(this.f16095e, c4289g.f16095e);
    }

    public int hashCode() {
        String str = this.f16091a;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f16092b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f16093c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f16094d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f16095e;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }
}
