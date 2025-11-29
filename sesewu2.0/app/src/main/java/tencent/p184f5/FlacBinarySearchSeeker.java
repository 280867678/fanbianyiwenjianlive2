package tencent.p184f5;

import tencent.p120d5.BinarySearchSeeker;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.FlacFrameReader;
import tencent.p120d5.FlacStreamMetadata;
import tencent.p676v1.C5708a;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.f5.c */
/* loaded from: classes.dex */
public final class FlacBinarySearchSeeker extends BinarySearchSeeker {

    /* compiled from: FlacBinarySearchSeeker.java */
    /* renamed from: tencent.f5.c$b */
    /* loaded from: classes.dex */
    public static final class C1843b implements BinarySearchSeeker.AbstractC1486f {

        /* renamed from: a */
        public final FlacStreamMetadata f8774a;

        /* renamed from: b */
        public final int f8775b;

        /* renamed from: c */
        public final FlacFrameReader.C1488a f8776c = new FlacFrameReader.C1488a();

        public C1843b(FlacStreamMetadata mVar, int i, C1842a aVar) {
            this.f8774a = mVar;
            this.f8775b = i;
        }

        @Override // tencent.p120d5.BinarySearchSeeker.AbstractC1486f
        /* renamed from: b */
        public BinarySearchSeeker.C1485e mo6828b(ExtractorInput hVar, long j) {
            long t = hVar.mo8333t();
            long c = m8725c(hVar);
            long p = hVar.mo8336p();
            hVar.mo8334s(Math.max(6, this.f8774a.f7269c));
            long c2 = m8725c(hVar);
            long p2 = hVar.mo8336p();
            if (c <= j && c2 > j) {
                return BinarySearchSeeker.C1485e.m9238b(p);
            }
            if (c2 <= j) {
                return BinarySearchSeeker.C1485e.m9237c(c2, p2);
            }
            return BinarySearchSeeker.C1485e.m9239a(c, t);
        }

        /* renamed from: c */
        public final long m8725c(ExtractorInput hVar) {
            while (hVar.mo8336p() < hVar.mo8343b() - 6) {
                FlacStreamMetadata mVar = this.f8774a;
                int i = this.f8775b;
                FlacFrameReader.C1488a aVar = this.f8776c;
                long p = hVar.mo8336p();
                byte[] bArr = new byte[2];
                boolean z = false;
                hVar.mo8335r(bArr, 0, 2);
                if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i) {
                    hVar.mo8339j();
                    hVar.mo8334s((int) (p - hVar.mo8333t()));
                } else {
                    ParsableByteArray b0Var = new ParsableByteArray(16);
                    System.arraycopy(bArr, 0, b0Var.f26283a, 0, 2);
                    b0Var.m733D(C5708a.m2872r0(hVar, b0Var.f26283a, 2, 14));
                    hVar.mo8339j();
                    hVar.mo8334s((int) (p - hVar.mo8333t()));
                    z = FlacFrameReader.m9226b(b0Var, mVar, i, aVar);
                }
                if (z) {
                    break;
                }
                hVar.mo8334s(1);
            }
            if (hVar.mo8336p() < hVar.mo8343b() - 6) {
                return this.f8776c.f7264a;
            }
            hVar.mo8334s((int) (hVar.mo8343b() - hVar.mo8336p()));
            return this.f8774a.f7276j;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public FlacBinarySearchSeeker(final tencent.p120d5.FlacStreamMetadata r17, int r18, long r19, long r21) {
        /*
            r16 = this;
            r0 = r17
            java.util.Objects.requireNonNull(r17)
            tencent.f5.b r1 = new tencent.f5.b
            r1.<init>()
            tencent.f5.c$b r2 = new tencent.f5.c$b
            r3 = 0
            r4 = r18
            r2.<init>(r0, r4, r3)
            long r3 = r17.m9220d()
            long r7 = r0.f7276j
            int r5 = r0.f7270d
            if (r5 <= 0) goto L27
            long r5 = (long) r5
            int r9 = r0.f7269c
            long r9 = (long) r9
            long r5 = r5 + r9
            r9 = 2
            long r5 = r5 / r9
            r9 = 1
            goto L40
        L27:
            int r5 = r0.f7267a
            int r6 = r0.f7268b
            if (r5 != r6) goto L31
            if (r5 <= 0) goto L31
            long r5 = (long) r5
            goto L33
        L31:
            r5 = 4096(0x1000, double:2.0237E-320)
        L33:
            int r9 = r0.f7273g
            long r9 = (long) r9
            long r5 = r5 * r9
            int r9 = r0.f7274h
            long r9 = (long) r9
            long r5 = r5 * r9
            r9 = 8
            long r5 = r5 / r9
            r9 = 64
        L40:
            long r13 = r5 + r9
            r5 = 6
            int r0 = r0.f7269c
            int r15 = java.lang.Math.max(r5, r0)
            r5 = 0
            r0 = r16
            r9 = r19
            r11 = r21
            r0.<init>(r1, r2, r3, r5, r7, r9, r11, r13, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p184f5.FlacBinarySearchSeeker.<init>(tencent.d5.m, int, long, long):void");
    }
}
