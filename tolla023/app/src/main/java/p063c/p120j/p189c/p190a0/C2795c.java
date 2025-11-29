package p063c.p120j.p189c.p190a0;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* renamed from: c.j.c.a0.c */
/* loaded from: classes.dex */
public class C2795c implements Closeable, Flushable {

    /* renamed from: a */
    private static final String[] f12204a = new String[128];

    /* renamed from: b */
    private static final String[] f12205b;

    /* renamed from: c */
    private final Writer f12206c;

    /* renamed from: f */
    private String f12209f;

    /* renamed from: h */
    private boolean f12211h;

    /* renamed from: i */
    private boolean f12212i;

    /* renamed from: j */
    private String f12213j;

    /* renamed from: d */
    private int[] f12207d = new int[32];

    /* renamed from: e */
    private int f12208e = 0;

    /* renamed from: g */
    private String f12210g = ":";

    /* renamed from: k */
    private boolean f12214k = true;

    static {
        for (int i = 0; i <= 31; i++) {
            f12204a[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f12204a;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f12205b = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C2795c(Writer writer) {
        m17070P(6);
        Objects.requireNonNull(writer, "out == null");
        this.f12206c = writer;
    }

    /* renamed from: E */
    private C2795c m17077E(int i, int i2, String str) {
        int m17071O = m17071O();
        if (m17071O == i2 || m17071O == i) {
            if (this.f12213j != null) {
                throw new IllegalStateException("Dangling name: " + this.f12213j);
            }
            this.f12208e--;
            if (m17071O == i2) {
                m17073L();
            }
            this.f12206c.write(str);
            return this;
        }
        throw new IllegalStateException("Nesting problem.");
    }

    /* renamed from: L */
    private void m17073L() {
        if (this.f12209f == null) {
            return;
        }
        this.f12206c.write("\n");
        int i = this.f12208e;
        for (int i2 = 1; i2 < i; i2++) {
            this.f12206c.write(this.f12209f);
        }
    }

    /* renamed from: N */
    private C2795c m17072N(int i, String str) {
        m17061d();
        m17070P(i);
        this.f12206c.write(str);
        return this;
    }

    /* renamed from: O */
    private int m17071O() {
        int i = this.f12208e;
        if (i != 0) {
            return this.f12207d[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: P */
    private void m17070P(int i) {
        int i2 = this.f12208e;
        int[] iArr = this.f12207d;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f12207d = iArr2;
        }
        int[] iArr3 = this.f12207d;
        int i3 = this.f12208e;
        this.f12208e = i3 + 1;
        iArr3[i3] = i;
    }

    /* renamed from: Q */
    private void m17069Q(int i) {
        this.f12207d[this.f12208e - 1] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m17064V(String str) {
        String str2;
        String[] strArr = this.f12212i ? f12205b : f12204a;
        this.f12206c.write("\"");
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
                if (i < i2) {
                    this.f12206c.write(str, i, i2 - i);
                }
                this.f12206c.write(str2);
                i = i2 + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                }
                this.f12206c.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.f12206c.write(str, i, length - i);
        }
        this.f12206c.write("\"");
    }

    /* renamed from: b */
    private void m17063b() {
        int m17071O = m17071O();
        if (m17071O == 5) {
            this.f12206c.write(44);
        } else if (m17071O != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m17073L();
        m17069Q(4);
    }

    /* renamed from: b0 */
    private void m17062b0() {
        if (this.f12213j != null) {
            m17063b();
            m17064V(this.f12213j);
            this.f12213j = null;
        }
    }

    /* renamed from: d */
    private void m17061d() {
        int m17071O = m17071O();
        if (m17071O == 1) {
            m17069Q(2);
        } else if (m17071O != 2) {
            if (m17071O == 4) {
                this.f12206c.append((CharSequence) this.f12210g);
                m17069Q(5);
                return;
            }
            if (m17071O != 6) {
                if (m17071O != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f12211h) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m17069Q(7);
            return;
        } else {
            this.f12206c.append(',');
        }
        m17073L();
    }

    /* renamed from: D */
    public C2795c mo16888D() {
        m17062b0();
        return m17072N(3, "{");
    }

    /* renamed from: F */
    public C2795c mo16887F() {
        return m17077E(1, 2, "]");
    }

    /* renamed from: G */
    public C2795c mo16886G() {
        return m17077E(3, 5, "}");
    }

    /* renamed from: H */
    public final boolean m17076H() {
        return this.f12214k;
    }

    /* renamed from: I */
    public final boolean m17075I() {
        return this.f12212i;
    }

    /* renamed from: J */
    public boolean m17074J() {
        return this.f12211h;
    }

    /* renamed from: K */
    public C2795c mo16885K(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f12213j == null) {
            if (this.f12208e == 0) {
                throw new IllegalStateException("JsonWriter is closed.");
            }
            this.f12213j = str;
            return this;
        }
        throw new IllegalStateException();
    }

    /* renamed from: M */
    public C2795c mo16884M() {
        if (this.f12213j != null) {
            if (!this.f12214k) {
                this.f12213j = null;
                return this;
            }
            m17062b0();
        }
        m17061d();
        this.f12206c.write("null");
        return this;
    }

    /* renamed from: R */
    public final void m17068R(boolean z) {
        this.f12212i = z;
    }

    /* renamed from: S */
    public final void m17067S(String str) {
        String str2;
        if (str.length() == 0) {
            this.f12209f = null;
            str2 = ":";
        } else {
            this.f12209f = str;
            str2 = ": ";
        }
        this.f12210g = str2;
    }

    /* renamed from: T */
    public final void m17066T(boolean z) {
        this.f12211h = z;
    }

    /* renamed from: U */
    public final void m17065U(boolean z) {
        this.f12214k = z;
    }

    /* renamed from: W */
    public C2795c mo16883W(long j) {
        m17062b0();
        m17061d();
        this.f12206c.write(Long.toString(j));
        return this;
    }

    /* renamed from: X */
    public C2795c mo16882X(Boolean bool) {
        if (bool == null) {
            return mo16884M();
        }
        m17062b0();
        m17061d();
        this.f12206c.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* renamed from: Y */
    public C2795c mo16881Y(Number number) {
        if (number == null) {
            return mo16884M();
        }
        m17062b0();
        String obj = number.toString();
        if (this.f12211h || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
            m17061d();
            this.f12206c.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    /* renamed from: Z */
    public C2795c mo16880Z(String str) {
        if (str == null) {
            return mo16884M();
        }
        m17062b0();
        m17061d();
        m17064V(str);
        return this;
    }

    /* renamed from: a0 */
    public C2795c mo16879a0(boolean z) {
        m17062b0();
        m17061d();
        this.f12206c.write(z ? "true" : "false");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12206c.close();
        int i = this.f12208e;
        if (i > 1 || (i == 1 && this.f12207d[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f12208e = 0;
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f12208e != 0) {
            this.f12206c.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: n */
    public C2795c mo16875n() {
        m17062b0();
        return m17072N(1, "[");
    }
}
