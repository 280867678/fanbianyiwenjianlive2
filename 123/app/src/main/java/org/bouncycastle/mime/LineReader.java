package org.bouncycastle.mime;

import java.io.InputStream;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class LineReader {
    private int lastC = -1;
    private final InputStream src;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LineReader(InputStream inputStream) {
        this.src = inputStream;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0014 -> B:9:0x001a). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String readLine() throws java.io.IOException {
        /*
            r4 = this;
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            int r1 = r4.lastC
            r2 = -1
            r3 = 13
            if (r1 == r2) goto L_0x0014
            if (r1 != r3) goto L_0x0011
            java.lang.String r0 = ""
            return r0
        L_0x0011:
            r4.lastC = r2
            goto L_0x001a
        L_0x0014:
            java.io.InputStream r1 = r4.src
            int r1 = r1.read()
        L_0x001a:
            r2 = 10
            if (r1 < 0) goto L_0x0026
            if (r1 == r3) goto L_0x0026
            if (r1 == r2) goto L_0x0026
            r0.write(r1)
            goto L_0x0014
        L_0x0026:
            if (r1 != r3) goto L_0x0034
            java.io.InputStream r3 = r4.src
            int r3 = r3.read()
            if (r3 == r2) goto L_0x0034
            if (r3 < 0) goto L_0x0034
            r4.lastC = r3
        L_0x0034:
            if (r1 >= 0) goto L_0x0038
            r0 = 0
            return r0
        L_0x0038:
            byte[] r0 = r0.toByteArray()
            java.lang.String r0 = org.bouncycastle.util.Strings.fromUTF8ByteArray(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.mime.LineReader.readLine():java.lang.String");
    }
}
