package com.niming.framework.b;

import com.google.gson.e;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GsonUtils.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private static e f8250a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: GsonUtils.java */
    /* loaded from: classes2.dex */
    public static class a extends com.google.gson.u.a<List<T>> {
        a() {
        }
    }

    /* compiled from: GsonUtils.java */
    /* loaded from: classes2.dex */
    static class b extends com.google.gson.u.a<List<Map<String, T>>> {
        b() {
        }
    }

    /* compiled from: GsonUtils.java */
    /* loaded from: classes2.dex */
    static class c extends com.google.gson.u.a<Map<String, T>> {
        c() {
        }
    }

    static {
        if (f8250a == null) {
            com.google.gson.f fVar = new com.google.gson.f();
            fVar.g().a((Type) String.class, (Object) new h()).d();
            f8250a = fVar.a();
        }
    }

    private f() {
    }

    public static String a(Object obj) {
        e eVar = f8250a;
        if (eVar != null) {
            return eVar.a(obj);
        }
        return null;
    }

    public static <T> List<T> b(String str, Class<T> cls) {
        e eVar = f8250a;
        if (eVar != null) {
            return (List) eVar.a(str, new a().b());
        }
        return null;
    }

    public static <T> T a(String str, Class<T> cls) {
        try {
            if (f8250a != null) {
                return (T) f8250a.a(str, (Class<Object>) cls);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static <T> List<Map<String, T>> a(String str) {
        e eVar = f8250a;
        if (eVar != null) {
            return (List) eVar.a(str, new b().b());
        }
        return null;
    }

    public static <T> Map<String, T> b(String str) {
        e eVar = f8250a;
        if (eVar != null) {
            return (Map) eVar.a(str, new c().b());
        }
        return null;
    }
}
