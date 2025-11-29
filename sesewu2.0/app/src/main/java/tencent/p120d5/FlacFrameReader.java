package tencent.p120d5;

import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.d5.k */
/* loaded from: classes.dex */
public final class FlacFrameReader {

    /* compiled from: FlacFrameReader.java */
    /* renamed from: tencent.d5.k$a */
    /* loaded from: classes.dex */
    public static final class C1488a {

        /* renamed from: a */
        public long f7264a;
    }

    /* renamed from: a */
    public static boolean m9227a(ParsableByteArray b0Var, FlacStreamMetadata mVar, boolean z, C1488a aVar) {
        try {
            long z2 = b0Var.m705z();
            if (!z) {
                z2 *= mVar.f7268b;
            }
            aVar.f7264a = z2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x008c, code lost:
        if (r7 == r18.f7272f) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0099, code lost:
        if ((r17.m711t() * tv.danmaku.ijk.media.player.IjkMediaCodecInfo.RANK_MAX) == r3) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a8, code lost:
        if (r4 == r3) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m9226b(tencent.p774y6.ParsableByteArray r17, tencent.p120d5.FlacStreamMetadata r18, int r19, tencent.p120d5.FlacFrameReader.C1488a r20) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p120d5.FlacFrameReader.m9226b(tencent.y6.b0, tencent.d5.m, int, tencent.d5.k$a):boolean");
    }

    /* renamed from: c */
    public static int m9225c(ParsableByteArray b0Var, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return b0Var.m711t() + 1;
            case 7:
                return b0Var.m706y() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }
}
