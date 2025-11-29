package tencent.p553r2;

import java.util.Objects;
import tencent.p305j2.Resource;

/* renamed from: tencent.r2.b */
/* loaded from: classes.dex */
public class BytesResource implements Resource<byte[]> {

    /* renamed from: a */
    public final byte[] f18485a;

    public BytesResource(byte[] bArr) {
        Objects.requireNonNull(bArr, "Argument must not be null");
        this.f18485a = bArr;
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: b */
    public Class<byte[]> mo3144b() {
        return byte[].class;
    }

    @Override // tencent.p305j2.Resource
    /* renamed from: c */
    public void mo3143c() {
    }

    @Override // tencent.p305j2.Resource
    public byte[] get() {
        return this.f18485a;
    }

    @Override // tencent.p305j2.Resource
    public int getSize() {
        return this.f18485a.length;
    }
}
