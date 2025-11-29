package com.bumptech.glide.load.p245b;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import com.bumptech.glide.p241g.C2724g;
import com.bumptech.glide.p241g.C2726k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.b.x */
/* loaded from: classes.dex */
final class ResourceCacheKey implements Key {

    /* renamed from: b */
    private static final C2724g<Class<?>, byte[]> f14067b = new C2724g<>(50);

    /* renamed from: c */
    private final ArrayPool f14068c;

    /* renamed from: d */
    private final Key f14069d;

    /* renamed from: e */
    private final Key f14070e;

    /* renamed from: f */
    private final int f14071f;

    /* renamed from: g */
    private final int f14072g;

    /* renamed from: h */
    private final Class<?> f14073h;

    /* renamed from: i */
    private final Options f14074i;

    /* renamed from: j */
    private final Transformation<?> f14075j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ResourceCacheKey(ArrayPool bVar, Key gVar, Key gVar2, int i, int i2, Transformation<?> mVar, Class<?> cls, Options jVar) {
        this.f14068c = bVar;
        this.f14069d = gVar;
        this.f14070e = gVar2;
        this.f14071f = i;
        this.f14072g = i2;
        this.f14075j = mVar;
        this.f14073h = cls;
        this.f14074i = jVar;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof ResourceCacheKey)) {
            return false;
        }
        ResourceCacheKey xVar = (ResourceCacheKey) obj;
        return this.f14072g == xVar.f14072g && this.f14071f == xVar.f14071f && C2726k.m11200a(this.f14075j, xVar.f14075j) && this.f14073h.equals(xVar.f14073h) && this.f14069d.equals(xVar.f14069d) && this.f14070e.equals(xVar.f14070e) && this.f14074i.equals(xVar.f14074i);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        int hashCode = (((((this.f14069d.hashCode() * 31) + this.f14070e.hashCode()) * 31) + this.f14071f) * 31) + this.f14072g;
        Transformation<?> mVar = this.f14075j;
        if (mVar != null) {
            hashCode = (hashCode * 31) + mVar.hashCode();
        }
        return (((hashCode * 31) + this.f14073h.hashCode()) * 31) + this.f14074i.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f14068c.mo11030b(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f14071f).putInt(this.f14072g).array();
        this.f14070e.updateDiskCacheKey(messageDigest);
        this.f14069d.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        Transformation<?> mVar = this.f14075j;
        if (mVar != null) {
            mVar.updateDiskCacheKey(messageDigest);
        }
        this.f14074i.updateDiskCacheKey(messageDigest);
        messageDigest.update(m10803a());
        this.f14068c.mo11033a((ArrayPool) bArr);
    }

    /* renamed from: a */
    private byte[] m10803a() {
        byte[] b = f14067b.m11221b(this.f14073h);
        if (b != null) {
            return b;
        }
        byte[] bytes = this.f14073h.getName().getBytes(f14341a);
        f14067b.m11220b(this.f14073h, bytes);
        return bytes;
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f14069d + ", signature=" + this.f14070e + ", width=" + this.f14071f + ", height=" + this.f14072g + ", decodedResourceClass=" + this.f14073h + ", transformation='" + this.f14075j + "', options=" + this.f14074i + '}';
    }
}
