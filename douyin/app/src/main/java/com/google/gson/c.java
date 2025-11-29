package com.google.gson;

import com.google.gson.internal.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;

/* compiled from: FieldAttributes.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Field f7181a;

    public c(Field field) {
        a.a(field);
        this.f7181a = field;
    }

    public <T extends Annotation> T a(Class<T> cls) {
        return (T) this.f7181a.getAnnotation(cls);
    }

    public Class<?> b() {
        return this.f7181a.getType();
    }

    public Type c() {
        return this.f7181a.getGenericType();
    }

    public Class<?> d() {
        return this.f7181a.getDeclaringClass();
    }

    public String e() {
        return this.f7181a.getName();
    }

    boolean f() {
        return this.f7181a.isSynthetic();
    }

    public Collection<Annotation> a() {
        return Arrays.asList(this.f7181a.getAnnotations());
    }

    public boolean a(int i) {
        return (i & this.f7181a.getModifiers()) != 0;
    }

    Object a(Object obj) throws IllegalAccessException {
        return this.f7181a.get(obj);
    }
}
