package tencent.p336k2;

/* renamed from: tencent.k2.f */
/* loaded from: classes.dex */
public final class ByteArrayAdapter implements ArrayAdapterInterface<byte[]> {
    @Override // tencent.p336k2.ArrayAdapterInterface
    /* renamed from: a */
    public String mo7544a() {
        return "ByteArrayPool";
    }

    @Override // tencent.p336k2.ArrayAdapterInterface
    /* renamed from: b */
    public int mo7543b(byte[] bArr) {
        return bArr.length;
    }

    @Override // tencent.p336k2.ArrayAdapterInterface
    /* renamed from: c */
    public int mo7542c() {
        return 1;
    }

    @Override // tencent.p336k2.ArrayAdapterInterface
    public byte[] newArray(int i) {
        return new byte[i];
    }
}
