package org.bouncycastle.est;

import java.io.IOException;
import java.io.InputStream;

public class ESTException extends IOException {
    private static final long MAX_ERROR_BODY = 8192;
    private InputStream body;
    private Throwable cause;
    private int statusCode;

    public ESTException(String str) {
        this(str, null);
    }

    public ESTException(String str, Throwable th) {
        super(str);
        this.cause = th;
        this.body = null;
        this.statusCode = 0;
    }

    public ESTException(java.lang.String r8, java.lang.Throwable r9, int r10, java.io.InputStream r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r7.<init>(r8);
        r7.cause = r9;
        r7.statusCode = r10;
        if (r11 == 0) goto L_0x0047;
    L_0x0009:
        r8 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        r9 = new byte[r8];
        r10 = new java.io.ByteArrayOutputStream;
        r10.<init>();
    L_0x0012:
        r0 = r11.read(r9);	 Catch:{ Exception -> 0x004a }
        if (r0 < 0) goto L_0x0032;	 Catch:{ Exception -> 0x004a }
    L_0x0018:
        r1 = r10.size();	 Catch:{ Exception -> 0x004a }
        r1 = r1 + r0;	 Catch:{ Exception -> 0x004a }
        r1 = (long) r1;	 Catch:{ Exception -> 0x004a }
        r3 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;	 Catch:{ Exception -> 0x004a }
        r5 = 0;	 Catch:{ Exception -> 0x004a }
        r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1));	 Catch:{ Exception -> 0x004a }
        if (r6 <= 0) goto L_0x002e;	 Catch:{ Exception -> 0x004a }
    L_0x0025:
        r0 = r10.size();	 Catch:{ Exception -> 0x004a }
        r8 = r8 - r0;	 Catch:{ Exception -> 0x004a }
        r10.write(r9, r5, r8);	 Catch:{ Exception -> 0x004a }
        goto L_0x0032;	 Catch:{ Exception -> 0x004a }
    L_0x002e:
        r10.write(r9, r5, r0);	 Catch:{ Exception -> 0x004a }
        goto L_0x0012;	 Catch:{ Exception -> 0x004a }
    L_0x0032:
        r10.flush();	 Catch:{ Exception -> 0x004a }
        r10.close();	 Catch:{ Exception -> 0x004a }
        r8 = new java.io.ByteArrayInputStream;	 Catch:{ Exception -> 0x004a }
        r9 = r10.toByteArray();	 Catch:{ Exception -> 0x004a }
        r8.<init>(r9);	 Catch:{ Exception -> 0x004a }
        r7.body = r8;	 Catch:{ Exception -> 0x004a }
        r11.close();	 Catch:{ Exception -> 0x004a }
        goto L_0x004a;
    L_0x0047:
        r8 = 0;
        r7.body = r8;
    L_0x004a:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.est.ESTException.<init>(java.lang.String, java.lang.Throwable, int, java.io.InputStream):void");
    }

    public InputStream getBody() {
        return this.body;
    }

    public Throwable getCause() {
        return this.cause;
    }

    public String getMessage() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.getMessage());
        stringBuilder.append(" HTTP Status Code: ");
        stringBuilder.append(this.statusCode);
        return stringBuilder.toString();
    }

    public int getStatusCode() {
        return this.statusCode;
    }
}
