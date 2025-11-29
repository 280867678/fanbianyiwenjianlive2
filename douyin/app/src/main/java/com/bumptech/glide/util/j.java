package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: MultiClassKey.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private Class<?> f4241a;

    /* renamed from: b  reason: collision with root package name */
    private Class<?> f4242b;

    /* renamed from: c  reason: collision with root package name */
    private Class<?> f4243c;

    public j() {
    }

    public void a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        a(cls, cls2, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f4241a.equals(jVar.f4241a) && this.f4242b.equals(jVar.f4242b) && l.b(this.f4243c, jVar.f4243c);
    }

    public int hashCode() {
        int hashCode = ((this.f4241a.hashCode() * 31) + this.f4242b.hashCode()) * 31;
        Class<?> cls = this.f4243c;
        return hashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f4241a + ", second=" + this.f4242b + '}';
    }

    public j(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
        a(cls, cls2);
    }

    public void a(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        this.f4241a = cls;
        this.f4242b = cls2;
        this.f4243c = cls3;
    }

    public j(@NonNull Class<?> cls, @NonNull Class<?> cls2, @Nullable Class<?> cls3) {
        a(cls, cls2, cls3);
    }
}
