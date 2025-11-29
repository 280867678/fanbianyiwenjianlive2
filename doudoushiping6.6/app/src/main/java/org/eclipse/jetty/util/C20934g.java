package org.eclipse.jetty.util;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;

/* renamed from: org.eclipse.jetty.util.g */
/* loaded from: classes.dex */
public class C20934g extends Writer {

    /* renamed from: a */
    private byte[] f65221a;

    /* renamed from: b */
    private int f65222b;

    /* renamed from: c */
    private C20937h f65223c;

    /* renamed from: d */
    private OutputStreamWriter f65224d;

    /* renamed from: e */
    private boolean f65225e;

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    public C20934g() {
        this.f65223c = null;
        this.f65224d = null;
        this.f65225e = false;
        this.f65221a = new byte[2048];
    }

    public C20934g(int i) {
        this.f65223c = null;
        this.f65224d = null;
        this.f65225e = false;
        this.f65221a = new byte[i];
    }

    public C20934g(byte[] bArr) {
        this.f65223c = null;
        this.f65224d = null;
        this.f65225e = false;
        this.f65221a = bArr;
        this.f65225e = true;
    }

    /* renamed from: a */
    public Object m3217a() {
        return this.lock;
    }

    /* renamed from: b */
    public int m3212b() {
        return this.f65222b;
    }

    /* renamed from: c */
    public int m3210c() {
        return this.f65221a.length;
    }

    /* renamed from: d */
    public int m3209d() {
        return this.f65221a.length - this.f65222b;
    }

    /* renamed from: a */
    public void m3215a(int i) {
        this.f65222b = i;
    }

    /* renamed from: e */
    public byte[] m3208e() {
        return this.f65221a;
    }

    /* renamed from: a */
    public void m3214a(OutputStream outputStream) throws IOException {
        outputStream.write(this.f65221a, 0, this.f65222b);
    }

    /* renamed from: a */
    public void m3216a(char c) throws IOException {
        m3211b(1);
        if (c < 0 || c > 127) {
            m3213a(new char[]{c}, 0, 1);
            return;
        }
        byte[] bArr = this.f65221a;
        int i = this.f65222b;
        this.f65222b = i + 1;
        bArr[i] = (byte) c;
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        m3211b(cArr.length);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            if (c < 0 || c > 127) {
                m3213a(cArr, i, cArr.length - i);
                return;
            }
            byte[] bArr = this.f65221a;
            int i2 = this.f65222b;
            this.f65222b = i2 + 1;
            bArr[i2] = (byte) c;
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) throws IOException {
        m3211b(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + i3;
            char c = cArr[i4];
            if (c < 0 || c > 127) {
                m3213a(cArr, i4, i2 - i3);
                return;
            }
            byte[] bArr = this.f65221a;
            int i5 = this.f65222b;
            this.f65222b = i5 + 1;
            bArr[i5] = (byte) c;
        }
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        if (str == null) {
            write(Constants.f8361n, 0, 4);
            return;
        }
        int length = str.length();
        m3211b(length);
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt < 0 || charAt > 127) {
                m3213a(str.toCharArray(), i, length - i);
                return;
            }
            byte[] bArr = this.f65221a;
            int i2 = this.f65222b;
            this.f65222b = i2 + 1;
            bArr[i2] = (byte) charAt;
        }
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) throws IOException {
        m3211b(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i + i3;
            char charAt = str.charAt(i4);
            if (charAt < 0 || charAt > 127) {
                m3213a(str.toCharArray(), i4, i2 - i3);
                return;
            }
            byte[] bArr = this.f65221a;
            int i5 = this.f65222b;
            this.f65222b = i5 + 1;
            bArr[i5] = (byte) charAt;
        }
    }

    /* renamed from: a */
    private void m3213a(char[] cArr, int i, int i2) throws IOException {
        C20937h hVar = this.f65223c;
        if (hVar == null) {
            this.f65223c = new C20937h(i2 * 2);
            this.f65224d = new OutputStreamWriter(this.f65223c, C20975u.f65395d);
        } else {
            hVar.reset();
        }
        this.f65224d.write(cArr, i, i2);
        this.f65224d.flush();
        m3211b(this.f65223c.m3185b());
        System.arraycopy(this.f65223c.m3187a(), 0, this.f65221a, this.f65222b, this.f65223c.m3185b());
        this.f65222b += this.f65223c.m3185b();
    }

    /* renamed from: f */
    public void m3207f() {
        this.f65222b = 0;
    }

    /* renamed from: g */
    public void m3206g() {
        this.f65221a = null;
    }

    /* renamed from: b */
    public void m3211b(int i) throws IOException {
        int i2 = this.f65222b;
        int i3 = i2 + i;
        byte[] bArr = this.f65221a;
        if (i3 <= bArr.length) {
            return;
        }
        if (!this.f65225e) {
            byte[] bArr2 = new byte[((bArr.length + i) * 4) / 3];
            System.arraycopy(bArr, 0, bArr2, 0, i2);
            this.f65221a = bArr2;
            return;
        }
        throw new IOException("Buffer overflow: " + this.f65221a.length);
    }

    /* renamed from: h */
    public byte[] m3205h() {
        int i = this.f65222b;
        byte[] bArr = new byte[i];
        System.arraycopy(this.f65221a, 0, bArr, 0, i);
        return bArr;
    }
}
