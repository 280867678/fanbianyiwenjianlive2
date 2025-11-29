package e.j.a.a.m0.y;

import e.j.a.a.m0.h;
import e.j.a.a.m0.n;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: TsDurationReader.java */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: c  reason: collision with root package name */
    public boolean f9553c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f9554d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f9555e;

    /* renamed from: a  reason: collision with root package name */
    public final f0 f9551a = new f0(0);

    /* renamed from: f  reason: collision with root package name */
    public long f9556f = -9223372036854775807L;

    /* renamed from: g  reason: collision with root package name */
    public long f9557g = -9223372036854775807L;

    /* renamed from: h  reason: collision with root package name */
    public long f9558h = -9223372036854775807L;

    /* renamed from: b  reason: collision with root package name */
    public final v f9552b = new v();

    public int a(h hVar, n nVar, int i2) throws IOException, InterruptedException {
        if (i2 <= 0) {
            return a(hVar);
        }
        if (!this.f9555e) {
            return c(hVar, nVar, i2);
        }
        if (this.f9557g == -9223372036854775807L) {
            return a(hVar);
        }
        if (!this.f9554d) {
            return b(hVar, nVar, i2);
        }
        long j = this.f9556f;
        if (j == -9223372036854775807L) {
            return a(hVar);
        }
        this.f9558h = this.f9551a.b(this.f9557g) - this.f9551a.b(j);
        return a(hVar);
    }

    public f0 b() {
        return this.f9551a;
    }

    public boolean c() {
        return this.f9553c;
    }

    public final int b(h hVar, n nVar, int i2) throws IOException, InterruptedException {
        int min = (int) Math.min(112800L, hVar.a());
        long j = 0;
        if (hVar.getPosition() != j) {
            nVar.f9239a = j;
            return 1;
        }
        this.f9552b.c(min);
        hVar.c();
        hVar.a(this.f9552b.f10906a, 0, min);
        this.f9556f = a(this.f9552b, i2);
        this.f9554d = true;
        return 0;
    }

    public final int c(h hVar, n nVar, int i2) throws IOException, InterruptedException {
        long a2 = hVar.a();
        int min = (int) Math.min(112800L, a2);
        long j = a2 - min;
        if (hVar.getPosition() != j) {
            nVar.f9239a = j;
            return 1;
        }
        this.f9552b.c(min);
        hVar.c();
        hVar.a(this.f9552b.f10906a, 0, min);
        this.f9557g = b(this.f9552b, i2);
        this.f9555e = true;
        return 0;
    }

    public final long b(v vVar, int i2) {
        int c2 = vVar.c();
        int d2 = vVar.d();
        while (true) {
            d2--;
            if (d2 < c2) {
                return -9223372036854775807L;
            }
            if (vVar.f10906a[d2] == 71) {
                long a2 = f0.a(vVar, d2, i2);
                if (a2 != -9223372036854775807L) {
                    return a2;
                }
            }
        }
    }

    public long a() {
        return this.f9558h;
    }

    public final int a(h hVar) {
        this.f9552b.a(i0.f10865f);
        this.f9553c = true;
        hVar.c();
        return 0;
    }

    public final long a(v vVar, int i2) {
        int d2 = vVar.d();
        for (int c2 = vVar.c(); c2 < d2; c2++) {
            if (vVar.f10906a[c2] == 71) {
                long a2 = f0.a(vVar, c2, i2);
                if (a2 != -9223372036854775807L) {
                    return a2;
                }
            }
        }
        return -9223372036854775807L;
    }
}
