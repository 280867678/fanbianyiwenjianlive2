package e.j.a.a.m0.y;

import android.util.Pair;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.f;
import e.j.a.a.m0.i;
import e.j.a.a.m0.q;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.u;
import e.j.a.a.w0.v;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: AdtsReader.java */
/* loaded from: classes.dex */
public final class h implements l {
    public static final byte[] v = {73, 68, 51};

    /* renamed from: a  reason: collision with root package name */
    public final boolean f9612a;

    /* renamed from: b  reason: collision with root package name */
    public final u f9613b;

    /* renamed from: c  reason: collision with root package name */
    public final v f9614c;

    /* renamed from: d  reason: collision with root package name */
    public final String f9615d;

    /* renamed from: e  reason: collision with root package name */
    public String f9616e;

    /* renamed from: f  reason: collision with root package name */
    public q f9617f;

    /* renamed from: g  reason: collision with root package name */
    public q f9618g;

    /* renamed from: h  reason: collision with root package name */
    public int f9619h;

    /* renamed from: i  reason: collision with root package name */
    public int f9620i;
    public int j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public long q;
    public int r;
    public long s;
    public q t;
    public long u;

    public h(boolean z) {
        this(z, null);
    }

    public static boolean a(int i2) {
        return (i2 & 65526) == 65520;
    }

    @Override // e.j.a.a.m0.y.l
    public void a() {
        f();
    }

    @Override // e.j.a.a.m0.y.l
    public void b() {
    }

    public final void b(v vVar) {
        if (vVar.a() != 0) {
            this.f9613b.f10902a[0] = vVar.f10906a[vVar.c()];
            this.f9613b.b(2);
            int a2 = this.f9613b.a(4);
            int i2 = this.n;
            if (i2 == -1 || a2 == i2) {
                if (!this.l) {
                    this.l = true;
                    this.m = this.o;
                    this.n = a2;
                }
                i();
                return;
            }
            f();
        }
    }

    public long c() {
        return this.q;
    }

    public final void d() throws ParserException {
        this.f9613b.b(0);
        if (!this.p) {
            int a2 = this.f9613b.a(2) + 1;
            if (a2 != 2) {
                o.d("AdtsReader", "Detected audio object type: " + a2 + ", but assuming AAC LC.");
                a2 = 2;
            }
            this.f9613b.c(5);
            byte[] a3 = e.j.a.a.w0.h.a(a2, this.n, this.f9613b.a(3));
            Pair<Integer, Integer> a4 = e.j.a.a.w0.h.a(a3);
            Format a5 = Format.a(this.f9616e, "audio/mp4a-latm", (String) null, -1, -1, ((Integer) a4.second).intValue(), ((Integer) a4.first).intValue(), Collections.singletonList(a3), (DrmInitData) null, 0, this.f9615d);
            this.q = 1024000000 / a5.v;
            this.f9617f.a(a5);
            this.p = true;
        } else {
            this.f9613b.c(10);
        }
        this.f9613b.c(4);
        int a6 = (this.f9613b.a(13) - 2) - 5;
        if (this.k) {
            a6 -= 2;
        }
        a(this.f9617f, this.q, 0, a6);
    }

    public final void e() {
        this.f9618g.a(this.f9614c, 10);
        this.f9614c.e(6);
        a(this.f9618g, 0L, 10, this.f9614c.t() + 10);
    }

    public final void f() {
        this.l = false;
        h();
    }

    public final void g() {
        this.f9619h = 1;
        this.f9620i = 0;
    }

    public final void h() {
        this.f9619h = 0;
        this.f9620i = 0;
        this.j = 256;
    }

    public final void i() {
        this.f9619h = 3;
        this.f9620i = 0;
    }

    public final void j() {
        this.f9619h = 2;
        this.f9620i = v.length;
        this.r = 0;
        this.f9614c.e(0);
    }

    public h(boolean z, String str) {
        this.f9613b = new u(new byte[7]);
        this.f9614c = new v(Arrays.copyOf(v, 10));
        h();
        this.m = -1;
        this.n = -1;
        this.q = -9223372036854775807L;
        this.f9612a = z;
        this.f9615d = str;
    }

    @Override // e.j.a.a.m0.y.l
    public void a(i iVar, e0.d dVar) {
        dVar.a();
        this.f9616e = dVar.b();
        this.f9617f = iVar.a(dVar.c(), 1);
        if (this.f9612a) {
            dVar.a();
            this.f9618g = iVar.a(dVar.c(), 4);
            this.f9618g.a(Format.a(dVar.b(), "application/id3", (String) null, -1, (DrmInitData) null));
            return;
        }
        this.f9618g = new f();
    }

