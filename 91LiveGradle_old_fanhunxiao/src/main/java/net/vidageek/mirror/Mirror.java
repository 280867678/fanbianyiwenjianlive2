package net.vidageek.mirror;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import net.vidageek.mirror.dsl.AccessorsController;
import net.vidageek.mirror.dsl.ClassController;
import net.vidageek.mirror.dsl.FieldController;
import net.vidageek.mirror.dsl.MemberController;

@Deprecated
public final class Mirror {
    private static final net.vidageek.mirror.dsl.Mirror mirror = new net.vidageek.mirror.dsl.Mirror();

    private Mirror() {
    }

    public static Class<?> reflectClass(String str) {
        return mirror.reflectClass(str);
    }

    /* renamed from: on */
    public static <T> ClassController<T> m3314on(Class<T> cls) {
        return mirror.mo56184on((Class) cls);
    }

    /* renamed from: on */
    public static AccessorsController m3313on(Object obj) {
        return mirror.mo56183on(obj);
    }

    /* renamed from: on */
    public static ClassController<?> m3315on(String str) {
        return mirror.mo56185on(str);
    }

    /* renamed from: on */
    public static MemberController m3317on(AnnotatedElement annotatedElement) {
        return mirror.mo56187on(annotatedElement);
    }

    /* renamed from: on */
    public static FieldController m3316on(Field field) {
        return mirror.mo56186on(field);
    }
}
