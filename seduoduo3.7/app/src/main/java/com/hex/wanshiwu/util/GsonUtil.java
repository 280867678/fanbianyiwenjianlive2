package com.hex.wanshiwu.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.lang.reflect.Type;

/* loaded from: classes2.dex */
public class GsonUtil {

    /* renamed from: a */
    public static final Gson f28733a = new Gson();

    /* renamed from: b */
    public static final Gson f28734b = new GsonBuilder().m15417b().m15421a();

    /* renamed from: a */
    public static <T> T m14695a(String str, Class cls) {
        return (T) f28733a.m15432a(str, (Class<Object>) cls);
    }

    /* renamed from: b */
    public static String m14693b(Object obj) {
        return f28734b.m15437a(obj);
    }

    /* renamed from: a */
    public static <T> T m14694a(String str, Type type) {
        return (T) f28733a.m15431a(str, type);
    }

    /* renamed from: a */
    public static String m14696a(Object obj) {
        return f28733a.m15437a(obj);
    }
}
