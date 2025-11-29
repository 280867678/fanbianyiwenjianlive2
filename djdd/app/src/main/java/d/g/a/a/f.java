package d.g.a.a;

import d.g.a.a.d;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: Base64OutputStream.java */
/* loaded from: classes.dex */
public class f extends FilterOutputStream {

    /* renamed from: e  reason: collision with root package name */
    private static byte[] f9430e = new byte[0];

    /* renamed from: a  reason: collision with root package name */
    private final d.a f9431a;

    /* renamed from: b  reason: collision with root package name */
    private final int f9432b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f9433c;

    /* renamed from: d  reason: collision with root package name */
    private int f9434d;

    public f(OutputStream outputStream, int i2) {
        this(outputStream, i2, true);
    }

    private void a(byte[] bArr, int i2, int i3, boolean z) throws IOException {
        d.a aVar = this.f9431a;
        aVar.f9411a = a(aVar.f9411a, aVar.a(i3));
        if (this.f9431a.a(bArr, i2, i3, z)) {
            OutputStream outputStream = ((FilterOutputStream) this).out;
            d.a aVar2 = this.f9431a;
            outputStream.write(aVar2.f9411a, 0, aVar2.f9412b);
            return;
        }
        throw new e("bad base-64");
    }

    private void z() throws IOException {
        int i2 = this.f9434d;
        if (i2 > 0) {
            a(this.f9433c, 0, i2, false);
            this.f9434d = 0;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        IOException e2;
        try {
            z();
            a(f9430e, 0, 0, true);
            e2 = null;
        } catch (IOException e3) {
            e2 = e3;
        }
        try {
            if ((this.f9432b & 16) == 0) {
                ((FilterOutputStream) this).out.close();
            } else {
                ((FilterOutputStream) this).out.flush();
            }
        } catch (IOException e4) {
            e2 = e4;
            if (e2 != null) {
            }
        }
        if (e2 != null) {
            throw e2;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i2) throws IOException {
        if (this.f9433c == null) {
            this.f9433c = new byte[1024];
        }
        int i3 = this.f9434d;
        byte[] bArr = this.f9433c;
        if (i3 >= bArr.length) {
            a(bArr, 0, i3, false);
            this.f9434d = 0;
        }
        byte[] bArr2 = this.f9433c;
        int i4 = this.f9434d;
        this.f9434d = i4 + 1;
        bArr2[i4] = (byte) i2;
    }

    public f(OutputStream outputStream, int i2, boolean z) {
        super(outputStream);
        this.f9433c = null;
        this.f9434d = 0;
        this.f9432b = i2;
        if (z) {
            this.f9431a = new d.c(i2, null);
        } else {
            this.f9431a = new d.b(i2, null);
        }
    }

    private byte[] a(byte[] bArr, int i2) {
        return (bArr == null || bArr.length < i2) ? new byte[i2] : bArr;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) throws IOException {
        if (i3 > 0) {
            z();
            a(bArr, i2, i3, false);
        }
    }
}
