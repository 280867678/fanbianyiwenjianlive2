package tencent.p741x4;

import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p774y6.ParsableByteArray;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: tencent.x4.n */
/* loaded from: classes.dex */
public final class Ac4Util {

    /* renamed from: a */
    public static final int[] f25034a = {2002, 2000, 1920, 1601, 1600, 1001, IjkMediaCodecInfo.RANK_MAX, 960, 800, 800, 480, 400, 400, 2048};

    /* compiled from: Ac4Util.java */
    /* renamed from: tencent.x4.n$b */
    /* loaded from: classes.dex */
    public static final class C6702b {

        /* renamed from: a */
        public final int f25035a;

        /* renamed from: b */
        public final int f25036b;

        /* renamed from: c */
        public final int f25037c;

        public C6702b(int i, int i2, int i3, int i4, int i5, C6701a aVar) {
            this.f25035a = i3;
            this.f25036b = i4;
            this.f25037c = i5;
        }
    }

    /* renamed from: a */
    public static void m1430a(int i, ParsableByteArray b0Var) {
        b0Var.m736A(7);
        byte[] bArr = b0Var.f26283a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & NeuQuant.maxnetpos);
        bArr[5] = (byte) ((i >> 8) & NeuQuant.maxnetpos);
        bArr[6] = (byte) (i & NeuQuant.maxnetpos);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x008f, code lost:
        if (r10 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0094, code lost:
        if (r10 != 11) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0099, code lost:
        if (r10 != 8) goto L47;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p741x4.Ac4Util.C6702b m1429b(tencent.p774y6.ParsableBitArray r10) {
        /*
            r0 = 16
            int r1 = r10.m745g(r0)
            int r0 = r10.m745g(r0)
            r2 = 4
            r3 = 65535(0xffff, float:9.1834E-41)
            if (r0 != r3) goto L18
            r0 = 24
            int r0 = r10.m745g(r0)
            r3 = 7
            goto L19
        L18:
            r3 = r2
        L19:
            int r0 = r0 + r3
            r3 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r3) goto L21
            int r0 = r0 + 2
        L21:
            r7 = r0
            r0 = 2
            int r1 = r10.m745g(r0)
            r3 = 0
            r4 = 3
            if (r1 != r4) goto L3e
            r5 = r3
        L2c:
            int r6 = r10.m745g(r0)
            int r6 = r6 + r5
            boolean r5 = r10.m746f()
            if (r5 != 0) goto L39
            int r1 = r1 + r6
            goto L3e
        L39:
            int r6 = r6 + 1
            int r5 = r6 << 2
            goto L2c
        L3e:
            r5 = 10
            int r5 = r10.m745g(r5)
            boolean r6 = r10.m746f()
            if (r6 == 0) goto L53
            int r6 = r10.m745g(r4)
            if (r6 <= 0) goto L53
            r10.m738n(r0)
        L53:
            boolean r6 = r10.m746f()
            r8 = 48000(0xbb80, float:6.7262E-41)
            r9 = 44100(0xac44, float:6.1797E-41)
            if (r6 == 0) goto L61
            r6 = r8
            goto L62
        L61:
            r6 = r9
        L62:
            int r10 = r10.m745g(r2)
            if (r6 != r9) goto L72
            r9 = 13
            if (r10 != r9) goto L72
            int[] r0 = tencent.p741x4.Ac4Util.f25034a
            r10 = r0[r10]
            r8 = r10
            goto L9e
        L72:
            if (r6 != r8) goto L9d
            int[] r8 = tencent.p741x4.Ac4Util.f25034a
            int r9 = r8.length
            if (r10 >= r9) goto L9d
            r3 = r8[r10]
            int r5 = r5 % 5
            r8 = 8
            r9 = 1
            if (r5 == r9) goto L97
            r9 = 11
            if (r5 == r0) goto L92
            if (r5 == r4) goto L97
            if (r5 == r2) goto L8b
            goto L9d
        L8b:
            if (r10 == r4) goto L9b
            if (r10 == r8) goto L9b
            if (r10 != r9) goto L9d
            goto L96
        L92:
            if (r10 == r8) goto L9b
            if (r10 != r9) goto L9d
        L96:
            goto L9b
        L97:
            if (r10 == r4) goto L9b
            if (r10 != r8) goto L9d
        L9b:
            int r3 = r3 + 1
        L9d:
            r8 = r3
        L9e:
            tencent.x4.n$b r10 = new tencent.x4.n$b
            r5 = 2
            r9 = 0
            r3 = r10
            r4 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p741x4.Ac4Util.m1429b(tencent.y6.a0):tencent.x4.n$b");
    }
}
