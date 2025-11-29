package e.j.a.a.m0.y;

import com.flurry.android.Constants;
import e.j.a.a.m0.a;
import e.j.a.a.m0.h;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: PsBinarySearchSeeker.java */
/* loaded from: classes.dex */
public final class u extends e.j.a.a.m0.a {

    /* compiled from: PsBinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public static final class b implements a.g {

        /* renamed from: a  reason: collision with root package name */
        public final f0 f9735a;

        /* renamed from: b  reason: collision with root package name */
        public final v f9736b;

        @Override // e.j.a.a.m0.a.g
        public a.f a(h hVar, long j, a.c cVar) throws IOException, InterruptedException {
            long position = hVar.getPosition();
            int min = (int) Math.min(20000L, hVar.a() - position);
            this.f9736b.c(min);
            hVar.a(this.f9736b.f10906a, 0, min);
            return a(this.f9736b, j, position);
        }

        public b(f0 f0Var) {
            this.f9735a = f0Var;
            this.f9736b = new v();
        }

        @Override // e.j.a.a.m0.a.g
        public void a() {
            this.f9736b.a(i0.f10865f);
        }

        public final a.f a(v vVar, long j, long j2) {
            int i2 = -1;
            long j3 = -9223372036854775807L;
            int i3 = -1;
            while (vVar.a() >= 4) {
                if (u.b(vVar.f10906a, vVar.c()) != 442) {
                    vVar.f(1);
                } else {
                    vVar.f(4);
                    long c2 = v.c(vVar);
                    if (c2 != -9223372036854775807L) {
                        long b2 = this.f9735a.b(c2);
                        if (b2 > j) {
                            if (j3 == -9223372036854775807L) {
                                return a.f.a(b2, j2);
                            }
                            return a.f.a(j2 + i3);
                        } else if (100000 + b2 > j) {
                            return a.f.a(j2 + vVar.c());
                        } else {
                            i3 = vVar.c();
                            j3 = b2;
                        }
                    }
                    a(vVar);
                    i2 = vVar.c();
                }
            }
            if (j3 != -9223372036854775807L) {
                return a.f.b(j3, j2 + i2);
            }
            return a.f.f9194d;
        }

        public static void a(v vVar) {
            int b2;
            int d2 = vVar.d();
            if (vVar.a() < 10) {
                vVar.e(d2);
                return;
            }
            vVar.f(9);
            int u = vVar.u() & 7;
            if (vVar.a() < u) {
                vVar.e(d2);
                return;
            }
            vVar.f(u);
            if (vVar.a() < 4) {
                vVar.e(d2);
                return;
            }
            if (u.b(vVar.f10906a, vVar.c()) == 443) {
                vVar.f(4);
                int A = vVar.A();
                if (vVar.a() < A) {
                    vVar.e(d2);
                    return;
                }
                vVar.f(A);
            }
            while (vVar.a() >= 4 && (b2 = u.b(vVar.f10906a, vVar.c())) != 442 && b2 != 441 && (b2 >>> 8) == 1) {
                vVar.f(4);
                if (vVar.a() < 2) {
                    vVar.e(d2);
                    return;
                }
                vVar.e(Math.min(vVar.d(), vVar.c() + vVar.A()));
            }
        }
    }

    public u(f0 f0Var, long j, long j2) {
        super(new a.b(), new b(f0Var), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    public static int b(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & Constants.UNKNOWN) | ((bArr[i2] & Constants.UNKNOWN) << 24) | ((bArr[i2 + 1] & Constants.UNKNOWN) << 16) | ((bArr[i2 + 2] & Constants.UNKNOWN) << 8);
    }
}