    public final void c(v vVar) {
        byte[] bArr = vVar.f10906a;
        int c2 = vVar.c();
        int d2 = vVar.d();
        while (c2 < d2) {
            c2++;
            int i2 = bArr[c2] & Constants.UNKNOWN;
            if (this.j != 512 || !a((byte) -1, (byte) i2) || (!this.l && !a(vVar, c2 - 2))) {
                int i3 = this.j;
                int i4 = i2 | i3;
                if (i4 == 329) {
                    this.j = 768;
                } else if (i4 == 511) {
                    this.j = 512;
                } else if (i4 == 836) {
                    this.j = 1024;
                } else if (i4 == 1075) {
                    j();
                    vVar.e(c2);
                    return;
                } else if (i3 != 256) {
                    this.j = 256;
                    c2--;
                }
            } else {
                this.o = (i2 & 8) >> 3;
                boolean z = true;
                if ((i2 & 1) != 0) {
                    z = false;
                }
                this.k = z;
                if (!this.l) {
                    g();
                } else {
                    i();
                }
                vVar.e(c2);
                return;
            }
        }
        vVar.e(c2);
    }

    @Override // e.j.a.a.m0.y.l
    public void a(long j, int i2) {
        this.s = j;
    }

    @Override // e.j.a.a.m0.y.l
    public void a(v vVar) throws ParserException {
        while (vVar.a() > 0) {
            int i2 = this.f9619h;
            if (i2 == 0) {
                c(vVar);
            } else if (i2 == 1) {
                b(vVar);
            } else if (i2 != 2) {
                if (i2 == 3) {
                    if (a(vVar, this.f9613b.f10902a, this.k ? 7 : 5)) {
                        d();
                    }
                } else if (i2 == 4) {
                    d(vVar);
                } else {
                    throw new IllegalStateException();
                }
            } else if (a(vVar, this.f9614c.f10906a, 10)) {
                e();
            }
        }
    }

    public final boolean b(v vVar, byte[] bArr, int i2) {
        if (vVar.a() < i2) {
            return false;
        }
        vVar.a(bArr, 0, i2);
        return true;
    }

    public final boolean a(v vVar, byte[] bArr, int i2) {
        int min = Math.min(vVar.a(), i2 - this.f9620i);
        vVar.a(bArr, this.f9620i, min);
        this.f9620i += min;
        return this.f9620i == i2;
    }

    public final void d(v vVar) {
        int min = Math.min(vVar.a(), this.r - this.f9620i);
        this.t.a(vVar, min);
        this.f9620i += min;
        int i2 = this.f9620i;
        int i3 = this.r;
        if (i2 == i3) {
            this.t.a(this.s, 1, i3, 0, null);
            this.s += this.u;
            h();
        }
    }

    public final void a(q qVar, long j, int i2, int i3) {
        this.f9619h = 4;
        this.f9620i = i2;
        this.t = qVar;
        this.u = j;
        this.r = i3;
    }

    public final boolean a(v vVar, int i2) {
        vVar.e(i2 + 1);
        if (!b(vVar, this.f9613b.f10902a, 1)) {
            return false;
        }
        this.f9613b.b(4);
        int a2 = this.f9613b.a(1);
        int i3 = this.m;
        if (i3 != -1 && a2 != i3) {
            return false;
        }
        if (this.n != -1) {
            if (!b(vVar, this.f9613b.f10902a, 1)) {
                return true;
            }
            this.f9613b.b(2);
            if (this.f9613b.a(4) != this.n) {
                return false;
            }
            vVar.e(i2 + 2);
        }
        if (!b(vVar, this.f9613b.f10902a, 4)) {
            return true;
        }
        this.f9613b.b(14);
        int a3 = this.f9613b.a(13);
        if (a3 <= 6) {
            return false;
        }
        int i4 = i2 + a3;
        int i5 = i4 + 1;
        if (i5 >= vVar.d()) {
            return true;
        }
        byte[] bArr = vVar.f10906a;
        return a(bArr[i4], bArr[i5]) && (this.m == -1 || ((vVar.f10906a[i5] & 8) >> 3) == a2);
    }

    public final boolean a(byte b2, byte b3) {
        return a(((b2 & Constants.UNKNOWN) << 8) | (b3 & Constants.UNKNOWN));
    }
}
