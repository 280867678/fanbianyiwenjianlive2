package org.json.alipay;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* renamed from: org.json.alipay.c */
public final class C5026c {

    /* renamed from: a */
    private int f3042a;

    /* renamed from: b */
    private Reader f3043b;

    /* renamed from: c */
    private char f3044c;

    /* renamed from: d */
    private boolean f3045d;

    private C5026c(Reader reader) {
        this.f3043b = !reader.markSupported() ? new BufferedReader(reader) : reader;
        this.f3045d = false;
        this.f3042a = 0;
    }

    public C5026c(String str) {
        this(new StringReader(str));
    }

    /* renamed from: a */
    private String m3337a(int i) {
        if (i == 0) {
            return "";
        }
        char[] cArr = new char[i];
        int i2 = 0;
        if (this.f3045d) {
            this.f3045d = false;
            cArr[0] = this.f3044c;
            i2 = 1;
        }
        while (i2 < i) {
            try {
                int read = this.f3043b.read(cArr, i2, i - i2);
                if (read == -1) {
                    break;
                }
                i2 += read;
            } catch (IOException e) {
                throw new JSONException(e);
            }
        }
        this.f3042a += i2;
        if (i2 >= i) {
            this.f3044c = cArr[i - 1];
            return new String(cArr);
        }
        throw mo58957a("Substring bounds error");
    }

    /* renamed from: a */
    public final JSONException mo58957a(String str) {
        return new JSONException(str + toString());
    }

    /* renamed from: a */
    public final void mo58958a() {
        int i;
        if (this.f3045d || (i = this.f3042a) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.f3042a = i - 1;
        this.f3045d = true;
    }

    /* renamed from: b */
    public final char mo58959b() {
        if (this.f3045d) {
            this.f3045d = false;
            if (this.f3044c != 0) {
                this.f3042a++;
            }
            return this.f3044c;
        }
        try {
            int read = this.f3043b.read();
            if (read <= 0) {
                this.f3044c = 0;
                return 0;
            }
            this.f3042a++;
            this.f3044c = (char) read;
            return this.f3044c;
        } catch (IOException e) {
            throw new JSONException(e);
        }
    }

    /* renamed from: c */
    public final char mo58960c() {
        char b;
        char b2;
        char b3;
        while (true) {
            b = mo58959b();
            if (b == '/') {
                char b4 = mo58959b();
                if (b4 != '*') {
                    if (b4 == '/') {
                        do {
                            b3 = mo58959b();
                            if (b3 == '\n' || b3 == '\r') {
                                break;
                            }
                        } while (b3 != 0);
                    } else {
                        mo58958a();
                        return '/';
                    }
                } else {
                    while (true) {
                        char b5 = mo58959b();
                        if (b5 != 0) {
                            if (b5 == '*') {
                                if (mo58959b() == '/') {
                                    break;
                                }
                                mo58958a();
                            }
                        } else {
                            throw mo58957a("Unclosed comment");
                        }
                    }
                }
            } else if (b == '#') {
                do {
                    b2 = mo58959b();
                    if (b2 == '\n' || b2 == '\r') {
                        break;
                    }
                } while (b2 != 0);
            } else if (b == 0 || b > ' ') {
                return b;
            }
        }
        return b;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:56|57|58) */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:(2:42|(2:51|52)(3:48|49|50))|53|54|55) */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00bd, code lost:
        return new java.lang.Long(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00c3, code lost:
        return new java.lang.Double(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00c4, code lost:
        return r1;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x00b2 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:56:0x00b8 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x00be */
    /* renamed from: d */
    public final Object mo58961d() {
        String a;
        char c = mo58960c();
        if (c != '\"') {
            if (c != '[') {
                if (c == '{') {
                    mo58958a();
                    return new C5024b(this);
                } else if (c != '\'') {
                    if (c != '(') {
                        StringBuffer stringBuffer = new StringBuffer();
                        char c2 = c;
                        while (c2 >= ' ' && ",:]}/\\\"[{;=#".indexOf(c2) < 0) {
                            stringBuffer.append(c2);
                            c2 = mo58959b();
                        }
                        mo58958a();
                        String trim = stringBuffer.toString().trim();
                        if (trim.equals("")) {
                            throw mo58957a("Missing value");
                        } else if (trim.equalsIgnoreCase("true")) {
                            return Boolean.TRUE;
                        } else {
                            if (trim.equalsIgnoreCase("false")) {
                                return Boolean.FALSE;
                            }
                            if (trim.equalsIgnoreCase("null")) {
                                return C5024b.f3040a;
                            }
                            if ((c < '0' || c > '9') && c != '.' && c != '-' && c != '+') {
                                return trim;
                            }
                            if (c == '0') {
                                return (trim.length() <= 2 || !(trim.charAt(1) == 'x' || trim.charAt(1) == 'X')) ? new Integer(Integer.parseInt(trim, 8)) : new Integer(Integer.parseInt(trim.substring(2), 16));
                            }
                            return new Integer(trim);
                        }
                    }
                }
            }
            mo58958a();
            return new C5023a(this);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        while (true) {
            char b = mo58959b();
            if (b != 0 && b != '\n' && b != '\r') {
                if (b == '\\') {
                    b = mo58959b();
                    if (b == 'b') {
                        stringBuffer2.append('\b');
                    } else if (b == 'f') {
                        b = '\f';
                    } else if (b == 'n') {
                        stringBuffer2.append('\n');
                    } else if (b != 'r') {
                        if (b == 'x') {
                            a = m3337a(2);
                        } else if (b == 't') {
                            b = '\t';
                        } else if (b == 'u') {
                            a = m3337a(4);
                        }
                        b = (char) Integer.parseInt(a, 16);
                    } else {
                        stringBuffer2.append('\r');
                    }
                } else if (b == c) {
                    return stringBuffer2.toString();
                }
                stringBuffer2.append(b);
            }
        }
        throw mo58957a("Unterminated string");
    }

    public final String toString() {
        return " at character " + this.f3042a;
    }
}
