package e.j.a.a.m0.t;

import com.flurry.android.Constants;
import e.j.a.a.m0.h;
import e.j.a.a.w0.v;
import java.io.IOException;

/* compiled from: Sniffer.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final v f9316a = new v(8);

    /* renamed from: b  reason: collision with root package name */
    public int f9317b;

    public final long a(h hVar) throws IOException, InterruptedException {
        int i2 = 0;
        hVar.a(this.f9316a.f10906a, 0, 1);
        int i3 = this.f9316a.f10906a[0] & Constants.UNKNOWN;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int i4 = 128;
        int i5 = 0;
        while ((i3 & i4) == 0) {
            i4 >>= 1;
            i5++;
        }
        int i6 = i3 & (i4 ^ (-1));
        hVar.a(this.f9316a.f10906a, 1, i5);
        while (i2 < i5) {
            i2++;
            i6 = (this.f9316a.f10906a[i2] & Constants.UNKNOWN) + (i6 << 8);
        }
        this.f9317b += i5 + 1;
        return i6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009a, code lost:
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(e.j.a.a.m0.h r18) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            long r2 = r18.a()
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
            e.j.a.a.w0.v r4 = r0.f9316a
            byte[] r4 = r4.f10906a
            r8 = 4
            r9 = 0
            r1.a(r4, r9, r8)
            e.j.a.a.w0.v r4 = r0.f9316a
            long r10 = r4.w()
            r0.f9317b = r8
        L_0x0028:
            r12 = 440786851(0x1a45dfa3, double:2.1777764E-315)
            r4 = 1
            int r8 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r8 == 0) goto L_0x0050
            int r8 = r0.f9317b
            int r8 = r8 + r4
            r0.f9317b = r8
            if (r8 != r5) goto L_0x0038
            return r9
        L_0x0038:
            e.j.a.a.w0.v r8 = r0.f9316a
            byte[] r8 = r8.f10906a
            r1.a(r8, r9, r4)
            r4 = 8
            long r10 = r10 << r4
            r12 = -256(0xffffffffffffff00, double:NaN)
            long r10 = r10 & r12
            e.j.a.a.w0.v r4 = r0.f9316a
            byte[] r4 = r4.f10906a
            r4 = r4[r9]
            r4 = r4 & 255(0xff, float:3.57E-43)
            long r12 = (long) r4
            long r10 = r10 | r12
            goto L_0x0028
        L_0x0050:
            long r10 = r17.a(r18)
            int r5 = r0.f9317b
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
            int r2 = r0.f9317b
            long r5 = (long) r2
            long r7 = r12 + r10
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 >= 0) goto L_0x009b
            long r2 = r17.a(r18)
            int r5 = (r2 > r14 ? 1 : (r2 == r14 ? 0 : -1))
            if (r5 != 0) goto L_0x007a
            return r9
        L_0x007a:
            long r2 = r17.a(r18)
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
            r1.a(r3)
            int r2 = r0.f9317b
            int r2 = r2 + r3
            r0.f9317b = r2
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
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.m0.t.f.b(e.j.a.a.m0.h):boolean");
    }
}
