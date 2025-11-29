package tencent.p704vt;

import java.io.OutputStream;

/* renamed from: tencent.vt.e */
/* loaded from: classes.dex */
public class Buffer extends OutputStream {
    public final /* synthetic */ C5969f this$0;

    public Buffer(C5969f fVar) {
        this.this$0 = fVar;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }

    public String toString() {
        return this.this$0 + ".outputStream()";
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.this$0.m2112y0((byte) i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        this.this$0.m2113x0(bArr, i, i2);
    }
}
