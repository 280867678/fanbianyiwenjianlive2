package com.blankj.utilcode.util;

import com.google.gson.Gson;
import java.lang.reflect.Type;

/* renamed from: com.blankj.utilcode.util.n */
/* loaded from: classes.dex */
public final class CloneUtils {
    private CloneUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static <T> T m26072a(T t, Type type) {
        try {
            Gson eVar = new Gson();
            return (T) eVar.m13828a(eVar.m13824b(t), type);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
