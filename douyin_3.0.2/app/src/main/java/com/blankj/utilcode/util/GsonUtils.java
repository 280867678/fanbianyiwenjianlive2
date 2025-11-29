package com.blankj.utilcode.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.p219a.TypeToken;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.blankj.utilcode.util.z */
/* loaded from: classes.dex */
public final class GsonUtils {

    /* renamed from: a */
    private static final Gson f11161a = m25634b(true);

    /* renamed from: b */
    private static final Gson f11162b = m25634b(false);

    private GsonUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static Gson m25646a() {
        return m25636a(true);
    }

    /* renamed from: a */
    public static Gson m25636a(boolean z) {
        return z ? f11162b : f11161a;
    }

    /* renamed from: a */
    public static String m25643a(Object obj) {
        return m25642a(obj, true);
    }

    /* renamed from: a */
    public static String m25642a(Object obj, boolean z) {
        return (z ? f11161a : f11162b).m13824b(obj);
    }

    /* renamed from: a */
    public static <T> T m25641a(String str, Class<T> cls) {
        return (T) f11161a.m13829a(str, (Class<Object>) cls);
    }

    /* renamed from: a */
    public static <T> T m25640a(String str, Type type) {
        return (T) f11161a.m13828a(str, type);
    }

    /* renamed from: a */
    public static <T> T m25645a(Reader reader, Class<T> cls) {
        return (T) f11161a.m13839a(reader, (Class<Object>) cls);
    }

    /* renamed from: a */
    public static <T> T m25644a(Reader reader, Type type) {
        return (T) f11161a.m13838a(reader, type);
    }

    /* renamed from: a */
    public static Type m25639a(Type type) {
        return TypeToken.m13870a(List.class, type).m13869b();
    }

    /* renamed from: b */
    public static Type m25635b(Type type) {
        return TypeToken.m13870a(Set.class, type).m13869b();
    }

    /* renamed from: a */
    public static Type m25638a(Type type, Type type2) {
        return TypeToken.m13870a(Map.class, type, type2).m13869b();
    }

    /* renamed from: c */
    public static Type m25633c(Type type) {
        return TypeToken.m13865c(type).m13869b();
    }

    /* renamed from: a */
    public static Type m25637a(Type type, Type... typeArr) {
        return TypeToken.m13870a(type, typeArr).m13869b();
    }

    /* renamed from: b */
    private static Gson m25634b(boolean z) {
        GsonBuilder fVar = new GsonBuilder();
        if (z) {
            fVar.m13790c();
        }
        return fVar.m13783j();
    }
}
