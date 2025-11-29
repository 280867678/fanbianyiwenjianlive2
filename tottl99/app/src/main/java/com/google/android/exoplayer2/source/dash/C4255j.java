package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.dash.p320l.C4265e;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p142k2.p144j.C2109c;
import p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: com.google.android.exoplayer2.source.dash.j */
/* loaded from: classes.dex */
final class C4255j implements AbstractC2231n0 {

    /* renamed from: a */
    private final C2503v0 f16009a;

    /* renamed from: c */
    private long[] f16011c;

    /* renamed from: d */
    private boolean f16012d;

    /* renamed from: e */
    private C4265e f16013e;

    /* renamed from: f */
    private boolean f16014f;

    /* renamed from: g */
    private int f16015g;

    /* renamed from: b */
    private final C2109c f16010b = new C2109c();

    /* renamed from: h */
    private long f16016h = -9223372036854775807L;

    public C4255j(C4265e c4265e, C2503v0 c2503v0, boolean z) {
        this.f16009a = c2503v0;
        this.f16013e = c4265e;
        this.f16011c = c4265e.f16069b;
        mo15080d(c4265e, z);
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
    /* renamed from: a */
    public void mo8371a() {
    }

    /* renamed from: b */
    public String mo15078b() {
        return this.f16013e.mo15144a();
    }

    /* renamed from: c */
    public void mo15079c(long j) {
        boolean z = true;
        int m11952d = C2458p0.m11952d(this.f16011c, j, true, false);
        this.f16015g = m11952d;
        if (!this.f16012d || m11952d != this.f16011c.length) {
            z = false;
        }
        if (!z) {
            j = -9223372036854775807L;
        }
        this.f16016h = j;
    }

    /* renamed from: d */
    public void mo15080d(C4265e c4265e, boolean z) {
        int i = this.f16015g;
        long j = i == 0 ? -9223372036854775807L : this.f16011c[i - 1];
        this.f16012d = z;
        this.f16013e = c4265e;
        long[] jArr = c4265e.f16069b;
        this.f16011c = jArr;
        long j2 = this.f16016h;
        if (j2 != -9223372036854775807L) {
            mo15079c(j2);
        } else if (j == -9223372036854775807L) {
        } else {
            this.f16015g = C2458p0.m11952d(jArr, j, false, false);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
    /* renamed from: f */
    public int mo8372f(C2508w0 c2508w0, C1748f c1748f, boolean z) {
        if (z || !this.f16014f) {
            c2508w0.f10716b = this.f16009a;
            this.f16014f = true;
            return -5;
        }
        int i = this.f16015g;
        if (i == this.f16011c.length) {
            if (this.f16012d) {
                return -3;
            }
            c1748f.mo7384m(4);
            return -4;
        }
        this.f16015g = i + 1;
        byte[] mo8006a = this.f16010b.mo8006a(this.f16013e.f16068a[i]);
        c1748f.mo7395o(mo8006a.length);
        c1748f.f7723c.put(mo8006a);
        c1748f.f7725e = this.f16011c[i];
        c1748f.mo7384m(1);
        return -4;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
    /* renamed from: i */
    public int mo8373i(long j) {
        int max = Math.max(this.f16015g, C2458p0.m11952d(this.f16011c, j, true, false));
        int i = max - this.f16015g;
        this.f16015g = max;
        return i;
    }

    @Override // p063c.p118i.p119a.p120a.p151m2.AbstractC2231n0
    public boolean isReady() {
        return true;
    }
}
