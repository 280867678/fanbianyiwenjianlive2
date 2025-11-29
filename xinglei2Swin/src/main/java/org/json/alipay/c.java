package org.json.alipay;

import com.seven.movie.common.utils.IOUtils;
import java.io.BufferedReader;
import java.io.Reader;
import java.io.StringReader;

public final class c {
    private int a;
    private Reader b;
    private char c;
    private boolean d;

    private c(Reader reader) {
        if (!reader.markSupported()) {
            reader = new BufferedReader(reader);
        }
        this.b = reader;
        this.d = false;
        this.a = 0;
    }

    public c(String str) {
        this(new StringReader(str));
    }

    private String a(int i) {
        if (i == 0) {
            return "";
        }
        char[] cArr = new char[i];
        int i2 = 0;
        if (this.d) {
            this.d = false;
            cArr[0] = this.c;
            i2 = 1;
        }
        while (i2 < i) {
            try {
                int read = this.b.read(cArr, i2, i - i2);
                if (read == -1) {
                    break;
                }
                i2 += read;
            } catch (Throwable e) {
                throw new JSONException(e);
            }
        }
        this.a += i2;
        if (i2 >= i) {
            this.c = cArr[i - 1];
            return new String(cArr);
        }
        throw a("Substring bounds error");
    }

    public final JSONException a(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(toString());
        return new JSONException(stringBuilder.toString());
    }

    public final void a() {
        if (!this.d) {
            int i = this.a;
            if (i > 0) {
                this.a = i - 1;
                this.d = true;
                return;
            }
        }
        throw new JSONException("Stepping back two steps is not supported");
    }

    public final char b() {
        if (this.d) {
            this.d = false;
            if (this.c != '\u0000') {
                this.a++;
            }
            return this.c;
        }
        try {
            int read = this.b.read();
            if (read <= 0) {
                this.c = '\u0000';
                return '\u0000';
            }
            this.a++;
            this.c = (char) read;
            return this.c;
        } catch (Throwable e) {
            throw new JSONException(e);
        }
    }

    public final char c() {
        char b;
        while (true) {
            b = b();
            if (b == IOUtils.DIR_SEPARATOR_UNIX) {
                b = b();
                if (b != '*') {
                    if (b == IOUtils.DIR_SEPARATOR_UNIX) {
                        do {
                            b = b();
                            if (b == '\n' || b == '\r') {
                                break;
                            }
                        } while (b != '\u0000');
                    } else {
                        a();
                        return IOUtils.DIR_SEPARATOR_UNIX;
                    }
                }
                while (true) {
                    b = b();
                    if (b != '\u0000') {
                        if (b == '*') {
                            if (b() == IOUtils.DIR_SEPARATOR_UNIX) {
                                break;
                            }
                            a();
                        }
                    } else {
                        throw a("Unclosed comment");
                    }
                }
            } else if (b == '#') {
                do {
                    b = b();
                    if (b == '\n' || b == '\r') {
                        break;
                    }
                } while (b != '\u0000');
            } else if (b == '\u0000' || b > ' ') {
                return b;
            }
        }
        return b;
    }

