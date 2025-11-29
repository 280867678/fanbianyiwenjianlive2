package com.niming.framework.p291a;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.p239a.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

/* compiled from: GsonUtils.java */
/* renamed from: com.niming.framework.a.f */
/* loaded from: classes2.dex */
class C5135f {

    /* renamed from: a */
    private static Gson f28710a;

    static {
        if (f28710a == null) {
            GsonBuilder fVar = new GsonBuilder();
            fVar.m16375c().m16380a((Type) String.class, (Object) new StringTypeAdapter()).m16374d();
            f28710a = fVar.m16368j();
        }
    }

    private C5135f() {
    }

    /* renamed from: a */
    public static String m12175a(Object obj) {
        Gson eVar = f28710a;
        if (eVar != null) {
            return eVar.m16409b(obj);
        }
        return null;
    }

    /* renamed from: a */
    public static <T> T m12173a(String str, Class<T> cls) {
        try {
            if (f28710a != null) {
                return (T) f28710a.m16414a(str, (Class<Object>) cls);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static <T> List<T> m12171b(String str, Class<T> cls) {
        Gson eVar = f28710a;
        if (eVar != null) {
            return (List) eVar.m16413a(str, new TypeToken<List<T>>() { // from class: com.niming.framework.a.f.1
            }.m16454b());
        }
        return null;
    }

    /* renamed from: a */
    public static <T> List<Map<String, T>> m12174a(String str) {
        Gson eVar = f28710a;
        if (eVar != null) {
            return (List) eVar.m16413a(str, new TypeToken<List<Map<String, T>>>() { // from class: com.niming.framework.a.f.2
            }.m16454b());
        }
        return null;
    }

    /* renamed from: b */
    public static <T> Map<String, T> m12172b(String str) {
        Gson eVar = f28710a;
        if (eVar != null) {
            return (Map) eVar.m16413a(str, new TypeToken<Map<String, T>>() { // from class: com.niming.framework.a.f.3
            }.m16454b());
        }
        return null;
    }
}
