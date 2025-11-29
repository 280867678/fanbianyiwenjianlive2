package com.blankj.utilcode.util;

import android.content.res.Resources;
import java.util.IllegalFormatException;

/* renamed from: com.blankj.utilcode.util.w */
/* loaded from: classes.dex */
public final class C3406w {
    /* renamed from: a */
    public static String m15609a(String str, Object... objArr) {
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
    public static String m15610b(int i) {
        return m15611c(i, null);
    }

    /* renamed from: c */
    public static String m15611c(int i, Object... objArr) {
        try {
            return m15609a(C3347a0.m15347a().getString(i), objArr);
        } catch (Resources.NotFoundException e) {
            e.printStackTrace();
            return String.valueOf(i);
        }
    }

    /* renamed from: d */
    public static boolean m15612d(String str) {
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
