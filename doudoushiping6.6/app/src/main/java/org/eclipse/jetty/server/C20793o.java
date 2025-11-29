package org.eclipse.jetty.server;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import org.eclipse.jetty.http.AbstractC20527a;
import org.eclipse.jetty.util.C20937h;
import org.eclipse.jetty.util.C20975u;

/* renamed from: org.eclipse.jetty.server.o */
/* loaded from: classes.dex */
public class C20793o extends Writer {

    /* renamed from: a */
    private static final int f64675a = 0;

    /* renamed from: b */
    public static final int f64676b = 512;

    /* renamed from: g */
    private static final int f64677g = 1;

    /* renamed from: h */
    private static final int f64678h = 2;

    /* renamed from: c */
    final C20792n f64679c;

    /* renamed from: d */
    final AbstractC20527a f64680d;

    /* renamed from: e */
    int f64681e;

    /* renamed from: f */
    int f64682f = 0;

    public C20793o(C20792n nVar) {
        this.f64679c = nVar;
        this.f64680d = this.f64679c.f64669c;
    }

    /* renamed from: a */
    public void m4248a(String str) {
        if (str == null || C20975u.f65395d.equalsIgnoreCase(str)) {
            this.f64681e = 1;
        } else if ("UTF-8".equalsIgnoreCase(str)) {
            this.f64681e = 2;
        } else {
            this.f64681e = 0;
            if (this.f64679c.f64670d == null || !this.f64679c.f64670d.equalsIgnoreCase(str)) {
                this.f64679c.f64671e = null;
            }
        }
        C20792n nVar = this.f64679c;
        nVar.f64670d = str;
        if (nVar.f64673g == null) {
            this.f64679c.f64673g = new C20937h(512);
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f64679c.close();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        this.f64679c.flush();
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        while (i2 > 512) {
            write(str, i, 512);
            i += 512;
            i2 -= 512;
        }
        if (this.f64679c.f64672f == null) {
            this.f64679c.f64672f = new char[512];
        }
        char[] cArr = this.f64679c.f64672f;
        str.getChars(i, i + i2, cArr, 0);
        write(cArr, 0, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0179 A[SYNTHETIC] */
    @Override // java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(char[] r12, int r13, int r14) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.C20793o.write(char[], int, int):void");
    }

    /* renamed from: a */
    private Writer m4249a() throws IOException {
        if (this.f64679c.f64671e == null) {
            C20792n nVar = this.f64679c;
            nVar.f64671e = new OutputStreamWriter(nVar.f64673g, this.f64679c.f64670d);
        }
        return this.f64679c.f64671e;
    }
}
