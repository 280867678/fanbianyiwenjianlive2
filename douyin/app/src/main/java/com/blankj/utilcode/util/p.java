package com.blankj.utilcode.util;

import java.lang.reflect.Type;

/* compiled from: CloneUtils.java */
/* loaded from: classes.dex */
public final class p {
    private p() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static <T> T a(T t, Type type) {
        try {
            return (T) i1.a(i1.a(t), type);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
