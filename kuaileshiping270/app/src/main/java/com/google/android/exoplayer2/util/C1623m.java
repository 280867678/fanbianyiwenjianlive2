package com.google.android.exoplayer2.util;

import com.google.gson.Gson;

/* renamed from: com.google.android.exoplayer2.util.m */
/* loaded from: classes3.dex */
public final class C1623m {
    public static final String OooO00o(Object obj) {
        String json = new Gson().toJson(obj);
        C1907tw.OooO0Oo(json, "Gson().toJson(this)");
        return json;
    }

    public static final <T> T OooO0O0(String str, Class<T> cls) {
        C1907tw.OooO0o0(str, "json");
        C1907tw.OooO0o0(cls, "clazz");
        return (T) new Gson().fromJson(str, (Class<Object>) cls);
    }
}
