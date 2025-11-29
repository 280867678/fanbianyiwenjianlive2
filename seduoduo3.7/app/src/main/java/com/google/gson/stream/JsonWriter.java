package com.google.gson.stream;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class JsonWriter implements Closeable, Flushable {

    /* renamed from: a */
    public static final String[] f27930a = new String[128];

    /* renamed from: b */
    public static final String[] f27931b;

    /* renamed from: c */
    public final Writer f27932c;

    /* renamed from: f */
    public String f27935f;

    /* renamed from: h */
    public boolean f27937h;

    /* renamed from: i */
    public boolean f27938i;

    /* renamed from: j */
    public String f27939j;

    /* renamed from: d */
    public int[] f27933d = new int[32];

    /* renamed from: e */
    public int f27934e = 0;

    /* renamed from: g */
    public String f27936g = ":";

    /* renamed from: k */
    public boolean f27940k = true;

    static {
        for (int i = 0; i <= 31; i++) {
            f27930a[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f27930a;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        f27931b = (String[]) strArr.clone();
        String[] strArr2 = f27931b;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(Writer writer) {
        m15183a(6);
        if (writer != null) {
            this.f27932c = writer;
            return;
        }
        throw new NullPointerException("out == null");
    }

    /* renamed from: S */
    public JsonWriter mo15187S() throws IOException {
        if (this.f27939j != null) {
            if (this.f27940k) {
                m15185U();
            } else {
                this.f27939j = null;
                return this;
            }
        }
        m15175b();
        this.f27932c.write("null");
        return this;
    }

    /* renamed from: T */
    public final int mo15186T() {
        int i = this.f27934e;
        if (i != 0) {
            return this.f27933d[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: U */
    public final void m15185U() throws IOException {
        if (this.f27939j != null) {
            m15184a();
            m15165f(this.f27939j);
            this.f27939j = null;
        }
    }

    /* renamed from: a */
    public final void m15176a(boolean z) {
        this.f27938i = z;
    }

    /* renamed from: b */
    public final void m15174b(boolean z) {
        this.f27937h = z;
    }

    /* renamed from: c */
    public final void m15172c(boolean z) {
        this.f27940k = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f27932c.close();
        int i = this.f27934e;
        if (i > 1 || (i == 1 && this.f27933d[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f27934e = 0;
    }

    /* renamed from: d */
    public JsonWriter mo15171d() throws IOException {
        m15185U();
        m15182a(3, '{');
        return this;
    }

    /* renamed from: e */
    public final void m15167e(String str) {
        if (str.length() == 0) {
            this.f27935f = null;
            this.f27936g = ":";
            return;
        }
        this.f27935f = str;
        this.f27936g = ": ";
    }

    /* renamed from: f */
    public JsonWriter mo15166f() throws IOException {
        m15181a(3, 5, '}');
        return this;
    }

    public void flush() throws IOException {
        if (this.f27934e != 0) {
            this.f27932c.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: g */
    public final boolean m15164g() {
        return this.f27940k;
    }

    /* renamed from: h */
    public final boolean m15162h() {
        return this.f27938i;
    }

    /* renamed from: i */
    public boolean m15161i() {
        return this.f27937h;
    }

    /* renamed from: j */
    public final void m15160j() throws IOException {
        if (this.f27935f != null) {
            this.f27932c.write(10);
            int i = this.f27934e;
            for (int i2 = 1; i2 < i; i2++) {
                this.f27932c.write(this.f27935f);
            }
        }
    }

    /* renamed from: a */
    public final JsonWriter m15182a(int i, char c) throws IOException {
        m15175b();
        m15183a(i);
        this.f27932c.write(c);
        return this;
    }

    /* renamed from: b */
    public final void m15175b() throws IOException {
        int T = mo15186T();
        if (T == 1) {
            m15168e(2);
            m15160j();
        } else if (T == 2) {
            this.f27932c.append(',');
            m15160j();
        } else if (T != 4) {
            if (T != 6) {
                if (T != 7) {
                    throw new IllegalStateException("Nesting problem.");
                } else if (!this.f27937h) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            m15168e(7);
        } else {
            this.f27932c.append((CharSequence) this.f27936g);
            m15168e(5);
        }
    }

    /* renamed from: c */
    public JsonWriter mo15173c() throws IOException {
        m15185U();
        m15182a(1, '[');
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m15165f(java.lang.String r9) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r8.f27938i
            if (r0 == 0) goto L7
            java.lang.String[] r0 = com.google.gson.stream.JsonWriter.f27931b
            goto L9
        L7:
            java.lang.String[] r0 = com.google.gson.stream.JsonWriter.f27930a
        L9:
            java.io.Writer r1 = r8.f27932c
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = 0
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
            java.io.Writer r6 = r8.f27932c
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L3b:
            java.io.Writer r4 = r8.f27932c
            r4.write(r5)
            int r4 = r3 + 1
        L42:
            int r3 = r3 + 1
            goto L16
        L45:
            if (r4 >= r1) goto L4d
            java.io.Writer r0 = r8.f27932c
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L4d:
            java.io.Writer r9 = r8.f27932c
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonWriter.m15165f(java.lang.String):void");
    }

    /* renamed from: g */
    public JsonWriter mo15163g(String str) throws IOException {
        if (str == null) {
            return mo15187S();
        }
        m15185U();
        m15175b();
        m15165f(str);
        return this;
    }

    /* renamed from: d */
    public JsonWriter mo15170d(boolean z) throws IOException {
        m15185U();
        m15175b();
        this.f27932c.write(z ? "true" : "false");
        return this;
    }

    /* renamed from: a */
    public final JsonWriter m15181a(int i, int i2, char c) throws IOException {
        int T = mo15186T();
        if (T != i2 && T != i) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.f27939j == null) {
            this.f27934e--;
            if (T == i2) {
                m15160j();
            }
            this.f27932c.write(c);
            return this;
        } else {
            throw new IllegalStateException("Dangling name: " + this.f27939j);
        }
    }

    /* renamed from: e */
    public JsonWriter mo15169e() throws IOException {
        m15181a(1, 2, ']');
        return this;
    }

    /* renamed from: e */
    public final void m15168e(int i) {
        this.f27933d[this.f27934e - 1] = i;
    }

    /* renamed from: a */
    public final void m15183a(int i) {
        int i2 = this.f27934e;
        int[] iArr = this.f27933d;
        if (i2 == iArr.length) {
            this.f27933d = Arrays.copyOf(iArr, i2 * 2);
        }
        int[] iArr2 = this.f27933d;
        int i3 = this.f27934e;
        this.f27934e = i3 + 1;
        iArr2[i3] = i;
    }

    /* renamed from: a */
    public JsonWriter mo15177a(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (this.f27939j != null) {
            throw new IllegalStateException();
        } else if (this.f27934e != 0) {
            this.f27939j = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    /* renamed from: a */
    public JsonWriter mo15179a(Boolean bool) throws IOException {
        if (bool == null) {
            return mo15187S();
        }
        m15185U();
        m15175b();
        this.f27932c.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* renamed from: a */
    public JsonWriter mo15180a(long j) throws IOException {
        m15185U();
        m15175b();
        this.f27932c.write(Long.toString(j));
        return this;
    }

    /* renamed from: a */
    public JsonWriter mo15178a(Number number) throws IOException {
        if (number == null) {
            return mo15187S();
        }
        m15185U();
        String obj = number.toString();
        if (this.f27937h || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
            m15175b();
            this.f27932c.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    /* renamed from: a */
    public final void m15184a() throws IOException {
        int T = mo15186T();
        if (T == 5) {
            this.f27932c.write(44);
        } else if (T != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m15160j();
        m15168e(4);
    }
}
