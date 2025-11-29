package com.blankj.utilcode.util;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.blankj.utilcode.util.bd */
/* loaded from: classes2.dex */
public class C3667bd {
    /* renamed from: a */
    public static void m58811a(View view, boolean z) {
        m58810a(view, z, null);
    }

    /* renamed from: a */
    public static void m58810a(View view, boolean z, View... viewArr) {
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
                    m58810a(viewGroup.getChildAt(i), z, viewArr);
                }
            }
            view.setEnabled(z);
        }
    }

    /* renamed from: a */
    public static void m58812a(View view) {
        view.setFocusable(false);
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                childAt.setFocusable(false);
                if (childAt instanceof ViewGroup) {
                    m58812a(childAt);
                }
            }
        }
    }
}
