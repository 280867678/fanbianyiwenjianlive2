package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import p006b.p007a.C0854j;
import p006b.p028g.p038l.C1132w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.e */
/* loaded from: classes.dex */
public class C0225e {

    /* renamed from: a */
    private final View f1127a;

    /* renamed from: d */
    private C0226e0 f1130d;

    /* renamed from: e */
    private C0226e0 f1131e;

    /* renamed from: f */
    private C0226e0 f1132f;

    /* renamed from: c */
    private int f1129c = -1;

    /* renamed from: b */
    private final C0229g f1128b = C0229g.m1171b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0225e(View view) {
        this.f1127a = view;
    }

    /* renamed from: a */
    private boolean m1150a(Drawable drawable) {
        if (this.f1132f == null) {
            this.f1132f = new C0226e0();
        }
        C0226e0 c0226e0 = this.f1132f;
        c0226e0.mo1681a();
        ColorStateList m6328s = C1132w.m6328s(this.f1127a);
        if (m6328s != null) {
            c0226e0.f1136d = true;
            c0226e0.f1133a = m6328s;
        }
        PorterDuff.Mode m6330t = C1132w.m6330t(this.f1127a);
        if (m6330t != null) {
            c0226e0.f1135c = true;
            c0226e0.f1134b = m6330t;
        }
        if (c0226e0.f1136d || c0226e0.f1135c) {
            C0229g.m1174i(drawable, c0226e0, this.f1127a.getDrawableState());
            return true;
        }
        return false;
    }

    /* renamed from: k */
    private boolean m1151k() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f1130d != null : i == 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo1672b() {
        Drawable background = this.f1127a.getBackground();
        if (background != null) {
            if (m1151k() && m1150a(background)) {
                return;
            }
            C0226e0 c0226e0 = this.f1131e;
            if (c0226e0 != null) {
                C0229g.m1174i(background, c0226e0, this.f1127a.getDrawableState());
                return;
            }
            C0226e0 c0226e02 = this.f1130d;
            if (c0226e02 == null) {
                return;
            }
            C0229g.m1174i(background, c0226e02, this.f1127a.getDrawableState());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ColorStateList mo1673c() {
        C0226e0 c0226e0 = this.f1131e;
        if (c0226e0 != null) {
            return c0226e0.f1133a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public PorterDuff.Mode mo1674d() {
        C0226e0 c0226e0 = this.f1131e;
        if (c0226e0 != null) {
            return c0226e0.f1134b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo1675e(AttributeSet attributeSet, int i) {
        Context context = this.f1127a.getContext();
        int[] iArr = C0854j.f4506T3;
        C0231g0 m1193v = C0231g0.m1193v(context, attributeSet, iArr, i, 0);
        View view = this.f1127a;
        C1132w.m6315l0(view, view.getContext(), iArr, attributeSet, m1193v.mo1717r(), i, 0);
        try {
            int i2 = C0854j.f4511U3;
            if (m1193v.mo1718s(i2)) {
                this.f1129c = m1193v.mo1713n(i2, -1);
                ColorStateList mo1693f = this.f1128b.mo1693f(this.f1127a.getContext(), this.f1129c);
                if (mo1693f != null) {
                    mo1678h(mo1693f);
                }
            }
            int i3 = C0854j.f4516V3;
            if (m1193v.mo1718s(i3)) {
                C1132w.m6329s0(this.f1127a, m1193v.mo1702c(i3));
            }
            int i4 = C0854j.f4521W3;
            if (m1193v.mo1718s(i4)) {
                C1132w.m6331t0(this.f1127a, C0257r.m1404e(m1193v.mo1710k(i4, -1), null));
            }
        } finally {
            m1193v.mo1719w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void mo1676f(Drawable drawable) {
        this.f1129c = -1;
        mo1678h(null);
        mo1672b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo1677g(int i) {
        this.f1129c = i;
        C0229g c0229g = this.f1128b;
        mo1678h(c0229g != null ? c0229g.mo1693f(this.f1127a.getContext(), i) : null);
        mo1672b();
    }

    /* renamed from: h */
    void mo1678h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1130d == null) {
                this.f1130d = new C0226e0();
            }
            C0226e0 c0226e0 = this.f1130d;
            c0226e0.f1133a = colorStateList;
            c0226e0.f1136d = true;
        } else {
            this.f1130d = null;
        }
        mo1672b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void mo1679i(ColorStateList colorStateList) {
        if (this.f1131e == null) {
            this.f1131e = new C0226e0();
        }
        C0226e0 c0226e0 = this.f1131e;
        c0226e0.f1133a = colorStateList;
        c0226e0.f1136d = true;
        mo1672b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void mo1680j(PorterDuff.Mode mode) {
        if (this.f1131e == null) {
            this.f1131e = new C0226e0();
        }
        C0226e0 c0226e0 = this.f1131e;
        c0226e0.f1134b = mode;
        c0226e0.f1135c = true;
        mo1672b();
    }
}
