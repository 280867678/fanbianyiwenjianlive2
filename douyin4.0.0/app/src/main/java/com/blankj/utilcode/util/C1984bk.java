package com.blankj.utilcode.util;

import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.Locale;

/* compiled from: ViewUtils.java */
/* renamed from: com.blankj.utilcode.util.bk */
/* loaded from: classes.dex */
public class C1984bk {
    /* renamed from: a */
    public static void m29839a(View view, boolean z) {
        m29838a(view, z, null);
    }

    /* renamed from: a */
    public static void m29838a(View view, boolean z, View... viewArr) {
        if (view != null) {
            if (viewArr != null) {
                for (View view2 : viewArr) {
                    if (view == view2) {
                        return;
                    }
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    m29838a(viewGroup.getChildAt(i), z, viewArr);
                }
            }
            view.setEnabled(z);
        }
    }

    /* renamed from: a */
    public static void m29837a(Runnable runnable) {
        UtilsBridge.m29926a(runnable);
    }

    /* renamed from: a */
    public static void m29836a(Runnable runnable, long j) {
        UtilsBridge.m29925a(runnable, j);
    }

    /* renamed from: a */
    public static boolean m29841a() {
        Locale locale;
        if (Build.VERSION.SDK_INT < 17) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            locale = C1973bg.m29992a().getResources().getConfiguration().getLocales().get(0);
        } else {
            locale = C1973bg.m29992a().getResources().getConfiguration().locale;
        }
        return TextUtils.getLayoutDirectionFromLocale(locale) == 1;
    }

    /* renamed from: a */
    public static void m29840a(View view) {
        view.setFocusable(false);
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.setFocusable(false);
                if (childAt instanceof ViewGroup) {
                    m29840a(childAt);
                }
            }
        }
    }
}
