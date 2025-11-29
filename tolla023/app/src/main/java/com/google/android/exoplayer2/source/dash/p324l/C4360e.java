package com.google.android.exoplayer2.source.dash.p324l;

import p063c.p120j.p121a.p122a.p144k2.p146j.C2148a;

/* renamed from: com.google.android.exoplayer2.source.dash.l.e */
/* loaded from: classes.dex */
public final class C4360e {

    /* renamed from: a */
    public final C2148a[] f16254a;

    /* renamed from: b */
    public final long[] f16255b;

    /* renamed from: c */
    public final String f16256c;

    /* renamed from: d */
    public final String f16257d;

    /* renamed from: e */
    public final long f16258e;

    public C4360e(String str, String str2, long j, long[] jArr, C2148a[] c2148aArr) {
        this.f16256c = str;
        this.f16257d = str2;
        this.f16258e = j;
        this.f16255b = jArr;
        this.f16254a = c2148aArr;
    }

    /* renamed from: a */
    public String m12967a() {
        String str = this.f16256c;
        String str2 = this.f16257d;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        return sb.toString();
    }
}
