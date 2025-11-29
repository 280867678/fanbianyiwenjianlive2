package com.tencent.liteav.f;

import android.content.Context;
import com.tencent.liteav.c.d;
import com.tencent.liteav.c.g;
import com.tencent.liteav.d.f;
import com.tencent.liteav.k.n;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.List;

/* compiled from: MotionFilterChain.java */
/* loaded from: classes3.dex */
public class e {
    private n c;
    private f d;
    private boolean e;
    private n.l n;
    private n.m o;
    private n.a p;
    private n.d q;
    private n.i r;
    private n.f s;
    private n.k t;
    private n.e u;
    private n.h v;
    private n.g w;
    private n.j x;
    private long f = -1;
    private long g = -1;
    private long h = -1;
    private long i = -1;
    private long j = -1;
    private long k = -1;
    private long l = -1;
    private long m = -1;
    private final int y = 120000;
    private final int z = 230000;
    private final int A = 274000;
    private final int B = 318000;
    private final int C = 362000;
    private final int D = 406000;
    private final int E = 450000;
    private final int F = 494000;
    private final int G = 538000;
    private final int H = 582000;
    private final int I = 560000;
    private final int J = 1120000;
    private final int K = 1000000;
    private final int L = 120000;
    private final int M = 70000;
    private final int N = 300000;
    private final int O = 350000;
    private final int P = 400000;
    private final int Q = 500000;
    private final int R = 600000;
    private final int S = 650000;
    private final int T = 700000;
    private final int U = 800000;
    private final int V = 900000;
    private final int W = 1000000;
    private final int X = 1050000;
    private final int Y = ConstantUtils.VERSION_LOW_ERROR_CODE;
    private final int Z = 1200000;
    private final int aa = 1500000;
    private final int ab = 2500000;
    private final int ac = 120000;
    private final int ad = 240000;
    private final int ae = 360000;
    private final int af = 480000;
    private final int ag = 600000;
    private final int ah = 720000;
    private final int ai = 840000;
    private final int aj = 960000;
    private final int ak = 1080000;
    private final int al = 1200000;
    private final int am = 1320000;
    private final int an = 1440000;
    private final int ao = 1560000;
    private final int ap = 1680000;
    private final int aq = 1800000;
    private final int ar = 100000;
    private final int as = 200000;
    private final int at = 300000;
    private final int au = 400000;
    private final int av = 500000;
    private final int aw = 600000;
    private final int ax = 700000;
    private final int ay = 800000;
    private final int az = 850000;
    private final int aA = 50000;
    private final int aB = 150000;
    private final int aC = 250000;
    private final int aD = 300000;
    private final int aE = 400000;
    private final int aF = 580000;
    private final int aG = 1000000;
    private final int aH = 2000000;

    /* renamed from: b  reason: collision with root package name */
    private d f1103b = d.a();

    /* renamed from: a  reason: collision with root package name */
    private g f1102a = g.a();

    public e(Context context) {
        this.c = new n(context);
    }

    public void a(com.tencent.liteav.d.e eVar) {
        int a2;
        long e = eVar.e();
        this.d = null;
        if (b() && (a2 = a(e)) != -1 && this.d != null && b(e)) {
            a(a2, e);
        }
    }

    public int a(com.tencent.liteav.d.e eVar, int i) {
        if (this.d == null) {
            return i;
        }
        n.b bVar = new n.b();
        bVar.f1247a = i;
        if (eVar.h() == 90 || eVar.h() == 270) {
            bVar.f1248b = eVar.n();
            bVar.c = eVar.m();
        } else {
            bVar.f1248b = eVar.m();
            bVar.c = eVar.n();
        }
        switch (this.d.f999a) {
            case 0:
                this.c.a(0, this.p);
                break;
            case 1:
                this.c.a(1, this.q);
                break;
            case 2:
                this.c.a(2, this.n);
                break;
            case 3:
                this.c.a(3, this.o);
                break;
            case 4:
                this.c.a(4, this.r);
                break;
            case 5:
                this.c.a(5, this.s);
                break;
            case 6:
                this.c.a(6, this.t);
                break;
            case 7:
                this.c.a(7, this.u);
                break;
            case 8:
                this.c.a(8, this.v);
                break;
            case 10:
                this.c.a(10, this.w);
                break;
            case 11:
                this.c.a(11, this.x);
                break;
        }
        return this.c.a(bVar);
    }

    private boolean b() {
        List<f> d = this.f1103b.d();
        return (d == null || d.size() == 0) ? false : true;
    }

