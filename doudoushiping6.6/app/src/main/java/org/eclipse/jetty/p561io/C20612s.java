package org.eclipse.jetty.p561io;

import com.amazonaws.services.p092s3.internal.Constants;
import com.tencent.bugly.Bugly;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.io.s */
/* loaded from: classes.dex */
public class C20612s extends PrintWriter {

    /* renamed from: a */
    private static final AbstractC20904e f64012a = C20902d.m3444a(C20612s.class);

    /* renamed from: b */
    private boolean f64013b;

    /* renamed from: c */
    private IOException f64014c;

    /* renamed from: d */
    private boolean f64015d;

    /* renamed from: e */
    private String f64016e;

    public C20612s(Writer writer) {
        this(writer, false);
    }

    public C20612s(Writer writer, boolean z) {
        super(writer, z);
        this.f64013b = false;
        this.f64015d = false;
        this.f64013b = z;
        this.f64016e = System.getProperty("line.separator");
    }

    public C20612s(OutputStream outputStream) {
        this(outputStream, false);
    }

    public C20612s(OutputStream outputStream, boolean z) {
        this(new BufferedWriter(new OutputStreamWriter(outputStream)), z);
    }

    @Override // java.io.PrintWriter
    public boolean checkError() {
        return this.f64014c != null || super.checkError();
    }

    /* renamed from: a */
    private void m5367a(Throwable th) {
        super.setError();
        if (th instanceof IOException) {
            this.f64014c = (IOException) th;
        } else {
            this.f64014c = new IOException(String.valueOf(th));
            this.f64014c.initCause(th);
        }
        f64012a.mo3393c(th);
    }

    @Override // java.io.PrintWriter
    protected void setError() {
        m5367a(new IOException());
    }

    /* renamed from: a */
    private void m5368a() throws IOException {
        IOException iOException = this.f64014c;
        if (iOException != null) {
            throw new RuntimeIOException(iOException);
        } else if (this.f64015d) {
            throw new IOException("Stream closed");
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer, java.io.Flushable
    public void flush() {
        try {
            synchronized (this.lock) {
                m5368a();
                this.out.flush();
            }
        } catch (IOException e) {
            m5367a(e);
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            synchronized (this.lock) {
                this.out.close();
                this.f64015d = true;
            }
        } catch (IOException e) {
            m5367a(e);
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(int i) {
        try {
            synchronized (this.lock) {
                m5368a();
                this.out.write(i);
            }
        } catch (InterruptedIOException unused) {
            Thread.currentThread().interrupt();
        } catch (IOException e) {
            m5367a(e);
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        try {
            synchronized (this.lock) {
                m5368a();
                this.out.write(cArr, i, i2);
            }
        } catch (InterruptedIOException unused) {
            Thread.currentThread().interrupt();
        } catch (IOException e) {
            m5367a(e);
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(char[] cArr) {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(String str, int i, int i2) {
        try {
            synchronized (this.lock) {
                m5368a();
                this.out.write(str, i, i2);
            }
        } catch (InterruptedIOException unused) {
            Thread.currentThread().interrupt();
        } catch (IOException e) {
            m5367a(e);
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public void write(String str) {
        write(str, 0, str.length());
    }

    /* renamed from: b */
    private void m5366b() {
        try {
            synchronized (this.lock) {
                m5368a();
                this.out.write(this.f64016e);
                if (this.f64013b) {
                    this.out.flush();
                }
            }
        } catch (InterruptedIOException unused) {
            Thread.currentThread().interrupt();
        } catch (IOException e) {
            m5367a(e);
        }
    }

    @Override // java.io.PrintWriter
    public void print(boolean z) {
        write(z ? "true" : Bugly.SDK_IS_DEV);
    }

    @Override // java.io.PrintWriter
    public void print(char c) {
        write(c);
    }

    @Override // java.io.PrintWriter
    public void print(int i) {
        write(String.valueOf(i));
    }

    @Override // java.io.PrintWriter
    public void print(long j) {
        write(String.valueOf(j));
    }

    @Override // java.io.PrintWriter
    public void print(float f) {
        write(String.valueOf(f));
    }

    @Override // java.io.PrintWriter
    public void print(double d) {
        write(String.valueOf(d));
    }

    @Override // java.io.PrintWriter
    public void print(char[] cArr) {
        write(cArr);
    }

    @Override // java.io.PrintWriter
    public void print(String str) {
        if (str == null) {
            str = Constants.f8361n;
        }
        write(str);
    }

    @Override // java.io.PrintWriter
    public void print(Object obj) {
        write(String.valueOf(obj));
    }

    @Override // java.io.PrintWriter
    public void println() {
        m5366b();
    }

    @Override // java.io.PrintWriter
    public void println(boolean z) {
        synchronized (this.lock) {
            print(z);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void println(char c) {
        synchronized (this.lock) {
            print(c);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void println(int i) {
        synchronized (this.lock) {
            print(i);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void println(long j) {
        synchronized (this.lock) {
            print(j);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void println(float f) {
        synchronized (this.lock) {
            print(f);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void println(double d) {
        synchronized (this.lock) {
            print(d);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void println(char[] cArr) {
        synchronized (this.lock) {
            print(cArr);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void println(String str) {
        synchronized (this.lock) {
            print(str);
            println();
        }
    }

    @Override // java.io.PrintWriter
    public void println(Object obj) {
        synchronized (this.lock) {
            print(obj);
            println();
        }
    }
}
