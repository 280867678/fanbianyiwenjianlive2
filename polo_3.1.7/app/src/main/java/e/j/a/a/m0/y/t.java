package e.j.a.a.m0.y;

import com.google.android.exoplayer2.ParserException;
import e.j.a.a.m0.i;
import e.j.a.a.m0.y.e0;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.u;
import e.j.a.a.w0.v;

/* compiled from: PesReader.java */
/* loaded from: classes.dex */
public final class t implements e0 {

    /* renamed from: a  reason: collision with root package name */
    public final l f9726a;

    /* renamed from: b  reason: collision with root package name */
    public final u f9727b = new u(new byte[10]);

    /* renamed from: c  reason: collision with root package name */
    public int f9728c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f9729d;

    /* renamed from: e  reason: collision with root package name */
    public f0 f9730e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f9731f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f9732g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f9733h;

    /* renamed from: i  reason: collision with root package name */
    public int f9734i;
    public int j;
    public boolean k;
    public long l;

    public t(l lVar) {
        this.f9726a = lVar;
    }

    @Override // e.j.a.a.m0.y.e0
    public void a(f0 f0Var, i iVar, e0.d dVar) {
        this.f9730e = f0Var;
        this.f9726a.a(iVar, dVar);
    }

    public final boolean b() {
        this.f9727b.b(0);
        int a2 = this.f9727b.a(24);
        if (a2 != 1) {
            o.d("PesReader", "Unexpected start code prefix: " + a2);
            this.j = -1;
            return false;
        }
        this.f9727b.c(8);
        int a3 = this.f9727b.a(16);
        this.f9727b.c(5);
        this.k = this.f9727b.f();
        this.f9727b.c(2);
        this.f9731f = this.f9727b.f();
        this.f9732g = this.f9727b.f();
        this.f9727b.c(6);
        this.f9734i = this.f9727b.a(8);
        if (a3 == 0) {
            this.j = -1;
        } else {
            this.j = ((a3 + 6) - 9) - this.f9734i;
        }
        return true;
    }

    public final void c() {
        this.f9727b.b(0);
        this.l = -9223372036854775807L;
        if (this.f9731f) {
            this.f9727b.c(4);
            this.f9727b.c(1);
            this.f9727b.c(1);
            long a2 = (this.f9727b.a(3) << 30) | (this.f9727b.a(15) << 15) | this.f9727b.a(15);
            this.f9727b.c(1);
            if (!this.f9733h && this.f9732g) {
                this.f9727b.c(4);
                this.f9727b.c(1);
                this.f9727b.c(1);
                this.f9727b.c(1);
                this.f9730e.b((this.f9727b.a(3) << 30) | (this.f9727b.a(15) << 15) | this.f9727b.a(15));
                this.f9733h = true;
            }
            this.l = this.f9730e.b(a2);
        }
    }

    @Override // e.j.a.a.m0.y.e0
    public final void a() {
        this.f9728c = 0;
        this.f9729d = 0;
        this.f9733h = false;
        this.f9726a.a();
    }

    @Override // e.j.a.a.m0.y.e0
    public final void a(v vVar, int i2) throws ParserException {
        if ((i2 & 1) != 0) {
            int i3 = this.f9728c;
            if (!(i3 == 0 || i3 == 1)) {
                if (i3 == 2) {
                    o.d("PesReader", "Unexpected start indicator reading extended header");
                } else if (i3 == 3) {
                    if (this.j != -1) {
                        o.d("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    this.f9726a.b();
                } else {
                    throw new IllegalStateException();
                }
            }
            a(1);
        }
        while (vVar.a() > 0) {
            int i4 = this.f9728c;
            if (i4 != 0) {
                int i5 = 0;
                if (i4 != 1) {
                    if (i4 == 2) {
                        if (a(vVar, this.f9727b.f10902a, Math.min(10, this.f9734i)) && a(vVar, (byte[]) null, this.f9734i)) {
                            c();
                            if (this.k) {
                                i5 = 4;
                            }
                            i2 |= i5;
                            this.f9726a.a(this.l, i2);
                            a(3);
                        }
                    } else if (i4 == 3) {
                        int a2 = vVar.a();
                        int i6 = this.j;
                        if (i6 != -1) {
                            i5 = a2 - i6;
                        }
                        if (i5 > 0) {
                            a2 -= i5;
                            vVar.d(vVar.c() + a2);
                        }
                        this.f9726a.a(vVar);
                        int i7 = this.j;
                        if (i7 != -1) {
                            this.j = i7 - a2;
                            if (this.j == 0) {
                                this.f9726a.b();
                                a(1);
                            }
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else if (a(vVar, this.f9727b.f10902a, 9)) {
                    if (b()) {
                        i5 = 2;
                    }
                    a(i5);
                }
            } else {
                vVar.f(vVar.a());
            }
        }
    }

    public final void a(int i2) {
        this.f9728c = i2;
        this.f9729d = 0;
    }

    public final boolean a(v vVar, byte[] bArr, int i2) {
        int min = Math.min(vVar.a(), i2 - this.f9729d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            vVar.f(min);
        } else {
            vVar.a(bArr, this.f9729d, min);
        }
        this.f9729d += min;
        return this.f9729d == i2;
    }
}
