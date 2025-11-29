package tencent.p488p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p271i.C2348b;
import tencent.p458o0.ViewCompat;

/* renamed from: tencent.p.e */
/* loaded from: classes.dex */
public class AppCompatBackgroundHelper {

    /* renamed from: a */
    public final View f16671a;

    /* renamed from: d */
    public TintInfo f16674d;

    /* renamed from: e */
    public TintInfo f16675e;

    /* renamed from: f */
    public TintInfo f16676f;

    /* renamed from: c */
    public int f16673c = -1;

    /* renamed from: b */
    public final AppCompatDrawableManager f16672b = AppCompatDrawableManager.m5193a();

    public AppCompatBackgroundHelper(View view) {
        this.f16671a = view;
    }

    /* renamed from: a */
    public void m5213a() {
        Drawable background = this.f16671a.getBackground();
        if (background != null) {
            boolean z = true;
            if (this.f16674d != null) {
                if (this.f16676f == null) {
                    this.f16676f = new TintInfo();
                }
                TintInfo i0Var = this.f16676f;
                i0Var.f16722a = null;
                i0Var.f16725d = false;
                i0Var.f16723b = null;
                i0Var.f16724c = false;
                View view = this.f16671a;
                AtomicInteger atomicInteger = ViewCompat.f15283a;
                ColorStateList backgroundTintList = view.getBackgroundTintList();
                if (backgroundTintList != null) {
                    i0Var.f16725d = true;
                    i0Var.f16722a = backgroundTintList;
                }
                PorterDuff.Mode backgroundTintMode = this.f16671a.getBackgroundTintMode();
                if (backgroundTintMode != null) {
                    i0Var.f16724c = true;
                    i0Var.f16723b = backgroundTintMode;
                }
                if (i0Var.f16725d || i0Var.f16724c) {
                    AppCompatDrawableManager.m5188f(background, i0Var, this.f16671a.getDrawableState());
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
            }
            TintInfo i0Var2 = this.f16675e;
            if (i0Var2 != null) {
                AppCompatDrawableManager.m5188f(background, i0Var2, this.f16671a.getDrawableState());
                return;
            }
            TintInfo i0Var3 = this.f16674d;
            if (i0Var3 != null) {
                AppCompatDrawableManager.m5188f(background, i0Var3, this.f16671a.getDrawableState());
            }
        }
    }

    /* renamed from: b */
    public ColorStateList m5212b() {
        TintInfo i0Var = this.f16675e;
        if (i0Var != null) {
            return i0Var.f16722a;
        }
        return null;
    }

    /* renamed from: c */
    public PorterDuff.Mode m5211c() {
        TintInfo i0Var = this.f16675e;
        if (i0Var != null) {
            return i0Var.f16723b;
        }
        return null;
    }

    /* renamed from: d */
    public void m5210d(AttributeSet attributeSet, int i) {
        Context context = this.f16671a.getContext();
        int[] iArr = C2348b.f10438A;
        TintTypedArray r = TintTypedArray.m5157r(context, attributeSet, iArr, i, 0);
        View view = this.f16671a;
        ViewCompat.m6523p(view, view.getContext(), iArr, attributeSet, r.f16731b, i, 0);
        try {
            if (r.m5159p(0)) {
                this.f16673c = r.m5162m(0, -1);
                ColorStateList d = this.f16672b.m5190d(this.f16671a.getContext(), this.f16673c);
                if (d != null) {
                    m5207g(d);
                }
            }
            if (r.m5159p(1)) {
                this.f16671a.setBackgroundTintList(r.m5172c(1));
            }
            if (r.m5159p(2)) {
                this.f16671a.setBackgroundTintMode(DrawableUtils.m5081c(r.m5165j(2, -1), null));
            }
            r.f16731b.recycle();
        } catch (Throwable th) {
            r.f16731b.recycle();
            throw th;
        }
    }

    /* renamed from: e */
    public void m5209e() {
        this.f16673c = -1;
        m5207g(null);
        m5213a();
    }

    /* renamed from: f */
    public void m5208f(int i) {
        this.f16673c = i;
        AppCompatDrawableManager gVar = this.f16672b;
        m5207g(gVar != null ? gVar.m5190d(this.f16671a.getContext(), i) : null);
        m5213a();
    }

    /* renamed from: g */
    public void m5207g(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f16674d == null) {
                this.f16674d = new TintInfo();
            }
            TintInfo i0Var = this.f16674d;
            i0Var.f16722a = colorStateList;
            i0Var.f16725d = true;
        } else {
            this.f16674d = null;
        }
        m5213a();
    }

    /* renamed from: h */
    public void m5206h(ColorStateList colorStateList) {
        if (this.f16675e == null) {
            this.f16675e = new TintInfo();
        }
        TintInfo i0Var = this.f16675e;
        i0Var.f16722a = colorStateList;
        i0Var.f16725d = true;
        m5213a();
    }

    /* renamed from: i */
    public void m5205i(PorterDuff.Mode mode) {
        if (this.f16675e == null) {
            this.f16675e = new TintInfo();
        }
        TintInfo i0Var = this.f16675e;
        i0Var.f16723b = mode;
        i0Var.f16724c = true;
        m5213a();
    }
}
