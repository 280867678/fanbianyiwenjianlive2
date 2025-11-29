package p067e.p170j.p222b.p223n;

import p067e.p170j.p222b.Reader;

/* renamed from: e.j.b.n.b */
/* loaded from: classes.dex */
public final class AztecReader implements Reader {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e A[LOOP:0: B:28:0x005c->B:29:0x005e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    @Override // p067e.p170j.p222b.Reader
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public p067e.p170j.p222b.Result mo5275a(p067e.p170j.p222b.BinaryBitmap r13, java.util.Map<com.google.zxing.DecodeHintType, ?> r14) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            r12 = this;
            e.j.b.n.d.a r0 = new e.j.b.n.d.a
            e.j.b.o.b r13 = r13.m5934a()
            r0.<init>(r13)
            r13 = 0
            r1 = 0
            e.j.b.n.a r2 = r0.m5886a(r13)     // Catch: FormatException -> 0x0025, NotFoundException -> 0x002b
            e.j.b.k[] r3 = r2.m5790b()     // Catch: FormatException -> 0x0025, NotFoundException -> 0x002b
            com.google.zxing.aztec.decoder.Decoder r4 = new com.google.zxing.aztec.decoder.Decoder     // Catch: FormatException -> 0x0021, NotFoundException -> 0x0023
            r4.<init>()     // Catch: FormatException -> 0x0021, NotFoundException -> 0x0023
            e.j.b.o.d r2 = r4.m18852a(r2)     // Catch: FormatException -> 0x0021, NotFoundException -> 0x0023
            r4 = r3
            r3 = r1
            r1 = r2
            r2 = r3
            goto L_0x002f
        L_0x0021:
            r2 = move-exception
            goto L_0x0027
        L_0x0023:
            r2 = move-exception
            goto L_0x002d
        L_0x0025:
            r2 = move-exception
            r3 = r1
        L_0x0027:
            r4 = r3
            r3 = r2
            r2 = r1
            goto L_0x002f
        L_0x002b:
            r2 = move-exception
            r3 = r1
        L_0x002d:
            r4 = r3
            r3 = r1
        L_0x002f:
            if (r1 != 0) goto L_0x004e
            r1 = 1
            e.j.b.n.a r0 = r0.m5886a(r1)     // Catch: FormatException -> 0x0044, NotFoundException -> 0x0046
            e.j.b.k[] r4 = r0.m5790b()     // Catch: FormatException -> 0x0044, NotFoundException -> 0x0046
            com.google.zxing.aztec.decoder.Decoder r1 = new com.google.zxing.aztec.decoder.Decoder     // Catch: FormatException -> 0x0044, NotFoundException -> 0x0046
            r1.<init>()     // Catch: FormatException -> 0x0044, NotFoundException -> 0x0046
            e.j.b.o.d r1 = r1.m18852a(r0)     // Catch: FormatException -> 0x0044, NotFoundException -> 0x0046
            goto L_0x004e
        L_0x0044:
            r13 = move-exception
            goto L_0x0047
        L_0x0046:
            r13 = move-exception
        L_0x0047:
            if (r2 != 0) goto L_0x004d
            if (r3 == 0) goto L_0x004c
            throw r3
        L_0x004c:
            throw r13
        L_0x004d:
            throw r2
        L_0x004e:
            r8 = r4
            if (r14 == 0) goto L_0x0066
            com.google.zxing.DecodeHintType r0 = com.google.zxing.DecodeHintType.NEED_RESULT_POINT_CALLBACK
            java.lang.Object r14 = r14.get(r0)
            e.j.b.l r14 = (p067e.p170j.p222b.ResultPointCallback) r14
            if (r14 == 0) goto L_0x0066
            int r0 = r8.length
        L_0x005c:
            if (r13 >= r0) goto L_0x0066
            r2 = r8[r13]
            r14.m5903a(r2)
            int r13 = r13 + 1
            goto L_0x005c
        L_0x0066:
            e.j.b.j r13 = new e.j.b.j
            java.lang.String r5 = r1.m5793h()
            byte[] r6 = r1.m5796e()
            int r7 = r1.m5798c()
            com.google.zxing.BarcodeFormat r9 = com.google.zxing.BarcodeFormat.AZTEC
            long r10 = java.lang.System.currentTimeMillis()
            r4 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.util.List r14 = r1.m5804a()
            if (r14 == 0) goto L_0x0089
            com.google.zxing.ResultMetadataType r0 = com.google.zxing.ResultMetadataType.BYTE_SEGMENTS
            r13.m5915a(r0, r14)
        L_0x0089:
            java.lang.String r14 = r1.m5800b()
            if (r14 == 0) goto L_0x0094
            com.google.zxing.ResultMetadataType r0 = com.google.zxing.ResultMetadataType.ERROR_CORRECTION_LEVEL
            r13.m5915a(r0, r14)
        L_0x0094:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p222b.p223n.AztecReader.mo5275a(e.j.b.b, java.util.Map):e.j.b.j");
    }

    @Override // p067e.p170j.p222b.Reader
    public void reset() {
    }
}
