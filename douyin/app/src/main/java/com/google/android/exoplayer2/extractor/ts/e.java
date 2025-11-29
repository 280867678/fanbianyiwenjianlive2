package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.h;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.q;

/* compiled from: DtsReader.java */
/* loaded from: classes.dex */
public final class e implements g {
    private static final int l = 0;
    private static final int m = 1;
    private static final int n = 2;
    private static final int o = 18;

    /* renamed from: b  reason: collision with root package name */
    private final String f4841b;

    /* renamed from: c  reason: collision with root package name */
    private String f4842c;

    /* renamed from: d  reason: collision with root package name */
    private o f4843d;
    private int f;
    private int g;
    private long h;
    private Format i;
    private int j;
    private long k;

    /* renamed from: a  reason: collision with root package name */
    private final q f4840a = new q(new byte[18]);
    private int e = 0;

    public e(String str) {
        this.f4841b = str;
    }

    private boolean b(q qVar) {
        while (qVar.a() > 0) {
            this.g <<= 8;
            this.g |= qVar.x();
            if (h.a(this.g)) {
                byte[] bArr = this.f4840a.f5683a;
                int i = this.g;
                bArr[0] = (byte) ((i >> 24) & 255);
                bArr[1] = (byte) ((i >> 16) & 255);
                bArr[2] = (byte) ((i >> 8) & 255);
                bArr[3] = (byte) (i & 255);
                this.f = 4;
                this.g = 0;
                return true;
            }
        }
        return false;
    }

    private void c() {
        byte[] bArr = this.f4840a.f5683a;
        if (this.i == null) {
            this.i = h.a(bArr, this.f4842c, this.f4841b, null);
            this.f4843d.a(this.i);
        }
        this.j = h.a(bArr);
        this.h = (int) ((h.d(bArr) * 1000000) / this.i.H0);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a() {
        this.e = 0;
        this.f = 0;
        this.g = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void b() {
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(g gVar, u.d dVar) {
        dVar.a();
        this.f4842c = dVar.b();
        this.f4843d = gVar.a(dVar.c(), 1);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(long j, boolean z) {
        this.k = j;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(q qVar) {
        while (qVar.a() > 0) {
            int i = this.e;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(qVar.a(), this.j - this.f);
                        this.f4843d.a(qVar, min);
                        this.f += min;
                        int i2 = this.f;
                        int i3 = this.j;
                        if (i2 == i3) {
                            this.f4843d.a(this.k, 1, i3, 0, null);
                            this.k += this.h;
                            this.e = 0;
                        }
                    }
                } else if (a(qVar, this.f4840a.f5683a, 18)) {
                    c();
                    this.f4840a.e(0);
                    this.f4843d.a(this.f4840a, 18);
                    this.e = 2;
                }
            } else if (b(qVar)) {
                this.e = 1;
            }
        }
    }

    private boolean a(q qVar, byte[] bArr, int i) {
        int min = Math.min(qVar.a(), i - this.f);
        qVar.a(bArr, this.f, min);
        this.f += min;
        return this.f == i;
    }
}
