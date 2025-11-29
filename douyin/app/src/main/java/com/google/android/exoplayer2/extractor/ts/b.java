package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.p;
import com.google.android.exoplayer2.util.q;

/* compiled from: Ac3Reader.java */
/* loaded from: classes.dex */
public final class b implements g {
    private static final int m = 0;
    private static final int n = 1;
    private static final int o = 2;
    private static final int p = 128;

    /* renamed from: a  reason: collision with root package name */
    private final p f4831a;

    /* renamed from: b  reason: collision with root package name */
    private final q f4832b;

    /* renamed from: c  reason: collision with root package name */
    private final String f4833c;

    /* renamed from: d  reason: collision with root package name */
    private String f4834d;
    private o e;
    private int f;
    private int g;
    private boolean h;
    private long i;
    private Format j;
    private int k;
    private long l;

    public b() {
        this(null);
    }

    private boolean b(q qVar) {
        while (true) {
            boolean z = false;
            if (qVar.a() <= 0) {
                return false;
            }
            if (!this.h) {
                if (qVar.x() == 11) {
                    z = true;
                }
                this.h = z;
            } else {
                int x = qVar.x();
                if (x == 119) {
                    this.h = false;
                    return true;
                }
                if (x == 11) {
                    z = true;
                }
                this.h = z;
            }
        }
    }

    private void c() {
        this.f4831a.b(0);
        Ac3Util.SyncFrameInfo a2 = Ac3Util.a(this.f4831a);
        Format format = this.j;
        if (!(format != null && a2.f4459d == format.G0 && a2.f4458c == format.H0 && a2.f4456a == format.t0)) {
            this.j = Format.a(this.f4834d, a2.f4456a, null, -1, -1, a2.f4459d, a2.f4458c, null, null, 0, this.f4833c);
            this.e.a(this.j);
        }
        this.k = a2.e;
        this.i = (a2.f * 1000000) / this.j.H0;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a() {
        this.f = 0;
        this.g = 0;
        this.h = false;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void b() {
    }

    public b(String str) {
        this.f4831a = new p(new byte[128]);
        this.f4832b = new q(this.f4831a.f5679a);
        this.f = 0;
        this.f4833c = str;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.g
    public void a(g gVar, u.d dVar) {
        dVar.a();
        this.f4834d = dVar.b();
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
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int min = Math.min(qVar.a(), this.k - this.g);
                        this.e.a(qVar, min);
                        this.g += min;
                        int i2 = this.g;
                        int i3 = this.k;
                        if (i2 == i3) {
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.i;
                            this.f = 0;
                        }
                    }
                } else if (a(qVar, this.f4832b.f5683a, 128)) {
                    c();
                    this.f4832b.e(0);
                    this.e.a(this.f4832b, 128);
                    this.f = 2;
                }
            } else if (b(qVar)) {
                this.f = 1;
                byte[] bArr = this.f4832b.f5683a;
                bArr[0] = com.liulishuo.filedownloader.model.b.f7959b;
                bArr[1] = 119;
                this.g = 2;
            }
        }
    }

    private boolean a(q qVar, byte[] bArr, int i) {
        int min = Math.min(qVar.a(), i - this.g);
        qVar.a(bArr, this.g, min);
        this.g += min;
        return this.g == i;
    }
}
