package com.google.android.exoplayer2.extractor.p202f;

import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.extractor.C6114d;
import com.google.android.exoplayer2.extractor.p202f.AbstractC6177w;
import com.google.android.exoplayer2.util.C6818d;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6835q;
import com.google.android.exoplayer2.util.C6836r;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.extractor.f.d */
/* loaded from: classes4.dex */
public final class C6146d implements AbstractC6151h {

    /* renamed from: a */
    private static final String f18497a = "AdtsReader";

    /* renamed from: b */
    private static final int f18498b = 0;

    /* renamed from: c */
    private static final int f18499c = 1;

    /* renamed from: d */
    private static final int f18500d = 2;

    /* renamed from: e */
    private static final int f18501e = 3;

    /* renamed from: f */
    private static final int f18502f = 5;

    /* renamed from: g */
    private static final int f18503g = 2;

    /* renamed from: h */
    private static final int f18504h = 8;

    /* renamed from: i */
    private static final int f18505i = 256;

    /* renamed from: j */
    private static final int f18506j = 512;

    /* renamed from: k */
    private static final int f18507k = 768;

    /* renamed from: l */
    private static final int f18508l = 1024;

    /* renamed from: m */
    private static final int f18509m = 10;

    /* renamed from: n */
    private static final int f18510n = 6;

    /* renamed from: o */
    private static final byte[] f18511o = {73, 68, 51};

    /* renamed from: A */
    private boolean f18512A;

    /* renamed from: B */
    private long f18513B;

    /* renamed from: C */
    private int f18514C;

    /* renamed from: D */
    private long f18515D;

    /* renamed from: E */
    private AbstractC6234o f18516E;

    /* renamed from: F */
    private long f18517F;

    /* renamed from: p */
    private final boolean f18518p;

    /* renamed from: q */
    private final C6835q f18519q;

    /* renamed from: r */
    private final C6836r f18520r;

    /* renamed from: s */
    private final String f18521s;

    /* renamed from: t */
    private String f18522t;

    /* renamed from: u */
    private AbstractC6234o f18523u;

    /* renamed from: v */
    private AbstractC6234o f18524v;

    /* renamed from: w */
    private int f18525w;

    /* renamed from: x */
    private int f18526x;

    /* renamed from: y */
    private int f18527y;

    /* renamed from: z */
    private boolean f18528z;

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: b */
    public void mo50370b() {
    }

    public C6146d(boolean z) {
        this(z, null);
    }

