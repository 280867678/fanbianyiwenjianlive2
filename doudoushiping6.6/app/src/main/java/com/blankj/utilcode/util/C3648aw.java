package com.blankj.utilcode.util;

import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0237k;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0250x;
import android.support.design.widget.Snackbar;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* renamed from: com.blankj.utilcode.util.aw */
/* loaded from: classes2.dex */
public final class C3648aw {

    /* renamed from: a */
    public static final int f10970a = -2;

    /* renamed from: b */
    public static final int f10971b = -1;

    /* renamed from: c */
    public static final int f10972c = 0;

    /* renamed from: d */
    private static final int f10973d = -16777217;

    /* renamed from: e */
    private static final int f10974e = -13912576;

    /* renamed from: f */
    private static final int f10975f = -16128;

    /* renamed from: g */
    private static final int f10976g = -65536;

    /* renamed from: h */
    private static final int f10977h = -1;

    /* renamed from: i */
    private static WeakReference<Snackbar> f10978i;

    /* renamed from: j */
    private View f10979j;

    /* renamed from: k */
    private CharSequence f10980k;

    /* renamed from: l */
    private int f10981l;

    /* renamed from: m */
    private int f10982m;

    /* renamed from: n */
    private int f10983n;

    /* renamed from: o */
    private int f10984o;

    /* renamed from: p */
    private CharSequence f10985p;

    /* renamed from: q */
    private int f10986q;

    /* renamed from: r */
    private View.OnClickListener f10987r;

    /* renamed from: s */
    private int f10988s;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.blankj.utilcode.util.aw$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC3649a {
    }

    private C3648aw(View view) {
        m58990g();
        this.f10979j = view;
    }

    /* renamed from: g */
    private void m58990g() {
        this.f10980k = "";
        this.f10981l = f10973d;
        this.f10982m = f10973d;
        this.f10983n = -1;
        this.f10984o = -1;
        this.f10985p = "";
        this.f10986q = f10973d;
        this.f10988s = 0;
    }

    /* renamed from: a */
    public static C3648aw m59004a(@AbstractC0208af View view) {
        if (view != null) {
            return new C3648aw(view);
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public C3648aw m59002a(@AbstractC0208af CharSequence charSequence) {
        if (charSequence != null) {
            this.f10980k = charSequence;
            return this;
        }
        throw new NullPointerException("Argument 'msg' of type CharSequence (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public C3648aw m59006a(@AbstractC0237k int i) {
        this.f10981l = i;
        return this;
    }

    /* renamed from: b */
    public C3648aw m58998b(@AbstractC0237k int i) {
        this.f10982m = i;
        return this;
    }

    /* renamed from: c */
    public C3648aw m58996c(@AbstractC0242p int i) {
        this.f10983n = i;
        return this;
    }

    /* renamed from: d */
    public C3648aw m58994d(int i) {
        this.f10984o = i;
        return this;
    }

    /* renamed from: a */
    public C3648aw m59000a(@AbstractC0208af CharSequence charSequence, @AbstractC0208af View.OnClickListener onClickListener) {
        if (charSequence == null) {
            throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (onClickListener != null) {
            return m59001a(charSequence, f10973d, onClickListener);
        } else {
            throw new NullPointerException("Argument 'listener' of type View.OnClickListener (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public C3648aw m59001a(@AbstractC0208af CharSequence charSequence, @AbstractC0237k int i, @AbstractC0208af View.OnClickListener onClickListener) {
        if (charSequence == null) {
            throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (onClickListener != null) {
            this.f10985p = charSequence;
            this.f10986q = i;
            this.f10987r = onClickListener;
            return this;
        } else {
            throw new NullPointerException("Argument 'listener' of type View.OnClickListener (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: e */
    public C3648aw m58992e(@AbstractC0250x(m72204a = 1) int i) {
        this.f10988s = i;
        return this;
    }

    /* renamed from: a */
    public Snackbar m59007a() {
        View view = this.f10979j;
        if (view == null) {
            return null;
        }
        if (this.f10981l != f10973d) {
            SpannableString spannableString = new SpannableString(this.f10980k);
            spannableString.setSpan(new ForegroundColorSpan(this.f10981l), 0, spannableString.length(), 33);
            f10978i = new WeakReference<>(Snackbar.m71356a(view, spannableString, this.f10984o));
        } else {
            f10978i = new WeakReference<>(Snackbar.m71356a(view, this.f10980k, this.f10984o));
        }
        Snackbar snackbar = f10978i.get();
        View c = snackbar.m71577c();
        int i = this.f10983n;
        if (i != -1) {
            c.setBackgroundResource(i);
        } else {
            int i2 = this.f10982m;
            if (i2 != f10973d) {
                c.setBackgroundColor(i2);
            }
        }
        if (this.f10988s != 0) {
            ((ViewGroup.MarginLayoutParams) c.getLayoutParams()).bottomMargin = this.f10988s;
        }
        if (this.f10985p.length() > 0 && this.f10987r != null) {
            int i3 = this.f10986q;
            if (i3 != f10973d) {
                snackbar.m71352f(i3);
            }
            snackbar.m71354a(this.f10985p, this.f10987r);
        }
        snackbar.m71575d();
        return snackbar;
    }

    /* renamed from: b */
    public void m58999b() {
        this.f10982m = f10974e;
        this.f10981l = -1;
        this.f10986q = -1;
        m59007a();
    }

    /* renamed from: c */
    public void m58997c() {
        this.f10982m = f10975f;
        this.f10981l = -1;
        this.f10986q = -1;
        m59007a();
    }

    /* renamed from: d */
    public void m58995d() {
        this.f10982m = -65536;
        this.f10981l = -1;
        this.f10986q = -1;
        m59007a();
    }

    /* renamed from: e */
    public static void m58993e() {
        WeakReference<Snackbar> weakReference = f10978i;
        if (weakReference != null && weakReference.get() != null) {
            f10978i.get().m71573e();
            f10978i = null;
        }
    }

    /* renamed from: f */
    public static View m58991f() {
        Snackbar snackbar = f10978i.get();
        if (snackbar == null) {
            return null;
        }
        return snackbar.m71577c();
    }

    /* renamed from: a */
    public static void m59005a(@AbstractC0203aa int i, @AbstractC0208af ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            View f = m58991f();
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
    public static void m59003a(@AbstractC0208af View view, @AbstractC0208af ViewGroup.LayoutParams layoutParams) {
        if (view == null) {
            throw new NullPointerException("Argument 'child' of type View (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (layoutParams != null) {
            View f = m58991f();
            if (f != null) {
                f.setPadding(0, 0, 0, 0);
                ((Snackbar.SnackbarLayout) f).addView(view, layoutParams);
            }
        } else {
            throw new NullPointerException("Argument 'params' of type ViewGroup.LayoutParams (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }
}
