package com.google.gson.stream;

import com.alipay.sdk.util.g;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* compiled from: JsonWriter.java */
/* loaded from: classes.dex */
public class c implements Closeable, Flushable {
    private static final String[] x0 = new String[128];
    private static final String[] y0;
    private final Writer o0;
    private String r0;
    private boolean t0;
    private boolean u0;
    private String v0;
    private int[] p0 = new int[32];
    private int q0 = 0;
    private String s0 = ":";
    private boolean w0 = true;

    static {
        for (int i = 0; i <= 31; i++) {
            x0[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = x0;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        y0 = (String[]) strArr.clone();
        String[] strArr2 = y0;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        h(6);
        if (writer != null) {
            this.o0 = writer;
            return;
        }
        throw new NullPointerException("out == null");
    }

    private void Y() throws IOException {
        int b0 = b0();
        if (b0 == 5) {
            this.o0.write(44);
        } else if (b0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        a0();
        i(4);
    }

    private void Z() throws IOException {
        int b0 = b0();
        if (b0 == 1) {
            i(2);
            a0();
        } else if (b0 == 2) {
            this.o0.append(',');
            a0();
        } else if (b0 != 4) {
            if (b0 != 6) {
                if (b0 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                } else if (!this.t0) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            i(7);
        } else {
            this.o0.append((CharSequence) this.s0);
            i(5);
        }
    }

    private c a(int i, int i2, String str) throws IOException {
        int b0 = b0();
        if (b0 != i2 && b0 != i) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.v0 == null) {
            this.q0--;
            if (b0 == i2) {
                a0();
            }
            this.o0.write(str);
            return this;
        } else {
            throw new IllegalStateException("Dangling name: " + this.v0);
        }
    }

    private void a0() throws IOException {
        if (this.r0 != null) {
            this.o0.write("\n");
            int i = this.q0;
            for (int i2 = 1; i2 < i; i2++) {
                this.o0.write(this.r0);
            }
        }
    }

    private c b(int i, String str) throws IOException {
        Z();
        h(i);
        this.o0.write(str);
        return this;
    }

    private int b0() {
        int i = this.q0;
        if (i != 0) {
            return this.p0[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void c0() throws IOException {
        if (this.v0 != null) {
            Y();
            i(this.v0);
            this.v0 = null;
        }
    }

    private void h(int i) {
        int i2 = this.q0;
        int[] iArr = this.p0;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.p0 = iArr2;
        }
        int[] iArr3 = this.p0;
        int i3 = this.q0;
        this.q0 = i3 + 1;
        iArr3[i3] = i;
    }

    private void i(int i) {
        this.p0[this.q0 - 1] = i;
    }

    public c Q() throws IOException {
        c0();
        return b(1, "[");
    }

    public c R() throws IOException {
        c0();
        return b(3, "{");
    }

    public c S() throws IOException {
        return a(1, 2, "]");
    }

    public c T() throws IOException {
        return a(3, 5, g.f3195d);
    }

    public final boolean U() {
        return this.w0;
    }

    public final boolean V() {
        return this.u0;
    }

    public boolean W() {
        return this.t0;
    }

    public c X() throws IOException {
        if (this.v0 != null) {
            if (this.w0) {
                c0();
            } else {
                this.v0 = null;
                return this;
            }
        }
        Z();
        this.o0.write("null");
        return this;
    }

    public final void c(boolean z) {
        this.u0 = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.o0.close();
        int i = this.q0;
        if (i > 1 || (i == 1 && this.p0[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.q0 = 0;
    }

    public final void d(boolean z) {
        this.t0 = z;
    }

    public final void e(boolean z) {
        this.w0 = z;
    }

    public c f(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (this.v0 != null) {
            throw new IllegalStateException();
        } else if (this.q0 != 0) {
            this.v0 = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    public void flush() throws IOException {
        if (this.q0 != 0) {
            this.o0.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void g(String str) {
        if (str.length() == 0) {
            this.r0 = null;
            this.s0 = ":";
            return;
        }
        this.r0 = str;
        this.s0 = ": ";
    }

    public c m(long j) throws IOException {
        c0();
        Z();
        this.o0.write(Long.toString(j));
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void i(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.u0
            if (r0 == 0) goto L_0x0007
            java.lang.String[] r0 = com.google.gson.stream.c.y0
            goto L_0x0009
        L_0x0007:
            java.lang.String[] r0 = com.google.gson.stream.c.x0
        L_0x0009:
            java.io.Writer r1 = r8.o0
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
            java.io.Writer r6 = r8.o0
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L_0x003b:
            java.io.Writer r4 = r8.o0
            r4.write(r5)
            int r4 = r3 + 1
        L_0x0042:
            int r3 = r3 + 1
            goto L_0x0016
        L_0x0045:
            if (r4 >= r1) goto L_0x004d
            java.io.Writer r0 = r8.o0
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L_0x004d:
            java.io.Writer r9 = r8.o0
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.c.i(java.lang.String):void");
    }

    public c e(String str) throws IOException {
        if (str == null) {
            return X();
        }
        c0();
        Z();
        this.o0.append((CharSequence) str);
        return this;
    }

    public c h(String str) throws IOException {
        if (str == null) {
            return X();
        }
        c0();
        Z();
        i(str);
        return this;
    }

    public c f(boolean z) throws IOException {
        c0();
        Z();
        this.o0.write(z ? "true" : "false");
        return this;
    }

    public c a(Boolean bool) throws IOException {
        if (bool == null) {
            return X();
        }
        c0();
        Z();
        this.o0.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public c a(double d2) throws IOException {
        c0();
        if (this.t0 || (!Double.isNaN(d2) && !Double.isInfinite(d2))) {
            Z();
            this.o0.append((CharSequence) Double.toString(d2));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d2);
    }

    public c a(Number number) throws IOException {
        if (number == null) {
            return X();
        }
        c0();
        String obj = number.toString();
        if (this.t0 || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
            Z();
            this.o0.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }
}
