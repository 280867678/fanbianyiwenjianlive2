package com.zhihu.matisse.internal.p455a;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Build;
import android.text.TextPaint;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

/* renamed from: com.zhihu.matisse.internal.a.g */
/* loaded from: classes5.dex */
public class C17393g {

    /* renamed from: a */
    public static int f55226a = 1280;

    /* renamed from: b */
    public static int f55227b = 720;

    /* renamed from: c */
    public static float f55228c = 2.0f;

    /* renamed from: d */
    private static AbstractC17395a f55229d;

    /* renamed from: com.zhihu.matisse.internal.a.g$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17395a {
        /* renamed from: a */
        void m18443a(View view);
    }

    private C17393g() {
        throw new UnsupportedOperationException("error...");
    }

    /* renamed from: a */
    public static float m18468a(Context context, float f) {
        return m18472a(1, f, m18469a(context));
    }

    /* renamed from: b */
    public static float m18456b(Context context, float f) {
        return f / m18469a(context).density;
    }

    /* renamed from: c */
    public static float m18452c(Context context, float f) {
        return m18472a(2, f, m18469a(context));
    }

    /* renamed from: d */
    public static float m18450d(Context context, float f) {
        return f / m18469a(context).scaledDensity;
    }

    /* renamed from: a */
    public static DisplayMetrics m18469a(Context context) {
        Resources resources;
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        return resources.getDisplayMetrics();
    }

    /* renamed from: a */
    public static float m18472a(int i, float f, DisplayMetrics displayMetrics) {
        float f2;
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

    /* renamed from: e */
    public static int m18448e(Context context, float f) {
        float f2;
        DisplayMetrics a = m18469a(context);
        int i = a.widthPixels;
        if (i > a.heightPixels) {
            i = a.heightPixels;
            int i2 = a.widthPixels;
        }
        float f3 = a.scaledDensity;
        float f4 = f55228c;
        if (f3 >= f4) {
            int i3 = f55226a;
            if (i > i3) {
                f2 = 1.3f - (1.0f / a.scaledDensity);
            } else {
                if (i < i3) {
                    f *= 1.0f - (1.0f / a.scaledDensity);
                }
                return m18471a(a.widthPixels, a.heightPixels, f);
            }
        } else {
            f2 = f4 - a.scaledDensity > 0.5f ? 0.9f : 0.95f;
        }
        f *= f2;
        return m18471a(a.widthPixels, a.heightPixels, f);
    }

    /* renamed from: a */
    public static int m18471a(int i, int i2, float f) {
        if (f == 0.0f) {
            return 0;
        }
        float f2 = 1.0f;
        if (i > i2) {
            i2 = i;
            i = i2;
        }
        try {
            f2 = Math.min(i / f55226a, i2 / f55227b);
        } catch (Exception unused) {
        }
        return Math.round((f * f2) + 0.5f);
    }

    /* renamed from: a */
    public static void m18462a(View view, int i, int i2) {
        int e = m18448e(view.getContext(), i);
        int e2 = m18448e(view.getContext(), i2);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (i != Integer.MIN_VALUE) {
                layoutParams.width = e;
            }
            if (!(i2 == Integer.MIN_VALUE || i2 == 1)) {
                layoutParams.height = e2;
            }
            view.setLayoutParams(layoutParams);
        }
    }

    /* renamed from: a */
    public static void m18461a(View view, int i, int i2, int i3, int i4) {
        view.setPadding(m18448e(view.getContext(), i), m18448e(view.getContext(), i2), m18448e(view.getContext(), i3), m18448e(view.getContext(), i4));
    }

    /* renamed from: b */
    public static void m18454b(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int e = m18448e(view.getContext(), i);
        int e2 = m18448e(view.getContext(), i2);
        int e3 = m18448e(view.getContext(), i3);
        int e4 = m18448e(view.getContext(), i4);
        if ((view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            if (i != Integer.MIN_VALUE) {
                marginLayoutParams.leftMargin = e;
            }
            if (i3 != Integer.MIN_VALUE) {
                marginLayoutParams.rightMargin = e3;
            }
            if (i2 != Integer.MIN_VALUE) {
                marginLayoutParams.topMargin = e2;
            }
            if (i4 != Integer.MIN_VALUE) {
                marginLayoutParams.bottomMargin = e4;
            }
            view.setLayoutParams(marginLayoutParams);
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static void m18464a(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            m18453b(textView, textView.getTextSize());
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            int i = Integer.MIN_VALUE;
            int i2 = (layoutParams.width == -2 || layoutParams.width == -1) ? Integer.MIN_VALUE : layoutParams.width;
            if (!(layoutParams.height == -2 || layoutParams.height == -1)) {
                i = layoutParams.height;
            }
            m18462a(view, i2, i);
            m18461a(view, view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
        }
        if ((view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            m18454b(view, marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            int e = m18448e(view.getContext(), view.getMinimumWidth());
            int e2 = m18448e(view.getContext(), view.getMinimumHeight());
            view.setMinimumWidth(e);
            view.setMinimumHeight(e2);
        }
    }

    /* renamed from: f */
    public static int m18446f(Context context, float f) {
        return m18448e(context, f);
    }

    /* renamed from: a */
    public static void m18459a(TextView textView, float f) {
        textView.setTextSize(m18446f(textView.getContext(), f));
    }

    /* renamed from: b */
    public static void m18453b(TextView textView, float f) {
        textView.setTextSize(0, m18446f(textView.getContext(), f));
    }

    /* renamed from: a */
    public static void m18465a(Context context, TextPaint textPaint, float f) {
        textPaint.setTextSize(m18446f(context, f));
    }

    /* renamed from: a */
    public static void m18466a(Context context, Paint paint, float f) {
        paint.setTextSize(m18446f(context, f));
    }

    /* renamed from: a */
    public static void m18460a(ViewGroup viewGroup) {
        m18464a((View) viewGroup);
        if (viewGroup.getChildCount() > 0) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                if (!(viewGroup.getChildAt(i) instanceof ViewGroup)) {
                    m18464a(viewGroup.getChildAt(i));
                }
            }
        }
    }

    /* renamed from: a */
    public static void m18463a(View view, int i) {
        View findViewById = view.findViewById(i);
        if (findViewById instanceof ViewGroup) {
            m18460a((ViewGroup) findViewById);
        }
    }

    /* renamed from: a */
    public static void m18467a(Context context, int i) {
        View findViewById = ((Activity) context).findViewById(i);
        if (findViewById instanceof ViewGroup) {
            m18460a((ViewGroup) findViewById);
        }
    }

    /* renamed from: b */
    public static void m18455b(final View view) {
        view.post(new Runnable() { // from class: com.zhihu.matisse.internal.a.g.1
            @Override // java.lang.Runnable
            public void run() {
                if (C17393g.f55229d != null) {
                    C17393g.f55229d.m18443a(view);
                }
            }
        });
    }

    /* renamed from: a */
    public static void m18458a(AbstractC17395a aVar) {
        f55229d = aVar;
    }

    /* renamed from: c */
    public static void m18451c(View view) {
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
    }

    /* renamed from: d */
    public static int m18449d(View view) {
        m18451c(view);
        return view.getMeasuredWidth();
    }

    /* renamed from: e */
    public static int m18447e(View view) {
        m18451c(view);
        return view.getMeasuredHeight();
    }

    /* renamed from: f */
    public static void m18445f(View view) {
        Log.i("tips", "U should copy the following code.");
    }

    /* renamed from: a */
    public static int m18470a(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* renamed from: g */
    public static int m18444g(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredWidth();
    }

    /* renamed from: b */
    public static int m18457b(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return -1;
    }
}
