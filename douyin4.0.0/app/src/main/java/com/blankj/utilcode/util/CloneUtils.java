package com.blankj.utilcode.util;

import java.lang.reflect.Type;

/* renamed from: com.blankj.utilcode.util.o */
/* loaded from: classes.dex */
public final class CloneUtils {
    private CloneUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static <T> T m29157a(T t, Type type) {
        try {
            return (T) UtilsBridge.m29920a(UtilsBridge.m29927a(t), type);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
