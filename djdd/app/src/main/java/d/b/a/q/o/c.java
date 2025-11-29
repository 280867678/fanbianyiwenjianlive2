package d.b.a.q.o;

import a.b.a.g0;
import a.b.a.w0;
import d.b.a.q.p.z.b;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: BufferedOutputStream.java */
/* loaded from: classes.dex */
public final class c extends OutputStream {
    @g0

    /* renamed from: a  reason: collision with root package name */
    private final OutputStream f6423a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f6424b;

    /* renamed from: c  reason: collision with root package name */
    private b f6425c;

    /* renamed from: d  reason: collision with root package name */
    private int f6426d;

    public c(@g0 OutputStream outputStream, @g0 b bVar) {
        this(outputStream, bVar, b.STANDARD_BUFFER_SIZE_BYTES);
    }

    private void A() throws IOException {
        if (this.f6426d == this.f6424b.length) {
            z();
        }
    }

    private void B() {
        byte[] bArr = this.f6424b;
        if (bArr != null) {
            this.f6425c.put(bArr);
            this.f6424b = null;
        }
    }

    private void z() throws IOException {
        int i2 = this.f6426d;
        if (i2 > 0) {
            this.f6423a.write(this.f6424b, 0, i2);
            this.f6426d = 0;
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f6423a.close();
            B();
        } catch (Throwable th) {
            this.f6423a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        z();
        this.f6423a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i2) throws IOException {
        byte[] bArr = this.f6424b;
        int i3 = this.f6426d;
        this.f6426d = i3 + 1;
        bArr[i3] = (byte) i2;
        A();
    }

    @w0
    c(@g0 OutputStream outputStream, b bVar, int i2) {
        this.f6423a = outputStream;
        this.f6425c = bVar;
        this.f6424b = (byte[]) bVar.b(i2, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(@g0 byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(@g0 byte[] bArr, int i2, int i3) throws IOException {
        int i4 = 0;
        do {
            int i5 = i3 - i4;
            int i6 = i2 + i4;
            if (this.f6426d != 0 || i5 < this.f6424b.length) {
                int min = Math.min(i5, this.f6424b.length - this.f6426d);
                System.arraycopy(bArr, i6, this.f6424b, this.f6426d, min);
                this.f6426d += min;
                i4 += min;
                A();
            } else {
                this.f6423a.write(bArr, i6, i5);
                return;
            }
        } while (i4 < i3);
    }
}
