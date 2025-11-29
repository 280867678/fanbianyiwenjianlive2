package d.d.a;

import java.io.ByteArrayInputStream;

/* compiled from: ByteArraySource.java */
/* loaded from: classes.dex */
public class c implements t {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f7663a;

    /* renamed from: b  reason: collision with root package name */
    private ByteArrayInputStream f7664b;

    public c(byte[] bArr) {
        this.f7663a = bArr;
    }

    @Override // d.d.a.t
    public void a(long j2) throws q {
        this.f7664b = new ByteArrayInputStream(this.f7663a);
        this.f7664b.skip(j2);
    }

    @Override // d.d.a.t
    public void close() throws q {
    }

    @Override // d.d.a.t
    public long length() throws q {
        return this.f7663a.length;
    }

    @Override // d.d.a.t
    public int read(byte[] bArr) throws q {
        return this.f7664b.read(bArr, 0, bArr.length);
    }
}
