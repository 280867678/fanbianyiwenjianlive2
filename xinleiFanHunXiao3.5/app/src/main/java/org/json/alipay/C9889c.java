package org.json.alipay;

import com.amazonaws.services.p025s3.internal.Constants;
import com.seven.movie.common.utils.IOUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* renamed from: org.json.alipay.c */
/* loaded from: classes14.dex */
public final class C9889c {

    /* renamed from: a */
    private int f4657a;

    /* renamed from: b */
    private Reader f4658b;

    /* renamed from: c */
    private char f4659c;

    /* renamed from: d */
    private boolean f4660d;

    private C9889c(Reader reader) {
        this.f4658b = !reader.markSupported() ? new BufferedReader(reader) : reader;
        this.f4660d = false;
        this.f4657a = 0;
    }

    public C9889c(String str) {
        this(new StringReader(str));
    }

    /* renamed from: a */
    private String m50a(int i) {
        if (i == 0) {
            return "";
        }
        char[] cArr = new char[i];
        int i2 = 0;
        if (this.f4660d) {
            this.f4660d = false;
            cArr[0] = this.f4659c;
            i2 = 1;
        }
        while (i2 < i) {
            try {
                int read = this.f4658b.read(cArr, i2, i - i2);
                if (read == -1) {
                    break;
                }
                i2 += read;
            } catch (IOException e) {
                throw new JSONException(e);
            }
        }
        this.f4657a += i2;
        if (i2 >= i) {
            this.f4659c = cArr[i - 1];
            return new String(cArr);
        }
        throw m49a("Substring bounds error");
    }

    /* renamed from: a */
    public final JSONException m49a(String str) {
        return new JSONException(str + toString());
    }

    /* renamed from: a */
    public final void m51a() {
        int i;
        if (this.f4660d || (i = this.f4657a) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.f4657a = i - 1;
        this.f4660d = true;
    }

    /* renamed from: b */
    public final char m48b() {
        if (this.f4660d) {
            this.f4660d = false;
            if (this.f4659c != 0) {
                this.f4657a++;
            }
            return this.f4659c;
        }
        try {
            int read = this.f4658b.read();
            if (read <= 0) {
                this.f4659c = (char) 0;
                return (char) 0;
            }
            this.f4657a++;
            this.f4659c = (char) read;
            return this.f4659c;
        } catch (IOException e) {
            throw new JSONException(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0053, code lost:
        return r0;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final char m47c() {
        char b;
        char b2;
        while (true) {
            char b3 = m48b();
            if (b3 == '/') {
                char b4 = m48b();
                if (b4 == '*') {
                    while (true) {
                        char b5 = m48b();
                        if (b5 == 0) {
                            throw m49a("Unclosed comment");
                        } else if (b5 == '*') {
                            if (m48b() != '/') {
                                m51a();
                            }
                        }
                    }
                } else if (b4 != '/') {
                    m51a();
                    return IOUtils.DIR_SEPARATOR_UNIX;
                } else {
                    do {
                        b = m48b();
                        if (!(b == '\n' || b == '\r')) {
                        }
                    } while (b != 0);
                }
            } else if (b3 == '#') {
                do {
                    b2 = m48b();
                    if (!(b2 == '\n' || b2 == '\r')) {
                    }
                } while (b2 != 0);
            } else if (b3 == 0 || b3 > ' ') {
                break;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0148, code lost:
        throw m49a("Unterminated string");
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m46d() {
        String a;
        char c = m47c();
        if (c != '\"') {
            if (c != '[') {
                if (c == '{') {
                    m51a();
                    return new C9887b(this);
                } else if (c != '\'') {
                    if (c != '(') {
                        StringBuffer stringBuffer = new StringBuffer();
                        char c2 = c;
                        while (c2 >= ' ' && ",:]}/\\\"[{;=#".indexOf(c2) < 0) {
                            stringBuffer.append(c2);
                            c2 = m48b();
                        }
                        m51a();
                        String trim = stringBuffer.toString().trim();
                        if (trim.equals("")) {
                            throw m49a("Missing value");
                        } else if (trim.equalsIgnoreCase("true")) {
                            return Boolean.TRUE;
                        } else {
                            if (trim.equalsIgnoreCase("false")) {
                                return Boolean.FALSE;
                            }
                            if (trim.equalsIgnoreCase(Constants.NULL_VERSION_ID)) {
                                return C9887b.f4655a;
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
            m51a();
            return new C9886a(this);
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        while (true) {
            char b = m48b();
            if (b == 0 || b == '\n' || b == '\r') {
                break;
            }
            if (b == '\\') {
                b = m48b();
                if (b == 'b') {
                    stringBuffer2.append('\b');
                } else if (b == 'f') {
                    b = '\f';
                } else if (b == 'n') {
                    stringBuffer2.append('\n');
                } else if (b != 'r') {
                    if (b == 'x') {
                        a = m50a(2);
                    } else if (b == 't') {
                        b = '\t';
                    } else if (b == 'u') {
                        a = m50a(4);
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
        return " at character " + this.f4657a;
    }
}
