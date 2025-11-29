package org.eclipse.jetty.util;

import com.fasterxml.jackson.core.C4781d;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.IOException;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import kotlin.jvm.internal.C19594p;
import kotlin.text.C19749ac;

/* renamed from: org.eclipse.jetty.util.r */
/* loaded from: classes.dex */
public class C20966r extends StringTokenizer {

    /* renamed from: a */
    private static final String f65339a = "\t\n\r";

    /* renamed from: l */
    private static final char[] f65340l = new char[32];

    /* renamed from: b */
    private String f65341b;

    /* renamed from: c */
    private String f65342c;

    /* renamed from: d */
    private boolean f65343d;

    /* renamed from: e */
    private boolean f65344e;

    /* renamed from: f */
    private StringBuffer f65345f;

    /* renamed from: g */
    private boolean f65346g;

    /* renamed from: h */
    private int f65347h;

    /* renamed from: i */
    private int f65348i;

    /* renamed from: j */
    private boolean f65349j;

    /* renamed from: k */
    private boolean f65350k;

    /* renamed from: a */
    private static boolean m3018a(char c) {
        return c == 'n' || c == 'r' || c == 't' || c == 'f' || c == 'b' || c == '\\' || c == '/' || c == '\"' || c == 'u';
    }

    @Override // java.util.StringTokenizer
    public int countTokens() {
        return -1;
    }

    public C20966r(String str, String str2, boolean z, boolean z2) {
        super("");
        this.f65342c = f65339a;
        this.f65343d = false;
        this.f65344e = false;
        this.f65346g = false;
        this.f65347h = 0;
        this.f65348i = 0;
        this.f65349j = true;
        this.f65350k = true;
        this.f65341b = str;
        if (str2 != null) {
            this.f65342c = str2;
        }
        this.f65344e = z;
        this.f65343d = z2;
        if (this.f65342c.indexOf(39) >= 0 || this.f65342c.indexOf(34) >= 0) {
            throw new Error("Can't use quotes as delimiters: " + this.f65342c);
        }
        this.f65345f = new StringBuffer(this.f65341b.length() > 1024 ? 512 : this.f65341b.length() / 2);
    }

    public C20966r(String str, String str2, boolean z) {
        this(str, str2, z, false);
    }

    public C20966r(String str, String str2) {
        this(str, str2, false, false);
    }

    public C20966r(String str) {
        this(str, null, false, false);
    }

    @Override // java.util.StringTokenizer
    public boolean hasMoreTokens() {
        if (this.f65346g) {
            return true;
        }
        this.f65348i = this.f65347h;
        char c = 0;
        while (true) {
            boolean z = false;
            while (this.f65347h < this.f65341b.length()) {
                String str = this.f65341b;
                int i = this.f65347h;
                this.f65347h = i + 1;
                char charAt = str.charAt(i);
                if (c != 0) {
                    if (c == 1) {
                        this.f65346g = true;
                        if (this.f65342c.indexOf(charAt) >= 0) {
                            if (this.f65344e) {
                                this.f65347h--;
                            }
                            return this.f65346g;
                        } else if (charAt == '\'' && this.f65350k) {
                            if (this.f65343d) {
                                this.f65345f.append(charAt);
                            }
                            c = 2;
                        } else if (charAt != '\"' || !this.f65349j) {
                            this.f65345f.append(charAt);
                        } else {
                            if (this.f65343d) {
                                this.f65345f.append(charAt);
                            }
                            c = 3;
                        }
                    } else if (c == 2) {
                        this.f65346g = true;
                        if (z) {
                            this.f65345f.append(charAt);
                        } else if (charAt == '\'') {
                            if (this.f65343d) {
                                this.f65345f.append(charAt);
                            }
                            c = 1;
                        } else if (charAt == '\\') {
                            if (this.f65343d) {
                                this.f65345f.append(charAt);
                            }
                            z = true;
                        } else {
                            this.f65345f.append(charAt);
                        }
                    } else if (c != 3) {
                        continue;
                    } else {
                        this.f65346g = true;
                        if (z) {
                            this.f65345f.append(charAt);
                        } else if (charAt == '\"') {
                            if (this.f65343d) {
                                this.f65345f.append(charAt);
                            }
                            c = 1;
                        } else if (charAt == '\\') {
                            if (this.f65343d) {
                                this.f65345f.append(charAt);
                            }
                            z = true;
                        } else {
                            this.f65345f.append(charAt);
                        }
                    }
                } else if (this.f65342c.indexOf(charAt) >= 0) {
                    if (this.f65344e) {
                        this.f65345f.append(charAt);
                        this.f65346g = true;
                        return true;
                    }
                } else if (charAt == '\'' && this.f65350k) {
                    if (this.f65343d) {
                        this.f65345f.append(charAt);
                    }
                    c = 2;
                } else if (charAt != '\"' || !this.f65349j) {
                    this.f65345f.append(charAt);
                    this.f65346g = true;
                    c = 1;
                } else {
                    if (this.f65343d) {
                        this.f65345f.append(charAt);
                    }
                    c = 3;
                }
            }
            return this.f65346g;
        }
    }

    @Override // java.util.StringTokenizer
    public String nextToken() throws NoSuchElementException {
        StringBuffer stringBuffer;
        if (!hasMoreTokens() || (stringBuffer = this.f65345f) == null) {
            throw new NoSuchElementException();
        }
        String stringBuffer2 = stringBuffer.toString();
        this.f65345f.setLength(0);
        this.f65346g = false;
        return stringBuffer2;
    }

