package tencent.p125da;

import java.io.OutputStream;

/* renamed from: tencent.da.d */
/* loaded from: classes.dex */
public final class LengthCountingOutputStream extends OutputStream {

    /* renamed from: a */
    public long f7476a = 0;

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f7476a++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        this.f7476a += bArr.length;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        int i3;
        if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        this.f7476a += i2;
    }
}
