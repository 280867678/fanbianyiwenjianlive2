package p513l;

import java.io.EOFException;
import java.io.InputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* renamed from: l.ۘۢۥ  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C23053 extends InflaterInputStream {

    /* renamed from: ۬ۧۡ  reason: not valid java name and contains not printable characters */
    private boolean f69817 = false;

    public C23053(InputStream inputStream) {
        super(inputStream, new Inflater(true));
    }

    @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        super.close();
        if (!this.f69817) {
            this.inf.end();
            this.f69817 = true;
        }
    }

    @Override // java.util.zip.InflaterInputStream, java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        try {
            return super.read(bArr, i, i2);
        } catch (EOFException unused) {
            return -1;
        }
    }
}
