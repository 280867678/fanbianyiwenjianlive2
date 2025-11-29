package e.a.k;

import e.a.n.c;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ProgressReportingInputStream.java */
/* loaded from: classes.dex */
public class d extends c {

    /* renamed from: b  reason: collision with root package name */
    public int f7594b = 8192;

    /* renamed from: c  reason: collision with root package name */
    public final c f7595c;

    /* renamed from: d  reason: collision with root package name */
    public int f7596d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7597e;

    public d(InputStream inputStream, c cVar) {
        super(inputStream);
        this.f7595c = cVar;
    }

    public void a(boolean z) {
        this.f7597e = z;
    }

    public void b(int i2) {
        this.f7594b = i2 * 1024;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i2 = this.f7596d;
        if (i2 > 0) {
            this.f7595c.a(new a(i2));
            this.f7596d = 0;
        }
        super.close();
    }

    public final void d() {
        if (this.f7597e) {
            a aVar = new a(this.f7596d);
            aVar.a(4);
            this.f7596d = 0;
            this.f7595c.a(aVar);
        }
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int read = super.read();
        if (read == -1) {
            d();
        } else {
            a(1);
        }
        return read;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        super.reset();
        a aVar = new a(this.f7596d);
        aVar.a(32);
        this.f7595c.a(aVar);
        this.f7596d = 0;
    }

    public final void a(int i2) {
        this.f7596d += i2;
        int i3 = this.f7596d;
        if (i3 >= this.f7594b) {
            this.f7595c.a(new a(i3));
            this.f7596d = 0;
        }
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        int read = super.read(bArr, i2, i3);
        if (read == -1) {
            d();
        }
        if (read != -1) {
            a(read);
        }
        return read;
    }
}
