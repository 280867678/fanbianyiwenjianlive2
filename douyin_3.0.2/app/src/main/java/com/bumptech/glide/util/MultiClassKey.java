package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: com.bumptech.glide.util.j */
/* loaded from: classes.dex */
public class MultiClassKey {

    /* renamed from: a */
    private Class<?> f12618a;

    /* renamed from: b */
    private Class<?> f12619b;

    /* renamed from: c */
    private Class<?> f12620c;

    public MultiClassKey() {
    }

    public MultiClassKey(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        m24191a(cls, cls2);
    }

    public MultiClassKey(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        m24190a(cls, cls2, cls3);
    }

    /* renamed from: a */
    public void m24191a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        m24190a(cls, cls2, null);
    }

    /* renamed from: a */
    public void m24190a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f12618a = cls;
        this.f12619b = cls2;
        this.f12620c = cls3;
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f12618a + ", second=" + this.f12619b + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MultiClassKey jVar = (MultiClassKey) obj;
        return this.f12618a.equals(jVar.f12618a) && this.f12619b.equals(jVar.f12619b) && C1996l.m24175a(this.f12620c, jVar.f12620c);
    }

    public int hashCode() {
        int hashCode = ((this.f12618a.hashCode() * 31) + this.f12619b.hashCode()) * 31;
        Class<?> cls = this.f12620c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }
}
