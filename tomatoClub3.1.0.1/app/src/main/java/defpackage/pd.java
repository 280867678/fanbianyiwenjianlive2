package defpackage;

import com.google.android.exoplayer2.util.a0;
import defpackage.sb;

/* compiled from: WavHeader.java */
/* renamed from: pd  reason: default package */
/* loaded from: classes.dex */
final class pd implements sb {
    private final int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private final int f;
    private long g;
    private long h;

    public pd(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }

    public void a(long j, long j2) {
        this.g = j;
        this.h = j2;
    }

    @Override // defpackage.sb
    public boolean a() {
        return true;
    }

    @Override // defpackage.sb
    public long b() {
        return ((this.h / this.d) * 1000000) / this.b;
    }

    public int c() {
        return this.b * this.e * this.a;
    }

    public int d() {
        return this.d;
    }

    public int e() {
        return this.f;
    }

    public int f() {
        return this.a;
    }

    public int g() {
        return this.b;
    }

    public boolean h() {
        return (this.g == 0 || this.h == 0) ? false : true;
    }

    public long a(long j) {
        return (Math.max(0L, j - this.g) * 1000000) / this.c;
    }

    @Override // defpackage.sb
    public sb.a b(long j) {
        int i = this.d;
        long b = a0.b((((this.c * j) / 1000000) / i) * i, 0L, this.h - i);
        long j2 = this.g + b;
        long a = a(j2);
        tb tbVar = new tb(a, j2);
        if (a < j) {
            long j3 = this.h;
            int i2 = this.d;
            if (b != j3 - i2) {
                long j4 = j2 + i2;
                return new sb.a(tbVar, new tb(a(j4), j4));
            }
        }
        return new sb.a(tbVar);
    }
}
