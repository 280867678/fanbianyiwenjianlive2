package d.b.a.q.p.z;

/* compiled from: ByteArrayAdapter.java */
/* loaded from: classes.dex */
public final class g implements a<byte[]> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f6761a = "ByteArrayPool";

    @Override // d.b.a.q.p.z.a
    public int a() {
        return 1;
    }

    @Override // d.b.a.q.p.z.a
    public String r() {
        return f6761a;
    }

    public int a(byte[] bArr) {
        return bArr.length;
    }

    @Override // d.b.a.q.p.z.a
    public byte[] newArray(int i2) {
        return new byte[i2];
    }
}