    public final java.lang.Object d() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r10 = this;
        r0 = r10.c();
        r1 = 34;
        r2 = 8;
        r3 = 120; // 0x78 float:1.68E-43 double:5.93E-322;
        r4 = 2;
        r5 = 16;
        if (r0 == r1) goto L_0x00de;
    L_0x000f:
        r1 = 91;
        if (r0 == r1) goto L_0x00d5;
    L_0x0013:
        r1 = 123; // 0x7b float:1.72E-43 double:6.1E-322;
        if (r0 == r1) goto L_0x00cc;
    L_0x0017:
        r1 = 39;
        if (r0 == r1) goto L_0x00de;
    L_0x001b:
        r1 = 40;
        if (r0 == r1) goto L_0x00d5;
    L_0x001f:
        r1 = new java.lang.StringBuffer;
        r1.<init>();
        r6 = r0;
    L_0x0025:
        r7 = 32;
        if (r6 < r7) goto L_0x0039;
    L_0x0029:
        r7 = ",:]}/\\\"[{;=#";
        r7 = r7.indexOf(r6);
        if (r7 >= 0) goto L_0x0039;
    L_0x0031:
        r1.append(r6);
        r6 = r10.b();
        goto L_0x0025;
    L_0x0039:
        r10.a();
        r1 = r1.toString();
        r1 = r1.trim();
        r6 = "";
        r6 = r1.equals(r6);
        if (r6 != 0) goto L_0x00c5;
    L_0x004c:
        r6 = "true";
        r6 = r1.equalsIgnoreCase(r6);
        if (r6 == 0) goto L_0x0057;
    L_0x0054:
        r0 = java.lang.Boolean.TRUE;
        return r0;
    L_0x0057:
        r6 = "false";
        r6 = r1.equalsIgnoreCase(r6);
        if (r6 == 0) goto L_0x0062;
    L_0x005f:
        r0 = java.lang.Boolean.FALSE;
        return r0;
    L_0x0062:
        r6 = "null";
        r6 = r1.equalsIgnoreCase(r6);
        if (r6 == 0) goto L_0x006d;
    L_0x006a:
        r0 = org.json.alipay.b.a;
        return r0;
    L_0x006d:
        r6 = 48;
        if (r0 < r6) goto L_0x0075;
    L_0x0071:
        r7 = 57;
        if (r0 <= r7) goto L_0x0083;
    L_0x0075:
        r7 = 46;
        if (r0 == r7) goto L_0x0083;
    L_0x0079:
        r7 = 45;
        if (r0 == r7) goto L_0x0083;
    L_0x007d:
        r7 = 43;
        if (r0 != r7) goto L_0x0082;
    L_0x0081:
        goto L_0x0083;
    L_0x0082:
        return r1;
    L_0x0083:
        if (r0 != r6) goto L_0x00b2;
    L_0x0085:
        r0 = r1.length();
        if (r0 <= r4) goto L_0x00a8;
    L_0x008b:
        r0 = 1;
        r6 = r1.charAt(r0);
        if (r6 == r3) goto L_0x009a;
    L_0x0092:
        r0 = r1.charAt(r0);
        r3 = 88;
        if (r0 != r3) goto L_0x00a8;
    L_0x009a:
        r0 = new java.lang.Integer;	 Catch:{ Exception -> 0x00b2 }
        r2 = r1.substring(r4);	 Catch:{ Exception -> 0x00b2 }
        r2 = java.lang.Integer.parseInt(r2, r5);	 Catch:{ Exception -> 0x00b2 }
        r0.<init>(r2);	 Catch:{ Exception -> 0x00b2 }
        return r0;	 Catch:{ Exception -> 0x00b2 }
    L_0x00a8:
        r0 = new java.lang.Integer;	 Catch:{ Exception -> 0x00b2 }
        r2 = java.lang.Integer.parseInt(r1, r2);	 Catch:{ Exception -> 0x00b2 }
        r0.<init>(r2);	 Catch:{ Exception -> 0x00b2 }
        return r0;
    L_0x00b2:
        r0 = new java.lang.Integer;	 Catch:{ Exception -> 0x00b8 }
        r0.<init>(r1);	 Catch:{ Exception -> 0x00b8 }
        return r0;
    L_0x00b8:
        r0 = new java.lang.Long;	 Catch:{ Exception -> 0x00be }
        r0.<init>(r1);	 Catch:{ Exception -> 0x00be }
        return r0;
    L_0x00be:
        r0 = new java.lang.Double;	 Catch:{ Exception -> 0x00c4 }
        r0.<init>(r1);	 Catch:{ Exception -> 0x00c4 }
        return r0;
    L_0x00c4:
        return r1;
    L_0x00c5:
        r0 = "Missing value";
        r0 = r10.a(r0);
        throw r0;
    L_0x00cc:
        r10.a();
        r0 = new org.json.alipay.b;
        r0.<init>(r10);
        return r0;
    L_0x00d5:
        r10.a();
        r0 = new org.json.alipay.a;
        r0.<init>(r10);
        return r0;
    L_0x00de:
        r1 = new java.lang.StringBuffer;
        r1.<init>();
    L_0x00e3:
        r6 = r10.b();
        if (r6 == 0) goto L_0x0141;
    L_0x00e9:
        r7 = 10;
        if (r6 == r7) goto L_0x0141;
    L_0x00ed:
        r8 = 13;
        if (r6 == r8) goto L_0x0141;
    L_0x00f1:
        r9 = 92;
        if (r6 == r9) goto L_0x0100;
    L_0x00f5:
        if (r6 != r0) goto L_0x00fc;
    L_0x00f7:
        r0 = r1.toString();
        return r0;
    L_0x00fc:
        r1.append(r6);
        goto L_0x00e3;
    L_0x0100:
        r6 = r10.b();
        r9 = 98;
        if (r6 == r9) goto L_0x013d;
    L_0x0108:
        r9 = 102; // 0x66 float:1.43E-43 double:5.04E-322;
        if (r6 == r9) goto L_0x013a;
    L_0x010c:
        r9 = 110; // 0x6e float:1.54E-43 double:5.43E-322;
        if (r6 == r9) goto L_0x0136;
    L_0x0110:
        r7 = 114; // 0x72 float:1.6E-43 double:5.63E-322;
        if (r6 == r7) goto L_0x0132;
    L_0x0114:
        if (r6 == r3) goto L_0x012d;
    L_0x0116:
        r7 = 116; // 0x74 float:1.63E-43 double:5.73E-322;
        if (r6 == r7) goto L_0x012a;
    L_0x011a:
        r7 = 117; // 0x75 float:1.64E-43 double:5.8E-322;
        if (r6 == r7) goto L_0x011f;
    L_0x011e:
        goto L_0x00fc;
    L_0x011f:
        r6 = 4;
        r6 = r10.a(r6);
    L_0x0124:
        r6 = java.lang.Integer.parseInt(r6, r5);
        r6 = (char) r6;
        goto L_0x00fc;
    L_0x012a:
        r6 = 9;
        goto L_0x00fc;
    L_0x012d:
        r6 = r10.a(r4);
        goto L_0x0124;
    L_0x0132:
        r1.append(r8);
        goto L_0x00e3;
    L_0x0136:
        r1.append(r7);
        goto L_0x00e3;
    L_0x013a:
        r6 = 12;
        goto L_0x00fc;
    L_0x013d:
        r1.append(r2);
        goto L_0x00e3;
    L_0x0141:
        r0 = "Unterminated string";
        r0 = r10.a(r0);
        goto L_0x0149;
    L_0x0148:
        throw r0;
    L_0x0149:
        goto L_0x0148;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.c.d():java.lang.Object");
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder(" at character ");
        stringBuilder.append(this.a);
        return stringBuilder.toString();
    }
}
