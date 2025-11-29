package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import p006b.p007a.C0880j;
import p006b.p028g.p038l.C1158w;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.appcompat.widget.e */
/* loaded from: classes.dex */
public class C0236e {

    /* renamed from: a */
    private final View f1127a;

    /* renamed from: d */
    private C0237e0 f1130d;

    /* renamed from: e */
    private C0237e0 f1131e;

    /* renamed from: f */
    private C0237e0 f1132f;

    /* renamed from: c */
    private int f1129c = -1;

    /* renamed from: b */
    private final C0240g f1128b = C0240g.m26771b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0236e(View view) {
        this.f1127a = view;
    }

    /* renamed from: a */
    private boolean m26792a(Drawable drawable) {
        if (this.f1132f == null) {
            this.f1132f = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1132f;
        c0237e0.m26781a();
        ColorStateList m22565s = C1158w.m22565s(this.f1127a);
        if (m22565s != null) {
            c0237e0.f1136d = true;
            c0237e0.f1133a = m22565s;
        }
        PorterDuff.Mode m22563t = C1158w.m22563t(this.f1127a);
        if (m22563t != null) {
            c0237e0.f1135c = true;
            c0237e0.f1134b = m22563t;
        }
        if (c0237e0.f1136d || c0237e0.f1135c) {
            C0240g.m26764i(drawable, c0237e0, this.f1127a.getDrawableState());
            return true;
        }
        return false;
    }

    /* renamed from: k */
    private boolean m26782k() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f1130d != null : i == 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m26791b() {
        Drawable background = this.f1127a.getBackground();
        if (background != null) {
            if (m26782k() && m26792a(background)) {
                return;
            }
            C0237e0 c0237e0 = this.f1131e;
            if (c0237e0 != null) {
                C0240g.m26764i(background, c0237e0, this.f1127a.getDrawableState());
                return;
            }
            C0237e0 c0237e02 = this.f1130d;
            if (c0237e02 == null) {
                return;
            }
            C0240g.m26764i(background, c0237e02, this.f1127a.getDrawableState());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ColorStateList m26790c() {
        C0237e0 c0237e0 = this.f1131e;
        if (c0237e0 != null) {
            return c0237e0.f1133a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public PorterDuff.Mode m26789d() {
        C0237e0 c0237e0 = this.f1131e;
        if (c0237e0 != null) {
            return c0237e0.f1134b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m26788e(AttributeSet attributeSet, int i) {
        Context context = this.f1127a.getContext();
        int[] iArr = C0880j.f4497T3;
        C0242g0 m26735v = C0242g0.m26735v(context, attributeSet, iArr, i, 0);
        View view = this.f1127a;
        C1158w.m22578l0(view, view.getContext(), iArr, attributeSet, m26735v.m26739r(), i, 0);
        try {
            int i2 = C0880j.f4502U3;
            if (m26735v.m26738s(i2)) {
                this.f1129c = m26735v.m26743n(i2, -1);
                ColorStateList m26767f = this.f1128b.m26767f(this.f1127a.getContext(), this.f1129c);
                if (m26767f != null) {
                    m26785h(m26767f);
                }
            }
            int i3 = C0880j.f4507V3;
            if (m26735v.m26738s(i3)) {
                C1158w.m22564s0(this.f1127a, m26735v.m26754c(i3));
            }
            int i4 = C0880j.f4512W3;
            if (m26735v.m26738s(i4)) {
                C1158w.m22562t0(this.f1127a, C0268r.m26576e(m26735v.m26746k(i4, -1), null));
            }
        } finally {
            m26735v.m26734w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m26787f(Drawable drawable) {
        this.f1129c = -1;
        m26785h(null);
        m26791b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m26786g(int i) {
        this.f1129c = i;
        C0240g c0240g = this.f1128b;
        m26785h(c0240g != null ? c0240g.m26767f(this.f1127a.getContext(), i) : null);
        m26791b();
    }

    /* renamed from: h */
    void m26785h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1130d == null) {
                this.f1130d = new C0237e0();
            }
            C0237e0 c0237e0 = this.f1130d;
            c0237e0.f1133a = colorStateList;
            c0237e0.f1136d = true;
        } else {
            this.f1130d = null;
        }
        m26791b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m26784i(ColorStateList colorStateList) {
        if (this.f1131e == null) {
            this.f1131e = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1131e;
        c0237e0.f1133a = colorStateList;
        c0237e0.f1136d = true;
        m26791b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m26783j(PorterDuff.Mode mode) {
        if (this.f1131e == null) {
            this.f1131e = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1131e;
        c0237e0.f1134b = mode;
        c0237e0.f1135c = true;
        m26791b();
    }
}
