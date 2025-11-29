package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.util.C2280k;
import java.security.MessageDigest;
import java.util.Map;

/* renamed from: com.bumptech.glide.load.engine.n */
/* loaded from: classes.dex */
class EngineKey implements AbstractC2119c {

    /* renamed from: c */
    private final Object f13763c;

    /* renamed from: d */
    private final int f13764d;

    /* renamed from: e */
    private final int f13765e;

    /* renamed from: f */
    private final Class<?> f13766f;

    /* renamed from: g */
    private final Class<?> f13767g;

    /* renamed from: h */
    private final AbstractC2119c f13768h;

    /* renamed from: i */
    private final Map<Class<?>, Transformation<?>> f13769i;

    /* renamed from: j */
    private final Options f13770j;

    /* renamed from: k */
    private int f13771k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EngineKey(Object obj, AbstractC2119c cVar, int i, int i2, Map<Class<?>, Transformation<?>> map, Class<?> cls, Class<?> cls2, Options fVar) {
        this.f13763c = C2280k.m27322a(obj);
        this.f13768h = (AbstractC2119c) C2280k.m27321a(cVar, "Signature must not be null");
        this.f13764d = i;
        this.f13765e = i2;
        this.f13769i = (Map) C2280k.m27322a(map);
        this.f13766f = (Class) C2280k.m27321a(cls, "Resource class must not be null");
        this.f13767g = (Class) C2280k.m27321a(cls2, "Transcode class must not be null");
        this.f13770j = (Options) C2280k.m27322a(fVar);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public boolean equals(Object obj) {
        if (!(obj instanceof EngineKey)) {
            return false;
        }
        EngineKey nVar = (EngineKey) obj;
        return this.f13763c.equals(nVar.f13763c) && this.f13768h.equals(nVar.f13768h) && this.f13765e == nVar.f13765e && this.f13764d == nVar.f13764d && this.f13769i.equals(nVar.f13769i) && this.f13766f.equals(nVar.f13766f) && this.f13767g.equals(nVar.f13767g) && this.f13770j.equals(nVar.f13770j);
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public int hashCode() {
        if (this.f13771k == 0) {
            this.f13771k = this.f13763c.hashCode();
            this.f13771k = (this.f13771k * 31) + this.f13768h.hashCode();
            this.f13771k = (this.f13771k * 31) + this.f13764d;
            this.f13771k = (this.f13771k * 31) + this.f13765e;
            this.f13771k = (this.f13771k * 31) + this.f13769i.hashCode();
            this.f13771k = (this.f13771k * 31) + this.f13766f.hashCode();
            this.f13771k = (this.f13771k * 31) + this.f13767g.hashCode();
            this.f13771k = (this.f13771k * 31) + this.f13770j.hashCode();
        }
        return this.f13771k;
    }

    public String toString() {
        return "EngineKey{model=" + this.f13763c + ", width=" + this.f13764d + ", height=" + this.f13765e + ", resourceClass=" + this.f13766f + ", transcodeClass=" + this.f13767g + ", signature=" + this.f13768h + ", hashCode=" + this.f13771k + ", transformations=" + this.f13769i + ", options=" + this.f13770j + '}';
    }

    @Override // com.bumptech.glide.load.AbstractC2119c
    public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
