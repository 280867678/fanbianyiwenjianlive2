package com.blankj.utilcode.util;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.blankj.utilcode.util.at */
/* loaded from: classes.dex */
public final class SizeUtils {

    /* compiled from: SizeUtils.java */
    /* renamed from: com.blankj.utilcode.util.at$a */
    /* loaded from: classes.dex */
    public interface AbstractC1686a {
        /* renamed from: a */
        void m26788a(View view);
    }

    private SizeUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static int m26797a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: b */
    public static int m26793b(float f) {
        return (int) ((f / Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: c */
    public static int m26791c(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: d */
    public static int m26789d(float f) {
        return (int) ((f / Resources.getSystem().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: a */
    public static float m26796a(float f, int i) {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        switch (i) {
            case 0:
                return f;
            case 1:
                return f * displayMetrics.density;
            case 2:
                return f * displayMetrics.scaledDensity;
            case 3:
                return f * displayMetrics.xdpi * 0.013888889f;
            case 4:
                return f * displayMetrics.xdpi;
            case 5:
                return f * displayMetrics.xdpi * 0.03937008f;
            default:
                return 0.0f;
        }
    }

    /* renamed from: a */
    public static void m26794a(final View view, final AbstractC1686a aVar) {
        view.post(new Runnable() { // from class: com.blankj.utilcode.util.at.1
            @Override // java.lang.Runnable
            public void run() {
                AbstractC1686a aVar2 = AbstractC1686a.this;
                if (aVar2 != null) {
                    aVar2.m26788a(view);
                }
            }
        });
    }

    /* renamed from: a */
    public static int m26795a(View view) {
        return m26790c(view)[0];
    }

    /* renamed from: b */
    public static int m26792b(View view) {
        return m26790c(view)[1];
    }

    /* renamed from: c */
    public static int[] m26790c(View view) {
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
