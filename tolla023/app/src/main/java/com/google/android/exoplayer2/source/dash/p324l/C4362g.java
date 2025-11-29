package com.google.android.exoplayer2.source.dash.p324l;

import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.g */
/* loaded from: classes.dex */
public class C4362g {

    /* renamed from: a */
    public final String f16264a;

    /* renamed from: b */
    public final String f16265b;

    /* renamed from: c */
    public final String f16266c;

    /* renamed from: d */
    public final String f16267d;

    /* renamed from: e */
    public final String f16268e;

    public C4362g(String str, String str2, String str3, String str4, String str5) {
        this.f16264a = str;
        this.f16265b = str2;
        this.f16266c = str3;
        this.f16267d = str4;
        this.f16268e = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4362g.class != obj.getClass()) {
            return false;
        }
        C4362g c4362g = (C4362g) obj;
        return C2500p0.m18408b(this.f16264a, c4362g.f16264a) && C2500p0.m18408b(this.f16265b, c4362g.f16265b) && C2500p0.m18408b(this.f16266c, c4362g.f16266c) && C2500p0.m18408b(this.f16267d, c4362g.f16267d) && C2500p0.m18408b(this.f16268e, c4362g.f16268e);
    }

    public int hashCode() {
        String str = this.f16264a;
        int i = 0;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f16265b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f16266c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f16267d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f16268e;
        if (str5 != null) {
            i = str5.hashCode();
        }
        return hashCode4 + i;
    }
}
