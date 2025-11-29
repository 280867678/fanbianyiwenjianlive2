package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.k;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.q;

/* compiled from: MpegAudioReader.java */
/* loaded from: classes.dex */
public final class m implements g {
    private static final int m = 0;
    private static final int n = 1;
    private static final int o = 2;
    private static final int p = 4;

    /* renamed from: a  reason: collision with root package name */
    private final q f4884a;

    /* renamed from: b  reason: collision with root package name */
    private final k f4885b;

    /* renamed from: c  reason: collision with root package name */
    private final String f4886c;

    /* renamed from: d  reason: collision with root package name */
    private String f4887d;
    private o e;
    private int f;
    private int g;
    private boolean h;
    private boolean i;
    private long j;
    private int k;
    private long l;

    public m() {
        this(null);
    }

    private void b(q qVar) {
        byte[] bArr = qVar.f5683a;
        int d2 = qVar.d();
        for (int c2 = qVar.c(); c2 < d2; c2++) {
            boolean z = (bArr[c2] & 255) == 255;
            boolean z2 = this.i && (bArr[c2] & 224) == 224;
            this.i = z;
            if (z2) {
                qVar.e(c2 + 1);
                this.i = false;
                this.f4884a.f5683a[1] = bArr[c2];
                this.g = 2;
                this.f = 1;
                return;
            }
        }
        qVar.e(d2);
    }

    private void c(q qVar) {
        int min = Math.min(qVar.a(), this.k - this.g);
        this.e.a(qVar, min);
        this.g += min;
        int i = this.g;
        int i2 = this.k;
        if (i >= i2) {
            this.e.a(this.l, 1, i2, 0, null);
            this.l += this.j;
            this.g = 0;
            this.f = 0;
        }
    }

    private void d(q qVar) {
        int min = Math.min(qVar.a(), 4 - this.g);
        qVar.a(this.f4884a.f5683a, this.g, min);
        this.g += min;
        if (this.g >= 4) {
            this.f4884a.e(0);
            if (!k.a(this.f4884a.i(), this.f4885b)) {
                this.g = 0;
                this.f = 1;
                return;
            }
            k kVar = this.f4885b;
            this.k = kVar.f4638c;
            if (!this.h) {
                int i = kVar.f4639d;
                this.j = (kVar.g * 1000000) / i;
                this.e.a(Format.a(this.f4887d, kVar.f4637b, null, -1, 4096, kVar.e, i, null, null, 0, this.f4886c));
                this.h = true;
            }
            this.f4884a.e(0);
            this.e.a(this.f4884a, 4);
            this.f = 2;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a() {
        this.f = 0;
        this.g = 0;
        this.i = false;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void b() {
    }

    public m(String str) {
        this.f = 0;
        this.f4884a = new q(4);
        this.f4884a.f5683a[0] = -1;
        this.f4885b = new k();
        this.f4886c = str;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(g gVar, u.d dVar) {
        dVar.a();
        this.f4887d = dVar.b();
        this.e = gVar.a(dVar.c(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(long j, boolean z) {
        this.l = j;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(q qVar) {
        while (qVar.a() > 0) {
            int i = this.f;
            if (i == 0) {
                b(qVar);
            } else if (i == 1) {
                d(qVar);
            } else if (i == 2) {
                c(qVar);
            }
        }
    }
}
