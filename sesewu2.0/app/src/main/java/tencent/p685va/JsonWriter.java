package tencent.p685va;

import androidx.recyclerview.widget.RecyclerView;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;
import java.util.Objects;
import tencent.p583s1.outline;

/* renamed from: tencent.va.c */
/* loaded from: classes.dex */
public class JsonWriter implements Closeable, Flushable {

    /* renamed from: j */
    public static final String[] f22543j = new String[RecyclerView.AbstractC0155d0.FLAG_IGNORE];

    /* renamed from: k */
    public static final String[] f22544k;

    /* renamed from: a */
    public final Writer f22545a;

    /* renamed from: d */
    public String f22548d;

    /* renamed from: f */
    public boolean f22550f;

    /* renamed from: g */
    public boolean f22551g;

    /* renamed from: h */
    public String f22552h;

    /* renamed from: b */
    public int[] f22546b = new int[32];

    /* renamed from: c */
    public int f22547c = 0;

    /* renamed from: e */
    public String f22549e = ":";

    /* renamed from: i */
    public boolean f22553i = true;

    static {
        for (int i = 0; i <= 31; i++) {
            f22543j[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f22543j;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f22544k = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(Writer writer) {
        m2245l0(6);
        Objects.requireNonNull(writer, "out == null");
        this.f22545a = writer;
    }

    /* renamed from: Q */
    public final JsonWriter m2253Q(int i, int i2, char c) {
        int k0 = m2246k0();
        if (k0 != i2 && k0 != i) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.f22552h == null) {
            this.f22547c--;
            if (k0 == i2) {
                m2249a0();
            }
            this.f22545a.write(c);
            return this;
        } else {
            StringBuilder T = outline.m3646T("Dangling name: ");
            T.append(this.f22552h);
            throw new IllegalStateException(T.toString());
        }
    }

    /* renamed from: S */
    public JsonWriter mo2252S() {
        m2253Q(1, 2, ']');
        return this;
    }

    /* renamed from: T */
    public JsonWriter mo2251T() {
        m2253Q(3, 5, '}');
        return this;
    }

    /* renamed from: W */
    public JsonWriter mo2250W(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f22552h != null) {
            throw new IllegalStateException();
        } else if (this.f22547c != 0) {
            this.f22552h = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    /* renamed from: a0 */
    public final void m2249a0() {
        if (this.f22548d != null) {
            this.f22545a.write(10);
            int i = this.f22547c;
            for (int i2 = 1; i2 < i; i2++) {
                this.f22545a.write(this.f22548d);
            }
        }
    }

    /* renamed from: b */
    public final void m2248b() {
        int k0 = m2246k0();
        if (k0 == 1) {
            m2244m0(2);
            m2249a0();
        } else if (k0 == 2) {
            this.f22545a.append(',');
            m2249a0();
        } else if (k0 != 4) {
            if (k0 != 6) {
                if (k0 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                } else if (!this.f22550f) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m2244m0(7);
        } else {
            this.f22545a.append((CharSequence) this.f22549e);
            m2244m0(5);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f22545a.close();
        int i = this.f22547c;
        if (i > 1 || (i == 1 && this.f22546b[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f22547c = 0;
    }

    /* renamed from: d0 */
    public JsonWriter mo2247d0() {
        if (this.f22552h != null) {
            if (this.f22553i) {
                m2235t0();
            } else {
                this.f22552h = null;
                return this;
            }
        }
        m2248b();
        this.f22545a.write("null");
        return this;
    }

    public void flush() {
        if (this.f22547c != 0) {
            this.f22545a.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: k0 */
    public final int m2246k0() {
        int i = this.f22547c;
        if (i != 0) {
            return this.f22546b[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: l0 */
    public final void m2245l0(int i) {
        int i2 = this.f22547c;
        int[] iArr = this.f22546b;
        if (i2 == iArr.length) {
            this.f22546b = Arrays.copyOf(iArr, i2 * 2);
        }
        int[] iArr2 = this.f22546b;
        int i3 = this.f22547c;
        this.f22547c = i3 + 1;
        iArr2[i3] = i;
    }

    /* renamed from: m0 */
    public final void m2244m0(int i) {
        this.f22546b[this.f22547c - 1] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* renamed from: n0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2243n0(java.lang.String r9) {
        /*
            r8 = this;
            boolean r0 = r8.f22551g
            if (r0 == 0) goto L7
            java.lang.String[] r0 = tencent.p685va.JsonWriter.f22544k
            goto L9
        L7:
            java.lang.String[] r0 = tencent.p685va.JsonWriter.f22543j
        L9:
            java.io.Writer r1 = r8.f22545a
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = r3
        L16:
            if (r3 >= r1) goto L45
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L25
            r5 = r0[r5]
            if (r5 != 0) goto L32
            goto L42
        L25:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L2c
            java.lang.String r5 = "\\u2028"
            goto L32
        L2c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L42
            java.lang.String r5 = "\\u2029"
        L32:
            if (r4 >= r3) goto L3b
            java.io.Writer r6 = r8.f22545a
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f22545a
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f22545a
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f22545a
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p685va.JsonWriter.m2243n0(java.lang.String):void");
    }

    /* renamed from: o0 */
    public JsonWriter mo2242o0(long j) {
        m2235t0();
        m2248b();
        this.f22545a.write(Long.toString(j));
        return this;
    }

    /* renamed from: p0 */
    public JsonWriter mo2241p0(Boolean bool) {
        if (bool == null) {
            return mo2247d0();
        }
        m2235t0();
        m2248b();
        this.f22545a.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* renamed from: q */
    public JsonWriter mo2240q() {
        m2235t0();
        m2248b();
        m2245l0(1);
        this.f22545a.write(91);
        return this;
    }

    /* renamed from: q0 */
    public JsonWriter mo2239q0(Number number) {
        if (number == null) {
            return mo2247d0();
        }
        m2235t0();
        String obj = number.toString();
        if (this.f22550f || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
            m2248b();
            this.f22545a.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    /* renamed from: r0 */
    public JsonWriter mo2238r0(String str) {
        if (str == null) {
            return mo2247d0();
        }
        m2235t0();
        m2248b();
        m2243n0(str);
        return this;
    }

    /* renamed from: s */
    public JsonWriter mo2237s() {
        m2235t0();
        m2248b();
        m2245l0(3);
        this.f22545a.write(123);
        return this;
    }

    /* renamed from: s0 */
    public JsonWriter mo2236s0(boolean z) {
        m2235t0();
        m2248b();
        this.f22545a.write(z ? "true" : "false");
        return this;
    }

    /* renamed from: t0 */
    public final void m2235t0() {
        if (this.f22552h != null) {
            int k0 = m2246k0();
            if (k0 == 5) {
                this.f22545a.write(44);
            } else if (k0 != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            m2249a0();
            m2244m0(4);
            m2243n0(this.f22552h);
            this.f22552h = null;
        }
    }
}
