package org.json.alipay;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* renamed from: org.json.alipay.c */
/* loaded from: classes2.dex */
public final class C7058c {

    /* renamed from: a */
    private int f26416a;

    /* renamed from: b */
    private Reader f26417b;

    /* renamed from: c */
    private char f26418c;

    /* renamed from: d */
    private boolean f26419d;

    private C7058c(Reader reader) {
        this.f26417b = !reader.markSupported() ? new BufferedReader(reader) : reader;
        this.f26419d = false;
        this.f26416a = 0;
    }

    public C7058c(String str) {
        this(new StringReader(str));
    }

    /* renamed from: a */
    private String m52a(int i) {
        if (i == 0) {
            return "";
        }
        char[] cArr = new char[i];
        int i2 = 0;
        if (this.f26419d) {
            this.f26419d = false;
            cArr[0] = this.f26418c;
            i2 = 1;
        }
        while (i2 < i) {
            try {
                int read = this.f26417b.read(cArr, i2, i - i2);
                if (read == -1) {
                    break;
                }
                i2 += read;
            } catch (IOException e) {
                throw new JSONException(e);
            }
        }
        this.f26416a += i2;
        if (i2 >= i) {
            this.f26418c = cArr[i - 1];
            return new String(cArr);
        }
        throw m51a("Substring bounds error");
    }

    /* renamed from: a */
    public final JSONException m51a(String str) {
        return new JSONException(str + toString());
    }

    /* renamed from: a */
    public final void m53a() {
        int i;
        if (this.f26419d || (i = this.f26416a) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.f26416a = i - 1;
        this.f26419d = true;
    }

    /* renamed from: b */
    public final char m50b() {
        if (this.f26419d) {
            this.f26419d = false;
            if (this.f26418c != 0) {
                this.f26416a++;
            }
            return this.f26418c;
        }
        try {
            int read = this.f26417b.read();
            if (read <= 0) {
                this.f26418c = (char) 0;
                return (char) 0;
            }
            this.f26416a++;
            this.f26418c = (char) read;
            return this.f26418c;
        } catch (IOException e) {
            throw new JSONException(e);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0053, code lost:
        return r0;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final char m49c() {
        /*
            r5 = this;
        L_0x0000:
            char r0 = r5.m50b()
            r1 = 13
            r2 = 10
            r3 = 47
            if (r0 != r3) goto L_0x003e
            char r0 = r5.m50b()
            r4 = 42
            if (r0 == r4) goto L_0x0025
            if (r0 == r3) goto L_0x001a
            r5.m53a()
            return r3
        L_0x001a:
            char r0 = r5.m50b()
            if (r0 == r2) goto L_0x0000
            if (r0 == r1) goto L_0x0000
            if (r0 != 0) goto L_0x001a
            goto L_0x0000
        L_0x0025:
            char r0 = r5.m50b()
            if (r0 == 0) goto L_0x0037
            if (r0 != r4) goto L_0x0025
            char r0 = r5.m50b()
            if (r0 == r3) goto L_0x0000
            r5.m53a()
            goto L_0x0025
        L_0x0037:
            java.lang.String r0 = "Unclosed comment"
            org.json.alipay.JSONException r0 = r5.m51a(r0)
            throw r0
        L_0x003e:
            r3 = 35
            if (r0 != r3) goto L_0x004d
        L_0x0042:
            char r0 = r5.m50b()
            if (r0 == r2) goto L_0x0000
            if (r0 == r1) goto L_0x0000
            if (r0 != 0) goto L_0x0042
            goto L_0x0000
        L_0x004d:
            if (r0 == 0) goto L_0x0053
            r1 = 32
            if (r0 <= r1) goto L_0x0000
        L_0x0053:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.C7058c.m49c():char");
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x013d, code lost:
        throw m51a("Unterminated string");
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m48d() {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.C7058c.m48d():java.lang.Object");
    }

    public final String toString() {
        return " at character " + this.f26416a;
    }
}
