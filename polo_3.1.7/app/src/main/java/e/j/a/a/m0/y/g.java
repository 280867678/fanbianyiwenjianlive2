package e.j.a.a.m0.y;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import e.j.a.a.m0.c;
import e.j.a.a.m0.h;
import e.j.a.a.m0.i;
import e.j.a.a.m0.n;
import e.j.a.a.m0.o;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.u;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: AdtsExtractor.java */
/* loaded from: classes.dex */
public final class g implements e.j.a.a.m0.g {
    public static final int n = i0.b("ID3");

    /* renamed from: a  reason: collision with root package name */
    public final int f9601a;

    /* renamed from: b  reason: collision with root package name */
    public final h f9602b;

    /* renamed from: c  reason: collision with root package name */
    public final v f9603c;

    /* renamed from: d  reason: collision with root package name */
    public final v f9604d;

    /* renamed from: e  reason: collision with root package name */
    public final u f9605e;

    /* renamed from: f  reason: collision with root package name */
    public final long f9606f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    public i f9607g;

    /* renamed from: h  reason: collision with root package name */
    public long f9608h;

    /* renamed from: i  reason: collision with root package name */
    public long f9609i;
    public int j;
    public boolean k;
    public boolean l;
    public boolean m;

    static {
        b bVar = b.f9546a;
    }

    public g() {
        this(0L);
    }

    public static /* synthetic */ e.j.a.a.m0.g[] a() {
        return new e.j.a.a.m0.g[]{new g()};
    }

    public final void b(h hVar) throws IOException, InterruptedException {
        if (!this.k) {
            this.j = -1;
            hVar.c();
            long j = 0;
            if (hVar.getPosition() == 0) {
                c(hVar);
            }
            int i2 = 0;
            while (true) {
                if (!hVar.b(this.f9604d.f10906a, 0, 2, true)) {
                    break;
                }
                this.f9604d.e(0);
                if (!h.a(this.f9604d.A())) {
                    i2 = 0;
                    break;
                } else if (!hVar.b(this.f9604d.f10906a, 0, 4, true)) {
                    break;
                } else {
                    this.f9605e.b(14);
                    int a2 = this.f9605e.a(13);
                    if (a2 > 6) {
                        j += a2;
                        i2++;
                        if (i2 != 1000) {
                            if (!hVar.a(a2 - 6, true)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        this.k = true;
                        throw new ParserException("Malformed ADTS stream");
                    }
                }
            }
            hVar.c();
            if (i2 > 0) {
                this.j = (int) (j / i2);
            } else {
                this.j = -1;
            }
            this.k = true;
        }
    }

    public final int c(h hVar) throws IOException, InterruptedException {
        int i2 = 0;
        while (true) {
            hVar.a(this.f9604d.f10906a, 0, 10);
            this.f9604d.e(0);
            if (this.f9604d.x() != n) {
                break;
            }
            this.f9604d.f(3);
            int t = this.f9604d.t();
            i2 += t + 10;
            hVar.a(t);
        }
        hVar.c();
        hVar.a(i2);
        if (this.f9609i == -1) {
            this.f9609i = i2;
        }
        return i2;
    }

    @Override // e.j.a.a.m0.g
    public void release() {
    }

    public g(long j) {
        this(j, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
        r9.c();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
        if ((r3 - r0) < 8192) goto L_0x002d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
        return false;
     */
    @Override // e.j.a.a.m0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(e.j.a.a.m0.h r9) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r8 = this;
            int r0 = r8.c(r9)
            r1 = 0
            r3 = r0
        L_0x0006:
            r2 = 0
            r4 = 0
        L_0x0008:
            e.j.a.a.w0.v r5 = r8.f9604d
            byte[] r5 = r5.f10906a
            r6 = 2
            r9.a(r5, r1, r6)
            e.j.a.a.w0.v r5 = r8.f9604d
            r5.e(r1)
            e.j.a.a.w0.v r5 = r8.f9604d
            int r5 = r5.A()
            boolean r5 = e.j.a.a.m0.y.h.a(r5)
            if (r5 != 0) goto L_0x0031
            r9.c()
            int r3 = r3 + 1
            int r2 = r3 - r0
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r2 < r4) goto L_0x002d
            return r1
        L_0x002d:
            r9.a(r3)
            goto L_0x0006
        L_0x0031:
            r5 = 1
            int r2 = r2 + r5
            r6 = 4
            if (r2 < r6) goto L_0x003b
            r7 = 188(0xbc, float:2.63E-43)
            if (r4 <= r7) goto L_0x003b
            return r5
        L_0x003b:
            e.j.a.a.w0.v r5 = r8.f9604d
            byte[] r5 = r5.f10906a
            r9.a(r5, r1, r6)
            e.j.a.a.w0.u r5 = r8.f9605e
            r6 = 14
            r5.b(r6)
            e.j.a.a.w0.u r5 = r8.f9605e
            r6 = 13
            int r5 = r5.a(r6)
            r6 = 6
            if (r5 > r6) goto L_0x0055
            return r1
        L_0x0055:
            int r6 = r5 + (-6)
            r9.a(r6)
            int r4 = r4 + r5
            goto L_0x0008
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.m0.y.g.a(e.j.a.a.m0.h):boolean");
    }

    public g(long j, int i2) {
        this.f9606f = j;
        this.f9608h = j;
        this.f9601a = i2;
        this.f9602b = new h(true);
        this.f9603c = new v(2048);
        this.j = -1;
        this.f9609i = -1L;
        this.f9604d = new v(10);
        this.f9605e = new u(this.f9604d.f10906a);
    }

    @Override // e.j.a.a.m0.g
    public void a(i iVar) {
        this.f9607g = iVar;
        this.f9602b.a(iVar, new e0.d(0, 1));
        iVar.a();
    }

    @Override // e.j.a.a.m0.g
    public void a(long j, long j2) {
        this.l = false;
        this.f9602b.a();
        this.f9608h = this.f9606f + j2;
    }

    @Override // e.j.a.a.m0.g
    public int a(h hVar, n nVar) throws IOException, InterruptedException {
        long a2 = hVar.a();
        boolean z = ((this.f9601a & 1) == 0 || a2 == -1) ? false : true;
        if (z) {
            b(hVar);
        }
        int read = hVar.read(this.f9603c.f10906a, 0, 2048);
        boolean z2 = read == -1;
        a(a2, z, z2);
        if (z2) {
            return -1;
        }
        this.f9603c.e(0);
        this.f9603c.d(read);
        if (!this.l) {
            this.f9602b.a(this.f9608h, 4);
            this.l = true;
        }
        this.f9602b.a(this.f9603c);
        return 0;
    }

    public final void a(long j, boolean z, boolean z2) {
        if (!this.m) {
            boolean z3 = z && this.j > 0;
            if (!z3 || this.f9602b.c() != -9223372036854775807L || z2) {
                i iVar = this.f9607g;
                e.a(iVar);
                i iVar2 = iVar;
                if (!z3 || this.f9602b.c() == -9223372036854775807L) {
                    iVar2.a(new o.b(-9223372036854775807L));
                } else {
                    iVar2.a(a(j));
                }
                this.m = true;
            }
        }
    }

    public final o a(long j) {
        return new c(j, this.f9609i, a(this.j, this.f9602b.c()), this.j);
    }

    public static int a(int i2, long j) {
        return (int) (((i2 * 8) * 1000000) / j);
    }
}
