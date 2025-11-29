package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.Response;
import org.eclipse.jetty.http.HttpVersions;

public final class StatusLine {
    public static final int HTTP_CONTINUE = 100;
    public static final int HTTP_TEMP_REDIRECT = 307;
    public final int code;
    public final String message;
    public final Protocol protocol;

    public StatusLine(Protocol protocol, int i, String str) {
        this.protocol = protocol;
        this.code = i;
        this.message = str;
    }

    public static StatusLine get(Response response) {
        return new StatusLine(response.protocol(), response.code(), response.message());
    }

    public static com.squareup.okhttp.internal.http.StatusLine parse(java.lang.String r8) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = "HTTP/1.";
        r0 = r8.startsWith(r0);
        r1 = 32;
        r2 = 4;
        r3 = 9;
        r4 = "Unexpected status line: ";
        if (r0 == 0) goto L_0x0059;
    L_0x000f:
        r0 = r8.length();
        if (r0 < r3) goto L_0x0044;
    L_0x0015:
        r0 = 8;
        r0 = r8.charAt(r0);
        if (r0 != r1) goto L_0x0044;
    L_0x001d:
        r0 = 7;
        r0 = r8.charAt(r0);
        r0 = r0 + -48;
        if (r0 != 0) goto L_0x0029;
    L_0x0026:
        r0 = com.squareup.okhttp.Protocol.HTTP_1_0;
        goto L_0x0064;
    L_0x0029:
        r5 = 1;
        if (r0 != r5) goto L_0x002f;
    L_0x002c:
        r0 = com.squareup.okhttp.Protocol.HTTP_1_1;
        goto L_0x0064;
    L_0x002f:
        r0 = new java.net.ProtocolException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r4);
        r1.append(r8);
        r8 = r1.toString();
        r0.<init>(r8);
        throw r0;
    L_0x0044:
        r0 = new java.net.ProtocolException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r4);
        r1.append(r8);
        r8 = r1.toString();
        r0.<init>(r8);
        throw r0;
    L_0x0059:
        r0 = "ICY ";
        r0 = r8.startsWith(r0);
        if (r0 == 0) goto L_0x00cd;
    L_0x0061:
        r0 = com.squareup.okhttp.Protocol.HTTP_1_0;
        r3 = 4;
    L_0x0064:
        r5 = r8.length();
        r6 = r3 + 3;
        if (r5 < r6) goto L_0x00b8;
    L_0x006c:
        r5 = r8.substring(r3, r6);	 Catch:{ NumberFormatException -> 0x00a3 }
        r5 = java.lang.Integer.parseInt(r5);	 Catch:{ NumberFormatException -> 0x00a3 }
        r7 = r8.length();
        if (r7 <= r6) goto L_0x009b;
    L_0x007a:
        r6 = r8.charAt(r6);
        if (r6 != r1) goto L_0x0086;
    L_0x0080:
        r3 = r3 + r2;
        r8 = r8.substring(r3);
        goto L_0x009d;
    L_0x0086:
        r0 = new java.net.ProtocolException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r4);
        r1.append(r8);
        r8 = r1.toString();
        r0.<init>(r8);
        throw r0;
    L_0x009b:
        r8 = "";
    L_0x009d:
        r1 = new com.squareup.okhttp.internal.http.StatusLine;
        r1.<init>(r0, r5, r8);
        return r1;
    L_0x00a3:
        r0 = new java.net.ProtocolException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r4);
        r1.append(r8);
        r8 = r1.toString();
        r0.<init>(r8);
        throw r0;
    L_0x00b8:
        r0 = new java.net.ProtocolException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r4);
        r1.append(r8);
        r8 = r1.toString();
        r0.<init>(r8);
        throw r0;
    L_0x00cd:
        r0 = new java.net.ProtocolException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r4);
        r1.append(r8);
        r8 = r1.toString();
        r0.<init>(r8);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.http.StatusLine.parse(java.lang.String):com.squareup.okhttp.internal.http.StatusLine");
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.protocol == Protocol.HTTP_1_0 ? HttpVersions.HTTP_1_0 : HttpVersions.HTTP_1_1);
        stringBuilder.append(' ');
        stringBuilder.append(this.code);
        if (this.message != null) {
            stringBuilder.append(' ');
            stringBuilder.append(this.message);
        }
        return stringBuilder.toString();
    }
}
