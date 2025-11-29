package org.json.alipay;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;

/* renamed from: org.json.alipay.c */
/* loaded from: classes3.dex */
public final class C5372c {

    /* renamed from: a */
    public int f44416a;

    /* renamed from: b */
    public Reader f44417b;

    /* renamed from: c */
    public char f44418c;

    /* renamed from: d */
    public boolean f44419d;

    public C5372c(Reader reader) {
        this.f44417b = !reader.markSupported() ? new BufferedReader(reader) : reader;
        this.f44419d = false;
        this.f44416a = 0;
    }

    public C5372c(String str) {
        this(new StringReader(str));
    }

    /* renamed from: a */
    private String m297a(int i) {
        if (i == 0) {
            return "";
        }
        char[] cArr = new char[i];
        int i2 = 0;
        if (this.f44419d) {
            this.f44419d = false;
            cArr[0] = this.f44418c;
            i2 = 1;
        }
        while (i2 < i) {
            try {
                int read = this.f44417b.read(cArr, i2, i - i2);
                if (read == -1) {
                    break;
                }
                i2 += read;
            } catch (IOException e) {
                throw new JSONException(e);
            }
        }
        this.f44416a += i2;
        if (i2 >= i) {
            this.f44418c = cArr[i - 1];
            return new String(cArr);
        }
        throw m296a("Substring bounds error");
    }

    /* renamed from: a */
    public final JSONException m296a(String str) {
        return new JSONException(str + toString());
    }

    /* renamed from: a */
    public final void m298a() {
        int i;
        if (this.f44419d || (i = this.f44416a) <= 0) {
            throw new JSONException("Stepping back two steps is not supported");
        }
        this.f44416a = i - 1;
        this.f44419d = true;
    }

    /* renamed from: b */
    public final char m295b() {
        if (this.f44419d) {
            this.f44419d = false;
            if (this.f44418c != 0) {
                this.f44416a++;
            }
            return this.f44418c;
        }
        try {
            int read = this.f44417b.read();
            if (read <= 0) {
                this.f44418c = (char) 0;
                return (char) 0;
            }
            this.f44416a++;
            this.f44418c = (char) read;
            return this.f44418c;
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
    public final char m294c() {
        /*
            r5 = this;
        L0:
            char r0 = r5.m295b()
            r1 = 13
            r2 = 10
            r3 = 47
            if (r0 != r3) goto L3e
            char r0 = r5.m295b()
            r4 = 42
            if (r0 == r4) goto L25
            if (r0 == r3) goto L1a
            r5.m298a()
            return r3
        L1a:
            char r0 = r5.m295b()
            if (r0 == r2) goto L0
            if (r0 == r1) goto L0
            if (r0 != 0) goto L1a
            goto L0
        L25:
            char r0 = r5.m295b()
            if (r0 == 0) goto L37
            if (r0 != r4) goto L25
            char r0 = r5.m295b()
            if (r0 == r3) goto L0
            r5.m298a()
            goto L25
        L37:
            java.lang.String r0 = "Unclosed comment"
            org.json.alipay.JSONException r0 = r5.m296a(r0)
            throw r0
        L3e:
            r3 = 35
            if (r0 != r3) goto L4d
        L42:
            char r0 = r5.m295b()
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
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.C5372c.m294c():char");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0147, code lost:
        throw m296a("Unterminated string");
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m293d() {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.json.alipay.C5372c.m293d():java.lang.Object");
    }

    public final String toString() {
        return " at character " + this.f44416a;
    }
}
