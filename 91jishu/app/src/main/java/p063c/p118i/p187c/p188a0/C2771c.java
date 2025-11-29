package p063c.p118i.p187c.p188a0;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* renamed from: c.i.c.a0.c */
/* loaded from: classes.dex */
public class C2771c implements Closeable, Flushable {

    /* renamed from: a */
    private static final String[] f12176a = new String[128];

    /* renamed from: b */
    private static final String[] f12177b;

    /* renamed from: c */
    private final Writer f12178c;

    /* renamed from: f */
    private String f12181f;

    /* renamed from: h */
    private boolean f12183h;

    /* renamed from: i */
    private boolean f12184i;

    /* renamed from: j */
    private String f12185j;

    /* renamed from: d */
    private int[] f12179d = new int[32];

    /* renamed from: e */
    private int f12180e = 0;

    /* renamed from: g */
    private String f12182g = ":";

    /* renamed from: k */
    private boolean f12186k = true;

    static {
        for (int i = 0; i <= 31; i++) {
            f12176a[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f12176a;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f12177b = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C2771c(Writer writer) {
        m16063N(6);
        Objects.requireNonNull(writer, "out == null");
        this.f12178c = writer;
    }

    /* renamed from: C */
    private C2771c m16070C(int i, int i2, String str) {
        int m16064M = m16064M();
        if (m16064M == i2 || m16064M == i) {
            if (this.f12185j != null) {
                throw new IllegalStateException("Dangling name: " + this.f12185j);
            }
            this.f12180e--;
            if (m16064M == i2) {
                m16066J();
            }
            this.f12178c.write(str);
            return this;
        }
        throw new IllegalStateException("Nesting problem.");
    }

    /* renamed from: J */
    private void m16066J() {
        if (this.f12181f == null) {
            return;
        }
        this.f12178c.write("\n");
        int i = this.f12180e;
        for (int i2 = 1; i2 < i; i2++) {
            this.f12178c.write(this.f12181f);
        }
    }

    /* renamed from: L */
    private C2771c m16065L(int i, String str) {
        m16054d();
        m16063N(i);
        this.f12178c.write(str);
        return this;
    }

    /* renamed from: M */
    private int m16064M() {
        int i = this.f12180e;
        if (i != 0) {
            return this.f12179d[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: N */
    private void m16063N(int i) {
        int i2 = this.f12180e;
        int[] iArr = this.f12179d;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f12179d = iArr2;
        }
        int[] iArr3 = this.f12179d;
        int i3 = this.f12180e;
        this.f12180e = i3 + 1;
        iArr3[i3] = i;
    }

    /* renamed from: O */
    private void m16062O(int i) {
        this.f12179d[this.f12180e - 1] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m16057T(String str) {
        String str2;
        String[] strArr = this.f12184i ? f12177b : f12176a;
        this.f12178c.write("\"");
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
                if (i < i2) {
                    this.f12178c.write(str, i, i2 - i);
                }
                this.f12178c.write(str2);
                i = i2 + 1;
            } else {
                if (charAt == 8232) {
                    str2 = "\\u2028";
                } else if (charAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                }
                this.f12178c.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.f12178c.write(str, i, length - i);
        }
        this.f12178c.write("\"");
    }

    /* renamed from: Z */
    private void m16056Z() {
        if (this.f12185j != null) {
            m16055b();
            m16057T(this.f12185j);
            this.f12185j = null;
        }
    }

    /* renamed from: b */
    private void m16055b() {
        int m16064M = m16064M();
        if (m16064M == 5) {
            this.f12178c.write(44);
        } else if (m16064M != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m16066J();
        m16062O(4);
    }

    /* renamed from: d */
    private void m16054d() {
        int m16064M = m16064M();
        if (m16064M == 1) {
            m16062O(2);
        } else if (m16064M != 2) {
            if (m16064M == 4) {
                this.f12178c.append((CharSequence) this.f12182g);
                m16062O(5);
                return;
            }
            if (m16064M != 6) {
                if (m16064M != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (!this.f12183h) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m16062O(7);
            return;
        } else {
            this.f12178c.append(',');
        }
        m16066J();
    }

    /* renamed from: B */
    public C2771c mo15881B() {
        m16056Z();
        return m16065L(3, "{");
    }

    /* renamed from: D */
    public C2771c mo15880D() {
        return m16070C(1, 2, "]");
    }

    /* renamed from: E */
    public C2771c mo15879E() {
        return m16070C(3, 5, "}");
    }

    /* renamed from: F */
    public final boolean m16069F() {
        return this.f12186k;
    }

    /* renamed from: G */
    public final boolean m16068G() {
        return this.f12184i;
    }

    /* renamed from: H */
    public boolean m16067H() {
        return this.f12183h;
    }

    /* renamed from: I */
    public C2771c mo15878I(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f12185j == null) {
            if (this.f12180e == 0) {
                throw new IllegalStateException("JsonWriter is closed.");
            }
            this.f12185j = str;
            return this;
        }
        throw new IllegalStateException();
    }

    /* renamed from: K */
    public C2771c mo15877K() {
        if (this.f12185j != null) {
            if (!this.f12186k) {
                this.f12185j = null;
                return this;
            }
            m16056Z();
        }
        m16054d();
        this.f12178c.write("null");
        return this;
    }

    /* renamed from: P */
    public final void m16061P(boolean z) {
        this.f12184i = z;
    }

    /* renamed from: Q */
    public final void m16060Q(String str) {
        String str2;
        if (str.length() == 0) {
            this.f12181f = null;
            str2 = ":";
        } else {
            this.f12181f = str;
            str2 = ": ";
        }
        this.f12182g = str2;
    }

    /* renamed from: R */
    public final void m16059R(boolean z) {
        this.f12183h = z;
    }

    /* renamed from: S */
    public final void m16058S(boolean z) {
        this.f12186k = z;
    }

    /* renamed from: U */
    public C2771c mo15876U(long j) {
        m16056Z();
        m16054d();
        this.f12178c.write(Long.toString(j));
        return this;
    }

    /* renamed from: V */
    public C2771c mo15875V(Boolean bool) {
        if (bool == null) {
            return mo15877K();
        }
        m16056Z();
        m16054d();
        this.f12178c.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* renamed from: W */
    public C2771c mo15874W(Number number) {
        if (number == null) {
            return mo15877K();
        }
        m16056Z();
        String obj = number.toString();
        if (this.f12183h || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
            m16054d();
            this.f12178c.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    /* renamed from: X */
    public C2771c mo15873X(String str) {
        if (str == null) {
            return mo15877K();
        }
        m16056Z();
        m16054d();
        m16057T(str);
        return this;
    }

    /* renamed from: Y */
    public C2771c mo15872Y(boolean z) {
        m16056Z();
        m16054d();
        this.f12178c.write(z ? "true" : "false");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12178c.close();
        int i = this.f12180e;
        if (i > 1 || (i == 1 && this.f12179d[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f12180e = 0;
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f12180e != 0) {
            this.f12178c.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: l */
    public C2771c mo15868l() {
        m16056Z();
        return m16065L(1, "[");
    }
}
