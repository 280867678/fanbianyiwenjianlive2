package org.json.alipay;

import com.amazonaws.services.s3.internal.Constants;
import com.seven.movie.common.utils.IOUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* loaded from: classes12.dex */
public final class c {
    private int a;
    private Reader b;
    private char c;
    private boolean d;

    private c(Reader reader) {
        this.b = !reader.markSupported() ? new BufferedReader(reader) : reader;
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
            } catch (IOException e) {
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
        return new JSONException(str + toString());
    }

    public final void a() {
        int i;
        if (this.d || (i = this.a) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.a = i - 1;
        this.d = true;
    }

    public final char b() {
        if (this.d) {
            this.d = false;
            if (this.c != 0) {
                this.a++;
            }
            return this.c;
        }
        try {
            int read = this.b.read();
            if (read <= 0) {
                this.c = (char) 0;
                return (char) 0;
            }
            this.a++;
            this.c = (char) read;
            return this.c;
        } catch (IOException e) {
            throw new JSONException(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0053, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final char c() {
        char b;
        char b2;
        while (true) {
            char b3 = b();
            if (b3 == '/') {
                char b4 = b();
                if (b4 == '*') {
                    while (true) {
                        char b5 = b();
                        if (b5 == 0) {
                            throw a("Unclosed comment");
                        } else if (b5 == '*') {
                            if (b() != '/') {
                                a();
                            }
                        }
                    }
                } else if (b4 != '/') {
                    a();
                    return IOUtils.DIR_SEPARATOR_UNIX;
                } else {
                    do {
                        b = b();
                        if (!(b == '\n' || b == '\r')) {
                        }
                    } while (b != 0);
                }
            } else if (b3 == '#') {
                do {
                    b2 = b();
                    if (!(b2 == '\n' || b2 == '\r')) {
                    }
                } while (b2 != 0);
            } else if (b3 == 0 || b3 > ' ') {
                break;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0148, code lost:
        throw a("Unterminated string");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d() {
        String a;
        char c = c();
        if (c != '\"') {
            if (c != '[') {
                if (c == '{') {
                    a();
                    return new b(this);
                } else if (c != '\'') {
                    if (c != '(') {
                        StringBuffer stringBuffer = new StringBuffer();
                        char c2 = c;
                        while (c2 >= ' ' && ",:]}/\\\"[{;=#".indexOf(c2) < 0) {
                            stringBuffer.append(c2);
                            c2 = b();
                        }
                        a();
                        String trim = stringBuffer.toString().trim();
                        if (trim.equals("")) {
                            throw a("Missing value");
                        } else if (trim.equalsIgnoreCase("true")) {
                            return Boolean.TRUE;
                        } else {
                            if (trim.equalsIgnoreCase("false")) {
                                return Boolean.FALSE;
                            }
                            if (trim.equalsIgnoreCase(Constants.NULL_VERSION_ID)) {
                                return b.a;
                            }
                            if ((c < '0' || c > '9') && c != '.' && c != '-' && c != '+') {
                                return trim;
                            }
                            if (c == '0') {
                                try {
                                    return (trim.length() <= 2 || !(trim.charAt(1) == 'x' || trim.charAt(1) == 'X')) ? new Integer(Integer.parseInt(trim, 8)) : new Integer(Integer.parseInt(trim.substring(2), 16));
                                } catch (Exception unused) {
                                }
                            }
                            try {
                                try {
                                    try {
                                        return new Integer(trim);
                                    } catch (Exception unused2) {
                                        return new Double(trim);
                                    }
                                } catch (Exception unused3) {
                                    return new Long(trim);
                                }
                            } catch (Exception unused4) {
                                return trim;
                            }
                        }
                    }
                }
            }
            a();
            return new a(this);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        while (true) {
            char b = b();
            if (b == 0 || b == '\n' || b == '\r') {
                break;
            }
            if (b == '\\') {
                b = b();
                if (b == 'b') {
                    stringBuffer2.append('\b');
                } else if (b == 'f') {
                    b = '\f';
                } else if (b == 'n') {
                    stringBuffer2.append('\n');
                } else if (b != 'r') {
                    if (b == 'x') {
                        a = a(2);
                    } else if (b == 't') {
                        b = '\t';
                    } else if (b == 'u') {
                        a = a(4);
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

    public final String toString() {
        return " at character " + this.a;
    }
}
