package com.blankj.utilcode.util;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.blankj.utilcode.util.av */
/* loaded from: classes2.dex */
public final class C3645av {

    /* renamed from: com.blankj.utilcode.util.av$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3647a {
        /* renamed from: a */
        void m59008a(View view);
    }

    private C3645av() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static int m59017a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public static int m59013b(float f) {
        return (int) ((f / Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: c */
    public static int m59011c(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: d */
    public static int m59009d(float f) {
        return (int) ((f / Resources.getSystem().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: a */
    public static float m59016a(float f, int i) {
        float f2;
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        if (i == 0) {
            return f;
        }
        if (i == 1) {
            f2 = displayMetrics.density;
        } else if (i == 2) {
            f2 = displayMetrics.scaledDensity;
        } else if (i == 3) {
            f *= displayMetrics.xdpi;
            f2 = 0.013888889f;
        } else if (i == 4) {
            f2 = displayMetrics.xdpi;
        } else if (i != 5) {
            return 0.0f;
        } else {
            f *= displayMetrics.xdpi;
            f2 = 0.03937008f;
        }
        return f * f2;
    }

    /* renamed from: a */
    public static void m59014a(final View view, final AbstractC3647a aVar) {
        view.post(new Runnable() { // from class: com.blankj.utilcode.util.av.1
            @Override // java.lang.Runnable
            public void run() {
                AbstractC3647a aVar2 = AbstractC3647a.this;
                if (aVar2 != null) {
                    aVar2.m59008a(view);
                }
            }
        });
    }

    /* renamed from: a */
    public static int m59015a(View view) {
        return m59010c(view)[0];
    }

    /* renamed from: b */
    public static int m59012b(View view) {
        return m59010c(view)[1];
    }

    /* renamed from: c */
    public static int[] m59010c(View view) {
        int i;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i2 = layoutParams.height;
        if (i2 > 0) {
            i = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        } else {
            i = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        view.measure(childMeasureSpec, i);
        return new int[]{view.getMeasuredWidth(), view.getMeasuredHeight()};
    }
}