    public C6146d(boolean z, String str) {
        this.f18519q = new C6835q(new byte[7]);
        this.f18520r = new C6836r(Arrays.copyOf(f18511o, 10));
        m50426c();
        this.f18518p = z;
        this.f18521s = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50374a() {
        m50426c();
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50372a(AbstractC6187g gVar, AbstractC6177w.C6181d dVar) {
        dVar.m50326a();
        this.f18522t = dVar.m50324c();
        this.f18523u = gVar.mo49039a(dVar.m50325b(), 1);
        if (this.f18518p) {
            dVar.m50326a();
            this.f18524v = gVar.mo49039a(dVar.m50325b(), 4);
            this.f18524v.mo48808a(Format.m51125a(dVar.m50324c(), C6828n.f22555V, (String) null, -1, (DrmInitData) null));
            return;
        }
        this.f18524v = new C6114d();
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50373a(long j, boolean z) {
        this.f18515D = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p202f.AbstractC6151h
    /* renamed from: a */
    public void mo50371a(C6836r rVar) throws ParserException {
        while (rVar.m47599b() > 0) {
            int i = this.f18525w;
            if (i == 0) {
                m50427b(rVar);
            } else if (i != 1) {
                if (i == 2) {
                    if (m50428a(rVar, this.f18519q.f22629a, this.f18528z ? 7 : 5)) {
                        m50421g();
                    }
                } else if (i == 3) {
                    m50425c(rVar);
                }
            } else if (m50428a(rVar, this.f18520r.f22633a, 10)) {
                m50422f();
            }
        }
    }

    /* renamed from: a */
    private boolean m50428a(C6836r rVar, byte[] bArr, int i) {
        int min = Math.min(rVar.m47599b(), i - this.f18526x);
        rVar.m47600a(bArr, this.f18526x, min);
        this.f18526x += min;
        return this.f18526x == i;
    }

    /* renamed from: c */
    private void m50426c() {
        this.f18525w = 0;
        this.f18526x = 0;
        this.f18527y = 256;
    }

    /* renamed from: d */
    private void m50424d() {
        this.f18525w = 1;
        this.f18526x = f18511o.length;
        this.f18514C = 0;
        this.f18520r.m47596c(0);
    }

    /* renamed from: a */
    private void m50429a(AbstractC6234o oVar, long j, int i, int i2) {
        this.f18525w = 3;
        this.f18526x = i;
        this.f18516E = oVar;
        this.f18517F = j;
        this.f18514C = i2;
    }

    /* renamed from: e */
    private void m50423e() {
        this.f18525w = 2;
        this.f18526x = 0;
    }

    /* renamed from: b */
    private void m50427b(C6836r rVar) {
        byte[] bArr = rVar.f22633a;
        int d = rVar.m47595d();
        int c = rVar.m47597c();
        while (d < c) {
            int i = d + 1;
            int i2 = bArr[d] & 255;
            if (this.f18527y != 512 || i2 < 240 || i2 == 255) {
                int i3 = this.f18527y;
                int i4 = i2 | i3;
                if (i4 == 329) {
                    this.f18527y = 768;
                } else if (i4 == 511) {
                    this.f18527y = 512;
                } else if (i4 == 836) {
                    this.f18527y = 1024;
                } else if (i4 == 1075) {
                    m50424d();
                    rVar.m47596c(i);
                    return;
                } else if (i3 != 256) {
                    this.f18527y = 256;
                    i--;
                }
                d = i;
            } else {
                boolean z = true;
                if ((i2 & 1) != 0) {
                    z = false;
                }
                this.f18528z = z;
                m50423e();
                rVar.m47596c(i);
                return;
            }
        }
        rVar.m47596c(d);
    }

    /* renamed from: f */
    private void m50422f() {
        this.f18524v.mo48801a(this.f18520r, 10);
        this.f18520r.m47596c(6);
        m50429a(this.f18524v, 0L, 10, this.f18520r.m47572x() + 10);
    }

    /* renamed from: g */
    private void m50421g() throws ParserException {
        this.f18519q.m47628a(0);
        if (!this.f18512A) {
            int c = this.f18519q.m47618c(2) + 1;
            if (c != 2) {
                Log.w(f18497a, "Detected audio object type: " + c + ", but assuming AAC LC.");
                c = 2;
            }
            int c2 = this.f18519q.m47618c(4);
            this.f18519q.m47621b(1);
            byte[] a = C6818d.m47709a(c, c2, this.f18519q.m47618c(3));
            Pair<Integer, Integer> a2 = C6818d.m47705a(a);
            Format a3 = Format.m51130a(this.f18522t, C6828n.f22589r, null, -1, -1, ((Integer) a2.second).intValue(), ((Integer) a2.first).intValue(), Collections.singletonList(a), null, 0, this.f18521s);
            this.f18513B = 1024000000 / a3.f17213v;
            this.f18523u.mo48808a(a3);
            this.f18512A = true;
        } else {
            this.f18519q.m47621b(10);
        }
        this.f18519q.m47621b(4);
        int c3 = (this.f18519q.m47618c(13) - 2) - 5;
        if (this.f18528z) {
            c3 -= 2;
        }
        m50429a(this.f18523u, this.f18513B, 0, c3);
    }

    /* renamed from: c */
    private void m50425c(C6836r rVar) {
        int min = Math.min(rVar.m47599b(), this.f18514C - this.f18526x);
        this.f18516E.mo48801a(rVar, min);
        this.f18526x += min;
        int i = this.f18526x;
        int i2 = this.f18514C;
        if (i == i2) {
            this.f18516E.mo48812a(this.f18515D, 1, i2, 0, null);
            this.f18515D += this.f18517F;
            m50426c();
        }
    }
}
