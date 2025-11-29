package com.blankj.utilcode.util;

import android.os.Build;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.Snackbar;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class SnackbarUtils {
    public static final int k = -2;
    public static final int l = -1;
    public static final int m = 0;
    private static final int n = -16777217;
    private static final int o = -13912576;
    private static final int p = -16128;
    private static final int q = -65536;
    private static final int r = -1;
    private static WeakReference<Snackbar> s;

    /* renamed from: a  reason: collision with root package name */
    private View f3507a;

    /* renamed from: b  reason: collision with root package name */
    private CharSequence f3508b;

    /* renamed from: c  reason: collision with root package name */
    private int f3509c;

    /* renamed from: d  reason: collision with root package name */
    private int f3510d;
    private int e;
    private int f;
    private CharSequence g;
    private int h;
    private View.OnClickListener i;
    private int j;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Duration {
    }

    private SnackbarUtils(View view) {
        g();
        this.f3507a = view;
    }

    public static SnackbarUtils b(@NonNull View view) {
        if (view != null) {
            return new SnackbarUtils(view);
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static View f() {
        Snackbar snackbar = s.get();
        if (snackbar == null) {
            return null;
        }
        return snackbar.h();
    }

    private void g() {
        this.f3508b = "";
        this.f3509c = n;
        this.f3510d = n;
        this.e = -1;
        this.f = -1;
        this.g = "";
        this.h = n;
        this.j = 0;
    }

    public SnackbarUtils a(@NonNull CharSequence charSequence) {
        if (charSequence != null) {
            this.f3508b = charSequence;
            return this;
        }
        throw new NullPointerException("Argument 'msg' of type CharSequence (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SnackbarUtils c(@IntRange(from = 1) int i) {
        this.j = i;
        return this;
    }

    public SnackbarUtils d(int i) {
        this.f = i;
        return this;
    }

    public SnackbarUtils e(@ColorInt int i) {
        this.f3509c = i;
        return this;
    }

    public static void e() {
        WeakReference<Snackbar> weakReference = s;
        if (weakReference != null && weakReference.get() != null) {
            s.get().b();
            s = null;
        }
    }

    public void c() {
        c(false);
    }

    public void d() {
        d(false);
    }

    public SnackbarUtils a(@ColorInt int i) {
        this.f3510d = i;
        return this;
    }

    public SnackbarUtils b(@DrawableRes int i) {
        this.e = i;
        return this;
    }

    public void c(boolean z) {
        this.f3510d = o;
        this.f3509c = -1;
        this.h = -1;
        a(z);
    }

    public void d(boolean z) {
        this.f3510d = p;
        this.f3509c = -1;
        this.h = -1;
        a(z);
    }

    public SnackbarUtils a(@NonNull CharSequence charSequence, @NonNull View.OnClickListener onClickListener) {
        if (charSequence == null) {
            throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (onClickListener != null) {
            return a(charSequence, n, onClickListener);
        } else {
            throw new NullPointerException("Argument 'listener' of type View.OnClickListener (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public void b() {
        b(false);
    }

    public void b(boolean z) {
        this.f3510d = -65536;
        this.f3509c = -1;
        this.h = -1;
        a(z);
    }

    public SnackbarUtils a(@NonNull CharSequence charSequence, @ColorInt int i, @NonNull View.OnClickListener onClickListener) {
        if (charSequence == null) {
            throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (onClickListener != null) {
            this.g = charSequence;
            this.h = i;
            this.i = onClickListener;
            return this;
        } else {
            throw new NullPointerException("Argument 'listener' of type View.OnClickListener (#2 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    public Snackbar a() {
        return a(false);
    }

    public Snackbar a(boolean z) {
        View view = this.f3507a;
        if (view == null) {
            return null;
        }
        View view2 = view;
        if (z) {
            ViewGroup a2 = a(view);
            View findViewWithTag = a2.findViewWithTag("topSnackBarCoordinatorLayout");
            CoordinatorLayout coordinatorLayout = findViewWithTag;
            if (findViewWithTag == null) {
                CoordinatorLayout coordinatorLayout2 = new CoordinatorLayout(view.getContext());
                coordinatorLayout2.setTag("topSnackBarCoordinatorLayout");
                coordinatorLayout2.setRotation(180.0f);
                if (Build.VERSION.SDK_INT >= 21) {
                    coordinatorLayout2.setElevation(100.0f);
                }
                a2.addView(coordinatorLayout2, -1, -1);
                coordinatorLayout = coordinatorLayout2;
            }
            view2 = coordinatorLayout;
        }
        if (this.f3509c != n) {
            SpannableString spannableString = new SpannableString(this.f3508b);
            spannableString.setSpan(new ForegroundColorSpan(this.f3509c), 0, spannableString.length(), 33);
            s = new WeakReference<>(Snackbar.a(view2, spannableString, this.f));
        } else {
            s = new WeakReference<>(Snackbar.a(view2, this.f3508b, this.f));
        }
        Snackbar snackbar = s.get();
        Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) snackbar.h();
        if (z) {
            for (int i = 0; i < snackbarLayout.getChildCount(); i++) {
                snackbarLayout.getChildAt(i).setRotation(180.0f);
            }
        }
        int i2 = this.e;
        if (i2 != -1) {
            snackbarLayout.setBackgroundResource(i2);
        } else {
            int i3 = this.f3510d;
            if (i3 != n) {
                snackbarLayout.setBackgroundColor(i3);
            }
        }
        if (this.j != 0) {
            ((ViewGroup.MarginLayoutParams) snackbarLayout.getLayoutParams()).bottomMargin = this.j;
        }
        if (this.g.length() > 0 && this.i != null) {
            int i4 = this.h;
            if (i4 != n) {
                snackbar.e(i4);
            }
            snackbar.a(this.g, this.i);
        }
        snackbar.n();
        return snackbar;
    }

    public static void a(@LayoutRes int i, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            View f = f();
            if (f != null) {
                f.setPadding(0, 0, 0, 0);
                ((Snackbar.SnackbarLayout) f).addView(LayoutInflater.from(f.getContext()).inflate(i, (ViewGroup) null), -1, layoutParams);
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'params' of type ViewGroup.LayoutParams (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(@NonNull View view, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (view == null) {
            throw new NullPointerException("Argument 'child' of type View (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (layoutParams != null) {
            View f = f();
            if (f != null) {
                f.setPadding(0, 0, 0, 0);
                ((Snackbar.SnackbarLayout) f).addView(view, layoutParams);
            }
        } else {
            throw new NullPointerException("Argument 'params' of type ViewGroup.LayoutParams (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    private static ViewGroup a(View view) {
        ViewGroup viewGroup = null;
        while (!(view instanceof CoordinatorLayout)) {
            if (view instanceof FrameLayout) {
                if (view.getId() == 16908290) {
                    return (ViewGroup) view;
                }
                viewGroup = (ViewGroup) view;
            }
            if (view != null) {
                ViewParent parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                    continue;
                } else {
                    view = null;
                    continue;
                }
            }
            if (view == null) {
                return viewGroup;
            }
        }
        return (ViewGroup) view;
    }
}
