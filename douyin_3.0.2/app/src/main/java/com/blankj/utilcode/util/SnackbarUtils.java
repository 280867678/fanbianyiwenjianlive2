package com.blankj.utilcode.util;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import com.google.android.material.snackbar.Snackbar;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class SnackbarUtils {

    /* renamed from: a */
    public static final int f10838a = -2;

    /* renamed from: b */
    public static final int f10839b = -1;

    /* renamed from: c */
    public static final int f10840c = 0;

    /* renamed from: d */
    private static final int f10841d = -16777217;

    /* renamed from: e */
    private static final int f10842e = -13912576;

    /* renamed from: f */
    private static final int f10843f = -16128;

    /* renamed from: g */
    private static final int f10844g = -65536;

    /* renamed from: h */
    private static final int f10845h = -1;

    /* renamed from: i */
    private static WeakReference<Snackbar> f10846i;

    /* renamed from: j */
    private View f10847j;

    /* renamed from: k */
    private CharSequence f10848k;

    /* renamed from: l */
    private int f10849l;

    /* renamed from: m */
    private int f10850m;

    /* renamed from: n */
    private int f10851n;

    /* renamed from: o */
    private int f10852o;

    /* renamed from: p */
    private CharSequence f10853p;

    /* renamed from: q */
    private int f10854q;

    /* renamed from: r */
    private View.OnClickListener f10855r;

    /* renamed from: s */
    private int f10856s;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Duration {
    }

    private SnackbarUtils(View view) {
        m27480g();
        this.f10847j = view;
    }

    /* renamed from: g */
    private void m27480g() {
        this.f10848k = "";
        this.f10849l = f10841d;
        this.f10850m = f10841d;
        this.f10851n = -1;
        this.f10852o = -1;
        this.f10853p = "";
        this.f10854q = f10841d;
        this.f10856s = 0;
    }

    /* renamed from: a */
    public static SnackbarUtils m27494a(@NonNull View view) {
        if (view != null) {
            return new SnackbarUtils(view);
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SnackbarUtils m27492a(@NonNull CharSequence charSequence) {
        if (charSequence != null) {
            this.f10848k = charSequence;
            return this;
        }
        throw new NullPointerException("Argument 'msg' of type CharSequence (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public SnackbarUtils m27496a(@ColorInt int i) {
        this.f10849l = i;
        return this;
    }

    /* renamed from: b */
    public SnackbarUtils m27488b(@ColorInt int i) {
        this.f10850m = i;
        return this;
    }

    /* renamed from: c */
    public SnackbarUtils m27486c(@DrawableRes int i) {
        this.f10851n = i;
        return this;
    }

    /* renamed from: d */
    public SnackbarUtils m27484d(int i) {
        this.f10852o = i;
        return this;
    }

    /* renamed from: a */
    public SnackbarUtils m27490a(@NonNull CharSequence charSequence, @NonNull View.OnClickListener onClickListener) {
        if (charSequence == null) {
            throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (onClickListener != null) {
            return m27491a(charSequence, f10841d, onClickListener);
        } else {
            throw new NullPointerException("Argument 'listener' of type View.OnClickListener (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public SnackbarUtils m27491a(@NonNull CharSequence charSequence, @ColorInt int i, @NonNull View.OnClickListener onClickListener) {
        if (charSequence == null) {
            throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (onClickListener != null) {
            this.f10853p = charSequence;
            this.f10854q = i;
            this.f10855r = onClickListener;
            return this;
        } else {
            throw new NullPointerException("Argument 'listener' of type View.OnClickListener (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: e */
    public SnackbarUtils m27482e(@IntRange(from = 1) int i) {
        this.f10856s = i;
        return this;
    }

    /* renamed from: a */
    public Snackbar m27497a() {
        View view = this.f10847j;
        if (view == null) {
            return null;
        }
        if (this.f10849l != f10841d) {
            SpannableString spannableString = new SpannableString(this.f10848k);
            spannableString.setSpan(new ForegroundColorSpan(this.f10849l), 0, spannableString.length(), 33);
            f10846i = new WeakReference<>(Snackbar.m14570a(view, spannableString, this.f10852o));
        } else {
            f10846i = new WeakReference<>(Snackbar.m14570a(view, this.f10848k, this.f10852o));
        }
        Snackbar snackbar = f10846i.get();
        View f = snackbar.m14598f();
        int i = this.f10851n;
        if (i != -1) {
            f.setBackgroundResource(i);
        } else {
            int i2 = this.f10850m;
            if (i2 != f10841d) {
                f.setBackgroundColor(i2);
            }
        }
        if (this.f10856s != 0) {
            ((ViewGroup.MarginLayoutParams) f.getLayoutParams()).bottomMargin = this.f10856s;
        }
        if (this.f10853p.length() > 0 && this.f10855r != null) {
            int i3 = this.f10854q;
            if (i3 != f10841d) {
                snackbar.m14564f(i3);
            }
            snackbar.m14567a(this.f10853p, this.f10855r);
        }
        snackbar.mo14563g();
        return snackbar;
    }

    /* renamed from: b */
    public void m27489b() {
        this.f10850m = f10842e;
        this.f10849l = -1;
        this.f10854q = -1;
        m27497a();
    }

    /* renamed from: c */
    public void m27487c() {
        this.f10850m = f10843f;
        this.f10849l = -1;
        this.f10854q = -1;
        m27497a();
    }

    /* renamed from: d */
    public void m27485d() {
        this.f10850m = -65536;
        this.f10849l = -1;
        this.f10854q = -1;
        m27497a();
    }

    /* renamed from: e */
    public static void m27483e() {
        WeakReference<Snackbar> weakReference = f10846i;
        if (weakReference != null && weakReference.get() != null) {
            f10846i.get().mo14562h();
            f10846i = null;
        }
    }

    /* renamed from: f */
    public static View m27481f() {
        Snackbar snackbar = f10846i.get();
        if (snackbar == null) {
            return null;
        }
        return snackbar.m14598f();
    }

    /* renamed from: a */
    public static void m27495a(@LayoutRes int i, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            View f = m27481f();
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
    public static void m27493a(@NonNull View view, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (view == null) {
            throw new NullPointerException("Argument 'child' of type View (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (layoutParams != null) {
            View f = m27481f();
            if (f != null) {
                f.setPadding(0, 0, 0, 0);
                ((Snackbar.SnackbarLayout) f).addView(view, layoutParams);
            }
        } else {
            throw new NullPointerException("Argument 'params' of type ViewGroup.LayoutParams (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }
}
