package com.google.android.exoplayer2.extractor.ts;

import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.p;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.y;

/* compiled from: PesReader.java */
/* loaded from: classes.dex */
public final class o implements u {
    private static final String m = "PesReader";
    private static final int n = 0;
    private static final int o = 1;
    private static final int p = 2;
    private static final int q = 3;
    private static final int r = 9;
    private static final int s = 10;
    private static final int t = 10;

    /* renamed from: a  reason: collision with root package name */
    private final g f4892a;

    /* renamed from: b  reason: collision with root package name */
    private final p f4893b = new p(new byte[10]);

    /* renamed from: c  reason: collision with root package name */
    private int f4894c = 0;

    /* renamed from: d  reason: collision with root package name */
    private int f4895d;
    private y e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private boolean k;
    private long l;

    public o(g gVar) {
        this.f4892a = gVar;
    }

    private boolean b() {
        this.f4893b.b(0);
        int a2 = this.f4893b.a(24);
        if (a2 != 1) {
            Log.w(m, "Unexpected start code prefix: " + a2);
            this.j = -1;
            return false;
        }
        this.f4893b.c(8);
        int a3 = this.f4893b.a(16);
        this.f4893b.c(5);
        this.k = this.f4893b.e();
        this.f4893b.c(2);
        this.f = this.f4893b.e();
        this.g = this.f4893b.e();
        this.f4893b.c(6);
        this.i = this.f4893b.a(8);
        if (a3 == 0) {
            this.j = -1;
        } else {
            this.j = ((a3 + 6) - 9) - this.i;
        }
        return true;
    }

    private void c() {
        this.f4893b.b(0);
        this.l = C.f4435b;
        if (this.f) {
            this.f4893b.c(4);
            this.f4893b.c(1);
            this.f4893b.c(1);
            long a2 = (this.f4893b.a(3) << 30) | (this.f4893b.a(15) << 15) | this.f4893b.a(15);
            this.f4893b.c(1);
            if (!this.h && this.g) {
                this.f4893b.c(4);
                this.f4893b.c(1);
                this.f4893b.c(1);
                this.f4893b.c(1);
                this.e.b((this.f4893b.a(3) << 30) | (this.f4893b.a(15) << 15) | this.f4893b.a(15));
                this.h = true;
            }
            this.l = this.e.b(a2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.ts.u
    public void a(y yVar, g gVar, u.d dVar) {
        this.e = yVar;
        this.f4892a.a(gVar, dVar);
    }

    @Override // com.google.android.exoplayer2.extractor.ts.u
    public final void a() {
        this.f4894c = 0;
        this.f4895d = 0;
        this.h = false;
        this.f4892a.a();
    }

    @Override // com.google.android.exoplayer2.extractor.ts.u
    public final void a(q qVar, boolean z) throws ParserException {
        if (z) {
            int i = this.f4894c;
            if (!(i == 0 || i == 1)) {
                if (i == 2) {
                    Log.w(m, "Unexpected start indicator reading extended header");
                } else if (i == 3) {
                    if (this.j != -1) {
                        Log.w(m, "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    this.f4892a.b();
                }
            }
            a(1);
        }
        while (qVar.a() > 0) {
            int i2 = this.f4894c;
            if (i2 != 0) {
                int i3 = 0;
                if (i2 != 1) {
                    if (i2 == 2) {
                        if (a(qVar, this.f4893b.f5679a, Math.min(10, this.i)) && a(qVar, (byte[]) null, this.i)) {
                            c();
                            this.f4892a.a(this.l, this.k);
                            a(3);
                        }
                    } else if (i2 == 3) {
                        int a2 = qVar.a();
                        int i4 = this.j;
                        if (i4 != -1) {
                            i3 = a2 - i4;
                        }
                        if (i3 > 0) {
                            a2 -= i3;
                            qVar.d(qVar.c() + a2);
                        }
                        this.f4892a.a(qVar);
                        int i5 = this.j;
                        if (i5 != -1) {
                            this.j = i5 - a2;
                            if (this.j == 0) {
                                this.f4892a.b();
                                a(1);
                            }
                        }
                    }
                } else if (a(qVar, this.f4893b.f5679a, 9)) {
                    if (b()) {
                        i3 = 2;
                    }
                    a(i3);
                }
            } else {
                qVar.f(qVar.a());
            }
        }
    }

    private void a(int i) {
        this.f4894c = i;
        this.f4895d = 0;
    }

    private boolean a(q qVar, byte[] bArr, int i) {
        int min = Math.min(qVar.a(), i - this.f4895d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            qVar.f(min);
        } else {
            qVar.a(bArr, this.f4895d, min);
        }
        this.f4895d += min;
        return this.f4895d == i;
    }
}
