package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.extractor.ts.u;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.y;

/* compiled from: SectionReader.java */
/* loaded from: classes.dex */
public final class r implements u {
    private static final int g = 3;
    private static final int h = 32;
    private static final int i = 4098;

    /* renamed from: a  reason: collision with root package name */
    private final q f4901a;

    /* renamed from: b  reason: collision with root package name */
    private final q f4902b = new q(32);

    /* renamed from: c  reason: collision with root package name */
    private int f4903c;

    /* renamed from: d  reason: collision with root package name */
    private int f4904d;
    private boolean e;
    private boolean f;

    public r(q qVar) {
        this.f4901a = qVar;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.u
    public void a(y yVar, g gVar, u.d dVar) {
        this.f4901a.a(yVar, gVar, dVar);
        this.f = true;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.u
    public void a() {
        this.f = true;
    }

    @Override // com.google.android.exoplayer2.extractor.ts.u
    public void a(q qVar, boolean z) {
        int x = z ? qVar.x() + qVar.c() : -1;
        if (this.f) {
            if (z) {
                this.f = false;
                qVar.e(x);
                this.f4904d = 0;
            } else {
                return;
            }
        }
        while (qVar.a() > 0) {
            int i2 = this.f4904d;
            boolean z2 = true;
            if (i2 < 3) {
                if (i2 == 0) {
                    int x2 = qVar.x();
                    qVar.e(qVar.c() - 1);
                    if (x2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(qVar.a(), 3 - this.f4904d);
                qVar.a(this.f4902b.f5683a, this.f4904d, min);
                this.f4904d += min;
                if (this.f4904d == 3) {
                    this.f4902b.c(3);
                    this.f4902b.f(1);
                    int x3 = this.f4902b.x();
                    int x4 = this.f4902b.x();
                    if ((x3 & 128) == 0) {
                        z2 = false;
                    }
                    this.e = z2;
                    this.f4903c = (((x3 & 15) << 8) | x4) + 3;
                    int b2 = this.f4902b.b();
                    int i3 = this.f4903c;
                    if (b2 < i3) {
                        q qVar2 = this.f4902b;
                        byte[] bArr = qVar2.f5683a;
                        qVar2.c(Math.min(4098, Math.max(i3, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.f4902b.f5683a, 0, 3);
                    }
                }
            } else {
                int min2 = Math.min(qVar.a(), this.f4903c - this.f4904d);
                qVar.a(this.f4902b.f5683a, this.f4904d, min2);
                this.f4904d += min2;
                int i4 = this.f4904d;
                int i5 = this.f4903c;
                if (i4 != i5) {
                    continue;
                } else {
                    if (!this.e) {
                        this.f4902b.c(i5);
                    } else if (b0.a(this.f4902b.f5683a, 0, i5, -1) != 0) {
                        this.f = true;
                        return;
                    } else {
                        this.f4902b.c(this.f4903c - 4);
                    }
                    this.f4901a.a(this.f4902b);
                    this.f4904d = 0;
                }
            }
        }
    }
}
