package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: com.bumptech.glide.util.j */
/* loaded from: classes.dex */
public class MultiClassKey {

    /* renamed from: a */
    private Class<?> f14362a;

    /* renamed from: b */
    private Class<?> f14363b;

    /* renamed from: c */
    private Class<?> f14364c;

    public MultiClassKey() {
    }

    public MultiClassKey(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        m27324a(cls, cls2);
    }

    public MultiClassKey(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        m27323a(cls, cls2, cls3);
    }

    /* renamed from: a */
    public void m27324a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        m27323a(cls, cls2, null);
    }

    /* renamed from: a */
    public void m27323a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f14362a = cls;
        this.f14363b = cls2;
        this.f14364c = cls3;
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f14362a + ", second=" + this.f14363b + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MultiClassKey jVar = (MultiClassKey) obj;
        return this.f14362a.equals(jVar.f14362a) && this.f14363b.equals(jVar.f14363b) && C2281l.m27308a(this.f14364c, jVar.f14364c);
    }

    public int hashCode() {
        int hashCode = ((this.f14362a.hashCode() * 31) + this.f14363b.hashCode()) * 31;
        Class<?> cls = this.f14364c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }
}
