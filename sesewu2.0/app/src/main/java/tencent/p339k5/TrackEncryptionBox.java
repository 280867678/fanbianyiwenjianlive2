package tencent.p339k5;

import tencent.p120d5.TrackOutput;

/* renamed from: tencent.k5.n */
/* loaded from: classes.dex */
public final class TrackEncryptionBox {

    /* renamed from: a */
    public final boolean f12531a;

    /* renamed from: b */
    public final String f12532b;

    /* renamed from: c */
    public final TrackOutput.C1492a f12533c;

    /* renamed from: d */
    public final int f12534d;

    /* renamed from: e */
    public final byte[] f12535e;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
        if (r6.equals("cbc1") == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public TrackEncryptionBox(boolean r5, java.lang.String r6, int r7, byte[] r8, int r9, int r10, byte[] r11) {
        /*
            r4 = this;
            r4.<init>()
            r0 = 1
            r1 = 0
            if (r7 != 0) goto L9
            r2 = r0
            goto La
        L9:
            r2 = r1
        La:
            if (r11 != 0) goto Le
            r3 = r0
            goto Lf
        Le:
            r3 = r1
        Lf:
            r2 = r2 ^ r3
            tencent.p681v6.C5817h0.m2460f(r2)
            r4.f12531a = r5
            r4.f12532b = r6
            r4.f12534d = r7
            r4.f12535e = r11
            tencent.d5.t$a r5 = new tencent.d5.t$a
            r7 = 2
            if (r6 != 0) goto L21
            goto L7b
        L21:
            r11 = -1
            int r2 = r6.hashCode()
            switch(r2) {
                case 3046605: goto L4c;
                case 3046671: goto L41;
                case 3049879: goto L36;
                case 3049895: goto L2b;
                default: goto L29;
            }
        L29:
            r1 = r11
            goto L55
        L2b:
            java.lang.String r1 = "cens"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L34
            goto L29
        L34:
            r1 = 3
            goto L55
        L36:
            java.lang.String r1 = "cenc"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L3f
            goto L29
        L3f:
            r1 = r7
            goto L55
        L41:
            java.lang.String r1 = "cbcs"
            boolean r1 = r6.equals(r1)
            if (r1 != 0) goto L4a
            goto L29
        L4a:
            r1 = r0
            goto L55
        L4c:
            java.lang.String r2 = "cbc1"
            boolean r2 = r6.equals(r2)
            if (r2 != 0) goto L55
            goto L29
        L55:
            switch(r1) {
                case 0: goto L7a;
                case 1: goto L7a;
                case 2: goto L7b;
                case 3: goto L7b;
                default: goto L58;
            }
        L58:
            int r7 = r6.length()
            int r7 = r7 + 68
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r7)
            java.lang.String r7 = "Unsupported protection scheme type '"
            r11.append(r7)
            r11.append(r6)
            java.lang.String r6 = "'. Assuming AES-CTR crypto mode."
            r11.append(r6)
            java.lang.String r6 = r11.toString()
            java.lang.String r7 = "TrackEncryptionBox"
            android.util.Log.w(r7, r6)
            goto L7b
        L7a:
            r0 = r7
        L7b:
            r5.<init>(r0, r8, r9, r10)
            r4.f12533c = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p339k5.TrackEncryptionBox.<init>(boolean, java.lang.String, int, byte[], int, int, byte[]):void");
    }
}