    @Override // java.util.StringTokenizer
    public String nextToken(String str) throws NoSuchElementException {
        this.f65342c = str;
        this.f65347h = this.f65348i;
        this.f65345f.setLength(0);
        this.f65346g = false;
        return nextToken();
    }

    @Override // java.util.StringTokenizer, java.util.Enumeration
    public boolean hasMoreElements() {
        return hasMoreTokens();
    }

    @Override // java.util.StringTokenizer, java.util.Enumeration
    public Object nextElement() throws NoSuchElementException {
        return nextToken();
    }

    /* renamed from: a */
    public static String m3014a(String str, String str2) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "\"\"";
        }
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '\\' || charAt == '\"' || charAt == '\'' || Character.isWhitespace(charAt) || str2.indexOf(charAt) >= 0) {
                StringBuffer stringBuffer = new StringBuffer(str.length() + 8);
                m3017a(stringBuffer, str);
                return stringBuffer.toString();
            }
        }
        return str;
    }

    /* renamed from: a */
    public static String m3015a(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "\"\"";
        }
        StringBuffer stringBuffer = new StringBuffer(str.length() + 8);
        m3017a(stringBuffer, str);
        return stringBuffer.toString();
    }

    static {
        Arrays.fill(f65340l, (char) C19594p.f60146b);
        char[] cArr = f65340l;
        cArr[8] = 'b';
        cArr[9] = 't';
        cArr[10] = 'n';
        cArr[12] = 'f';
        cArr[13] = 'r';
    }

    /* renamed from: a */
    public static void m3017a(Appendable appendable, String str) {
        try {
            appendable.append(C19749ac.f60351a);
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (charAt >= ' ') {
                    if (charAt == '\"' || charAt == '\\') {
                        appendable.append('\\');
                    }
                    appendable.append(charAt);
                } else {
                    char c = f65340l[charAt];
                    if (c == 65535) {
                        appendable.append('\\').append('u').append('0').append('0');
                        if (charAt < 16) {
                            appendable.append('0');
                        }
                        appendable.append(Integer.toString(charAt, 16));
                    } else {
                        appendable.append('\\').append(c);
                    }
                }
            }
            appendable.append(C19749ac.f60351a);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static boolean m3016a(Appendable appendable, String str, String str2) {
        for (int i = 0; i < str.length(); i++) {
            if (str2.indexOf(str.charAt(i)) >= 0) {
                m3017a(appendable, str);
                return true;
            }
        }
        try {
            appendable.append(str);
            return false;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    public static String m3010b(String str) {
        return m3013a(str, false);
    }

    /* renamed from: a */
    public static String m3013a(String str, boolean z) {
        char charAt;
        if (str == null) {
            return null;
        }
        if (str.length() < 2 || (charAt = str.charAt(0)) != str.charAt(str.length() - 1)) {
            return str;
        }
        if (!(charAt == '\"' || charAt == '\'')) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() - 2);
        boolean z2 = false;
        for (int i = 1; i < str.length() - 1; i++) {
            char charAt2 = str.charAt(i);
            if (z2) {
                if (z && !m3018a(charAt2)) {
                    sb.append('\\');
                }
                sb.append(charAt2);
                z2 = false;
            } else if (charAt2 == '\\') {
                z2 = true;
            } else {
                sb.append(charAt2);
            }
        }
        return sb.toString();
    }

    /* renamed from: c */
    public static String m3007c(String str) {
        return m3009b(str, false);
    }

    /* renamed from: b */
    public static String m3009b(String str, boolean z) {
        char charAt;
        if (str == null) {
            return null;
        }
        if (str.length() < 2 || (charAt = str.charAt(0)) != str.charAt(str.length() - 1)) {
            return str;
        }
        if (charAt != '\"' && charAt != '\'') {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length() - 2);
        int i = 1;
        boolean z2 = false;
        while (i < str.length() - 1) {
            char charAt2 = str.charAt(i);
            if (z2) {
                if (charAt2 == '\"') {
                    sb.append(C19749ac.f60351a);
                } else if (charAt2 == '/') {
                    sb.append(C4781d.f14060a);
                } else if (charAt2 == '\\') {
                    sb.append('\\');
                } else if (charAt2 == 'b') {
                    sb.append('\b');
                } else if (charAt2 == 'f') {
                    sb.append('\f');
                } else if (charAt2 == 'n') {
                    sb.append('\n');
                } else if (charAt2 == 'r') {
                    sb.append('\r');
                } else if (charAt2 == 't') {
                    sb.append('\t');
                } else if (charAt2 != 'u') {
                    if (z && !m3018a(charAt2)) {
                        sb.append('\\');
                    }
                    sb.append(charAt2);
                } else {
                    int i2 = i + 1;
                    int i3 = i2 + 1;
                    int a = (C20976v.m2952a((byte) str.charAt(i)) << 24) + (C20976v.m2952a((byte) str.charAt(i2)) << C16075n.f50007n);
                    int i4 = i3 + 1;
                    int a2 = a + (C20976v.m2952a((byte) str.charAt(i3)) << 8);
                    i = i4 + 1;
                    sb.append((char) (a2 + C20976v.m2952a((byte) str.charAt(i4))));
                }
                z2 = false;
            } else if (charAt2 == '\\') {
                z2 = true;
            } else {
                sb.append(charAt2);
            }
            i++;
        }
        return sb.toString();
    }

    /* renamed from: a */
    public boolean m3019a() {
        return this.f65349j;
    }

    /* renamed from: a */
    public void m3012a(boolean z) {
        this.f65349j = z;
    }

    /* renamed from: b */
    public boolean m3011b() {
        return this.f65350k;
    }

    /* renamed from: b */
    public void m3008b(boolean z) {
        this.f65350k = z;
    }
}
