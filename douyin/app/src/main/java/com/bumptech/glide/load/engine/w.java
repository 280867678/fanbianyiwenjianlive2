package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.z.b;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.i;
import com.bumptech.glide.util.h;
import com.bumptech.glide.util.l;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* compiled from: ResourceCacheKey.java */
/* loaded from: classes.dex */
final class w implements c {
    private static final h<Class<?>, byte[]> k = new h<>(50);

    /* renamed from: c  reason: collision with root package name */
    private final b f3860c;

    /* renamed from: d  reason: collision with root package name */
    private final c f3861d;
    private final c e;
    private final int f;
    private final int g;
    private final Class<?> h;
    private final f i;
    private final i<?> j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(b bVar, c cVar, c cVar2, int i, int i2, i<?> iVar, Class<?> cls, f fVar) {
        this.f3860c = bVar;
        this.f3861d = cVar;
        this.e = cVar2;
        this.f = i;
        this.g = i2;
        this.j = iVar;
        this.h = cls;
        this.i = fVar;
    }

    private byte[] a() {
        byte[] b2 = k.b(this.h);
        if (b2 != null) {
            return b2;
        }
        byte[] bytes = this.h.getName().getBytes(c.f3727b);
        k.b(this.h, bytes);
        return bytes;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.g == wVar.g && this.f == wVar.f && l.b(this.j, wVar.j) && this.h.equals(wVar.h) && this.f3861d.equals(wVar.f3861d) && this.e.equals(wVar.e) && this.i.equals(wVar.i);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        int hashCode = (((((this.f3861d.hashCode() * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.g;
        i<?> iVar = this.j;
        if (iVar != null) {
            hashCode = (hashCode * 31) + iVar.hashCode();
        }
        return (((hashCode * 31) + this.h.hashCode()) * 31) + this.i.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f3861d + ", signature=" + this.e + ", width=" + this.f + ", height=" + this.g + ", decodedResourceClass=" + this.h + ", transformation='" + this.j + "', options=" + this.i + '}';
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f3860c.a(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f).putInt(this.g).array();
        this.e.updateDiskCacheKey(messageDigest);
        this.f3861d.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        i<?> iVar = this.j;
        if (iVar != null) {
            iVar.updateDiskCacheKey(messageDigest);
        }
        this.i.updateDiskCacheKey(messageDigest);
        messageDigest.update(a());
        this.f3860c.put(bArr);
    }
}
