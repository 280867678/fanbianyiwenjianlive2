package com.google.android.exoplayer2.source.dash.p319l;

import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: com.google.android.exoplayer2.source.dash.l.d */
/* loaded from: classes.dex */
public final class C4286d {

    /* renamed from: a */
    public final String f16078a;

    /* renamed from: b */
    public final String f16079b;

    /* renamed from: c */
    public final String f16080c;

    public C4286d(String str, String str2, String str3) {
        this.f16078a = str;
        this.f16079b = str2;
        this.f16080c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4286d.class != obj.getClass()) {
            return false;
        }
        C4286d c4286d = (C4286d) obj;
        return C2476p0.m17401b(this.f16078a, c4286d.f16078a) && C2476p0.m17401b(this.f16079b, c4286d.f16079b) && C2476p0.m17401b(this.f16080c, c4286d.f16080c);
    }

    public int hashCode() {
        int hashCode = this.f16078a.hashCode() * 31;
        String str = this.f16079b;
        int i = 0;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f16080c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode2 + i;
    }
}
