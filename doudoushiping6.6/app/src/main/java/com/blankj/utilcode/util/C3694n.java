package com.blankj.utilcode.util;

import com.google.gson.Gson;
import java.lang.reflect.Type;

/* renamed from: com.blankj.utilcode.util.n */
/* loaded from: classes2.dex */
public final class C3694n {
    private C3694n() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static <T> T m58321a(T t, Type type) {
        try {
            Gson gson = new Gson();
            return (T) gson.fromJson(gson.toJson(t), type);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
