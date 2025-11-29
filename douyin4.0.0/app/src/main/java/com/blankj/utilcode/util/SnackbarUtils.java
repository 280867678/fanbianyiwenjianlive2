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

    /* renamed from: a */
    public static final int f12416a = -2;

    /* renamed from: b */
    public static final int f12417b = -1;

    /* renamed from: c */
    public static final int f12418c = 0;

    /* renamed from: d */
    private static final int f12419d = -16777217;

    /* renamed from: e */
    private static final int f12420e = -13912576;

    /* renamed from: f */
    private static final int f12421f = -16128;

    /* renamed from: g */
    private static final int f12422g = -65536;

    /* renamed from: h */
    private static final int f12423h = -1;

    /* renamed from: i */
    private static WeakReference<Snackbar> f12424i;

    /* renamed from: j */
    private View f12425j;

    /* renamed from: k */
    private CharSequence f12426k;

    /* renamed from: l */
    private int f12427l;

    /* renamed from: m */
    private int f12428m;

    /* renamed from: n */
    private int f12429n;

    /* renamed from: o */
    private int f12430o;

    /* renamed from: p */
    private CharSequence f12431p;

    /* renamed from: q */
    private int f12432q;

    /* renamed from: r */
    private View.OnClickListener f12433r;

    /* renamed from: s */
    private int f12434s;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Duration {
    }

    private SnackbarUtils(View view) {
        m31181g();
        this.f12425j = view;
    }

    /* renamed from: g */
    private void m31181g() {
        this.f12426k = "";
        this.f12427l = f12419d;
        this.f12428m = f12419d;
        this.f12429n = -1;
        this.f12430o = -1;
        this.f12431p = "";
        this.f12432q = f12419d;
        this.f12434s = 0;
    }

    /* renamed from: a */
    public static SnackbarUtils m31200a(@NonNull View view) {
        if (view != null) {
            return new SnackbarUtils(view);
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SnackbarUtils m31198a(@NonNull CharSequence charSequence) {
        if (charSequence != null) {
            this.f12426k = charSequence;
            return this;
        }
        throw new NullPointerException("Argument 'msg' of type CharSequence (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SnackbarUtils m31202a(@ColorInt int i) {
        this.f12427l = i;
        return this;
    }

    /* renamed from: b */
    public SnackbarUtils m31193b(@ColorInt int i) {
        this.f12428m = i;
        return this;
    }

    /* renamed from: c */
    public SnackbarUtils m31189c(@DrawableRes int i) {
        this.f12429n = i;
        return this;
    }

    /* renamed from: d */
    public SnackbarUtils m31186d(int i) {
        this.f12430o = i;
        return this;
    }

    /* renamed from: a */
    public SnackbarUtils m31196a(@NonNull CharSequence charSequence, @NonNull View.OnClickListener onClickListener) {
        if (charSequence == null) {
            throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (onClickListener != null) {
            return m31197a(charSequence, f12419d, onClickListener);
        } else {
            throw new NullPointerException("Argument 'listener' of type View.OnClickListener (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public SnackbarUtils m31197a(@NonNull CharSequence charSequence, @ColorInt int i, @NonNull View.OnClickListener onClickListener) {
        if (charSequence == null) {
            throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (onClickListener != null) {
            this.f12431p = charSequence;
            this.f12432q = i;
            this.f12433r = onClickListener;
            return this;
        } else {
            throw new NullPointerException("Argument 'listener' of type View.OnClickListener (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: e */
    public SnackbarUtils m31183e(@IntRange(from = 1) int i) {
        this.f12434s = i;
        return this;
    }

    /* renamed from: a */
    public Snackbar m31203a() {
        return m31195a(false);
    }

    /* renamed from: a */
    public Snackbar m31195a(boolean z) {
        View view = this.f12425j;
        if (view == null) {
            return null;
        }
        if (z) {
            ViewGroup b = m31192b(view);
            View findViewWithTag = b.findViewWithTag("topSnackBarCoordinatorLayout");
            if (findViewWithTag == null) {
                CoordinatorLayout coordinatorLayout = new CoordinatorLayout(view.getContext());
                coordinatorLayout.setTag("topSnackBarCoordinatorLayout");
                coordinatorLayout.setRotation(180.0f);
                if (Build.VERSION.SDK_INT >= 21) {
                    coordinatorLayout.setElevation(100.0f);
                }
                b.addView(coordinatorLayout, -1, -1);
                view = coordinatorLayout;
            } else {
                view = findViewWithTag;
            }
        }
        if (this.f12427l != f12419d) {
            SpannableString spannableString = new SpannableString(this.f12426k);
            spannableString.setSpan(new ForegroundColorSpan(this.f12427l), 0, spannableString.length(), 33);
            f12424i = new WeakReference<>(Snackbar.m17155a(view, spannableString, this.f12430o));
        } else {
            f12424i = new WeakReference<>(Snackbar.m17155a(view, this.f12426k, this.f12430o));
        }
        Snackbar snackbar = f12424i.get();
        Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) snackbar.m17183f();
        if (z) {
            for (int i = 0; i < snackbarLayout.getChildCount(); i++) {
                snackbarLayout.getChildAt(i).setRotation(180.0f);
            }
        }
        int i2 = this.f12429n;
        if (i2 != -1) {
            snackbarLayout.setBackgroundResource(i2);
        } else {
            int i3 = this.f12428m;
            if (i3 != f12419d) {
                snackbarLayout.setBackgroundColor(i3);
            }
        }
        if (this.f12434s != 0) {
            ((ViewGroup.MarginLayoutParams) snackbarLayout.getLayoutParams()).bottomMargin = this.f12434s;
        }
        if (this.f12431p.length() > 0 && this.f12433r != null) {
            int i4 = this.f12432q;
            if (i4 != f12419d) {
                snackbar.m17149f(i4);
            }
            snackbar.m17152a(this.f12431p, this.f12433r);
        }
        snackbar.mo17148g();
        return snackbar;
    }

    /* renamed from: b */
    public void m31194b() {
        m31191b(false);
    }

    /* renamed from: b */
    public void m31191b(boolean z) {
        this.f12428m = f12420e;
        this.f12427l = -1;
        this.f12432q = -1;
        m31195a(z);
    }

    /* renamed from: c */
    public void m31190c() {
        m31188c(false);
    }

    /* renamed from: c */
    public void m31188c(boolean z) {
        this.f12428m = f12421f;
        this.f12427l = -1;
        this.f12432q = -1;
        m31195a(z);
    }

    /* renamed from: d */
    public void m31187d() {
        m31185d(false);
    }

    /* renamed from: d */
    public void m31185d(boolean z) {
        this.f12428m = -65536;
        this.f12427l = -1;
        this.f12432q = -1;
        m31195a(z);
    }

    /* renamed from: e */
    public static void m31184e() {
        WeakReference<Snackbar> weakReference = f12424i;
        if (weakReference != null && weakReference.get() != null) {
            f12424i.get().mo17147h();
            f12424i = null;
        }
    }

    /* renamed from: f */
    public static View m31182f() {
        Snackbar snackbar = f12424i.get();
        if (snackbar == null) {
            return null;
        }
        return snackbar.m17183f();
    }

    /* renamed from: a */
    public static void m31201a(@LayoutRes int i, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            View f = m31182f();
            if (f != null) {
                f.setPadding(0, 0, 0, 0);
                ((Snackbar.SnackbarLayout) f).addView(LayoutInflater.from(f.getContext()).inflate(i, (ViewGroup) null), -1, layoutParams);
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'params' of type ViewGroup.LayoutParams (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m31199a(@NonNull View view, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (view == null) {
            throw new NullPointerException("Argument 'child' of type View (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (layoutParams != null) {
            View f = m31182f();
            if (f != null) {
                f.setPadding(0, 0, 0, 0);
                ((Snackbar.SnackbarLayout) f).addView(view, layoutParams);
            }
        } else {
            throw new NullPointerException("Argument 'params' of type ViewGroup.LayoutParams (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: b */
    private static ViewGroup m31192b(View view) {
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
