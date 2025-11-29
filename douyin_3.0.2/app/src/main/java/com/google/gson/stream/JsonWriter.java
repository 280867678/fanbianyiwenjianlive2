package com.google.gson.stream;

import com.alipay.sdk.util.C1493g;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* renamed from: com.google.gson.stream.c */
/* loaded from: classes.dex */
public class JsonWriter implements Closeable, Flushable {

    /* renamed from: a */
    private static final String[] f23617a = new String[128];

    /* renamed from: b */
    private static final String[] f23618b;

    /* renamed from: c */
    private final Writer f23619c;

    /* renamed from: f */
    private String f23622f;

    /* renamed from: h */
    private boolean f23624h;

    /* renamed from: i */
    private boolean f23625i;

    /* renamed from: j */
    private String f23626j;

    /* renamed from: d */
    private int[] f23620d = new int[32];

    /* renamed from: e */
    private int f23621e = 0;

    /* renamed from: g */
    private String f23623g = ":";

    /* renamed from: k */
    private boolean f23627k = true;

    static {
        for (int i = 0; i <= 31; i++) {
            f23617a[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f23617a;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        f23618b = (String[]) strArr.clone();
        String[] strArr2 = f23618b;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public JsonWriter(Writer writer) {
        m13449a(6);
        if (writer != null) {
            this.f23619c = writer;
            return;
        }
        throw new NullPointerException("out == null");
    }

    /* renamed from: c */
    public final void m13436c(String str) {
        if (str.length() == 0) {
            this.f23622f = null;
            this.f23623g = ":";
            return;
        }
        this.f23622f = str;
        this.f23623g = ": ";
    }

    /* renamed from: b */
    public final void m13438b(boolean z) {
        this.f23624h = z;
    }

    /* renamed from: g */
    public boolean m13428g() {
        return this.f23624h;
    }

    /* renamed from: c */
    public final void m13435c(boolean z) {
        this.f23625i = z;
    }

    /* renamed from: h */
    public final boolean m13427h() {
        return this.f23625i;
    }

    /* renamed from: d */
    public final void m13432d(boolean z) {
        this.f23627k = z;
    }

    /* renamed from: i */
    public final boolean m13426i() {
        return this.f23627k;
    }

    /* renamed from: b */
    public JsonWriter mo13441b() throws IOException {
        m13425j();
        return m13447a(1, "[");
    }

    /* renamed from: c */
    public JsonWriter mo13437c() throws IOException {
        return m13448a(1, 2, "]");
    }

    /* renamed from: d */
    public JsonWriter mo13434d() throws IOException {
        m13425j();
        return m13447a(3, "{");
    }

    /* renamed from: e */
    public JsonWriter mo13431e() throws IOException {
        return m13448a(3, 5, C1493g.f10008d);
    }

    /* renamed from: a */
    private JsonWriter m13447a(int i, String str) throws IOException {
        m13422m();
        m13449a(i);
        this.f23619c.write(str);
        return this;
    }

    /* renamed from: a */
    private JsonWriter m13448a(int i, int i2, String str) throws IOException {
        int a = m13451a();
        if (a != i2 && a != i) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.f23626j == null) {
            this.f23621e--;
            if (a == i2) {
                m13424k();
            }
            this.f23619c.write(str);
            return this;
        } else {
            throw new IllegalStateException("Dangling name: " + this.f23626j);
        }
    }

    /* renamed from: a */
    private void m13449a(int i) {
        int i2 = this.f23621e;
        int[] iArr = this.f23620d;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f23620d = iArr2;
        }
        int[] iArr3 = this.f23620d;
        int i3 = this.f23621e;
        this.f23621e = i3 + 1;
        iArr3[i3] = i;
    }

    /* renamed from: a */
    private int m13451a() {
        int i = this.f23621e;
        if (i != 0) {
            return this.f23620d[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: b */
    private void m13440b(int i) {
        this.f23620d[this.f23621e - 1] = i;
    }

    /* renamed from: a */
    public JsonWriter mo13443a(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (this.f23626j != null) {
            throw new IllegalStateException();
        } else if (this.f23621e != 0) {
            this.f23626j = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    /* renamed from: j */
    private void m13425j() throws IOException {
        if (this.f23626j != null) {
            m13423l();
            m13430e(this.f23626j);
            this.f23626j = null;
        }
    }

    /* renamed from: b */
    public JsonWriter mo13439b(String str) throws IOException {
        if (str == null) {
            return mo13429f();
        }
        m13425j();
        m13422m();
        m13430e(str);
        return this;
    }

    /* renamed from: d */
    public JsonWriter m13433d(String str) throws IOException {
        if (str == null) {
            return mo13429f();
        }
        m13425j();
        m13422m();
        this.f23619c.append((CharSequence) str);
        return this;
    }

    /* renamed from: f */
    public JsonWriter mo13429f() throws IOException {
        if (this.f23626j != null) {
            if (this.f23627k) {
                m13425j();
            } else {
                this.f23626j = null;
                return this;
            }
        }
        m13422m();
        this.f23619c.write("null");
        return this;
    }

    /* renamed from: a */
    public JsonWriter mo13442a(boolean z) throws IOException {
        m13425j();
        m13422m();
        this.f23619c.write(z ? "true" : "false");
        return this;
    }

    /* renamed from: a */
    public JsonWriter mo13445a(Boolean bool) throws IOException {
        if (bool == null) {
            return mo13429f();
        }
        m13425j();
        m13422m();
        this.f23619c.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    /* renamed from: a */
    public JsonWriter mo13450a(double d) throws IOException {
        m13425j();
        if (this.f23624h || (!Double.isNaN(d) && !Double.isInfinite(d))) {
            m13422m();
            this.f23619c.append((CharSequence) Double.toString(d));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
    }

    /* renamed from: a */
    public JsonWriter mo13446a(long j) throws IOException {
        m13425j();
        m13422m();
        this.f23619c.write(Long.toString(j));
        return this;
    }

    /* renamed from: a */
    public JsonWriter mo13444a(Number number) throws IOException {
        if (number == null) {
            return mo13429f();
        }
        m13425j();
        String obj = number.toString();
        if (this.f23624h || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
            m13422m();
            this.f23619c.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public void flush() throws IOException {
        if (this.f23621e != 0) {
            this.f23619c.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f23619c.close();
        int i = this.f23621e;
        if (i > 1 || (i == 1 && this.f23620d[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f23621e = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m13430e(java.lang.String r8) throws java.io.IOException {
        /*
            r7 = this;
            boolean r0 = r7.f23625i
            if (r0 == 0) goto L_0x0007
            java.lang.String[] r0 = com.google.gson.stream.JsonWriter.f23618b
            goto L_0x0009
        L_0x0007:
            java.lang.String[] r0 = com.google.gson.stream.JsonWriter.f23617a
        L_0x0009:
            java.io.Writer r1 = r7.f23619c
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
            java.io.Writer r5 = r7.f23619c
            int r6 = r2 - r3
            r5.write(r8, r3, r6)
        L_0x003b:
            java.io.Writer r3 = r7.f23619c
            r3.write(r4)
            int r3 = r2 + 1
        L_0x0042:
            int r2 = r2 + 1
            goto L_0x0016
        L_0x0045:
            if (r3 >= r1) goto L_0x004d
            java.io.Writer r0 = r7.f23619c
            int r1 = r1 - r3
            r0.write(r8, r3, r1)
        L_0x004d:
            java.io.Writer r8 = r7.f23619c
            java.lang.String r0 = "\""
            r8.write(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.stream.JsonWriter.m13430e(java.lang.String):void");
    }

    /* renamed from: k */
    private void m13424k() throws IOException {
        if (this.f23622f != null) {
            this.f23619c.write("\n");
            int i = this.f23621e;
            for (int i2 = 1; i2 < i; i2++) {
                this.f23619c.write(this.f23622f);
            }
        }
    }

    /* renamed from: l */
    private void m13423l() throws IOException {
        int a = m13451a();
        if (a == 5) {
            this.f23619c.write(44);
        } else if (a != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        m13424k();
        m13440b(4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: m */
    private void m13422m() throws IOException {
        switch (m13451a()) {
            case 1:
                m13440b(2);
                m13424k();
                return;
            case 2:
                this.f23619c.append(',');
                m13424k();
                return;
            case 3:
            case 5:
            default:
                throw new IllegalStateException("Nesting problem.");
            case 4:
                this.f23619c.append((CharSequence) this.f23623g);
                m13440b(5);
                return;
            case 6:
                break;
            case 7:
                if (!this.f23624h) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
                break;
        }
        m13440b(7);
    }
}
