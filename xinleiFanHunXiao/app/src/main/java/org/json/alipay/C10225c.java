package org.json.alipay;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* renamed from: org.json.alipay.c */
/* loaded from: classes12.dex */
public final class C10225c {

    /* renamed from: a */
    private int f5621a;

    /* renamed from: b */
    private Reader f5622b;

    /* renamed from: c */
    private char f5623c;

    /* renamed from: d */
    private boolean f5624d;

    private C10225c(Reader reader) {
        this.f5622b = !reader.markSupported() ? new BufferedReader(reader) : reader;
        this.f5624d = false;
        this.f5621a = 0;
    }

    public C10225c(String str) {
        this(new StringReader(str));
    }

    /* renamed from: a */
    private String m50a(int i) {
        if (i == 0) {
            return "";
        }
        char[] cArr = new char[i];
        int i2 = 0;
        if (this.f5624d) {
            this.f5624d = false;
            cArr[0] = this.f5623c;
            i2 = 1;
        }
        while (i2 < i) {
            try {
                int read = this.f5622b.read(cArr, i2, i - i2);
                if (read == -1) {
                    break;
                }
                i2 += read;
            } catch (IOException e) {
                throw new JSONException(e);
            }
        }
        this.f5621a += i2;
        if (i2 >= i) {
            this.f5623c = cArr[i - 1];
            return new String(cArr);
        }
        throw m49a("Substring bounds error");
    }

    /* renamed from: a */
    public final JSONException m49a(String str) {
        return new JSONException(str + toString());
    }

    /* renamed from: a */
    public final void m51a() {
        int i;
        if (this.f5624d || (i = this.f5621a) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.f5621a = i - 1;
        this.f5624d = true;
    }

    /* renamed from: b */
    public final char m48b() {
        if (this.f5624d) {
            this.f5624d = false;
            if (this.f5623c != 0) {
                this.f5621a++;
            }
            return this.f5623c;
        }
        try {
            int read = this.f5622b.read();
            if (read <= 0) {
                this.f5623c = (char) 0;
                return (char) 0;
            }
            this.f5621a++;
            this.f5623c = (char) read;
            return this.f5623c;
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
    public final char m47c() {
        /*
            r5 = this;
        L0:
            char r0 = r5.m48b()
            r1 = 13
            r2 = 10
            r3 = 47
            if (r0 != r3) goto L3e
            char r0 = r5.m48b()
            r4 = 42
            if (r0 == r4) goto L25
            if (r0 == r3) goto L1a
            r5.m51a()
            return r3
        L1a:
            char r0 = r5.m48b()
            if (r0 == r2) goto L0
            if (r0 == r1) goto L0
            if (r0 != 0) goto L1a
            goto L0
        L25:
            char r0 = r5.m48b()
            if (r0 == 0) goto L37
            if (r0 != r4) goto L25
            char r0 = r5.m48b()
            if (r0 == r3) goto L0
            r5.m51a()
            goto L25
        L37:
            java.lang.String r0 = "Unclosed comment"
            org.json.alipay.JSONException r0 = r5.m49a(r0)
            throw r0
        L3e:
            r3 = 35
            if (r0 != r3) goto L4d
        L42:
            char r0 = r5.m48b()
            if (r0 == r2) goto L0
            if (r0 == r1) goto L0
            if (r0 != 0) goto L42
            goto L0
        L4d:
            if (r0 == 0) goto L53
            r1 = 32
            if (r0 <= r1) goto L0
        L53:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.C10225c.m47c():char");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0148, code lost:
        throw m49a("Unterminated string");
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m46d() {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.C10225c.m46d():java.lang.Object");
    }

    public final String toString() {
        return " at character " + this.f5621a;
    }
}