    private int a(long j) {
        List<f> d = this.f1103b.d();
        int i = -1;
        if (d == null || d.size() == 0) {
            return -1;
        }
        int size = d.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            f fVar = d.get(size);
            if (j >= fVar.f1000b && j <= fVar.c) {
                i = fVar.f999a;
                this.d = fVar;
                break;
            }
            size--;
        }
        f b2 = this.f1103b.b();
        long j2 = b2.c;
        if (j2 != -1 && j2 != b2.f1000b) {
            return i;
        }
        int i2 = b2.f999a;
        this.d = b2;
        return i2;
    }

    private boolean b(long j) {
        f fVar = this.d;
        long j2 = fVar.f1000b;
        long j3 = fVar.c;
        int i = (j2 > (-1L) ? 1 : (j2 == (-1L) ? 0 : -1));
        boolean z = i != 0 && j3 != -1 && j > j2 && j < j3;
        if (i != 0 && j > j2) {
            z = true;
        }
        if (j3 == -1 || j >= j3) {
            return z;
        }
        return true;
    }

    private void a(int i, long j) {
        switch (i) {
            case 0:
                if (this.p == null) {
                    this.p = new n.a();
                }
                c();
                return;
            case 1:
                j(j);
                return;
            case 2:
                l(j);
                return;
            case 3:
                k(j);
                return;
            case 4:
                i(j);
                return;
            case 5:
                h(j);
                return;
            case 6:
                g(j);
                return;
            case 7:
                f(j);
                return;
            case 8:
                e(j);
                return;
            case 9:
            default:
                return;
            case 10:
                d(j);
                return;
            case 11:
                c(j);
                return;
        }
    }

    private void c(long j) {
        if (this.x == null) {
            this.x = new n.j();
        }
        if (this.m == -1) {
            this.m = j;
        }
        long abs = Math.abs(j - this.m);
        if (abs < 1000000) {
            this.x.f1262a = 0.0f;
        } else if (abs < 2000000) {
            this.x.f1262a = 1.0f;
        } else {
            this.m = -1L;
        }
    }

    private void d(long j) {
        if (this.w == null) {
            this.w = new n.g();
        }
    }

    private void e(long j) {
        if (this.l == -1) {
            this.l = j;
        }
        if (this.v == null) {
            this.v = new n.h();
            this.v.f1259a = 0.0f;
        }
        long abs = Math.abs(j - this.l);
        if (abs < 50000) {
            this.v.f1259a = 0.7f;
        } else if (abs < 150000) {
            this.v.f1259a = 0.5f;
        } else if (abs < 250000) {
            this.v.f1259a = 0.4f;
        } else if (abs < 300000) {
            this.v.f1259a = 1.0f;
        } else if (abs < 400000) {
            this.v.f1259a = 0.3f;
        } else if (abs < 580000) {
            this.v.f1259a = 0.0f;
        } else {
            this.l = -1L;
        }
    }

    private void f(long j) {
        if (this.k == -1) {
            this.k = j;
        }
        if (this.u == null) {
            this.u = new n.e();
            n.e eVar = this.u;
            eVar.f1256b = 0.0f;
            eVar.f1255a = 0.0f;
            eVar.c = 0.0f;
        }
        long abs = Math.abs(j - this.k);
        if (abs < 100000) {
            n.e eVar2 = this.u;
            eVar2.f1256b = 10.0f;
            eVar2.f1255a = 0.01f;
            eVar2.c = 0.0f;
        } else if (abs < 200000) {
            n.e eVar3 = this.u;
            eVar3.f1256b = 20.0f;
            eVar3.f1255a = -0.02f;
            eVar3.c = 0.0f;
        } else if (abs < 300000) {
            n.e eVar4 = this.u;
            eVar4.f1256b = 30.0f;
            eVar4.f1255a = 0.02f;
            eVar4.c = 0.0f;
        } else if (abs < 400000) {
            n.e eVar5 = this.u;
            eVar5.f1256b = 20.0f;
            eVar5.f1255a = -0.03f;
            eVar5.c = 0.0f;
        } else if (abs < 500000) {
            n.e eVar6 = this.u;
            eVar6.f1256b = 10.0f;
            eVar6.f1255a = 0.01f;
            eVar6.c = 0.0f;
        } else if (abs < 600000) {
            n.e eVar7 = this.u;
            eVar7.f1256b = 20.0f;
            eVar7.f1255a = -0.02f;
            eVar7.c = 0.0f;
        } else if (abs < 700000) {
            n.e eVar8 = this.u;
            eVar8.f1256b = 30.0f;
            eVar8.f1255a = -0.03f;
            eVar8.c = 0.0f;
        } else if (abs < 800000) {
            n.e eVar9 = this.u;
            eVar9.f1256b = 20.0f;
            eVar9.f1255a = 0.02f;
            eVar9.c = 0.0f;
        } else if (abs < 850000) {
            n.e eVar10 = this.u;
            eVar10.f1256b = 0.0f;
            eVar10.f1255a = 0.0f;
            eVar10.c = 0.0f;
        } else {
            this.k = -1L;
        }
    }

    private void g(long j) {
        if (this.j == -1) {
            this.j = j;
        }
        if (this.t == null) {
            this.t = new n.k();
            n.k kVar = this.t;
            kVar.f = 1;
            kVar.h = 0.3f;
        }
        n.k kVar2 = this.t;
        kVar2.f1263a = new float[]{0.0f, 0.0f};
        kVar2.f1264b = new float[]{0.0f, 0.1f};
        long abs = Math.abs(j - this.j);
        int i = (abs > 120000L ? 1 : (abs == 120000L ? 0 : -1));
        if (i < 0) {
            n.k kVar3 = this.t;
            kVar3.g = 0;
            kVar3.f1263a = new float[]{0.0f, 0.0f};
            kVar3.f1264b = new float[]{0.0f, 0.0f};
        } else if (i < 0) {
            this.t.g = 1;
        } else if (abs < 240000) {
            this.t.g = 2;
        } else if (abs < 360000) {
            this.t.g = 3;
        } else if (abs < 480000) {
            this.t.g = 4;
        } else if (abs < 600000) {
            this.t.g = 5;
        } else if (abs < 720000) {
            this.t.g = 6;
        } else if (abs < 840000) {
            this.t.g = 7;
        } else if (abs < 960000) {
            this.t.g = 8;
        } else if (abs < 1080000) {
            this.t.g = 9;
        } else if (abs < 1200000) {
            this.t.g = 10;
        } else if (abs < 1320000) {
            this.t.g = 11;
        } else if (abs < 1440000) {
            this.t.g = 12;
        } else if (abs < 1560000) {
            this.t.g = 13;
        } else if (abs < 1680000) {
            this.t.g = 14;
        } else if (abs < 1800000) {
            this.t.g = 15;
        } else {
            this.j = -1L;
        }
    }

    private void h(long j) {
        if (this.s == null) {
            this.s = new n.f();
        }
        n.f fVar = this.s;
        fVar.f1257a = 5;
        fVar.f1258b = 1;
        fVar.c = 0.5f;
    }

    private void i(long j) {
        if (this.i == -1) {
            if (this.e) {
                this.i = this.d.f1000b;
            } else {
                this.i = j;
            }
        }
        if (this.r == null) {
            this.r = new n.i();
        }
        long abs = Math.abs(j - this.i);
        if (abs < 300000) {
            n.i iVar = this.r;
            iVar.f1261b = 0.0f;
            iVar.e = 0.03f;
            iVar.d = 0.003f;
        } else if (abs < 350000) {
            n.i iVar2 = this.r;
            iVar2.f1261b = 0.0f;
            iVar2.e = 0.03f;
            iVar2.d = 0.015f;
        } else if (abs < 400000) {
            n.i iVar3 = this.r;
            iVar3.f1261b = 0.0f;
            iVar3.e = 0.03f;
            iVar3.d = 0.024f;
        } else if (abs < 500000) {
            n.i iVar4 = this.r;
            iVar4.f1261b = 0.0f;
            iVar4.e = 0.03f;
            iVar4.d = 0.015f;
        } else if (abs < 600000) {
            n.i iVar5 = this.r;
            iVar5.f1261b = 0.0f;
            iVar5.e = 0.03f;
            iVar5.d = 0.003f;
        } else if (abs < 650000) {
            n.i iVar6 = this.r;
            iVar6.f1261b = 0.0f;
            iVar6.e = 0.03f;
            iVar6.d = 0.03f;
        } else if (abs < 700000) {
            n.i iVar7 = this.r;
            iVar7.f1261b = 0.0f;
            iVar7.e = 0.03f;
            iVar7.d = 0.015f;
        } else if (abs < 800000) {
            n.i iVar8 = this.r;
            iVar8.f1261b = 0.0f;
            iVar8.e = 0.03f;
            iVar8.d = 0.024f;
        } else if (abs < 900000) {
            this.r.f1261b = 1.0f;
        } else if (abs < 1000000) {
            n.i iVar9 = this.r;
            iVar9.f1261b = 0.0f;
            iVar9.e = 0.03f;
            iVar9.d = 0.015f;
        } else if (abs < 1050000) {
            n.i iVar10 = this.r;
            iVar10.f1261b = 0.0f;
            iVar10.e = 0.03f;
            iVar10.d = 0.024f;
        } else if (abs < 1100000) {
            n.i iVar11 = this.r;
            iVar11.f1261b = 0.0f;
            iVar11.e = 0.03f;
            iVar11.d = 0.015f;
        } else if (abs < 1200000) {
            n.i iVar12 = this.r;
            iVar12.f1261b = 0.0f;
            iVar12.e = 0.03f;
            iVar12.d = 0.009f;
        } else if (abs < 1500000) {
            n.i iVar13 = this.r;
            iVar13.f1261b = 0.0f;
            iVar13.e = 0.03f;
            iVar13.d = 0.003f;
        } else if (abs < 2500000) {
            this.r.f1261b = 1.0f;
        } else {
            this.i = -1L;
        }
    }

    private void j(long j) {
        if (this.h == -1) {
            if (this.e) {
                this.h = this.d.f1000b;
            } else {
                this.h = j;
            }
        }
        if (this.q == null) {
            this.q = new n.d();
            n.d dVar = this.q;
            dVar.e = 8.0f;
            dVar.c = new float[]{0.5f, 0.5f};
            dVar.f1253a = 0.0f;
            dVar.f1254b = 0.2f;
        }
        long abs = Math.abs(j - this.h);
        if (abs < 120000) {
            n.d dVar2 = this.q;
            dVar2.d = 0.0f;
            dVar2.e = 8.0f;
            dVar2.c = new float[]{0.0f, 0.0f};
            dVar2.f1253a = 0.0f;
            dVar2.f1254b = 0.0f;
            dVar2.f = new float[]{0.0f, 0.0f};
            dVar2.g = new float[]{0.0f, 0.0f};
            return;
        }
        int i = 1;
        while (true) {
            if (i > 8) {
                break;
            } else if (abs < (70000 * i) + 120000) {
                n.d dVar3 = this.q;
                dVar3.d = i;
                dVar3.e = 8.0f;
                dVar3.c = new float[]{0.5f, 0.5f};
                dVar3.f1253a = 0.0f;
                dVar3.f1254b = 0.3f;
                if (i >= 3) {
                    dVar3.f = new float[]{-0.1f, 0.0f};
                    dVar3.g = new float[]{0.0f, 0.1f};
                } else {
                    dVar3.f = new float[]{0.0f, 0.0f};
                    dVar3.g = new float[]{0.0f, 0.0f};
                }
            } else {
                i++;
            }
        }
        if (abs <= 680000) {
            return;
        }
        if (abs <= 1080000) {
            n.d dVar4 = this.q;
            dVar4.d = 0.0f;
            dVar4.e = 8.0f;
            dVar4.c = new float[]{0.0f, 0.0f};
            dVar4.f1253a = 0.0f;
            dVar4.f1254b = 0.0f;
            dVar4.f = new float[]{0.0f, 0.0f};
            dVar4.g = new float[]{0.0f, 0.0f};
            return;
        }
        this.h = -1L;
    }

    private void c() {
        if (this.p == null) {
            this.p = new n.a();
        }
    }

    private void k(long j) {
        if (this.g == -1) {
            if (this.e) {
                this.g = this.d.f1000b;
            } else {
                this.g = j;
            }
        }
        if (this.o == null) {
            this.o = new n.m();
        }
        long abs = Math.abs(j - this.g);
        if (abs <= 1000000) {
            this.o.f1265a = 4;
        } else if (abs <= 2000000) {
            this.o.f1265a = 9;
        } else {
            this.g = -1L;
        }
    }

    private void l(long j) {
        if (this.f == -1) {
            if (this.e) {
                this.f = this.d.f1000b;
            } else {
                this.f = j;
            }
        }
        if (this.n == null) {
            this.n = new n.l();
            n.l lVar = this.n;
            lVar.f = 1;
            lVar.h = 0.3f;
        }
        long abs = Math.abs(j - this.f);
        if (abs < 120000) {
            this.n.g = 0;
        } else if (abs < 230000) {
            this.n.g = 1;
        } else if (abs < 274000) {
            this.n.g = 2;
        } else if (abs < 318000) {
            this.n.g = 3;
        } else if (abs < 362000) {
            this.n.g = 4;
        } else if (abs < 406000) {
            this.n.g = 5;
        } else if (abs < 450000) {
            this.n.g = 6;
        } else if (abs < 494000) {
            this.n.g = 7;
        } else if (abs < 538000) {
            this.n.g = 8;
        } else if (abs < 582000) {
            this.n.g = 9;
        } else if (abs < 1120000) {
            this.n.g = 0;
        } else {
            this.f = -1L;
        }
    }

    public void a() {
        n nVar = this.c;
        if (nVar != null) {
            nVar.a();
        }
    }
}
