package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class MultiClassKey {

    /* renamed from: a */
    public Class<?> f12371a;

    /* renamed from: b */
    public Class<?> f12372b;

    /* renamed from: c */
    public Class<?> f12373c;

    public MultiClassKey() {
    }

    /* renamed from: a */
    public void m32082a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f12371a = cls;
        this.f12372b = cls2;
        this.f12373c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MultiClassKey.class != obj.getClass()) {
            return false;
        }
        MultiClassKey multiClassKey = (MultiClassKey) obj;
        return this.f12371a.equals(multiClassKey.f12371a) && this.f12372b.equals(multiClassKey.f12372b) && Util.m32058b(this.f12373c, multiClassKey.f12373c);
    }

    public int hashCode() {
        int hashCode = ((this.f12371a.hashCode() * 31) + this.f12372b.hashCode()) * 31;
        Class<?> cls = this.f12373c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f12371a + ", second=" + this.f12372b + '}';
    }

    public MultiClassKey(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        m32082a(cls, cls2, cls3);
    }
}
