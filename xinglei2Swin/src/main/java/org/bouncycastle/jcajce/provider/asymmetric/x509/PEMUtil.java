package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.io.IOException;
import java.io.InputStream;

class PEMUtil {
    private final Boundaries[] _supportedBoundaries;

    private class Boundaries {
        private final String _footer;
        private final String _header;

        private Boundaries(String str) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("-----BEGIN ");
            stringBuilder.append(str);
            String str2 = "-----";
            stringBuilder.append(str2);
            this._header = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append("-----END ");
            stringBuilder.append(str);
            stringBuilder.append(str2);
            this._footer = stringBuilder.toString();
        }

        public boolean isTheExpectedFooter(String str) {
            return str.startsWith(this._footer);
        }

        public boolean isTheExpectedHeader(String str) {
            return str.startsWith(this._header);
        }
    }

    PEMUtil(String str) {
        Boundaries[] boundariesArr = new Boundaries[3];
        boundariesArr[0] = new Boundaries(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("X509 ");
        stringBuilder.append(str);
        boundariesArr[1] = new Boundaries(stringBuilder.toString());
        boundariesArr[2] = new Boundaries("PKCS7");
        this._supportedBoundaries = boundariesArr;
    }

    private Boundaries getBoundaries(String str) {
        Boundaries boundaries;
        int i = 0;
        while (true) {
            Boundaries[] boundariesArr = this._supportedBoundaries;
            if (i == boundariesArr.length) {
                return null;
            }
            boundaries = boundariesArr[i];
            if (boundaries.isTheExpectedHeader(str)) {
                break;
            } else if (boundaries.isTheExpectedFooter(str)) {
                break;
            } else {
                i++;
            }
        }
        return boundaries;
    }

    private String readLine(InputStream inputStream) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            int read;
            int read2 = inputStream.read();
            if (read2 != 13 && read2 != 10 && read2 >= 0) {
                stringBuffer.append((char) read2);
            } else if (read2 < 0 || stringBuffer.length() != 0) {
                if (read2 >= 0) {
                    return stringBuffer.length() != 0 ? null : stringBuffer.toString();
                } else {
                    if (read2 == 13) {
                        inputStream.mark(1);
                        read = inputStream.read();
                        if (read == 10) {
                            inputStream.mark(1);
                        }
                        if (read > 0) {
                            inputStream.reset();
                        }
                    }
                    return stringBuffer.toString();
                }
            }
        }
        if (read2 >= 0) {
            if (read2 == 13) {
                inputStream.mark(1);
                read = inputStream.read();
                if (read == 10) {
                    inputStream.mark(1);
                }
                if (read > 0) {
                    inputStream.reset();
                }
            }
            return stringBuffer.toString();
        } else if (stringBuffer.length() != 0) {
        }
    }

    org.bouncycastle.asn1.ASN1Sequence readPEMObject(java.io.InputStream r6) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = new java.lang.StringBuffer;
        r0.<init>();
        r1 = 0;
        r2 = r1;
    L_0x0007:
        if (r2 != 0) goto L_0x0024;
    L_0x0009:
        r3 = r5.readLine(r6);
        if (r3 == 0) goto L_0x0024;
    L_0x000f:
        r2 = r5.getBoundaries(r3);
        if (r2 == 0) goto L_0x0007;
    L_0x0015:
        r3 = r2.isTheExpectedHeader(r3);
        if (r3 == 0) goto L_0x001c;
    L_0x001b:
        goto L_0x0007;
    L_0x001c:
        r6 = new java.io.IOException;
        r0 = "malformed PEM data: found footer where header was expected";
        r6.<init>(r0);
        throw r6;
    L_0x0024:
        if (r2 == 0) goto L_0x006e;
    L_0x0026:
        r3 = r1;
    L_0x0027:
        if (r3 != 0) goto L_0x0048;
    L_0x0029:
        r4 = r5.readLine(r6);
        if (r4 == 0) goto L_0x0048;
    L_0x002f:
        r3 = r5.getBoundaries(r4);
        if (r3 == 0) goto L_0x0044;
    L_0x0035:
        r4 = r2.isTheExpectedFooter(r4);
        if (r4 == 0) goto L_0x003c;
    L_0x003b:
        goto L_0x0027;
    L_0x003c:
        r6 = new java.io.IOException;
        r0 = "malformed PEM data: header/footer mismatch";
        r6.<init>(r0);
        throw r6;
    L_0x0044:
        r0.append(r4);
        goto L_0x0027;
    L_0x0048:
        if (r3 == 0) goto L_0x0066;
    L_0x004a:
        r6 = r0.length();
        if (r6 == 0) goto L_0x0065;
    L_0x0050:
        r6 = r0.toString();	 Catch:{ Exception -> 0x005d }
        r6 = org.bouncycastle.util.encoders.Base64.decode(r6);	 Catch:{ Exception -> 0x005d }
        r6 = org.bouncycastle.asn1.ASN1Sequence.getInstance(r6);	 Catch:{ Exception -> 0x005d }
        return r6;
    L_0x005d:
        r6 = new java.io.IOException;
        r0 = "malformed PEM data encountered";
        r6.<init>(r0);
        throw r6;
    L_0x0065:
        return r1;
    L_0x0066:
        r6 = new java.io.IOException;
        r0 = "malformed PEM data: no footer found";
        r6.<init>(r0);
        throw r6;
    L_0x006e:
        r6 = new java.io.IOException;
        r0 = "malformed PEM data: no header found";
        r6.<init>(r0);
        goto L_0x0077;
    L_0x0076:
        throw r6;
    L_0x0077:
        goto L_0x0076;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.jcajce.provider.asymmetric.x509.PEMUtil.readPEMObject(java.io.InputStream):org.bouncycastle.asn1.ASN1Sequence");
    }
}
