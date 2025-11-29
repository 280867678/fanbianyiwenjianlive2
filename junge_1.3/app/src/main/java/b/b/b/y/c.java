package b.b.b.y;

import b.a.a.a.a;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* loaded from: classes.dex */
public class c implements Closeable, Flushable {
    public static final String[] k = new String[128];
    public static final String[] l;

    /* renamed from: b  reason: collision with root package name */
    public final Writer f2559b;

    /* renamed from: e  reason: collision with root package name */
    public String f2562e;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2564g;
    public boolean h;
    public String i;

    /* renamed from: c  reason: collision with root package name */
    public int[] f2560c = new int[32];

    /* renamed from: d  reason: collision with root package name */
    public int f2561d = 0;

    /* renamed from: f  reason: collision with root package name */
    public String f2563f = ":";
    public boolean j = true;

    static {
        for (int i = 0; i <= 31; i++) {
            k[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = k;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        l = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        I(6);
        if (writer != null) {
            this.f2559b = writer;
            return;
        }
        throw new NullPointerException("out == null");
    }

    public c A() {
        P();
        y();
        I(3);
        this.f2559b.write("{");
        return this;
    }

    public final c B(int i, int i2, String str) {
        int H = H();
        if (H != i2 && H != i) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.i == null) {
            this.f2561d--;
            if (H == i2) {
                F();
            }
            this.f2559b.write(str);
            return this;
        } else {
            StringBuilder i3 = a.i("Dangling name: ");
            i3.append(this.i);
            throw new IllegalStateException(i3.toString());
        }
    }

    public c C() {
        B(1, 2, "]");
        return this;
    }

    public c D() {
        B(3, 5, "}");
        return this;
    }

    public c E(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (this.i != null) {
            throw new IllegalStateException();
        } else if (this.f2561d != 0) {
            this.i = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    public final void F() {
        if (this.f2562e != null) {
            this.f2559b.write("\n");
            int i = this.f2561d;
            for (int i2 = 1; i2 < i; i2++) {
                this.f2559b.write(this.f2562e);
            }
        }
    }

    public c G() {
        if (this.i != null) {
            if (this.j) {
                P();
            } else {
                this.i = null;
                return this;
            }
        }
        y();
        this.f2559b.write("null");
        return this;
    }

    public final int H() {
        int i = this.f2561d;
        if (i != 0) {
            return this.f2560c[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void I(int i) {
        int i2 = this.f2561d;
        int[] iArr = this.f2560c;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f2560c = iArr2;
        }
        int[] iArr3 = this.f2560c;
        int i3 = this.f2561d;
        this.f2561d = i3 + 1;
        iArr3[i3] = i;
    }

    public final void J(int i) {
        this.f2560c[this.f2561d - 1] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K(java.lang.String r9) {
        /*
            r8 = this;
            boolean r0 = r8.h
            if (r0 == 0) goto L_0x0007
            java.lang.String[] r0 = b.b.b.y.c.l
            goto L_0x0009
        L_0x0007:
            java.lang.String[] r0 = b.b.b.y.c.k
        L_0x0009:
            java.io.Writer r1 = r8.f2559b
            java.lang.String r2 = "\""
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = 0
        L_0x0016:
            if (r3 >= r1) goto L_0x0045
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L_0x0025
            r5 = r0[r5]
            if (r5 != 0) goto L_0x0032
            goto L_0x0042
        L_0x0025:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L_0x002c
            java.lang.String r5 = "\\u2028"
            goto L_0x0032
        L_0x002c:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L_0x0042
            java.lang.String r5 = "\\u2029"
        L_0x0032:
            if (r4 >= r3) goto L_0x003b
            java.io.Writer r6 = r8.f2559b
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L_0x003b:
            java.io.Writer r4 = r8.f2559b
            r4.write(r5)
            int r4 = r3 + 1
        L_0x0042:
            int r3 = r3 + 1
            goto L_0x0016
        L_0x0045:
            if (r4 >= r1) goto L_0x004d
            java.io.Writer r0 = r8.f2559b
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L_0x004d:
            java.io.Writer r9 = r8.f2559b
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b.b.b.y.c.K(java.lang.String):void");
    }

    public c L(long j) {
        P();
        y();
        this.f2559b.write(Long.toString(j));
        return this;
    }

    public c M(Number number) {
        if (number == null) {
            return G();
        }
        P();
        String obj = number.toString();
        if (this.f2564g || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
            y();
            this.f2559b.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public c N(String str) {
        if (str == null) {
            return G();
        }
        P();
        y();
        K(str);
        return this;
    }

    public c O(boolean z) {
        P();
        y();
        this.f2559b.write(z ? "true" : "false");
        return this;
    }

    public final void P() {
        if (this.i != null) {
            int H = H();
            if (H == 5) {
                this.f2559b.write(44);
            } else if (H != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            F();
            J(4);
            K(this.i);
            this.i = null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2559b.close();
        int i = this.f2561d;
        if (i > 1 || (i == 1 && this.f2560c[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f2561d = 0;
    }

    public void flush() {
        if (this.f2561d != 0) {
            this.f2559b.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void y() {
        int H = H();
        if (H == 1) {
            J(2);
        } else if (H == 2) {
            this.f2559b.append(',');
        } else if (H != 4) {
            if (H != 6) {
                if (H != 7) {
                    throw new IllegalStateException("Nesting problem.");
                } else if (!this.f2564g) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            J(7);
            return;
        } else {
            this.f2559b.append((CharSequence) this.f2563f);
            J(5);
            return;
        }
        F();
    }

    public c z() {
        P();
        y();
        I(1);
        this.f2559b.write("[");
        return this;
    }
}
