package com.umeng.vt.diff.util;

import android.text.TextUtils;

/* loaded from: classes6.dex */
public class ClassLoadUtil {
    public static Class<?> findClass(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return Class.forName(str);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
