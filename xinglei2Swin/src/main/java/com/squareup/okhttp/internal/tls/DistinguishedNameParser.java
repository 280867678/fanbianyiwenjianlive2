package com.squareup.okhttp.internal.tls;

import com.seven.movie.common.utils.IOUtils;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import javax.security.auth.x500.X500Principal;
import kotlin.text.Typography;

final class DistinguishedNameParser {
    private int beg;
    private char[] chars;
    private int cur;
    private final String dn;
    private int end;
    private final int length = this.dn.length();
    private int pos;

    public DistinguishedNameParser(X500Principal x500Principal) {
        this.dn = x500Principal.getName("RFC2253");
    }

    private String nextAT() {
        int i;
        while (true) {
            i = this.pos;
            if (i >= this.length || this.chars[i] != ' ') {
                i = this.pos;
            } else {
                this.pos = i + 1;
            }
        }
        i = this.pos;
        if (i == this.length) {
            return null;
        }
        this.beg = i;
        this.pos = i + 1;
        while (true) {
            i = this.pos;
            if (i >= this.length) {
                break;
            }
            char[] cArr = this.chars;
            if (cArr[i] == '=' || cArr[i] == ' ') {
                break;
            }
            this.pos = i + 1;
        }
        i = this.pos;
        String str = "Unexpected end of DN: ";
        if (i < this.length) {
            char[] cArr2;
            int i2;
            this.end = i;
            if (this.chars[i] == ' ') {
                while (true) {
                    i = this.pos;
                    if (i >= this.length) {
                        break;
                    }
                    cArr = this.chars;
                    if (cArr[i] == '=' || cArr[i] != ' ') {
                        break;
                    }
                    this.pos = i + 1;
                }
                cArr2 = this.chars;
                i2 = this.pos;
                if (cArr2[i2] != '=' || i2 == this.length) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(this.dn);
                    throw new IllegalStateException(stringBuilder.toString());
                }
            }
            this.pos++;
            while (true) {
                i = this.pos;
                if (i >= this.length || this.chars[i] != ' ') {
                    i = this.end;
                    i2 = this.beg;
                } else {
                    this.pos = i + 1;
                }
            }
            i = this.end;
            i2 = this.beg;
            if (i - i2 > 4) {
                cArr2 = this.chars;
                if (cArr2[i2 + 3] == '.' && (cArr2[i2] == 'O' || cArr2[i2] == 'o')) {
                    cArr2 = this.chars;
                    i2 = this.beg;
                    if (cArr2[i2 + 1] == 'I' || cArr2[i2 + 1] == 'i') {
                        cArr2 = this.chars;
                        i2 = this.beg;
                        if (cArr2[i2 + 2] == 'D' || cArr2[i2 + 2] == 'd') {
                            this.beg += 4;
                        }
                    }
                }
            }
            cArr = this.chars;
            int i3 = this.beg;
            return new String(cArr, i3, this.end - i3);
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(this.dn);
        throw new IllegalStateException(stringBuilder.toString());
    }

