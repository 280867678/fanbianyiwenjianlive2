package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import com.bumptech.glide.util.C2279h;
import com.bumptech.glide.util.C2281l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.engine.w */
/* loaded from: classes.dex */
final class ResourceCacheKey implements AbstractC2119c {

    /* renamed from: c */
    private static final C2279h<Class<?>, byte[]> f13800c = new C2279h<>(50);

    /* renamed from: d */
    private final ArrayPool f13801d;

    /* renamed from: e */
    private final AbstractC2119c f13802e;

    /* renamed from: f */
    private final AbstractC2119c f13803f;

    /* renamed from: g */
    private final int f13804g;

    /* renamed from: h */
    private final int f13805h;

    /* renamed from: i */
    private final Class<?> f13806i;

    /* renamed from: j */
    private final Options f13807j;

    /* renamed from: k */
    private final Transformation<?> f13808k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ResourceCacheKey(ArrayPool bVar, AbstractC2119c cVar, AbstractC2119c cVar2, int i, int i2, Transformation<?> iVar, Class<?> cls, Options fVar) {
        this.f13801d = bVar;
        this.f13802e = cVar;
        this.f13803f = cVar2;
        this.f13804g = i;
        this.f13805h = i2;
        this.f13808k = iVar;
        this.f13806i = cls;
        this.f13807j = fVar;
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (!(obj instanceof ResourceCacheKey)) {
            return false;
        }
        ResourceCacheKey wVar = (ResourceCacheKey) obj;
        return this.f13805h == wVar.f13805h && this.f13804g == wVar.f13804g && C2281l.m27308a(this.f13808k, wVar.f13808k) && this.f13806i.equals(wVar.f13806i) && this.f13802e.equals(wVar.f13802e) && this.f13803f.equals(wVar.f13803f) && this.f13807j.equals(wVar.f13807j);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        int hashCode = (((((this.f13802e.hashCode() * 31) + this.f13803f.hashCode()) * 31) + this.f13804g) * 31) + this.f13805h;
        Transformation<?> iVar = this.f13808k;
        if (iVar != null) {
            hashCode = (hashCode * 31) + iVar.hashCode();
        }
        return (((hashCode * 31) + this.f13806i.hashCode()) * 31) + this.f13807j.hashCode();
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f13801d.mo28217b(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f13804g).putInt(this.f13805h).array();
        this.f13803f.updateDiskCacheKey(messageDigest);
        this.f13802e.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        Transformation<?> iVar = this.f13808k;
        if (iVar != null) {
            iVar.updateDiskCacheKey(messageDigest);
        }
        this.f13807j.updateDiskCacheKey(messageDigest);
        messageDigest.update(m27939a());
        this.f13801d.mo28221a((ArrayPool) bArr);
    }

    /* renamed from: a */
    private byte[] m27939a() {
        byte[] c = f13800c.m27330c(this.f13806i);
        if (c != null) {
            return c;
        }
        byte[] bytes = this.f13806i.getName().getBytes(f13401b);
        f13800c.m27332b(this.f13806i, bytes);
        return bytes;
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f13802e + ", signature=" + this.f13803f + ", width=" + this.f13804g + ", height=" + this.f13805h + ", decodedResourceClass=" + this.f13806i + ", transformation='" + this.f13808k + "', options=" + this.f13807j + '}';
    }
}
