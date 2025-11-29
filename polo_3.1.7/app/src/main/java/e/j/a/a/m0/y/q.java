package e.j.a.a.m0.y;

import android.support.annotation.Nullable;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.tencent.smtt.sdk.TbsListener;
import e.j.a.a.m0.i;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.h;
import e.j.a.a.w0.u;
import e.j.a.a.w0.v;
import java.util.Collections;

/* compiled from: LatmReader.java */
/* loaded from: classes.dex */
public final class q implements l {

    /* renamed from: a  reason: collision with root package name */
    public final String f9703a;

    /* renamed from: b  reason: collision with root package name */
    public final v f9704b = new v(1024);

    /* renamed from: c  reason: collision with root package name */
    public final u f9705c = new u(this.f9704b.f10906a);

    /* renamed from: d  reason: collision with root package name */
    public e.j.a.a.m0.q f9706d;

    /* renamed from: e  reason: collision with root package name */
    public Format f9707e;

    /* renamed from: f  reason: collision with root package name */
    public String f9708f;

    /* renamed from: g  reason: collision with root package name */
    public int f9709g;

    /* renamed from: h  reason: collision with root package name */
    public int f9710h;

    /* renamed from: i  reason: collision with root package name */
    public int f9711i;
    public int j;
    public long k;
    public boolean l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public long q;
    public int r;
    public long s;
    public int t;

    public q(@Nullable String str) {
        this.f9703a = str;
    }

    public static long f(u uVar) {
        return uVar.a((uVar.a(2) + 1) * 8);
    }

    @Override // e.j.a.a.m0.y.l
    public void a() {
        this.f9709g = 0;
        this.l = false;
    }

    public final int b(u uVar) throws ParserException {
        int b2 = uVar.b();
        Pair<Integer, Integer> a2 = h.a(uVar, true);
        this.r = ((Integer) a2.first).intValue();
        this.t = ((Integer) a2.second).intValue();
        return b2 - uVar.b();
    }

    @Override // e.j.a.a.m0.y.l
    public void b() {
    }

    public final void c(u uVar) {
        this.o = uVar.a(3);
        int i2 = this.o;
        if (i2 == 0) {
            uVar.c(8);
        } else if (i2 == 1) {
            uVar.c(9);
        } else if (i2 == 3 || i2 == 4 || i2 == 5) {
            uVar.c(6);
        } else if (i2 == 6 || i2 == 7) {
            uVar.c(1);
        } else {
            throw new IllegalStateException();
        }
    }

    public final int d(u uVar) throws ParserException {
        int a2;
        if (this.o == 0) {
            int i2 = 0;
            do {
                a2 = uVar.a(8);
                i2 += a2;
            } while (a2 == 255);
            return i2;
        }
        throw new ParserException();
    }

    public final void e(u uVar) throws ParserException {
        boolean f2;
        int a2 = uVar.a(1);
        this.m = a2 == 1 ? uVar.a(1) : 0;
        if (this.m == 0) {
            if (a2 == 1) {
                f(uVar);
            }
            if (uVar.f()) {
                this.n = uVar.a(6);
                int a3 = uVar.a(4);
                int a4 = uVar.a(3);
                if (a3 == 0 && a4 == 0) {
                    if (a2 == 0) {
                        int e2 = uVar.e();
                        int b2 = b(uVar);
                        uVar.b(e2);
                        byte[] bArr = new byte[(b2 + 7) / 8];
                        uVar.a(bArr, 0, b2);
                        Format a5 = Format.a(this.f9708f, "audio/mp4a-latm", (String) null, -1, -1, this.t, this.r, Collections.singletonList(bArr), (DrmInitData) null, 0, this.f9703a);
                        if (!a5.equals(this.f9707e)) {
                            this.f9707e = a5;
                            this.s = 1024000000 / a5.v;
                            this.f9706d.a(a5);
                        }
                    } else {
                        uVar.c(((int) f(uVar)) - b(uVar));
                    }
                    c(uVar);
                    this.p = uVar.f();
                    this.q = 0L;
                    if (this.p) {
                        if (a2 == 1) {
                            this.q = f(uVar);
                        } else {
                            do {
                                f2 = uVar.f();
                                this.q = (this.q << 8) + uVar.a(8);
                            } while (f2);
                        }
                    }
                    if (uVar.f()) {
                        uVar.c(8);
                        return;
                    }
                    return;
                }
                throw new ParserException();
            }
            throw new ParserException();
        }
        throw new ParserException();
    }

    @Override // e.j.a.a.m0.y.l
    public void a(i iVar, e0.d dVar) {
        dVar.a();
        this.f9706d = iVar.a(dVar.c(), 1);
        this.f9708f = dVar.b();
    }

    @Override // e.j.a.a.m0.y.l
    public void a(long j, int i2) {
        this.k = j;
    }

    @Override // e.j.a.a.m0.y.l
    public void a(v vVar) throws ParserException {
        while (vVar.a() > 0) {
            int i2 = this.f9709g;
            if (i2 != 0) {
                if (i2 == 1) {
                    int u = vVar.u();
                    if ((u & TbsListener.ErrorCode.EXCEED_INCR_UPDATE) == 224) {
                        this.j = u;
                        this.f9709g = 2;
                    } else if (u != 86) {
                        this.f9709g = 0;
                    }
                } else if (i2 == 2) {
                    this.f9711i = ((this.j & (-225)) << 8) | vVar.u();
                    int i3 = this.f9711i;
                    if (i3 > this.f9704b.f10906a.length) {
                        a(i3);
                    }
                    this.f9710h = 0;
                    this.f9709g = 3;
                } else if (i2 == 3) {
                    int min = Math.min(vVar.a(), this.f9711i - this.f9710h);
                    vVar.a(this.f9705c.f10902a, this.f9710h, min);
                    this.f9710h += min;
                    if (this.f9710h == this.f9711i) {
                        this.f9705c.b(0);
                        a(this.f9705c);
                        this.f9709g = 0;
                    }
                } else {
                    throw new IllegalStateException();
                }
            } else if (vVar.u() == 86) {
                this.f9709g = 1;
            }
        }
    }

    public final void a(u uVar) throws ParserException {
        if (!uVar.f()) {
            this.l = true;
            e(uVar);
        } else if (!this.l) {
            return;
        }
        if (this.m != 0) {
            throw new ParserException();
        } else if (this.n == 0) {
            a(uVar, d(uVar));
            if (this.p) {
                uVar.c((int) this.q);
            }
        } else {
            throw new ParserException();
        }
    }

    public final void a(u uVar, int i2) {
        int e2 = uVar.e();
        if ((e2 & 7) == 0) {
            this.f9704b.e(e2 >> 3);
        } else {
            uVar.a(this.f9704b.f10906a, 0, i2 * 8);
            this.f9704b.e(0);
        }
        this.f9706d.a(this.f9704b, i2);
        this.f9706d.a(this.k, 1, i2, 0, null);
        this.k += this.s;
    }

    public final void a(int i2) {
        this.f9704b.c(i2);
        this.f9705c.a(this.f9704b.f10906a);
    }
}
