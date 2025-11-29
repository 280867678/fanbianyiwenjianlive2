package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import p006b.p007a.C0872j;
import p006b.p028g.p038l.C1150w;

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
    private final C0240g f1128b = C0240g.m25736b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0236e(View view) {
        this.f1127a = view;
    }

    /* renamed from: a */
    private boolean m25757a(Drawable drawable) {
        if (this.f1132f == null) {
            this.f1132f = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1132f;
        c0237e0.m25746a();
        ColorStateList m21520s = C1150w.m21520s(this.f1127a);
        if (m21520s != null) {
            c0237e0.f1136d = true;
            c0237e0.f1133a = m21520s;
        }
        PorterDuff.Mode m21518t = C1150w.m21518t(this.f1127a);
        if (m21518t != null) {
            c0237e0.f1135c = true;
            c0237e0.f1134b = m21518t;
        }
        if (c0237e0.f1136d || c0237e0.f1135c) {
            C0240g.m25729i(drawable, c0237e0, this.f1127a.getDrawableState());
            return true;
        }
        return false;
    }

    /* renamed from: k */
    private boolean m25747k() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f1130d != null : i == 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m25756b() {
        Drawable background = this.f1127a.getBackground();
        if (background != null) {
            if (m25747k() && m25757a(background)) {
                return;
            }
            C0237e0 c0237e0 = this.f1131e;
            if (c0237e0 != null) {
                C0240g.m25729i(background, c0237e0, this.f1127a.getDrawableState());
                return;
            }
            C0237e0 c0237e02 = this.f1130d;
            if (c0237e02 == null) {
                return;
            }
            C0240g.m25729i(background, c0237e02, this.f1127a.getDrawableState());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ColorStateList m25755c() {
        C0237e0 c0237e0 = this.f1131e;
        if (c0237e0 != null) {
            return c0237e0.f1133a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public PorterDuff.Mode m25754d() {
        C0237e0 c0237e0 = this.f1131e;
        if (c0237e0 != null) {
            return c0237e0.f1134b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m25753e(AttributeSet attributeSet, int i) {
        Context context = this.f1127a.getContext();
        int[] iArr = C0872j.f4512T3;
        C0242g0 m25700v = C0242g0.m25700v(context, attributeSet, iArr, i, 0);
        View view = this.f1127a;
        C1150w.m21533l0(view, view.getContext(), iArr, attributeSet, m25700v.m25704r(), i, 0);
        try {
            int i2 = C0872j.f4517U3;
            if (m25700v.m25703s(i2)) {
                this.f1129c = m25700v.m25708n(i2, -1);
                ColorStateList m25732f = this.f1128b.m25732f(this.f1127a.getContext(), this.f1129c);
                if (m25732f != null) {
                    m25750h(m25732f);
                }
            }
            int i3 = C0872j.f4522V3;
            if (m25700v.m25703s(i3)) {
                C1150w.m21519s0(this.f1127a, m25700v.m25719c(i3));
            }
            int i4 = C0872j.f4527W3;
            if (m25700v.m25703s(i4)) {
                C1150w.m21517t0(this.f1127a, C0268r.m25541e(m25700v.m25711k(i4, -1), null));
            }
        } finally {
            m25700v.m25699w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public void m25752f(Drawable drawable) {
        this.f1129c = -1;
        m25750h(null);
        m25756b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m25751g(int i) {
        this.f1129c = i;
        C0240g c0240g = this.f1128b;
        m25750h(c0240g != null ? c0240g.m25732f(this.f1127a.getContext(), i) : null);
        m25756b();
    }

    /* renamed from: h */
    void m25750h(ColorStateList colorStateList) {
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
        m25756b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m25749i(ColorStateList colorStateList) {
        if (this.f1131e == null) {
            this.f1131e = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1131e;
        c0237e0.f1133a = colorStateList;
        c0237e0.f1136d = true;
        m25756b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public void m25748j(PorterDuff.Mode mode) {
        if (this.f1131e == null) {
            this.f1131e = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1131e;
        c0237e0.f1134b = mode;
        c0237e0.f1135c = true;
        m25756b();
    }
}
