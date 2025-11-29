package org.json.alipay;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* renamed from: org.json.alipay.c */
/* loaded from: classes.dex */
public final class C21193c {

    /* renamed from: a */
    private int f65792a;

    /* renamed from: b */
    private Reader f65793b;

    /* renamed from: c */
    private char f65794c;

    /* renamed from: d */
    private boolean f65795d;

    private C21193c(Reader reader) {
        this.f65793b = !reader.markSupported() ? new BufferedReader(reader) : reader;
        this.f65795d = false;
        this.f65792a = 0;
    }

    public C21193c(String str) {
        this(new StringReader(str));
    }

    /* renamed from: a */
    private String m2555a(int i) {
        if (i == 0) {
            return "";
        }
        char[] cArr = new char[i];
        int i2 = 0;
        if (this.f65795d) {
            this.f65795d = false;
            cArr[0] = this.f65794c;
            i2 = 1;
        }
        while (i2 < i) {
            try {
                int read = this.f65793b.read(cArr, i2, i - i2);
                if (read == -1) {
                    break;
                }
                i2 += read;
            } catch (IOException e) {
                throw new JSONException(e);
            }
        }
        this.f65792a += i2;
        if (i2 >= i) {
            this.f65794c = cArr[i - 1];
            return new String(cArr);
        }
        throw m2554a("Substring bounds error");
    }

    /* renamed from: a */
    public final JSONException m2554a(String str) {
        return new JSONException(str + toString());
    }

    /* renamed from: a */
    public final void m2556a() {
        int i;
        if (this.f65795d || (i = this.f65792a) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.f65792a = i - 1;
        this.f65795d = true;
    }

    /* renamed from: b */
    public final char m2553b() {
        if (this.f65795d) {
            this.f65795d = false;
            if (this.f65794c != 0) {
                this.f65792a++;
            }
            return this.f65794c;
        }
        try {
            int read = this.f65793b.read();
            if (read <= 0) {
                this.f65794c = (char) 0;
                return (char) 0;
            }
            this.f65792a++;
            this.f65794c = (char) read;
            return this.f65794c;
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
    public final char m2552c() {
        /*
            r5 = this;
        L0:
            char r0 = r5.m2553b()
            r1 = 13
            r2 = 10
            r3 = 47
            if (r0 != r3) goto L3e
            char r0 = r5.m2553b()
            r4 = 42
            if (r0 == r4) goto L25
            if (r0 == r3) goto L1a
            r5.m2556a()
            return r3
        L1a:
            char r0 = r5.m2553b()
            if (r0 == r2) goto L0
            if (r0 == r1) goto L0
            if (r0 != 0) goto L1a
            goto L0
        L25:
            char r0 = r5.m2553b()
            if (r0 == 0) goto L37
            if (r0 != r4) goto L25
            char r0 = r5.m2553b()
            if (r0 == r3) goto L0
            r5.m2556a()
            goto L25
        L37:
            java.lang.String r0 = "Unclosed comment"
            org.json.alipay.JSONException r0 = r5.m2554a(r0)
            throw r0
        L3e:
            r3 = 35
            if (r0 != r3) goto L4d
        L42:
            char r0 = r5.m2553b()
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
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.C21193c.m2552c():char");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0148, code lost:
        throw m2554a("Unterminated string");
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m2551d() {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.C21193c.m2551d():java.lang.Object");
    }

    public final String toString() {
        return " at character " + this.f65792a;
    }
}
