package com.blankj.utilcode.util;

import android.view.View;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;

/* renamed from: com.blankj.utilcode.util.c */
/* loaded from: classes.dex */
public final class AntiShakeUtils {

    /* renamed from: a */
    private static final long f11080a = 200;

    /* renamed from: b */
    private static final int f11081b = 2130706431;

    private AntiShakeUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m26522a(@NonNull View view) {
        if (view != null) {
            return m26521a(view, f11080a);
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static boolean m26521a(@NonNull View view, @IntRange(from = 0) long j) {
        if (view != null) {
            long currentTimeMillis = System.currentTimeMillis();
            Object tag = view.getTag(f11081b);
            if (!(tag instanceof Long)) {
                view.setTag(f11081b, Long.valueOf(currentTimeMillis));
                return true;
            } else if (currentTimeMillis - ((Long) tag).longValue() <= j) {
                return false;
            } else {
                view.setTag(f11081b, Long.valueOf(currentTimeMillis));
                return true;
            }
        } else {
            throw new NullPointerException("Argument 'view' of type View (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }
}
