package e.a.p;

import e.a.n.c;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: MetricFilterInputStream.java */
/* loaded from: classes.dex */
public class d extends c {

    /* renamed from: b  reason: collision with root package name */
    public final a f7651b;

    public d(k kVar, InputStream inputStream) {
        super(inputStream);
        this.f7651b = new a(kVar);
    }

    @Override // e.a.n.c, e.a.n.a
    public final boolean a() {
        return true;
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f7651b.e();
        ((FilterInputStream) this).in.close();
        c();
    }

    @Override // e.a.n.c, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        c();
        long f2 = this.f7651b.f();
        int read = ((FilterInputStream) this).in.read(bArr, i2, i3);
        if (read > 0) {
            this.f7651b.a(read, f2);
        }
        return read;
    }
}
