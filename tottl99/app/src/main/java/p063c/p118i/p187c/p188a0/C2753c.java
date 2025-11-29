package p063c.p118i.p187c.p188a0;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* renamed from: c.i.c.a0.c */
/* loaded from: classes.dex */
public class C2753c implements Closeable, Flushable {

    /* renamed from: a */
    private static final String[] f12170a = new String[128];

    /* renamed from: b */
    private static final String[] f12171b;

    /* renamed from: c */
    private final Writer f12172c;

    /* renamed from: f */
    private String f12175f;

    /* renamed from: h */
    private boolean f12177h;

    /* renamed from: i */
    private boolean f12178i;

    /* renamed from: j */
    private String f12179j;

    /* renamed from: d */
    private int[] f12173d = new int[32];

    /* renamed from: e */
    private int f12174e = 0;

    /* renamed from: g */
    private String f12176g = ":";

    /* renamed from: k */
    private boolean f12180k = true;

    static {
        for (int i = 0; i <= 31; i++) {
            f12170a[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f12170a;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f12171b = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C2753c(Writer writer) {
        m13492N(6);
        Objects.requireNonNull(writer, "out == null");
        this.f12172c = writer;
    }

    /* renamed from: C */
    private C2753c m13488C(int i, int i2, String str) {
        int m13491M = m13491M();
        if (m13491M == i2 || m13491M == i) {
            if (this.f12179j != null) {
                throw new IllegalStateException("Dangling name: " + this.f12179j);
            }
            this.f12174e--;
            if (m13491M == i2) {
                m13489J();
            }
            this.f12172c.write(str);
            return this;
        }
        throw new IllegalStateException("Nesting problem.");
    }

    /* renamed from: J */
    private void m13489J() {
        if (this.f12175f == null) {
            return;
        }
        this.f12172c.write("\n");
        int i = this.f12174e;
        for (int i2 = 1; i2 < i; i2++) {
            this.f12172c.write(this.f12175f);
        }
    }

    /* renamed from: L */
    private C2753c m13490L(int i, String str) {
        m13497d();
        m13492N(i);
        this.f12172c.write(str);
        return this;
    }

    /* renamed from: M */
    private int m13491M() {
        int i = this.f12174e;
        if (i != 0) {
            return this.f12173d[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: N */
    private void m13492N(int i) {
        int i2 = this.f12174e;
        int[] iArr = this.f12173d;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f12173d = iArr2;
        }
        int[] iArr3 = this.f12173d;
        int i3 = this.f12174e;
        this.f12174e = i3 + 1;
        iArr3[i3] = i;
    }

    /* renamed from: O */
    private void m13493O(int i) {
        this.f12173d[this.f12174e - 1] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m13494T(String str) {
        String str2;
        String[] strArr = this.f12178i ? f12171b : f12170a;
        this.f12172c.write("\"");
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
                if (i < i2) {
                    this.f12172c.write(str, i, i2 - i);
                }
                this.f12172c.write(str2);
                i = i2 + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                }
                this.f12172c.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.f12172c.write(str, i, length - i);
        }
        this.f12172c.write("\"");
    }

    /* renamed from: Z */
    private void m13495Z() {
        if (this.f12179j != null) {
            m13496b();
            m13494T(this.f12179j);
            this.f12179j = null;
        }
    }

    /* renamed from: b */
    private void m13496b() {
        int m13491M = m13491M();
        if (m13491M == 5) {
            this.f12172c.write(44);
        } else if (m13491M != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m13489J();
        m13493O(4);
    }

    /* renamed from: d */
    private void m13497d() {
        int m13491M = m13491M();
        if (m13491M == 1) {
            m13493O(2);
        } else if (m13491M != 2) {
            if (m13491M == 4) {
                this.f12172c.append((CharSequence) this.f12176g);
                m13493O(5);
                return;
            }
            if (m13491M != 6) {
                if (m13491M != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f12177h) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m13493O(7);
            return;
        } else {
            this.f12172c.append(',');
        }
        m13489J();
    }

    /* renamed from: B */
    public C2753c mo9843B() {
        m13495Z();
        return m13490L(3, "{");
    }

    /* renamed from: D */
    public C2753c mo9844D() {
        return m13488C(1, 2, "]");
    }

    /* renamed from: E */
    public C2753c mo9845E() {
        return m13488C(3, 5, "}");
    }

    /* renamed from: F */
    public final boolean mo9846F() {
        return this.f12180k;
    }

    /* renamed from: G */
    public final boolean mo9847G() {
        return this.f12178i;
    }

    /* renamed from: H */
    public boolean mo9848H() {
        return this.f12177h;
    }

    /* renamed from: I */
    public C2753c mo9849I(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f12179j == null) {
            if (this.f12174e == 0) {
                throw new IllegalStateException("JsonWriter is closed.");
            }
            this.f12179j = str;
            return this;
        }
        throw new IllegalStateException();
    }

    /* renamed from: K */
    public C2753c mo9850K() {
        if (this.f12179j != null) {
            if (!this.f12180k) {
                this.f12179j = null;
                return this;
            }
            m13495Z();
        }
        m13497d();
        this.f12172c.write("null");
        return this;
    }

    /* renamed from: P */
    public final void mo9851P(boolean z) {
        this.f12178i = z;
    }

    /* renamed from: Q */
    public final void mo9852Q(String str) {
        String str2;
        if (str.length() == 0) {
            this.f12175f = null;
            str2 = ":";
        } else {
            this.f12175f = str;
            str2 = ": ";
        }
        this.f12176g = str2;
    }

    /* renamed from: R */
    public final void mo9853R(boolean z) {
        this.f12177h = z;
    }

    /* renamed from: S */
    public final void mo9854S(boolean z) {
        this.f12180k = z;
    }

    /* renamed from: U */
    public C2753c mo9855U(long j) {
        m13495Z();
        m13497d();
        this.f12172c.write(Long.toString(j));
        return this;
    }

    /* renamed from: V */
    public C2753c mo9856V(Boolean bool) {
        if (bool == null) {
            return mo9850K();
        }
        m13495Z();
        m13497d();
        this.f12172c.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* renamed from: W */
    public C2753c mo9857W(Number number) {
        if (number == null) {
            return mo9850K();
        }
        m13495Z();
        String obj = number.toString();
        if (this.f12177h || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
            m13497d();
            this.f12172c.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    /* renamed from: X */
    public C2753c mo9858X(String str) {
        if (str == null) {
            return mo9850K();
        }
        m13495Z();
        m13497d();
        m13494T(str);
        return this;
    }

    /* renamed from: Y */
    public C2753c mo9859Y(boolean z) {
        m13495Z();
        m13497d();
        this.f12172c.write(z ? "true" : "false");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12172c.close();
        int i = this.f12174e;
        if (i > 1 || (i == 1 && this.f12173d[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f12174e = 0;
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f12174e != 0) {
            this.f12172c.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: l */
    public C2753c mo9862l() {
        m13495Z();
        return m13490L(1, "[");
    }
}
