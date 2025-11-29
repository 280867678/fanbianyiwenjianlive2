package com.google.android.exoplayer2.source.dash.p319l;

import p063c.p118i.p119a.p120a.p142k2.p144j.C2124a;

/* renamed from: com.google.android.exoplayer2.source.dash.l.e */
/* loaded from: classes.dex */
public final class C4287e {

    /* renamed from: a */
    public final C2124a[] f16081a;

    /* renamed from: b */
    public final long[] f16082b;

    /* renamed from: c */
    public final String f16083c;

    /* renamed from: d */
    public final String f16084d;

    /* renamed from: e */
    public final long f16085e;

    public C4287e(String str, String str2, long j, long[] jArr, C2124a[] c2124aArr) {
        this.f16083c = str;
        this.f16084d = str2;
        this.f16085e = j;
        this.f16082b = jArr;
        this.f16081a = c2124aArr;
    }

    /* renamed from: a */
    public String m12057a() {
        String str = this.f16083c;
        String str2 = this.f16084d;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        return sb.toString();
    }
}
