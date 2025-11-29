package tencent.p432n5;

import tencent.p120d5.BinarySearchSeeker;
import tencent.p120d5.ExtractorInput;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.n5.z */
/* loaded from: classes.dex */
public final class PsBinarySearchSeeker extends BinarySearchSeeker {

    /* compiled from: PsBinarySearchSeeker.java */
    /* renamed from: tencent.n5.z$b */
    /* loaded from: classes.dex */
    public static final class C3409b implements BinarySearchSeeker.AbstractC1486f {

        /* renamed from: a */
        public final TimestampAdjuster f14652a;

        /* renamed from: b */
        public final ParsableByteArray f14653b = new ParsableByteArray();

        public C3409b(TimestampAdjuster l0Var, C3408a aVar) {
            this.f14652a = l0Var;
        }

        @Override // tencent.p120d5.BinarySearchSeeker.AbstractC1486f
        /* renamed from: a */
        public void mo6829a() {
            this.f14653b.m735B(C6958m0.f26350f);
        }

        @Override // tencent.p120d5.BinarySearchSeeker.AbstractC1486f
        /* renamed from: b */
        public BinarySearchSeeker.C1485e mo6828b(ExtractorInput hVar, long j) {
            int g;
            long t = hVar.mo8333t();
            int min = (int) Math.min(20000L, hVar.mo8343b() - t);
            this.f14653b.m736A(min);
            hVar.mo8335r(this.f14653b.f26283a, 0, min);
            ParsableByteArray b0Var = this.f14653b;
            int i = -1;
            int i2 = -1;
            long j2 = -9223372036854775807L;
            while (b0Var.m730a() >= 4) {
                if (PsBinarySearchSeeker.m6830g(b0Var.f26283a, b0Var.f26284b) != 442) {
                    b0Var.m731F(1);
                } else {
                    b0Var.m731F(4);
                    long c = PsDurationReader.m6873c(b0Var);
                    if (c != -9223372036854775807L) {
                        long b = this.f14652a.m657b(c);
                        if (b > j) {
                            if (j2 == -9223372036854775807L) {
                                return BinarySearchSeeker.C1485e.m9239a(b, t);
                            }
                            return BinarySearchSeeker.C1485e.m9238b(t + i2);
                        } else if (100000 + b > j) {
                            return BinarySearchSeeker.C1485e.m9238b(t + b0Var.f26284b);
                        } else {
                            i2 = b0Var.f26284b;
                            j2 = b;
                        }
                    }
                    int i3 = b0Var.f26285c;
                    if (b0Var.m730a() >= 10) {
                        b0Var.m731F(9);
                        int t2 = b0Var.m711t() & 7;
                        if (b0Var.m730a() >= t2) {
                            b0Var.m731F(t2);
                            if (b0Var.m730a() >= 4) {
                                if (PsBinarySearchSeeker.m6830g(b0Var.f26283a, b0Var.f26284b) == 443) {
                                    b0Var.m731F(4);
                                    int y = b0Var.m706y();
                                    if (b0Var.m730a() < y) {
                                        b0Var.m732E(i3);
                                    } else {
                                        b0Var.m731F(y);
                                    }
                                }
                                while (true) {
                                    if (b0Var.m730a() < 4 || (g = PsBinarySearchSeeker.m6830g(b0Var.f26283a, b0Var.f26284b)) == 442 || g == 441 || (g >>> 8) != 1) {
                                        break;
                                    }
                                    b0Var.m731F(4);
                                    if (b0Var.m730a() < 2) {
                                        b0Var.m732E(i3);
                                        break;
                                    }
                                    b0Var.m732E(Math.min(b0Var.f26285c, b0Var.f26284b + b0Var.m706y()));
                                }
                            } else {
                                b0Var.m732E(i3);
                            }
                        } else {
                            b0Var.m732E(i3);
                        }
                    } else {
                        b0Var.m732E(i3);
                    }
                    i = b0Var.f26284b;
                }
            }
            if (j2 != -9223372036854775807L) {
                return BinarySearchSeeker.C1485e.m9237c(j2, t + i);
            }
            return BinarySearchSeeker.C1485e.f7237d;
        }
    }

    public PsBinarySearchSeeker(TimestampAdjuster l0Var, long j, long j2) {
        super(new BinarySearchSeeker.C1482b(), new C3409b(l0Var, null), j, 0L, j + 1, 0L, j2, 188L, IjkMediaCodecInfo.RANK_MAX);
    }

    /* renamed from: g */
    public static int m6830g(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }
}
