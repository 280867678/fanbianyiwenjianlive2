package com.blankj.utilcode.util;

import android.content.res.Resources;
import java.util.IllegalFormatException;

/* renamed from: com.blankj.utilcode.util.w */
/* loaded from: classes.dex */
public final class C3424w {
    /* renamed from: a */
    public static String m14217a(String str, Object... objArr) {
        if (str == null || objArr == null || objArr.length <= 0) {
            return str;
        }
        try {
            return String.format(str, objArr);
        } catch (IllegalFormatException e) {
            e.printStackTrace();
            return str;
        }
    }

    /* renamed from: b */
    public static String m14216b(int i) {
        return m14215c(i, null);
    }

    /* renamed from: c */
    public static String m14215c(int i, Object... objArr) {
        try {
            return m14217a(C3365a0.m14476a().getString(i), objArr);
        } catch (Resources.NotFoundException e) {
            e.printStackTrace();
            return String.valueOf(i);
        }
    }

    /* renamed from: d */
    public static boolean m14214d(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
