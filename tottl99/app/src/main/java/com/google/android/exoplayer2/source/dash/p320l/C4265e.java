package com.google.android.exoplayer2.source.dash.p320l;

import p063c.p118i.p119a.p120a.p142k2.p144j.C2106a;

/* renamed from: com.google.android.exoplayer2.source.dash.l.e */
/* loaded from: classes.dex */
public final class C4265e {

    /* renamed from: a */
    public final C2106a[] f16068a;

    /* renamed from: b */
    public final long[] f16069b;

    /* renamed from: c */
    public final String f16070c;

    /* renamed from: d */
    public final String f16071d;

    /* renamed from: e */
    public final long f16072e;

    public C4265e(String str, String str2, long j, long[] jArr, C2106a[] c2106aArr) {
        this.f16070c = str;
        this.f16071d = str2;
        this.f16072e = j;
        this.f16069b = jArr;
        this.f16068a = c2106aArr;
    }

    /* renamed from: a */
    public String mo15144a() {
        String str = this.f16070c;
        String str2 = this.f16071d;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        return sb.toString();
    }
}
