package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.i;
import com.bumptech.glide.util.k;
import java.security.MessageDigest;
import java.util.Map;

/* compiled from: EngineKey.java */
/* loaded from: classes.dex */
class n implements c {

    /* renamed from: c  reason: collision with root package name */
    private final Object f3852c;

    /* renamed from: d  reason: collision with root package name */
    private final int f3853d;
    private final int e;
    private final Class<?> f;
    private final Class<?> g;
    private final c h;
    private final Map<Class<?>, i<?>> i;
    private final f j;
    private int k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n(Object obj, c cVar, int i, int i2, Map<Class<?>, i<?>> map, Class<?> cls, Class<?> cls2, f fVar) {
        this.f3852c = k.a(obj);
        this.h = (c) k.a(cVar, "Signature must not be null");
        this.f3853d = i;
        this.e = i2;
        this.i = (Map) k.a(map);
        this.f = (Class) k.a(cls, "Resource class must not be null");
        this.g = (Class) k.a(cls2, "Transcode class must not be null");
        this.j = (f) k.a(fVar);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f3852c.equals(nVar.f3852c) && this.h.equals(nVar.h) && this.e == nVar.e && this.f3853d == nVar.f3853d && this.i.equals(nVar.i) && this.f.equals(nVar.f) && this.g.equals(nVar.g) && this.j.equals(nVar.j);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        if (this.k == 0) {
            this.k = this.f3852c.hashCode();
            this.k = (this.k * 31) + this.h.hashCode();
            this.k = (this.k * 31) + this.f3853d;
            this.k = (this.k * 31) + this.e;
            this.k = (this.k * 31) + this.i.hashCode();
            this.k = (this.k * 31) + this.f.hashCode();
            this.k = (this.k * 31) + this.g.hashCode();
            this.k = (this.k * 31) + this.j.hashCode();
        }
        return this.k;
    }

    public String toString() {
        return "EngineKey{model=" + this.f3852c + ", width=" + this.f3853d + ", height=" + this.e + ", resourceClass=" + this.f + ", transcodeClass=" + this.g + ", signature=" + this.h + ", hashCode=" + this.k + ", transformations=" + this.i + ", options=" + this.j + '}';
    }

    @Override // com.bumptech.glide.load.c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
