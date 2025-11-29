package tencent.p365l0;

import java.util.Comparator;

/* renamed from: tencent.l0.d */
/* loaded from: classes.dex */
public class FontProvider {

    /* renamed from: a */
    public static final Comparator<byte[]> f12993a = new C3005a();

    /* compiled from: FontProvider.java */
    /* renamed from: tencent.l0.d$a */
    /* loaded from: classes.dex */
    public class C3005a implements Comparator<byte[]> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public int compare(byte[] bArr, byte[] bArr2) {
            int i;
            int i2;
            byte[] bArr3 = bArr;
            byte[] bArr4 = bArr2;
            if (bArr3.length != bArr4.length) {
                i2 = bArr3.length;
                i = bArr4.length;
            } else {
                for (int i3 = 0; i3 < bArr3.length; i3++) {
                    if (bArr3[i3] != bArr4[i3]) {
                        i2 = bArr3[i3];
                        i = bArr4[i3];
                    }
                }
                return 0;
            }
            return i2 - i;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0090 A[LOOP:1: B:14:0x004b->B:27:0x0090, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0094 A[EDGE_INSN: B:76:0x0094->B:29:0x0094 ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p365l0.FontsContractCompat m7281a(android.content.Context r20, tencent.p365l0.FontRequest r21, android.os.CancellationSignal r22) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p365l0.FontProvider.m7281a(android.content.Context, tencent.l0.e, android.os.CancellationSignal):tencent.l0.k");
    }
}
