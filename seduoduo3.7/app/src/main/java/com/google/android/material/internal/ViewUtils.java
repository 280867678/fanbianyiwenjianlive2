package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.C3162R;

/* loaded from: classes.dex */
public class ViewUtils {

    /* loaded from: classes.dex */
    public interface OnApplyWindowInsetsListener {
        /* renamed from: a */
        WindowInsetsCompat mo20422a(View view, WindowInsetsCompat windowInsetsCompat, RelativePadding relativePadding);
    }

    /* renamed from: a */
    public static PorterDuff.Mode m20482a(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    @Nullable
    /* renamed from: b */
    public static ViewOverlayImpl m20477b(@NonNull View view) {
        return m20476c(m20480a(view));
    }

    @Nullable
    /* renamed from: c */
    public static ViewOverlayImpl m20476c(@Nullable View view) {
        if (view == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 18) {
            return new ViewOverlayApi18(view);
        }
        return ViewOverlayApi14.m20490a(view);
    }

    /* renamed from: d */
    public static float m20475d(@NonNull View view) {
        float f = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            f += ViewCompat.m39596m((View) parent);
        }
        return f;
    }

    /* renamed from: e */
    public static boolean m20474e(View view) {
        return ViewCompat.m39591r(view) == 1;
    }

    /* renamed from: f */
    public static void m20473f(@NonNull View view) {
        if (ViewCompat.m39667J(view)) {
            ViewCompat.m39661P(view);
        } else {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.google.android.material.internal.ViewUtils.4
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(@NonNull View view2) {
                    view2.removeOnAttachStateChangeListener(this);
                    ViewCompat.m39661P(view2);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                }
            });
        }
    }

    /* renamed from: g */
    public static void m20472g(@NonNull final View view) {
        view.requestFocus();
        view.post(new Runnable() { // from class: com.google.android.material.internal.ViewUtils.1
            @Override // java.lang.Runnable
            public void run() {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 1);
            }
        });
    }

    /* loaded from: classes.dex */
    public static class RelativePadding {

        /* renamed from: a */
        public int f23120a;

        /* renamed from: b */
        public int f23121b;

        /* renamed from: c */
        public int f23122c;

        /* renamed from: d */
        public int f23123d;

        public RelativePadding(int i, int i2, int i3, int i4) {
            this.f23120a = i;
            this.f23121b = i2;
            this.f23122c = i3;
            this.f23123d = i4;
        }

        /* renamed from: a */
        public void m20471a(View view) {
            ViewCompat.m39623b(view, this.f23120a, this.f23121b, this.f23122c, this.f23123d);
        }

        public RelativePadding(@NonNull RelativePadding relativePadding) {
            this.f23120a = relativePadding.f23120a;
            this.f23121b = relativePadding.f23121b;
            this.f23122c = relativePadding.f23122c;
            this.f23123d = relativePadding.f23123d;
        }
    }

    /* renamed from: a */
    public static float m20481a(@NonNull Context context, @Dimension(unit = 0) int i) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    /* renamed from: a */
    public static void m20479a(@NonNull View view, @Nullable AttributeSet attributeSet, int i, int i2, @Nullable final OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        TypedArray obtainStyledAttributes = view.getContext().obtainStyledAttributes(attributeSet, C3162R.styleable.Insets, i, i2);
        final boolean z = obtainStyledAttributes.getBoolean(C3162R.styleable.Insets_paddingBottomSystemWindowInsets, false);
        final boolean z2 = obtainStyledAttributes.getBoolean(C3162R.styleable.Insets_paddingLeftSystemWindowInsets, false);
        final boolean z3 = obtainStyledAttributes.getBoolean(C3162R.styleable.Insets_paddingRightSystemWindowInsets, false);
        obtainStyledAttributes.recycle();
        m20478a(view, new OnApplyWindowInsetsListener() { // from class: com.google.android.material.internal.ViewUtils.2
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            @NonNull
            /* renamed from: a */
            public WindowInsetsCompat mo20422a(View view2, @NonNull WindowInsetsCompat windowInsetsCompat, @NonNull RelativePadding relativePadding) {
                if (z) {
                    relativePadding.f23123d += windowInsetsCompat.m39484g();
                }
                boolean e = ViewUtils.m20474e(view2);
                if (z2) {
                    if (e) {
                        relativePadding.f23122c += windowInsetsCompat.m39483h();
                    } else {
                        relativePadding.f23120a += windowInsetsCompat.m39483h();
                    }
                }
                if (z3) {
                    if (e) {
                        relativePadding.f23120a += windowInsetsCompat.m39482i();
                    } else {
                        relativePadding.f23122c += windowInsetsCompat.m39482i();
                    }
                }
                relativePadding.m20471a(view2);
                OnApplyWindowInsetsListener onApplyWindowInsetsListener2 = onApplyWindowInsetsListener;
                return onApplyWindowInsetsListener2 != null ? onApplyWindowInsetsListener2.mo20422a(view2, windowInsetsCompat, relativePadding) : windowInsetsCompat;
            }
        });
    }

    /* renamed from: a */
    public static void m20478a(@NonNull View view, @NonNull final OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        final RelativePadding relativePadding = new RelativePadding(ViewCompat.m39585x(view), view.getPaddingTop(), ViewCompat.m39586w(view), view.getPaddingBottom());
        ViewCompat.m39640a(view, new androidx.core.view.OnApplyWindowInsetsListener() { // from class: com.google.android.material.internal.ViewUtils.3
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            /* renamed from: a */
            public WindowInsetsCompat mo19878a(View view2, WindowInsetsCompat windowInsetsCompat) {
                return OnApplyWindowInsetsListener.this.mo20422a(view2, windowInsetsCompat, new RelativePadding(relativePadding));
            }
        });
        m20473f(view);
    }

    @Nullable
    /* renamed from: a */
    public static ViewGroup m20480a(@Nullable View view) {
        if (view == null) {
            return null;
        }
        View rootView = view.getRootView();
        ViewGroup viewGroup = (ViewGroup) rootView.findViewById(16908290);
        if (viewGroup != null) {
            return viewGroup;
        }
        if (rootView == view || !(rootView instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) rootView;
    }
}
