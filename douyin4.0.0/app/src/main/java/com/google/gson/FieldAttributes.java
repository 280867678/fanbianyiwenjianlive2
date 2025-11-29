package com.google.gson;

import com.google.gson.internal.C$Gson$Preconditions;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: com.google.gson.c */
/* loaded from: classes2.dex */
public final class FieldAttributes {

    /* renamed from: a */
    private final Field f25287a;

    public FieldAttributes(Field field) {
        C$Gson$Preconditions.m16315a(field);
        this.f25287a = field;
    }

    /* renamed from: a */
    public Class<?> m16447a() {
        return this.f25287a.getDeclaringClass();
    }

    /* renamed from: b */
    public String m16443b() {
        return this.f25287a.getName();
    }

    /* renamed from: c */
    public Type m16442c() {
        return this.f25287a.getGenericType();
    }

    /* renamed from: d */
    public Class<?> m16441d() {
        return this.f25287a.getType();
    }

    /* renamed from: a */
    public <T extends Annotation> T m16445a(Class<T> cls) {
        return (T) this.f25287a.getAnnotation(cls);
    }

    /* renamed from: e */
    public Collection<Annotation> m16440e() {
        return Arrays.asList(this.f25287a.getAnnotations());
    }

    /* renamed from: a */
    public boolean m16446a(int i) {
        return (i & this.f25287a.getModifiers()) != 0;
    }

    /* renamed from: a */
    Object m16444a(Object obj) throws IllegalAccessException {
        return this.f25287a.get(obj);
    }

    /* renamed from: f */
    boolean m16439f() {
        return this.f25287a.isSynthetic();
    }
}
