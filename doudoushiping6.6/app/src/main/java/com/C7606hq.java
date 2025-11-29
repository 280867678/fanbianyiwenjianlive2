package com;

import com.amazonaws.services.p092s3.internal.Constants;
import com.tencent.bugly.Bugly;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

/* compiled from: ۢۢۖۢۖۖۢۖۢۢۢۢۢۖۖۢۖۖۢۖۖۖۢۖۢۢۢۢۢۖ */
/* renamed from: com.hq */
/* loaded from: classes6.dex */
public class C7606hq implements Closeable, Flushable {

    /* renamed from: h */
    public static final String[] f25359h = new String[128];

    /* renamed from: i */
    public static final String[] f25360i;

    /* renamed from: a */
    public final Writer f25361a;

    /* renamed from: e */
    public boolean f25365e;

    /* renamed from: f */
    public String f25366f;

    /* renamed from: b */
    public int[] f25362b = new int[32];

    /* renamed from: c */
    public int f25363c = 0;

    /* renamed from: d */
    public String f25364d = C16737c.f52579I;

    /* renamed from: g */
    public boolean f25367g = true;

    static {
        for (int i = 0; i <= 31; i++) {
            f25359h[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = f25359h;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f25360i = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C7606hq(Writer writer) {
        m44348a(6);
        if (writer != null) {
            this.f25361a = writer;
            return;
        }
        throw new NullPointerException("out == null");
    }

    /* renamed from: a */
    public final C7606hq m44347a(int i, int i2, char c) {
        int p = mo43520p();
        if (p != i2 && p != i) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.f25366f == null) {
            this.f25363c--;
            this.f25361a.write(c);
            return this;
        } else {
            StringBuilder a = C7565hQ.m44562a("Dangling name: ");
            a.append(this.f25366f);
            throw new IllegalStateException(a.toString());
        }
    }

    /* renamed from: a */
    public C7606hq mo43531a(Boolean bool) {
        if (bool == null) {
            return mo43521o();
        }
        m44343q();
        m44344j();
        this.f25361a.write(bool.booleanValue() ? "true" : Bugly.SDK_IS_DEV);
        return this;
    }

    /* renamed from: a */
    public C7606hq mo43530a(Number number) {
        if (number == null) {
            return mo43521o();
        }
        m44343q();
        String obj = number.toString();
        if (this.f25365e || (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN"))) {
            m44344j();
            this.f25361a.append((CharSequence) obj);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    /* renamed from: a */
    public C7606hq mo43529a(boolean z) {
        m44343q();
        m44344j();
        this.f25361a.write(z ? "true" : Bugly.SDK_IS_DEV);
        return this;
    }

    /* renamed from: a */
    public final void m44348a(int i) {
        int i2 = this.f25363c;
        int[] iArr = this.f25362b;
        if (i2 == iArr.length) {
            this.f25362b = Arrays.copyOf(iArr, i2 * 2);
        }
        int[] iArr2 = this.f25362b;
        int i3 = this.f25363c;
        this.f25363c = i3 + 1;
        iArr2[i3] = i;
    }

    /* renamed from: b */
    public C7606hq mo43528b(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (this.f25366f != null) {
            throw new IllegalStateException();
        } else if (this.f25363c != 0) {
            this.f25366f = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    /* renamed from: b */
    public final void m44346b(int i) {
        this.f25362b[this.f25363c - 1] = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m44345c(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String[] r0 = com.C7606hq.f25359h
            java.io.Writer r1 = r8.f25361a
            r2 = 34
            r1.write(r2)
            int r1 = r9.length()
            r3 = 0
            r4 = 0
        Lf:
            if (r3 >= r1) goto L3e
            char r5 = r9.charAt(r3)
            r6 = 128(0x80, float:1.794E-43)
            if (r5 >= r6) goto L1e
            r5 = r0[r5]
            if (r5 != 0) goto L2b
            goto L3b
        L1e:
            r6 = 8232(0x2028, float:1.1535E-41)
            if (r5 != r6) goto L25
            java.lang.String r5 = "\\u2028"
            goto L2b
        L25:
            r6 = 8233(0x2029, float:1.1537E-41)
            if (r5 != r6) goto L3b
            java.lang.String r5 = "\\u2029"
        L2b:
            if (r4 >= r3) goto L34
            java.io.Writer r6 = r8.f25361a
            int r7 = r3 - r4
            r6.write(r9, r4, r7)
        L34:
            java.io.Writer r4 = r8.f25361a
            r4.write(r5)
            int r4 = r3 + 1
        L3b:
            int r3 = r3 + 1
            goto Lf
        L3e:
            if (r4 >= r1) goto L46
            java.io.Writer r0 = r8.f25361a
            int r1 = r1 - r4
            r0.write(r9, r4, r1)
        L46:
            java.io.Writer r9 = r8.f25361a
            r9.write(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C7606hq.m44345c(java.lang.String):void");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f25361a.close();
        int i = this.f25363c;
        if (i > 1 || (i == 1 && this.f25362b[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f25363c = 0;
    }

    /* renamed from: d */
    public C7606hq mo43527d(String str) {
        if (str == null) {
            return mo43521o();
        }
        m44343q();
        m44344j();
        m44345c(str);
        return this;
    }

    /* renamed from: e */
    public C7606hq mo43526e(long j) {
        m44343q();
        m44344j();
        this.f25361a.write(Long.toString(j));
        return this;
    }

    @Override // java.io.Flushable
    public void flush() {
        if (this.f25363c != 0) {
            this.f25361a.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: j */
    public final void m44344j() {
        int p = mo43520p();
        int i = 2;
        if (p != 1) {
            if (p == 2) {
                this.f25361a.append(',');
                return;
            } else if (p != 4) {
                i = 7;
                if (p != 6) {
                    if (p != 7) {
                        throw new IllegalStateException("Nesting problem.");
                    } else if (!this.f25365e) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                }
            } else {
                this.f25361a.append((CharSequence) this.f25364d);
                m44346b(5);
                return;
            }
        }
        m44346b(i);
    }

    /* renamed from: k */
    public C7606hq mo43525k() {
        m44343q();
        m44344j();
        m44348a(1);
        this.f25361a.write(91);
        return this;
    }

    /* renamed from: l */
    public C7606hq mo43524l() {
        m44343q();
        m44344j();
        m44348a(3);
        this.f25361a.write(123);
        return this;
    }

    /* renamed from: m */
    public C7606hq mo43523m() {
        m44347a(1, 2, ']');
        return this;
    }

    /* renamed from: n */
    public C7606hq mo43522n() {
        m44347a(3, 5, '}');
        return this;
    }

    /* renamed from: o */
    public C7606hq mo43521o() {
        if (this.f25366f != null) {
            if (this.f25367g) {
                m44343q();
            } else {
                this.f25366f = null;
                return this;
            }
        }
        m44344j();
        this.f25361a.write(Constants.f8361n);
        return this;
    }

    /* renamed from: p */
    public final int mo43520p() {
        int i = this.f25363c;
        if (i != 0) {
            return this.f25362b[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    /* renamed from: q */
    public final void m44343q() {
        if (this.f25366f != null) {
            int p = mo43520p();
            if (p == 5) {
                this.f25361a.write(44);
            } else if (p != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            m44346b(4);
            m44345c(this.f25366f);
            this.f25366f = null;
        }
    }
}
