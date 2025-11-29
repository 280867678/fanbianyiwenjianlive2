package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Util;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public final class ResourceCacheKey implements Key {

    /* renamed from: a */
    public static final LruCache<Class<?>, byte[]> f11664a = new LruCache<>(50);

    /* renamed from: b */
    public final ArrayPool f11665b;

    /* renamed from: c */
    public final Key f11666c;

    /* renamed from: d */
    public final Key f11667d;

    /* renamed from: e */
    public final int f11668e;

    /* renamed from: f */
    public final int f11669f;

    /* renamed from: g */
    public final Class<?> f11670g;

    /* renamed from: h */
    public final Options f11671h;

    /* renamed from: i */
    public final Transformation<?> f11672i;

    public ResourceCacheKey(ArrayPool arrayPool, Key key, Key key2, int i, int i2, Transformation<?> transformation, Class<?> cls, Options options) {
        this.f11665b = arrayPool;
        this.f11666c = key;
        this.f11667d = key2;
        this.f11668e = i;
        this.f11669f = i2;
        this.f11672i = transformation;
        this.f11670g = cls;
        this.f11671h = options;
    }

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f11665b.mo32787b(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f11668e).putInt(this.f11669f).array();
        this.f11667d.mo32114a(messageDigest);
        this.f11666c.mo32114a(messageDigest);
        messageDigest.update(bArr);
        Transformation<?> transformation = this.f11672i;
        if (transformation != null) {
            transformation.mo32114a(messageDigest);
        }
        this.f11671h.mo32114a(messageDigest);
        messageDigest.update(m32829a());
        this.f11665b.put(bArr);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof ResourceCacheKey)) {
            return false;
        }
        ResourceCacheKey resourceCacheKey = (ResourceCacheKey) obj;
        return this.f11669f == resourceCacheKey.f11669f && this.f11668e == resourceCacheKey.f11668e && Util.m32058b(this.f11672i, resourceCacheKey.f11672i) && this.f11670g.equals(resourceCacheKey.f11670g) && this.f11666c.equals(resourceCacheKey.f11666c) && this.f11667d.equals(resourceCacheKey.f11667d) && this.f11671h.equals(resourceCacheKey.f11671h);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        int hashCode = (((((this.f11666c.hashCode() * 31) + this.f11667d.hashCode()) * 31) + this.f11668e) * 31) + this.f11669f;
        Transformation<?> transformation = this.f11672i;
        if (transformation != null) {
            hashCode = (hashCode * 31) + transformation.hashCode();
        }
        return (((hashCode * 31) + this.f11670g.hashCode()) * 31) + this.f11671h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f11666c + ", signature=" + this.f11667d + ", width=" + this.f11668e + ", height=" + this.f11669f + ", decodedResourceClass=" + this.f11670g + ", transformation='" + this.f11672i + "', options=" + this.f11671h + '}';
    }

    /* renamed from: a */
    public final byte[] m32829a() {
        byte[] a = f11664a.m32092a((LruCache<Class<?>, byte[]>) this.f11670g);
        if (a != null) {
            return a;
        }
        byte[] bytes = this.f11670g.getName().getBytes(Key.f11404a);
        f11664a.m32088b(this.f11670g, bytes);
        return bytes;
    }
}
