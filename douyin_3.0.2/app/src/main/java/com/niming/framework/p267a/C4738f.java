package com.niming.framework.p267a;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.p219a.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GsonUtils.java */
/* renamed from: com.niming.framework.a.f */
/* loaded from: classes2.dex */
public class C4738f {

    /* renamed from: a */
    private static Gson f26504a;

    static {
        if (f26504a == null) {
            GsonBuilder fVar = new GsonBuilder();
            fVar.m13790c().m13795a((Type) String.class, (Object) new StringTypeAdapter()).m13789d();
            f26504a = fVar.m13783j();
        }
    }

    private C4738f() {
    }

    /* renamed from: a */
    public static String m9785a(Object obj) {
        Gson eVar = f26504a;
        if (eVar != null) {
            return eVar.m13824b(obj);
        }
        return null;
    }

    /* renamed from: a */
    public static <T> T m9783a(String str, Class<T> cls) {
        try {
            if (f26504a != null) {
                return (T) f26504a.m13829a(str, (Class<Object>) cls);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static <T> List<T> m9781b(String str, Class<T> cls) {
        Gson eVar = f26504a;
        if (eVar != null) {
            return (List) eVar.m13828a(str, new TypeToken<List<T>>() { // from class: com.niming.framework.a.f.1
            }.m13869b());
        }
        return null;
    }

    /* renamed from: a */
    public static <T> List<Map<String, T>> m9784a(String str) {
        Gson eVar = f26504a;
        if (eVar != null) {
            return (List) eVar.m13828a(str, new TypeToken<List<Map<String, T>>>() { // from class: com.niming.framework.a.f.2
            }.m13869b());
        }
        return null;
    }

    /* renamed from: b */
    public static <T> Map<String, T> m9782b(String str) {
        Gson eVar = f26504a;
        if (eVar != null) {
            return (Map) eVar.m13828a(str, new TypeToken<Map<String, T>>() { // from class: com.niming.framework.a.f.3
            }.m13869b());
        }
        return null;
    }
}
