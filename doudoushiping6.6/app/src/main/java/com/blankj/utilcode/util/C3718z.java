package com.blankj.utilcode.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.blankj.utilcode.util.z */
/* loaded from: classes2.dex */
public final class C3718z {

    /* renamed from: a */
    private static final Gson f11120a = m57885b(true);

    /* renamed from: b */
    private static final Gson f11121b = m57885b(false);

    private C3718z() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static Gson m57899a() {
        return m57887a(true);
    }

    /* renamed from: a */
    public static Gson m57887a(boolean z) {
        return z ? f11121b : f11120a;
    }

    /* renamed from: a */
    public static String m57896a(Object obj) {
        return m57893a(obj, true);
    }

    /* renamed from: a */
    public static String m57893a(Object obj, boolean z) {
        return (z ? f11120a : f11121b).toJson(obj);
    }

    /* renamed from: a */
    public static String m57895a(Object obj, Type type) {
        return m57894a(obj, type, true);
    }

    /* renamed from: a */
    public static String m57894a(Object obj, Type type, boolean z) {
        return (z ? f11120a : f11121b).toJson(obj, type);
    }

    /* renamed from: a */
    public static <T> T m57892a(String str, Class<T> cls) {
        return (T) f11120a.fromJson(str, (Class<Object>) cls);
    }

    /* renamed from: a */
    public static <T> T m57891a(String str, Type type) {
        return (T) f11120a.fromJson(str, type);
    }

    /* renamed from: a */
    public static <T> T m57898a(Reader reader, Class<T> cls) {
        return (T) f11120a.fromJson(reader, (Class<Object>) cls);
    }

    /* renamed from: a */
    public static <T> T m57897a(Reader reader, Type type) {
        return (T) f11120a.fromJson(reader, type);
    }

    /* renamed from: a */
    public static Type m57890a(Type type) {
        return TypeToken.getParameterized(List.class, type).getType();
    }

    /* renamed from: b */
    public static Type m57886b(Type type) {
        return TypeToken.getParameterized(Set.class, type).getType();
    }

    /* renamed from: a */
    public static Type m57889a(Type type, Type type2) {
        return TypeToken.getParameterized(Map.class, type, type2).getType();
    }

    /* renamed from: c */
    public static Type m57884c(Type type) {
        return TypeToken.getArray(type).getType();
    }

    /* renamed from: a */
    public static Type m57888a(Type type, Type... typeArr) {
        return TypeToken.getParameterized(type, typeArr).getType();
    }

    /* renamed from: b */
    private static Gson m57885b(boolean z) {
        GsonBuilder gsonBuilder = new GsonBuilder();
        if (z) {
            gsonBuilder.serializeNulls();
        }
        return gsonBuilder.create();
    }
}
