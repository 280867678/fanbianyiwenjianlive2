package org.json.alipay;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private int f10597a;

    /* renamed from: b  reason: collision with root package name */
    private Reader f10598b;

    /* renamed from: c  reason: collision with root package name */
    private char f10599c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f10600d;

    private c(Reader reader) {
        this.f10598b = !reader.markSupported() ? new BufferedReader(reader) : reader;
        this.f10600d = false;
        this.f10597a = 0;
    }

    public c(String str) {
        this(new StringReader(str));
    }

    private String a(int i) {
        if (i == 0) {
            return "";
        }
        char[] cArr = new char[i];
        int i2 = 0;
        if (this.f10600d) {
            this.f10600d = false;
            cArr[0] = this.f10599c;
            i2 = 1;
        }
        while (i2 < i) {
            try {
                int read = this.f10598b.read(cArr, i2, i - i2);
                if (read == -1) {
                    break;
                }
                i2 += read;
            } catch (IOException e) {
                throw new JSONException(e);
            }
        }
        this.f10597a += i2;
        if (i2 >= i) {
            this.f10599c = cArr[i - 1];
            return new String(cArr);
        }
        throw a("Substring bounds error");
    }

    public final JSONException a(String str) {
        return new JSONException(str + toString());
    }

    public final void a() {
        int i;
        if (this.f10600d || (i = this.f10597a) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.f10597a = i - 1;
        this.f10600d = true;
    }

    public final char b() {
        if (this.f10600d) {
            this.f10600d = false;
            if (this.f10599c != 0) {
                this.f10597a++;
            }
            return this.f10599c;
        }
        try {
            int read = this.f10598b.read();
            if (read <= 0) {
                this.f10599c = (char) 0;
                return (char) 0;
            }
            this.f10597a++;
            this.f10599c = (char) read;
            return this.f10599c;
        } catch (IOException e) {
            throw new JSONException(e);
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

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0147, code lost:
        throw a("Unterminated string");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d() {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.c.d():java.lang.Object");
    }

    public final String toString() {
        return " at character " + this.f10597a;
    }
}
