package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;
import java.util.Map;

/* loaded from: classes.dex */
public class EngineKey implements Key {

    /* renamed from: a */
    public final Object f11618a;

    /* renamed from: b */
    public final int f11619b;

    /* renamed from: c */
    public final int f11620c;

    /* renamed from: d */
    public final Class<?> f11621d;

    /* renamed from: e */
    public final Class<?> f11622e;

    /* renamed from: f */
    public final Key f11623f;

    /* renamed from: g */
    public final Map<Class<?>, Transformation<?>> f11624g;

    /* renamed from: h */
    public final Options f11625h;

    /* renamed from: i */
    public int f11626i;

    public EngineKey(Object obj, Key key, int i, int i2, Map<Class<?>, Transformation<?>> map, Class<?> cls, Class<?> cls2, Options options) {
        Preconditions.m32081a(obj);
        this.f11618a = obj;
        Preconditions.m32080a(key, "Signature must not be null");
        this.f11623f = key;
        this.f11619b = i;
        this.f11620c = i2;
        Preconditions.m32081a(map);
        this.f11624g = map;
        Preconditions.m32080a(cls, "Resource class must not be null");
        this.f11621d = cls;
        Preconditions.m32080a(cls2, "Transcode class must not be null");
        this.f11622e = cls2;
        Preconditions.m32081a(options);
        this.f11625h = options;
    }

    @Override // com.bumptech.glide.load.Key
    /* renamed from: a */
    public void mo32114a(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (!(obj instanceof EngineKey)) {
            return false;
        }
        EngineKey engineKey = (EngineKey) obj;
        return this.f11618a.equals(engineKey.f11618a) && this.f11623f.equals(engineKey.f11623f) && this.f11620c == engineKey.f11620c && this.f11619b == engineKey.f11619b && this.f11624g.equals(engineKey.f11624g) && this.f11621d.equals(engineKey.f11621d) && this.f11622e.equals(engineKey.f11622e) && this.f11625h.equals(engineKey.f11625h);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        if (this.f11626i == 0) {
            this.f11626i = this.f11618a.hashCode();
            this.f11626i = (this.f11626i * 31) + this.f11623f.hashCode();
            this.f11626i = (this.f11626i * 31) + this.f11619b;
            this.f11626i = (this.f11626i * 31) + this.f11620c;
            this.f11626i = (this.f11626i * 31) + this.f11624g.hashCode();
            this.f11626i = (this.f11626i * 31) + this.f11621d.hashCode();
            this.f11626i = (this.f11626i * 31) + this.f11622e.hashCode();
            this.f11626i = (this.f11626i * 31) + this.f11625h.hashCode();
        }
        return this.f11626i;
    }

    public String toString() {
        return "EngineKey{model=" + this.f11618a + ", width=" + this.f11619b + ", height=" + this.f11620c + ", resourceClass=" + this.f11621d + ", transcodeClass=" + this.f11622e + ", signature=" + this.f11623f + ", hashCode=" + this.f11626i + ", transformations=" + this.f11624g + ", options=" + this.f11625h + '}';
    }
}
