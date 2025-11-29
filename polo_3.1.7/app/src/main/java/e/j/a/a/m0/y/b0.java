package e.j.a.a.m0.y;

import e.j.a.a.m0.a;
import e.j.a.a.m0.h;
import e.j.a.a.w0.f0;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: TsBinarySearchSeeker.java */
/* loaded from: classes.dex */
public final class b0 extends e.j.a.a.m0.a {
    public b0(f0 f0Var, long j, long j2, int i2) {
        super(new a.b(), new a(i2, f0Var), j, 0L, j + 1, 0L, j2, 188L, 940);
    }

    /* compiled from: TsBinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public static final class a implements a.g {

        /* renamed from: a  reason: collision with root package name */
        public final f0 f9547a;

        /* renamed from: b  reason: collision with root package name */
        public final v f9548b = new v();

        /* renamed from: c  reason: collision with root package name */
        public final int f9549c;

        public a(int i2, f0 f0Var) {
            this.f9549c = i2;
            this.f9547a = f0Var;
        }

        @Override // e.j.a.a.m0.a.g
        public a.f a(h hVar, long j, a.c cVar) throws IOException, InterruptedException {
            long position = hVar.getPosition();
            int min = (int) Math.min(112800L, hVar.a() - position);
            this.f9548b.c(min);
            hVar.a(this.f9548b.f10906a, 0, min);
            return a(this.f9548b, j, position);
        }

        public final a.f a(v vVar, long j, long j2) {
            int a2;
            int a3;
            int d2 = vVar.d();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (vVar.a() >= 188 && (a3 = (a2 = f0.a(vVar.f10906a, vVar.c(), d2)) + 188) <= d2) {
                long a4 = f0.a(vVar, a2, this.f9549c);
                if (a4 != -9223372036854775807L) {
                    long b2 = this.f9547a.b(a4);
                    if (b2 > j) {
                        if (j5 == -9223372036854775807L) {
                            return a.f.a(b2, j2);
                        }
                        return a.f.a(j2 + j4);
                    } else if (100000 + b2 > j) {
                        return a.f.a(j2 + a2);
                    } else {
                        j4 = a2;
                        j5 = b2;
                    }
                }
                vVar.e(a3);
                j3 = a3;
            }
            if (j5 != -9223372036854775807L) {
                return a.f.b(j5, j2 + j3);
            }
            return a.f.f9194d;
        }

        @Override // e.j.a.a.m0.a.g
        public void a() {
            this.f9548b.a(i0.f10865f);
        }
    }
}
