package org.json.alipay;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private int f13133a;

    /* renamed from: b  reason: collision with root package name */
    private Reader f13134b;

    /* renamed from: c  reason: collision with root package name */
    private char f13135c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f13136d;

    private c(Reader reader) {
        this.f13134b = !reader.markSupported() ? new BufferedReader(reader) : reader;
        this.f13136d = false;
        this.f13133a = 0;
    }

    public c(String str) {
        this(new StringReader(str));
    }

    private String a(int i2) {
        if (i2 == 0) {
            return "";
        }
        char[] cArr = new char[i2];
        int i3 = 0;
        if (this.f13136d) {
            this.f13136d = false;
            cArr[0] = this.f13135c;
            i3 = 1;
        }
        while (i3 < i2) {
            try {
                int read = this.f13134b.read(cArr, i3, i2 - i3);
                if (read == -1) {
                    break;
                }
                i3 += read;
            } catch (IOException e2) {
                throw new JSONException(e2);
            }
        }
        this.f13133a += i3;
        if (i3 >= i2) {
            this.f13135c = cArr[i2 - 1];
            return new String(cArr);
        }
        throw a("Substring bounds error");
    }

    public final JSONException a(String str) {
        return new JSONException(str + toString());
    }

    public final void a() {
        int i2;
        if (this.f13136d || (i2 = this.f13133a) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.f13133a = i2 - 1;
        this.f13136d = true;
    }

    public final char b() {
        if (this.f13136d) {
            this.f13136d = false;
            if (this.f13135c != 0) {
                this.f13133a++;
            }
            return this.f13135c;
        }
        try {
            int read = this.f13134b.read();
            if (read <= 0) {
                this.f13135c = (char) 0;
                return (char) 0;
            }
            this.f13133a++;
            this.f13135c = (char) read;
            return this.f13135c;
        } catch (IOException e2) {
            throw new JSONException(e2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0053, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final char c() {
        /*
            r5 = this;
        L_0x0000:
            char r0 = r5.b()
            r1 = 13
            r2 = 10
            r3 = 47
            if (r0 != r3) goto L_0x003e
            char r0 = r5.b()
            r4 = 42
            if (r0 == r4) goto L_0x0025
            if (r0 == r3) goto L_0x001a
            r5.a()
            return r3
        L_0x001a:
            char r0 = r5.b()
            if (r0 == r2) goto L_0x0000
            if (r0 == r1) goto L_0x0000
            if (r0 != 0) goto L_0x001a
            goto L_0x0000
        L_0x0025:
            char r0 = r5.b()
            if (r0 == 0) goto L_0x0037
            if (r0 != r4) goto L_0x0025
            char r0 = r5.b()
            if (r0 == r3) goto L_0x0000
            r5.a()
            goto L_0x0025
        L_0x0037:
            java.lang.String r0 = "Unclosed comment"
            org.json.alipay.JSONException r0 = r5.a(r0)
            throw r0
        L_0x003e:
            r3 = 35
            if (r0 != r3) goto L_0x004d
        L_0x0042:
            char r0 = r5.b()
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
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.c.c():char");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0148, code lost:
        throw a("Unterminated string");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d() {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.c.d():java.lang.Object");
    }

    public final String toString() {
        return " at character " + this.f13133a;
    }
}
