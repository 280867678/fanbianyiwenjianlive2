package com.blankj.utilcode.util;

import android.util.Log;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* loaded from: classes.dex */
public final class BusUtils {

    /* renamed from: a */
    private static final Object f10758a = new Object();

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.CLASS)
    /* loaded from: classes.dex */
    public @interface Subscribe {
        String name() default "";

        int priority() default 0;
    }

    /* renamed from: a */
    public static <T> T m27703a(String str, Object... objArr) {
        if (str == null || str.length() == 0) {
            return null;
        }
        T t = (T) m27702b(str, objArr);
        if (!f10758a.equals(t)) {
            return t;
        }
        Log.e("BusUtils", "bus of <" + str + "> didn't exist.");
        return null;
    }

    /* renamed from: b */
    private static Object m27702b(String str, Object[] objArr) {
        return f10758a;
    }
}
