package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.util.C1994h;
import com.bumptech.glide.util.C1996l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.load.engine.w */
/* loaded from: classes.dex */
final class ResourceCacheKey implements Key {

    /* renamed from: c */
    private static final C1994h<Class<?>, byte[]> f12056c = new C1994h<>(50);

    /* renamed from: d */
    private final ArrayPool f12057d;

    /* renamed from: e */
    private final Key f12058e;

    /* renamed from: f */
    private final Key f12059f;

    /* renamed from: g */
    private final int f12060g;

    /* renamed from: h */
    private final int f12061h;

    /* renamed from: i */
    private final Class<?> f12062i;

    /* renamed from: j */
    private final Options f12063j;

    /* renamed from: k */
    private final Transformation<?> f12064k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ResourceCacheKey(ArrayPool bVar, Key cVar, Key cVar2, int i, int i2, Transformation<?> iVar, Class<?> cls, Options fVar) {
        this.f12057d = bVar;
        this.f12058e = cVar;
        this.f12059f = cVar2;
        this.f12060g = i;
        this.f12061h = i2;
        this.f12064k = iVar;
        this.f12062i = cls;
        this.f12063j = fVar;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof ResourceCacheKey)) {
            return false;
        }
        ResourceCacheKey wVar = (ResourceCacheKey) obj;
        return this.f12061h == wVar.f12061h && this.f12060g == wVar.f12060g && C1996l.m24175a(this.f12064k, wVar.f12064k) && this.f12062i.equals(wVar.f12062i) && this.f12058e.equals(wVar.f12058e) && this.f12059f.equals(wVar.f12059f) && this.f12063j.equals(wVar.f12063j);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        int hashCode = (((((this.f12058e.hashCode() * 31) + this.f12059f.hashCode()) * 31) + this.f12060g) * 31) + this.f12061h;
        Transformation<?> iVar = this.f12064k;
        if (iVar != null) {
            hashCode = (hashCode * 31) + iVar.hashCode();
        }
        return (((hashCode * 31) + this.f12062i.hashCode()) * 31) + this.f12063j.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f12057d.mo25084b(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f12060g).putInt(this.f12061h).array();
        this.f12059f.updateDiskCacheKey(messageDigest);
        this.f12058e.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        Transformation<?> iVar = this.f12064k;
        if (iVar != null) {
            iVar.updateDiskCacheKey(messageDigest);
        }
        this.f12063j.updateDiskCacheKey(messageDigest);
        messageDigest.update(m24806a());
        this.f12057d.mo25088a((ArrayPool) bArr);
    }

    /* renamed from: a */
    private byte[] m24806a() {
        byte[] c = f12056c.m24197c(this.f12062i);
        if (c != null) {
            return c;
        }
        byte[] bytes = this.f12062i.getName().getBytes(f11657b);
        f12056c.m24199b(this.f12062i, bytes);
        return bytes;
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f12058e + ", signature=" + this.f12059f + ", width=" + this.f12060g + ", height=" + this.f12061h + ", decodedResourceClass=" + this.f12062i + ", transformation='" + this.f12064k + "', options=" + this.f12063j + '}';
    }
}
