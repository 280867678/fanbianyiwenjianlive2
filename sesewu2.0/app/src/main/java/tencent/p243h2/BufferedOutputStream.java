package tencent.p243h2;

import java.io.OutputStream;
import tencent.p336k2.ArrayPool;

/* renamed from: tencent.h2.c */
/* loaded from: classes.dex */
public final class BufferedOutputStream extends OutputStream {

    /* renamed from: a */
    public final OutputStream f10053a;

    /* renamed from: b */
    public byte[] f10054b;

    /* renamed from: c */
    public ArrayPool f10055c;

    /* renamed from: d */
    public int f10056d;

    public BufferedOutputStream(OutputStream outputStream, ArrayPool bVar) {
        this.f10053a = outputStream;
        this.f10055c = bVar;
        this.f10054b = (byte[]) bVar.mo7537e(65536, byte[].class);
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            flush();
            this.f10053a.close();
            byte[] bArr = this.f10054b;
            if (bArr != null) {
                this.f10055c.mo7538d(bArr);
                this.f10054b = null;
            }
        } catch (Throwable th) {
            this.f10053a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
        int i = this.f10056d;
        if (i > 0) {
            this.f10053a.write(this.f10054b, 0, i);
            this.f10056d = 0;
        }
        this.f10053a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        byte[] bArr = this.f10054b;
        int i2 = this.f10056d;
        int i3 = i2 + 1;
        this.f10056d = i3;
        bArr[i2] = (byte) i;
        if (i3 == bArr.length && i3 > 0) {
            this.f10053a.write(bArr, 0, i3);
            this.f10056d = 0;
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.f10056d;
            if (i6 != 0 || i4 < this.f10054b.length) {
                int min = Math.min(i4, this.f10054b.length - i6);
                System.arraycopy(bArr, i5, this.f10054b, this.f10056d, min);
                int i7 = this.f10056d + min;
                this.f10056d = i7;
                i3 += min;
                byte[] bArr2 = this.f10054b;
                if (i7 == bArr2.length && i7 > 0) {
                    this.f10053a.write(bArr2, 0, i7);
                    this.f10056d = 0;
                    continue;
                }
            } else {
                this.f10053a.write(bArr, i5, i4);
                return;
            }
        } while (i3 < i2);
    }
}
