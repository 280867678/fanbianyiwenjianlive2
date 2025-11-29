package org.apache.http.conn;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class EofSensorInputStream extends InputStream implements ConnectionReleaseTrigger {

    /* renamed from: a */
    public InputStream f42829a;

    /* renamed from: b */
    public boolean f42830b = false;

    /* renamed from: c */
    public final EofSensorWatcher f42831c;

    public EofSensorInputStream(InputStream inputStream, EofSensorWatcher eofSensorWatcher) {
        Args.m475a(inputStream, "Wrapped stream");
        this.f42829a = inputStream;
        this.f42831c = eofSensorWatcher;
    }

    /* renamed from: a */
    public void m1861a(int i) throws IOException {
        InputStream inputStream = this.f42829a;
        if (inputStream != null && i < 0) {
            boolean z = true;
            try {
                if (this.f42831c != null) {
                    z = this.f42831c.mo812a(inputStream);
                }
                if (z) {
                    inputStream.close();
                }
            } finally {
                this.f42829a = null;
            }
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (!m1858e()) {
            return 0;
        }
        try {
            return this.f42829a.available();
        } catch (IOException e) {
            m1860c();
            throw e;
        }
    }

    /* renamed from: c */
    public void m1860c() throws IOException {
        InputStream inputStream = this.f42829a;
        if (inputStream != null) {
            boolean z = true;
            try {
                if (this.f42831c != null) {
                    z = this.f42831c.mo809b(inputStream);
                }
                if (z) {
                    inputStream.close();
                }
            } finally {
                this.f42829a = null;
            }
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f42830b = true;
        m1859d();
    }

    /* renamed from: d */
    public void m1859d() throws IOException {
        InputStream inputStream = this.f42829a;
        if (inputStream != null) {
            boolean z = true;
            try {
                if (this.f42831c != null) {
                    z = this.f42831c.mo808c(inputStream);
                }
                if (z) {
                    inputStream.close();
                }
            } finally {
                this.f42829a = null;
            }
        }
    }

    /* renamed from: e */
    public boolean m1858e() throws IOException {
        if (!this.f42830b) {
            return this.f42829a != null;
        }
        throw new IOException("Attempted read on closed stream.");
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (!m1858e()) {
            return -1;
        }
        try {
            int read = this.f42829a.read();
            m1861a(read);
            return read;
        } catch (IOException e) {
            m1860c();
            throw e;
        }
    }

    @Override // org.apache.http.conn.ConnectionReleaseTrigger
    /* renamed from: a */
    public void mo834a() throws IOException {
        this.f42830b = true;
        m1860c();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (!m1858e()) {
            return -1;
        }
        try {
            int read = this.f42829a.read(bArr, i, i2);
            m1861a(read);
            return read;
        } catch (IOException e) {
            m1860c();
            throw e;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }
}
