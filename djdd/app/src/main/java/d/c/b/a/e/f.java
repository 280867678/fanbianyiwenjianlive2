package d.c.b.a.e;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: ByteArrayPoolOutputStream.java */
/* loaded from: classes.dex */
class f extends ByteArrayOutputStream {

    /* renamed from: a  reason: collision with root package name */
    private final e f7400a;

    public f(e eVar, int i2) {
        this.f7400a = eVar;
        ((ByteArrayOutputStream) this).buf = this.f7400a.a(Math.max(i2, 256));
    }

    private void d(int i2) {
        int i3 = ((ByteArrayOutputStream) this).count;
        if (i3 + i2 > ((ByteArrayOutputStream) this).buf.length) {
            byte[] a2 = this.f7400a.a((i3 + i2) * 2);
            System.arraycopy(((ByteArrayOutputStream) this).buf, 0, a2, 0, ((ByteArrayOutputStream) this).count);
            this.f7400a.a(((ByteArrayOutputStream) this).buf);
            ((ByteArrayOutputStream) this).buf = a2;
        }
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f7400a.a(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public void finalize() {
        this.f7400a.a(((ByteArrayOutputStream) this).buf);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(byte[] bArr, int i2, int i3) {
        d(i3);
        super.write(bArr, i2, i3);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(int i2) {
        d(1);
        super.write(i2);
    }
}
