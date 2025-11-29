package p067e.p170j.p171a.p172a.p179m0.p182t;

import com.flurry.android.Constants;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.t.f */
/* loaded from: classes.dex */
public final class Sniffer {

    /* renamed from: a */
    public final ParsableByteArray f14051a = new ParsableByteArray(8);

    /* renamed from: b */
    public int f14052b;

    /* renamed from: a */
    public final long m8197a(ExtractorInput hVar) throws IOException, InterruptedException {
        int i = 0;
        hVar.mo8295a(this.f14051a.f16474a, 0, 1);
        int i2 = this.f14051a.f16474a[0] & Constants.UNKNOWN;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (i3 ^ (-1));
        hVar.mo8295a(this.f14051a.f16474a, 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f14051a.f16474a[i] & Constants.UNKNOWN) + (i5 << 8);
        }
        this.f14052b += i4 + 1;
        return i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009a, code lost:
        return false;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m8196b(p067e.p170j.p171a.p172a.p179m0.ExtractorInput r18) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            long r2 = r18.mo8298a()
            r4 = 1024(0x400, double:5.06E-321)
            r6 = -1
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 == 0) goto L_0x0016
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 <= 0) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r4 = r2
        L_0x0016:
            int r5 = (int) r4
            e.j.a.a.w0.v r4 = r0.f14051a
            byte[] r4 = r4.f16474a
            r8 = 4
            r9 = 0
            r1.mo8295a(r4, r9, r8)
            e.j.a.a.w0.v r4 = r0.f14051a
            long r10 = r4.m6096w()
            r0.f14052b = r8
        L_0x0028:
            r12 = 440786851(0x1a45dfa3, double:2.1777764E-315)
            r4 = 1
            int r8 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r8 == 0) goto L_0x0050
            int r8 = r0.f14052b
            int r8 = r8 + r4
            r0.f14052b = r8
            if (r8 != r5) goto L_0x0038
            return r9
        L_0x0038:
            e.j.a.a.w0.v r8 = r0.f14051a
            byte[] r8 = r8.f16474a
            r1.mo8295a(r8, r9, r4)
            r4 = 8
            long r10 = r10 << r4
            r12 = -256(0xffffffffffffff00, double:NaN)
            long r10 = r10 & r12
            e.j.a.a.w0.v r4 = r0.f14051a
            byte[] r4 = r4.f16474a
            r4 = r4[r9]
            r4 = r4 & 255(0xff, float:3.57E-43)
            long r12 = (long) r4
            long r10 = r10 | r12
            goto L_0x0028
        L_0x0050:
            long r10 = r17.m8197a(r18)
            int r5 = r0.f14052b
            long r12 = (long) r5
            r14 = -9223372036854775808
            int r5 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r5 == 0) goto L_0x00a3
            int r5 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r5 == 0) goto L_0x0068
            long r5 = r12 + r10
            int r7 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r7 < 0) goto L_0x0068
            goto L_0x00a3
        L_0x0068:
            int r2 = r0.f14052b
            long r5 = (long) r2
            long r7 = r12 + r10
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 >= 0) goto L_0x009b
            long r2 = r17.m8197a(r18)
            int r5 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r5 != 0) goto L_0x007a
            return r9
        L_0x007a:
            long r2 = r17.m8197a(r18)
            r5 = 0
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 < 0) goto L_0x009a
            r7 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r16 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r16 <= 0) goto L_0x008c
            goto L_0x009a
        L_0x008c:
            int r7 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r7 == 0) goto L_0x0068
            int r3 = (int) r2
            r1.mo8297a(r3)
            int r2 = r0.f14052b
            int r2 = r2 + r3
            r0.f14052b = r2
            goto L_0x0068
        L_0x009a:
            return r9
        L_0x009b:
            long r1 = (long) r2
            int r3 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r3 != 0) goto L_0x00a1
            goto L_0x00a2
        L_0x00a1:
            r4 = 0
        L_0x00a2:
            return r4
        L_0x00a3:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p179m0.p182t.Sniffer.m8196b(e.j.a.a.m0.h):boolean");
    }
}
