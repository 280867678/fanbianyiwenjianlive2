package com.google.gson.stream;

import com.alipay.sdk.util.C1705g;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* renamed from: com.google.gson.stream.c */
/* loaded from: classes2.dex */
public class JsonWriter implements Closeable, Flushable {

    /* renamed from: a */
    private static final String[] f25643a = new String[128];

    /* renamed from: b */
    private static final String[] f25644b;

    /* renamed from: c */
    private final Writer f25645c;

    /* renamed from: f */
    private String f25648f;

    /* renamed from: h */
    private boolean f25650h;

    /* renamed from: i */
    private boolean f25651i;

    /* renamed from: j */
    private String f25652j;

    /* renamed from: d */
    private int[] f25646d = new int[32];

    /* renamed from: e */
    private int f25647e = 0;

    /* renamed from: g */
    private String f25649g = ":";

    /* renamed from: k */
    private boolean f25653k = true;

    static {
        for (int i = 0; i <= 31; i++) {
            f25643a[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f25643a;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        f25644b = (String[]) strArr.clone();
        String[] strArr2 = f25644b;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(Writer writer) {
        m16034a(6);
        if (writer != null) {
            this.f25645c = writer;
            return;
        }
        throw new NullPointerException("out == null");
    }

    /* renamed from: c */
    public final void m16021c(String str) {
        if (str.length() == 0) {
            this.f25648f = null;
            this.f25649g = ":";
            return;
        }
        this.f25648f = str;
        this.f25649g = ": ";
    }

    /* renamed from: b */
    public final void m16023b(boolean z) {
        this.f25650h = z;
    }

    /* renamed from: g */
    public boolean m16013g() {
        return this.f25650h;
    }

    /* renamed from: c */
    public final void m16020c(boolean z) {
        this.f25651i = z;
    }

    /* renamed from: h */
    public final boolean m16012h() {
        return this.f25651i;
    }

    /* renamed from: d */
    public final void m16017d(boolean z) {
        this.f25653k = z;
    }

    /* renamed from: i */
    public final boolean m16011i() {
        return this.f25653k;
    }

    /* renamed from: b */
    public JsonWriter mo16026b() throws IOException {
        m16010j();
        return m16032a(1, "[");
    }

    /* renamed from: c */
    public JsonWriter mo16022c() throws IOException {
        return m16033a(1, 2, "]");
    }

    /* renamed from: d */
    public JsonWriter mo16019d() throws IOException {
        m16010j();
        return m16032a(3, "{");
    }

    /* renamed from: e */
    public JsonWriter mo16016e() throws IOException {
        return m16033a(3, 5, C1705g.f11538d);
    }

    /* renamed from: a */
    private JsonWriter m16032a(int i, String str) throws IOException {
        m16007m();
        m16034a(i);
        this.f25645c.write(str);
        return this;
    }

    /* renamed from: a */
    private JsonWriter m16033a(int i, int i2, String str) throws IOException {
        int a = m16036a();
        if (a != i2 && a != i) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.f25652j == null) {
            this.f25647e--;
            if (a == i2) {
                m16009k();
            }
            this.f25645c.write(str);
            return this;
        } else {
            throw new IllegalStateException("Dangling name: " + this.f25652j);
        }
    }

    /* renamed from: a */
    private void m16034a(int i) {
        int i2 = this.f25647e;
        int[] iArr = this.f25646d;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f25646d = iArr2;
        }
        int[] iArr3 = this.f25646d;
        int i3 = this.f25647e;
        this.f25647e = i3 + 1;
        iArr3[i3] = i;
    }

    /* renamed from: a */
    private int m16036a() {
        int i = this.f25647e;
        if (i != 0) {
            return this.f25646d[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: b */
    private void m16025b(int i) {
        this.f25646d[this.f25647e - 1] = i;
    }

    /* renamed from: a */
    public JsonWriter mo16028a(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (this.f25652j != null) {
            throw new IllegalStateException();
        } else if (this.f25647e != 0) {
            this.f25652j = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    /* renamed from: j */
    private void m16010j() throws IOException {
        if (this.f25652j != null) {
            m16008l();
            m16015e(this.f25652j);
            this.f25652j = null;
        }
    }

    /* renamed from: b */
    public JsonWriter mo16024b(String str) throws IOException {
        if (str == null) {
            return mo16014f();
        }
        m16010j();
        m16007m();
        m16015e(str);
        return this;
    }

    /* renamed from: d */
    public JsonWriter m16018d(String str) throws IOException {
        if (str == null) {
            return mo16014f();
        }
        m16010j();
        m16007m();
        this.f25645c.append((CharSequence) str);
        return this;
    }

    /* renamed from: f */
    public JsonWriter mo16014f() throws IOException {
        if (this.f25652j != null) {
            if (this.f25653k) {
                m16010j();
            } else {
                this.f25652j = null;
                return this;
            }
        }
        m16007m();
        this.f25645c.write("null");
        return this;
    }

    /* renamed from: a */
    public JsonWriter mo16027a(boolean z) throws IOException {
        m16010j();
        m16007m();
        this.f25645c.write(z ? "true" : "false");
        return this;
    }

    /* renamed from: a */
    public JsonWriter mo16030a(Boolean bool) throws IOException {
        if (bool == null) {
            return mo16014f();
        }
        m16010j();
        m16007m();
        this.f25645c.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* renamed from: a */
    public JsonWriter mo16035a(double d) throws IOException {
        m16010j();
        if (this.f25650h || (!Double.isNaN(d) && !Double.isInfinite(d))) {
            m16007m();
            this.f25645c.append((CharSequence) Double.toString(d));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
    }

    /* renamed from: a */
    public JsonWriter mo16031a(long j) throws IOException {
        m16010j();
        m16007m();
        this.f25645c.write(Long.toString(j));
        return this;
    }

    /* renamed from: a */
    public JsonWriter mo16029a(Number number) throws IOException {
        if (number == null) {
            return mo16014f();
        }
        m16010j();
        String obj = number.toString();
        if (this.f25650h || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
            m16007m();
            this.f25645c.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public void flush() throws IOException {
        if (this.f25647e != 0) {
            this.f25645c.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f25645c.close();
        int i = this.f25647e;
        if (i > 1 || (i == 1 && this.f25646d[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f25647e = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m16015e(java.lang.String r8) throws java.io.IOException {
        /*
            r7 = this;
            boolean r0 = r7.f25651i
            if (r0 == 0) goto L_0x0007
            java.lang.String[] r0 = com.google.gson.stream.JsonWriter.f25644b
            goto L_0x0009
        L_0x0007:
            java.lang.String[] r0 = com.google.gson.stream.JsonWriter.f25643a
        L_0x0009:
            java.io.Writer r1 = r7.f25645c
            java.lang.String r2 = "\""
            r1.write(r2)
            int r1 = r8.length()
            r2 = 0
            r3 = 0
        L_0x0016:
            if (r2 >= r1) goto L_0x0045
            char r4 = r8.charAt(r2)
            r5 = 128(0x80, float:1.794E-43)
            if (r4 >= r5) goto L_0x0025
            r4 = r0[r4]
            if (r4 != 0) goto L_0x0032
            goto L_0x0042
        L_0x0025:
            r5 = 8232(0x2028, float:1.1535E-41)
            if (r4 != r5) goto L_0x002c
            java.lang.String r4 = "\\u2028"
            goto L_0x0032
        L_0x002c:
            r5 = 8233(0x2029, float:1.1537E-41)
            if (r4 != r5) goto L_0x0042
            java.lang.String r4 = "\\u2029"
        L_0x0032:
            if (r3 >= r2) goto L_0x003b
            java.io.Writer r5 = r7.f25645c
            int r6 = r2 - r3
            r5.write(r8, r3, r6)
        L_0x003b:
            java.io.Writer r3 = r7.f25645c
            r3.write(r4)
            int r3 = r2 + 1
        L_0x0042:
            int r2 = r2 + 1
            goto L_0x0016
        L_0x0045:
            if (r3 >= r1) goto L_0x004d
            java.io.Writer r0 = r7.f25645c
            int r1 = r1 - r3
            r0.write(r8, r3, r1)
        L_0x004d:
            java.io.Writer r8 = r7.f25645c
            java.lang.String r0 = "\""
            r8.write(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonWriter.m16015e(java.lang.String):void");
    }

    /* renamed from: k */
    private void m16009k() throws IOException {
        if (this.f25648f != null) {
            this.f25645c.write("\n");
            int i = this.f25647e;
            for (int i2 = 1; i2 < i; i2++) {
                this.f25645c.write(this.f25648f);
            }
        }
    }

    /* renamed from: l */
    private void m16008l() throws IOException {
        int a = m16036a();
        if (a == 5) {
            this.f25645c.write(44);
        } else if (a != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m16009k();
        m16025b(4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: m */
    private void m16007m() throws IOException {
        switch (m16036a()) {
            case 1:
                m16025b(2);
                m16009k();
                return;
            case 2:
                this.f25645c.append(',');
                m16009k();
                return;
            case 3:
            case 5:
            default:
                throw new IllegalStateException("Nesting problem.");
            case 4:
                this.f25645c.append((CharSequence) this.f25649g);
                m16025b(5);
                return;
            case 6:
                break;
            case 7:
                if (!this.f25650h) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
                break;
        }
        m16025b(7);
    }
}
