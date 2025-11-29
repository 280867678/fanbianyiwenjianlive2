package com.google.gson;

import com.google.gson.internal.C$Gson$Preconditions;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;

/* renamed from: com.google.gson.c */
/* loaded from: classes.dex */
public final class FieldAttributes {

    /* renamed from: a */
    private final Field f23261a;

    public FieldAttributes(Field field) {
        C$Gson$Preconditions.m13730a(field);
        this.f23261a = field;
    }

    /* renamed from: a */
    public Class<?> m13862a() {
        return this.f23261a.getDeclaringClass();
    }

    /* renamed from: b */
    public String m13858b() {
        return this.f23261a.getName();
    }

    /* renamed from: c */
    public Type m13857c() {
        return this.f23261a.getGenericType();
    }

    /* renamed from: d */
    public Class<?> m13856d() {
        return this.f23261a.getType();
    }

    /* renamed from: a */
    public <T extends Annotation> T m13860a(Class<T> cls) {
        return (T) this.f23261a.getAnnotation(cls);
    }

    /* renamed from: e */
    public Collection<Annotation> m13855e() {
        return Arrays.asList(this.f23261a.getAnnotations());
    }

    /* renamed from: a */
    public boolean m13861a(int i) {
        return (i & this.f23261a.getModifiers()) != 0;
    }

    /* renamed from: a */
    Object m13859a(Object obj) throws IllegalAccessException {
        return this.f23261a.get(obj);
    }

    /* renamed from: f */
    boolean m13854f() {
        return this.f23261a.isSynthetic();
    }
}
