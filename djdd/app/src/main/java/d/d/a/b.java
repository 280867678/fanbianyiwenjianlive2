package d.d.a;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

/* compiled from: ByteArrayCache.java */
/* loaded from: classes.dex */
public class b implements d {

    /* renamed from: a  reason: collision with root package name */
    private volatile byte[] f7661a;

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f7662b;

    public b() {
        this(new byte[0]);
    }

    @Override // d.d.a.d
    public int a(byte[] bArr, long j2, int i2) throws q {
        if (j2 >= this.f7661a.length) {
            return -1;
        }
        if (j2 <= 2147483647L) {
            return new ByteArrayInputStream(this.f7661a).read(bArr, (int) j2, i2);
        }
        throw new IllegalArgumentException("Too long offset for memory cache " + j2);
    }

    @Override // d.d.a.d
    public long available() throws q {
        return this.f7661a.length;
    }

    @Override // d.d.a.d
    public boolean b() {
        return this.f7662b;
    }

    @Override // d.d.a.d
    public void close() throws q {
    }

    public b(byte[] bArr) {
        this.f7661a = (byte[]) o.a(bArr);
    }

    @Override // d.d.a.d
    public void a(byte[] bArr, int i2) throws q {
        o.a(this.f7661a);
        o.a(i2 >= 0 && i2 <= bArr.length);
        byte[] copyOf = Arrays.copyOf(this.f7661a, this.f7661a.length + i2);
        System.arraycopy(bArr, 0, copyOf, this.f7661a.length, i2);
        this.f7661a = copyOf;
    }

    @Override // d.d.a.d
    public void a() {
        this.f7662b = true;
    }
}
