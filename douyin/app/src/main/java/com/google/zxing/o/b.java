package com.google.zxing.o;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.j;
import com.google.zxing.k;

/* compiled from: AztecReader.java */
/* loaded from: classes.dex */
public final class b implements j {
    @Override // com.google.zxing.j
    public k a(com.google.zxing.b bVar) throws NotFoundException, FormatException {
        return a(bVar, null);
    }

    @Override // com.google.zxing.j
    public void a() {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e A[LOOP:0: B:28:0x005c->B:29:0x005e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    @Override // com.google.zxing.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.zxing.k a(com.google.zxing.b r13, java.util.Map<com.google.zxing.DecodeHintType, ?> r14) throws com.google.zxing.NotFoundException, com.google.zxing.FormatException {
        /*
            r12 = this;
            com.google.zxing.o.e.a r0 = new com.google.zxing.o.e.a
            com.google.zxing.common.b r13 = r13.a()
            r0.<init>(r13)
            r13 = 0
            r1 = 0
            com.google.zxing.o.a r2 = r0.a(r13)     // Catch: FormatException -> 0x0025, NotFoundException -> 0x002b
            com.google.zxing.l[] r3 = r2.b()     // Catch: FormatException -> 0x0025, NotFoundException -> 0x002b
            com.google.zxing.o.d.a r4 = new com.google.zxing.o.d.a     // Catch: FormatException -> 0x0021, NotFoundException -> 0x0023
            r4.<init>()     // Catch: FormatException -> 0x0021, NotFoundException -> 0x0023
            com.google.zxing.common.d r2 = r4.a(r2)     // Catch: FormatException -> 0x0021, NotFoundException -> 0x0023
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
            com.google.zxing.o.a r0 = r0.a(r1)     // Catch: FormatException -> 0x0044, NotFoundException -> 0x0046
            com.google.zxing.l[] r4 = r0.b()     // Catch: FormatException -> 0x0044, NotFoundException -> 0x0046
            com.google.zxing.o.d.a r1 = new com.google.zxing.o.d.a     // Catch: FormatException -> 0x0044, NotFoundException -> 0x0046
            r1.<init>()     // Catch: FormatException -> 0x0044, NotFoundException -> 0x0046
            com.google.zxing.common.d r1 = r1.a(r0)     // Catch: FormatException -> 0x0044, NotFoundException -> 0x0046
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
            com.google.zxing.m r14 = (com.google.zxing.m) r14
            if (r14 == 0) goto L_0x0066
            int r0 = r8.length
        L_0x005c:
            if (r13 >= r0) goto L_0x0066
            r2 = r8[r13]
            r14.a(r2)
            int r13 = r13 + 1
            goto L_0x005c
        L_0x0066:
            com.google.zxing.k r13 = new com.google.zxing.k
            java.lang.String r5 = r1.j()
            byte[] r6 = r1.g()
            int r7 = r1.e()
            com.google.zxing.BarcodeFormat r9 = com.google.zxing.BarcodeFormat.AZTEC
            long r10 = java.lang.System.currentTimeMillis()
            r4 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.util.List r14 = r1.a()
            if (r14 == 0) goto L_0x0089
            com.google.zxing.ResultMetadataType r0 = com.google.zxing.ResultMetadataType.BYTE_SEGMENTS
            r13.a(r0, r14)
        L_0x0089:
            java.lang.String r14 = r1.b()
            if (r14 == 0) goto L_0x0094
            com.google.zxing.ResultMetadataType r0 = com.google.zxing.ResultMetadataType.ERROR_CORRECTION_LEVEL
            r13.a(r0, r14)
        L_0x0094:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.o.b.a(com.google.zxing.b, java.util.Map):com.google.zxing.k");
    }
}
