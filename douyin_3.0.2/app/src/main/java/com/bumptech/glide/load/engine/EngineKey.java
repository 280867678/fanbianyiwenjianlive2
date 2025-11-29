package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.util.C1995k;
import java.security.MessageDigest;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.engine.n */
/* loaded from: classes.dex */
class EngineKey implements Key {

    /* renamed from: c */
    private final Object f12019c;

    /* renamed from: d */
    private final int f12020d;

    /* renamed from: e */
    private final int f12021e;

    /* renamed from: f */
    private final Class<?> f12022f;

    /* renamed from: g */
    private final Class<?> f12023g;

    /* renamed from: h */
    private final Key f12024h;

    /* renamed from: i */
    private final Map<Class<?>, Transformation<?>> f12025i;

    /* renamed from: j */
    private final Options f12026j;

    /* renamed from: k */
    private int f12027k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EngineKey(Object obj, Key cVar, int i, int i2, Map<Class<?>, Transformation<?>> map, Class<?> cls, Class<?> cls2, Options fVar) {
        this.f12019c = C1995k.m24189a(obj);
        this.f12024h = (Key) C1995k.m24188a(cVar, "Signature must not be null");
        this.f12020d = i;
        this.f12021e = i2;
        this.f12025i = (Map) C1995k.m24189a(map);
        this.f12022f = (Class) C1995k.m24188a(cls, "Resource class must not be null");
        this.f12023g = (Class) C1995k.m24188a(cls2, "Transcode class must not be null");
        this.f12026j = (Options) C1995k.m24189a(fVar);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof EngineKey)) {
            return false;
        }
        EngineKey nVar = (EngineKey) obj;
        return this.f12019c.equals(nVar.f12019c) && this.f12024h.equals(nVar.f12024h) && this.f12021e == nVar.f12021e && this.f12020d == nVar.f12020d && this.f12025i.equals(nVar.f12025i) && this.f12022f.equals(nVar.f12022f) && this.f12023g.equals(nVar.f12023g) && this.f12026j.equals(nVar.f12026j);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.f12027k == 0) {
            this.f12027k = this.f12019c.hashCode();
            this.f12027k = (this.f12027k * 31) + this.f12024h.hashCode();
            this.f12027k = (this.f12027k * 31) + this.f12020d;
            this.f12027k = (this.f12027k * 31) + this.f12021e;
            this.f12027k = (this.f12027k * 31) + this.f12025i.hashCode();
            this.f12027k = (this.f12027k * 31) + this.f12022f.hashCode();
            this.f12027k = (this.f12027k * 31) + this.f12023g.hashCode();
            this.f12027k = (this.f12027k * 31) + this.f12026j.hashCode();
        }
        return this.f12027k;
    }

    public String toString() {
        return "EngineKey{model=" + this.f12019c + ", width=" + this.f12020d + ", height=" + this.f12021e + ", resourceClass=" + this.f12022f + ", transcodeClass=" + this.f12023g + ", signature=" + this.f12024h + ", hashCode=" + this.f12027k + ", transformations=" + this.f12025i + ", options=" + this.f12026j + '}';
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
