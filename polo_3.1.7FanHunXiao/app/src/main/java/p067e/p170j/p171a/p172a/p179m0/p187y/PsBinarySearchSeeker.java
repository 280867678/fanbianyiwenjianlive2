package p067e.p170j.p171a.p172a.p179m0.p187y;

import com.flurry.android.Constants;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.BinarySearchSeeker;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.m0.y.u */
/* loaded from: classes.dex */
public final class PsBinarySearchSeeker extends BinarySearchSeeker {

    /* compiled from: PsBinarySearchSeeker.java */
    /* renamed from: e.j.a.a.m0.y.u$b */
    /* loaded from: classes.dex */
    public static final class C4470b implements BinarySearchSeeker.AbstractC4408g {

        /* renamed from: a */
        public final TimestampAdjuster f14753a;

        /* renamed from: b */
        public final ParsableByteArray f14754b;

        @Override // p067e.p170j.p171a.p172a.p179m0.BinarySearchSeeker.AbstractC4408g
        /* renamed from: a */
        public BinarySearchSeeker.C4407f mo7835a(ExtractorInput hVar, long j, BinarySearchSeeker.C4404c cVar) throws IOException, InterruptedException {
            long position = hVar.getPosition();
            int min = (int) Math.min(20000L, hVar.mo8298a() - position);
            this.f14754b.m6119c(min);
            hVar.mo8295a(this.f14754b.f16474a, 0, min);
            return m7833a(this.f14754b, j, position);
        }

        public C4470b(TimestampAdjuster f0Var) {
            this.f14753a = f0Var;
            this.f14754b = new ParsableByteArray();
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.BinarySearchSeeker.AbstractC4408g
        /* renamed from: a */
        public void mo7836a() {
            this.f14754b.m6125a(C4643i0.f16428f);
        }

        /* renamed from: a */
        public final BinarySearchSeeker.C4407f m7833a(ParsableByteArray vVar, long j, long j2) {
            int i = -1;
            long j3 = -9223372036854775807L;
            int i2 = -1;
            while (vVar.m6129a() >= 4) {
                if (PsBinarySearchSeeker.m7837b(vVar.f16474a, vVar.m6120c()) != 442) {
                    vVar.m6113f(1);
                } else {
                    vVar.m6113f(4);
                    long c = PsDurationReader.m7820c(vVar);
                    if (c != -9223372036854775807L) {
                        long b = this.f14753a.m6322b(c);
                        if (b > j) {
                            if (j3 == -9223372036854775807L) {
                                return BinarySearchSeeker.C4407f.m8314a(b, j2);
                            }
                            return BinarySearchSeeker.C4407f.m8315a(j2 + i2);
                        } else if (100000 + b > j) {
                            return BinarySearchSeeker.C4407f.m8315a(j2 + vVar.m6120c());
                        } else {
                            i2 = vVar.m6120c();
                            j3 = b;
                        }
                    }
                    m7834a(vVar);
                    i = vVar.m6120c();
                }
            }
            if (j3 != -9223372036854775807L) {
                return BinarySearchSeeker.C4407f.m8312b(j3, j2 + i);
            }
            return BinarySearchSeeker.C4407f.f13822d;
        }

        /* renamed from: a */
        public static void m7834a(ParsableByteArray vVar) {
            int b;
            int d = vVar.m6118d();
            if (vVar.m6129a() < 10) {
                vVar.m6115e(d);
                return;
            }
            vVar.m6113f(9);
            int u = vVar.m6098u() & 7;
            if (vVar.m6129a() < u) {
                vVar.m6115e(d);
                return;
            }
            vVar.m6113f(u);
            if (vVar.m6129a() < 4) {
                vVar.m6115e(d);
                return;
            }
            if (PsBinarySearchSeeker.m7837b(vVar.f16474a, vVar.m6120c()) == 443) {
                vVar.m6113f(4);
                int A = vVar.m6132A();
                if (vVar.m6129a() < A) {
                    vVar.m6115e(d);
                    return;
                }
                vVar.m6113f(A);
            }
            while (vVar.m6129a() >= 4 && (b = PsBinarySearchSeeker.m7837b(vVar.f16474a, vVar.m6120c())) != 442 && b != 441 && (b >>> 8) == 1) {
                vVar.m6113f(4);
                if (vVar.m6129a() < 2) {
                    vVar.m6115e(d);
                    return;
                }
                vVar.m6115e(Math.min(vVar.m6118d(), vVar.m6120c() + vVar.m6132A()));
            }
        }
    }

    public PsBinarySearchSeeker(TimestampAdjuster f0Var, long j, long j2) {
        super(new BinarySearchSeeker.C4403b(), new C4470b(f0Var), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    /* renamed from: b */
    public static int m7837b(byte[] bArr, int i) {
        return (bArr[i + 3] & Constants.UNKNOWN) | ((bArr[i] & Constants.UNKNOWN) << 24) | ((bArr[i + 1] & Constants.UNKNOWN) << 16) | ((bArr[i + 2] & Constants.UNKNOWN) << 8);
    }
}
