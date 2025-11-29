package tencent.p432n5;

import tencent.p120d5.BinarySearchSeeker;
import tencent.p120d5.ExtractorInput;
import tencent.p676v1.C5708a;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.n5.f0 */
/* loaded from: classes.dex */
public final class TsBinarySearchSeeker extends BinarySearchSeeker {

    /* compiled from: TsBinarySearchSeeker.java */
    /* renamed from: tencent.n5.f0$a */
    /* loaded from: classes.dex */
    public static final class C3394a implements BinarySearchSeeker.AbstractC1486f {

        /* renamed from: a */
        public final TimestampAdjuster f14340a;

        /* renamed from: b */
        public final ParsableByteArray f14341b = new ParsableByteArray();

        /* renamed from: c */
        public final int f14342c;

        /* renamed from: d */
        public final int f14343d;

        public C3394a(int i, TimestampAdjuster l0Var, int i2) {
            this.f14342c = i;
            this.f14340a = l0Var;
            this.f14343d = i2;
        }

        @Override // tencent.p120d5.BinarySearchSeeker.AbstractC1486f
        /* renamed from: a */
        public void mo6829a() {
            this.f14341b.m735B(C6958m0.f26350f);
        }

        @Override // tencent.p120d5.BinarySearchSeeker.AbstractC1486f
        /* renamed from: b */
        public BinarySearchSeeker.C1485e mo6828b(ExtractorInput hVar, long j) {
            long t = hVar.mo8333t();
            int min = (int) Math.min(this.f14343d, hVar.mo8343b() - t);
            this.f14341b.m736A(min);
            hVar.mo8335r(this.f14341b.f26283a, 0, min);
            ParsableByteArray b0Var = this.f14341b;
            int i = b0Var.f26285c;
            long j2 = -1;
            long j3 = -1;
            long j4 = -9223372036854775807L;
            while (b0Var.m730a() >= 188) {
                byte[] bArr = b0Var.f26283a;
                int i2 = b0Var.f26284b;
                while (i2 < i && bArr[i2] != 71) {
                    i2++;
                }
                int i3 = i2 + 188;
                if (i3 > i) {
                    break;
                }
                long t0 = C5708a.m2868t0(b0Var, i2, this.f14342c);
                if (t0 != -9223372036854775807L) {
                    long b = this.f14340a.m657b(t0);
                    if (b > j) {
                        if (j4 == -9223372036854775807L) {
                            return BinarySearchSeeker.C1485e.m9239a(b, t);
                        }
                        return BinarySearchSeeker.C1485e.m9238b(t + j3);
                    } else if (100000 + b > j) {
                        return BinarySearchSeeker.C1485e.m9238b(t + i2);
                    } else {
                        j3 = i2;
                        j4 = b;
                    }
                }
                b0Var.m732E(i3);
                j2 = i3;
            }
            if (j4 != -9223372036854775807L) {
                return BinarySearchSeeker.C1485e.m9237c(j4, t + j2);
            }
            return BinarySearchSeeker.C1485e.f7237d;
        }
    }

    public TsBinarySearchSeeker(TimestampAdjuster l0Var, long j, long j2, int i, int i2) {
        super(new BinarySearchSeeker.C1482b(), new C3394a(i, l0Var, i2), j, 0L, j + 1, 0L, j2, 188L, 940);
    }
}
