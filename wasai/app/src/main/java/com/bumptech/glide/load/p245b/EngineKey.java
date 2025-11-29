package com.bumptech.glide.load.p245b;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.p241g.C2725j;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.b.n */
/* loaded from: classes.dex */
public class EngineKey implements Key {

    /* renamed from: b */
    private final Object f14021b;

    /* renamed from: c */
    private final int f14022c;

    /* renamed from: d */
    private final int f14023d;

    /* renamed from: e */
    private final Class<?> f14024e;

    /* renamed from: f */
    private final Class<?> f14025f;

    /* renamed from: g */
    private final Key f14026g;

    /* renamed from: h */
    private final Map<Class<?>, Transformation<?>> f14027h;

    /* renamed from: i */
    private final Options f14028i;

    /* renamed from: j */
    private int f14029j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EngineKey(Object obj, Key gVar, int i, int i2, Map<Class<?>, Transformation<?>> map, Class<?> cls, Class<?> cls2, Options jVar) {
        this.f14021b = C2725j.m11214a(obj);
        this.f14026g = (Key) C2725j.m11213a(gVar, "Signature must not be null");
        this.f14022c = i;
        this.f14023d = i2;
        this.f14027h = (Map) C2725j.m11214a(map);
        this.f14024e = (Class) C2725j.m11213a(cls, "Resource class must not be null");
        this.f14025f = (Class) C2725j.m11213a(cls2, "Transcode class must not be null");
        this.f14028i = (Options) C2725j.m11214a(jVar);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof EngineKey)) {
            return false;
        }
        EngineKey nVar = (EngineKey) obj;
        return this.f14021b.equals(nVar.f14021b) && this.f14026g.equals(nVar.f14026g) && this.f14023d == nVar.f14023d && this.f14022c == nVar.f14022c && this.f14027h.equals(nVar.f14027h) && this.f14024e.equals(nVar.f14024e) && this.f14025f.equals(nVar.f14025f) && this.f14028i.equals(nVar.f14028i);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.f14029j == 0) {
            this.f14029j = this.f14021b.hashCode();
            this.f14029j = (this.f14029j * 31) + this.f14026g.hashCode();
            this.f14029j = (this.f14029j * 31) + this.f14022c;
            this.f14029j = (this.f14029j * 31) + this.f14023d;
            this.f14029j = (this.f14029j * 31) + this.f14027h.hashCode();
            this.f14029j = (this.f14029j * 31) + this.f14024e.hashCode();
            this.f14029j = (this.f14029j * 31) + this.f14025f.hashCode();
            this.f14029j = (this.f14029j * 31) + this.f14028i.hashCode();
        }
        return this.f14029j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f14021b + ", width=" + this.f14022c + ", height=" + this.f14023d + ", resourceClass=" + this.f14024e + ", transcodeClass=" + this.f14025f + ", signature=" + this.f14026g + ", hashCode=" + this.f14029j + ", transformations=" + this.f14027h + ", options=" + this.f14028i + '}';
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
