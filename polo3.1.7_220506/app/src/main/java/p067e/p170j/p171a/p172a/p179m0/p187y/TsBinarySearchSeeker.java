package p067e.p170j.p171a.p172a.p179m0.p187y;

import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.BinarySearchSeeker;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.m0.y.b0 */
/* loaded from: classes.dex */
public final class TsBinarySearchSeeker extends BinarySearchSeeker {
    public TsBinarySearchSeeker(TimestampAdjuster f0Var, long j, long j2, int i) {
        super(new BinarySearchSeeker.C4403b(), new C4455a(i, f0Var), j, 0L, j + 1, 0L, j2, 188L, 940);
    }

    /* compiled from: TsBinarySearchSeeker.java */
    /* renamed from: e.j.a.a.m0.y.b0$a */
    /* loaded from: classes.dex */
    public static final class C4455a implements BinarySearchSeeker.AbstractC4408g {

        /* renamed from: a */
        public final TimestampAdjuster f14474a;

        /* renamed from: b */
        public final ParsableByteArray f14475b = new ParsableByteArray();

        /* renamed from: c */
        public final int f14476c;

        public C4455a(int i, TimestampAdjuster f0Var) {
            this.f14476c = i;
            this.f14474a = f0Var;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.BinarySearchSeeker.AbstractC4408g
        /* renamed from: a */
        public BinarySearchSeeker.C4407f mo7835a(ExtractorInput hVar, long j, BinarySearchSeeker.C4404c cVar) throws IOException, InterruptedException {
            long position = hVar.getPosition();
            int min = (int) Math.min(112800L, hVar.mo8298a() - position);
            this.f14475b.m6119c(min);
            hVar.mo8295a(this.f14475b.f16474a, 0, min);
            return m7976a(this.f14475b, j, position);
        }

        /* renamed from: a */
        public final BinarySearchSeeker.C4407f m7976a(ParsableByteArray vVar, long j, long j2) {
            int a;
            int a2;
            int d = vVar.m6118d();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (vVar.m6129a() >= 188 && (a2 = (a = TsUtil.m7931a(vVar.f16474a, vVar.m6120c(), d)) + 188) <= d) {
                long a3 = TsUtil.m7933a(vVar, a, this.f14476c);
                if (a3 != -9223372036854775807L) {
                    long b = this.f14474a.m6322b(a3);
                    if (b > j) {
                        if (j5 == -9223372036854775807L) {
                            return BinarySearchSeeker.C4407f.m8314a(b, j2);
                        }
                        return BinarySearchSeeker.C4407f.m8315a(j2 + j4);
                    } else if (100000 + b > j) {
                        return BinarySearchSeeker.C4407f.m8315a(j2 + a);
                    } else {
                        j4 = a;
                        j5 = b;
                    }
                }
                vVar.m6115e(a2);
                j3 = a2;
            }
            if (j5 != -9223372036854775807L) {
                return BinarySearchSeeker.C4407f.m8312b(j5, j2 + j3);
            }
            return BinarySearchSeeker.C4407f.f13822d;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.BinarySearchSeeker.AbstractC4408g
        /* renamed from: a */
        public void mo7836a() {
            this.f14475b.m6125a(C4643i0.f16428f);
        }
    }
}