    private String quotedAV() {
        int i;
        char[] cArr;
        int i2;
        this.pos++;
        this.beg = this.pos;
        this.end = this.beg;
        while (true) {
            i = this.pos;
            if (i != this.length) {
                cArr = this.chars;
                if (cArr[i] == Typography.quote) {
                    break;
                }
                if (cArr[i] == IOUtils.DIR_SEPARATOR_WINDOWS) {
                    cArr[this.end] = getEscaped();
                } else {
                    cArr[this.end] = cArr[i];
                }
                this.pos++;
                this.end++;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unexpected end of DN: ");
                stringBuilder.append(this.dn);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }
        this.pos = i + 1;
        while (true) {
            i = this.pos;
            if (i >= this.length || this.chars[i] != ' ') {
                cArr = this.chars;
                i2 = this.beg;
            } else {
                this.pos = i + 1;
            }
        }
        cArr = this.chars;
        i2 = this.beg;
        return new String(cArr, i2, this.end - i2);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String hexAV() {
        /*
        r6 = this;
        r0 = r6.pos;
        r1 = r0 + 4;
        r2 = r6.length;
        r3 = "Unexpected end of DN: ";
        if (r1 >= r2) goto L_0x00a8;
    L_0x000a:
        r6.beg = r0;
        r0 = r0 + 1;
        r6.pos = r0;
    L_0x0010:
        r0 = r6.pos;
        r1 = r6.length;
        if (r0 == r1) goto L_0x0061;
    L_0x0016:
        r1 = r6.chars;
        r2 = r1[r0];
        r4 = 43;
        if (r2 == r4) goto L_0x0061;
    L_0x001e:
        r2 = r1[r0];
        r4 = 44;
        if (r2 == r4) goto L_0x0061;
    L_0x0024:
        r2 = r1[r0];
        r4 = 59;
        if (r2 != r4) goto L_0x002b;
    L_0x002a:
        goto L_0x0061;
    L_0x002b:
        r2 = r1[r0];
        r4 = 32;
        if (r2 != r4) goto L_0x0048;
    L_0x0031:
        r6.end = r0;
        r0 = r0 + 1;
        r6.pos = r0;
    L_0x0037:
        r0 = r6.pos;
        r1 = r6.length;
        if (r0 >= r1) goto L_0x0065;
    L_0x003d:
        r1 = r6.chars;
        r1 = r1[r0];
        if (r1 != r4) goto L_0x0065;
    L_0x0043:
        r0 = r0 + 1;
        r6.pos = r0;
        goto L_0x0037;
    L_0x0048:
        r2 = r1[r0];
        r5 = 65;
        if (r2 < r5) goto L_0x005a;
    L_0x004e:
        r2 = r1[r0];
        r5 = 70;
        if (r2 > r5) goto L_0x005a;
    L_0x0054:
        r2 = r1[r0];
        r2 = r2 + r4;
        r2 = (char) r2;
        r1[r0] = r2;
    L_0x005a:
        r0 = r6.pos;
        r0 = r0 + 1;
        r6.pos = r0;
        goto L_0x0010;
    L_0x0061:
        r0 = r6.pos;
        r6.end = r0;
    L_0x0065:
        r0 = r6.end;
        r1 = r6.beg;
        r0 = r0 - r1;
        r2 = 5;
        if (r0 < r2) goto L_0x0091;
    L_0x006d:
        r2 = r0 & 1;
        if (r2 == 0) goto L_0x0091;
    L_0x0071:
        r2 = r0 / 2;
        r2 = new byte[r2];
        r3 = 0;
        r1 = r1 + 1;
    L_0x0078:
        r4 = r2.length;
        if (r3 >= r4) goto L_0x0087;
    L_0x007b:
        r4 = r6.getByte(r1);
        r4 = (byte) r4;
        r2[r3] = r4;
        r1 = r1 + 2;
        r3 = r3 + 1;
        goto L_0x0078;
    L_0x0087:
        r1 = new java.lang.String;
        r2 = r6.chars;
        r3 = r6.beg;
        r1.<init>(r2, r3, r0);
        return r1;
    L_0x0091:
        r0 = new java.lang.IllegalStateException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r3);
        r2 = r6.dn;
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1);
        throw r0;
    L_0x00a8:
        r0 = new java.lang.IllegalStateException;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r1.append(r3);
        r2 = r6.dn;
        r1.append(r2);
        r1 = r1.toString();
        r0.<init>(r1);
        goto L_0x00c0;
    L_0x00bf:
        throw r0;
    L_0x00c0:
        goto L_0x00bf;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.tls.DistinguishedNameParser.hexAV():java.lang.String");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String escapedAV() {
        /*
        r8 = this;
        r0 = r8.pos;
        r8.beg = r0;
        r8.end = r0;
    L_0x0006:
        r0 = r8.pos;
        r1 = r8.length;
        if (r0 < r1) goto L_0x0019;
    L_0x000c:
        r0 = new java.lang.String;
        r1 = r8.chars;
        r2 = r8.beg;
        r3 = r8.end;
        r3 = r3 - r2;
        r0.<init>(r1, r2, r3);
        return r0;
    L_0x0019:
        r1 = r8.chars;
        r2 = r1[r0];
        r3 = 44;
        r4 = 43;
        r5 = 59;
        r6 = 32;
        if (r2 == r6) goto L_0x0060;
    L_0x0027:
        if (r2 == r5) goto L_0x0053;
    L_0x0029:
        r5 = 92;
        if (r2 == r5) goto L_0x0040;
    L_0x002d:
        if (r2 == r4) goto L_0x0053;
    L_0x002f:
        if (r2 == r3) goto L_0x0053;
    L_0x0031:
        r2 = r8.end;
        r3 = r2 + 1;
        r8.end = r3;
        r3 = r1[r0];
        r1[r2] = r3;
        r0 = r0 + 1;
        r8.pos = r0;
        goto L_0x0006;
    L_0x0040:
        r0 = r8.end;
        r2 = r0 + 1;
        r8.end = r2;
        r2 = r8.getEscaped();
        r1[r0] = r2;
        r0 = r8.pos;
        r0 = r0 + 1;
        r8.pos = r0;
        goto L_0x0006;
    L_0x0053:
        r0 = new java.lang.String;
        r1 = r8.chars;
        r2 = r8.beg;
        r3 = r8.end;
        r3 = r3 - r2;
        r0.<init>(r1, r2, r3);
        return r0;
    L_0x0060:
        r2 = r8.end;
        r8.cur = r2;
        r0 = r0 + 1;
        r8.pos = r0;
        r0 = r2 + 1;
        r8.end = r0;
        r1[r2] = r6;
    L_0x006e:
        r0 = r8.pos;
        r1 = r8.length;
        if (r0 >= r1) goto L_0x0087;
    L_0x0074:
        r1 = r8.chars;
        r2 = r1[r0];
        if (r2 != r6) goto L_0x0087;
    L_0x007a:
        r2 = r8.end;
        r7 = r2 + 1;
        r8.end = r7;
        r1[r2] = r6;
        r0 = r0 + 1;
        r8.pos = r0;
        goto L_0x006e;
    L_0x0087:
        r0 = r8.pos;
        r1 = r8.length;
        if (r0 == r1) goto L_0x009b;
    L_0x008d:
        r1 = r8.chars;
        r2 = r1[r0];
        if (r2 == r3) goto L_0x009b;
    L_0x0093:
        r2 = r1[r0];
        if (r2 == r4) goto L_0x009b;
    L_0x0097:
        r0 = r1[r0];
        if (r0 != r5) goto L_0x0006;
    L_0x009b:
        r0 = new java.lang.String;
        r1 = r8.chars;
        r2 = r8.beg;
        r3 = r8.cur;
        r3 = r3 - r2;
        r0.<init>(r1, r2, r3);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.tls.DistinguishedNameParser.escapedAV():java.lang.String");
    }

    private char getEscaped() {
        this.pos++;
        int i = this.pos;
        if (i != this.length) {
            char c = this.chars[i];
            if (!(c == ' ' || c == '%' || c == IOUtils.DIR_SEPARATOR_WINDOWS || c == '_' || c == Typography.quote || c == '#')) {
                switch (c) {
                    case '*':
                    case '+':
                    case ',':
                        break;
                    default:
                        switch (c) {
                            case ';':
                            case '<':
                            case '=':
                            case '>':
                                break;
                            default:
                                return getUTF8();
                        }
                }
            }
            return this.chars[this.pos];
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected end of DN: ");
        stringBuilder.append(this.dn);
        throw new IllegalStateException(stringBuilder.toString());
    }

    private char getUTF8() {
        int i = getByte(this.pos);
        this.pos++;
        if (i < 128) {
            return (char) i;
        }
        if (i < 192 || i > 247) {
            return '?';
        }
        int i2;
        if (i <= ErrorCode.EXCEED_LZMA_RETRY_NUM) {
            i &= 31;
            i2 = 1;
        } else if (i <= ErrorCode.DECOUPLE_TPATCH_FAIL) {
            i2 = 2;
            i &= 15;
        } else {
            i2 = 3;
            i &= 7;
        }
        int i3 = 0;
        while (i3 < i2) {
            this.pos++;
            int i4 = this.pos;
            if (i4 != this.length) {
                if (this.chars[i4] == IOUtils.DIR_SEPARATOR_WINDOWS) {
                    this.pos = i4 + 1;
                    i4 = getByte(this.pos);
                    this.pos++;
                    if ((i4 & 192) != 128) {
                        return '?';
                    }
                    i = (i << 6) + (i4 & 63);
                    i3++;
                }
            }
            return '?';
        }
        return (char) i;
    }

    private int getByte(int i) {
        int i2 = i + 1;
        String str = "Malformed DN: ";
        StringBuilder stringBuilder;
        if (i2 < this.length) {
            i = this.chars[i];
            if (i >= 48 && i <= 57) {
                i -= 48;
            } else if (i >= 97 && i <= 102) {
                i -= 87;
            } else if (i < 65 || i > 70) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(this.dn);
                throw new IllegalStateException(stringBuilder.toString());
            } else {
                i -= 55;
            }
            char c = this.chars[i2];
            if (c >= '0' && c <= '9') {
                i2 = c - 48;
            } else if (c >= 'a' && c <= 'f') {
                i2 = c - 87;
            } else if (c < 'A' || c > 'F') {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(this.dn);
                throw new IllegalStateException(stringBuilder.toString());
            } else {
                i2 = c - 55;
            }
            return (i << 4) + i2;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(this.dn);
        throw new IllegalStateException(stringBuilder.toString());
    }

    public String findMostSpecific(String str) {
        this.pos = 0;
        this.beg = 0;
        this.end = 0;
        this.cur = 0;
        this.chars = this.dn.toCharArray();
        String nextAT = nextAT();
        if (nextAT == null) {
            return null;
        }
        while (true) {
            int i = this.pos;
            if (i == this.length) {
                return null;
            }
            char c = this.chars[i];
            String escapedAV = c != Typography.quote ? c != '#' ? (c == '+' || c == ',' || c == ';') ? "" : escapedAV() : hexAV() : quotedAV();
            if (str.equalsIgnoreCase(nextAT)) {
                return escapedAV;
            }
            int i2 = this.pos;
            if (i2 >= this.length) {
                return null;
            }
            char[] cArr = this.chars;
            String str2 = "Malformed DN: ";
            if (cArr[i2] != ',') {
                if (cArr[i2] != ';') {
                    if (cArr[i2] != '+') {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(str2);
                        stringBuilder.append(this.dn);
                        throw new IllegalStateException(stringBuilder.toString());
                    }
                }
            }
            this.pos++;
            nextAT = nextAT();
            if (nextAT == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(this.dn);
                throw new IllegalStateException(stringBuilder.toString());
            }
        }
    }
}
