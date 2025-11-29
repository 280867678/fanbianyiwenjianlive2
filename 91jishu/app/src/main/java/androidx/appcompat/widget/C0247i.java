package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.widget.C0503e;
import p006b.p007a.C0872j;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p038l.C1150w;

/* renamed from: androidx.appcompat.widget.i */
/* loaded from: classes.dex */
public class C0247i {

    /* renamed from: a */
    private final ImageView f1178a;

    /* renamed from: b */
    private C0237e0 f1179b;

    /* renamed from: c */
    private C0237e0 f1180c;

    /* renamed from: d */
    private C0237e0 f1181d;

    public C0247i(ImageView imageView) {
        this.f1178a = imageView;
    }

    /* renamed from: a */
    private boolean m25684a(Drawable drawable) {
        if (this.f1181d == null) {
            this.f1181d = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1181d;
        c0237e0.m25746a();
        ColorStateList m24450a = C0503e.m24450a(this.f1178a);
        if (m24450a != null) {
            c0237e0.f1136d = true;
            c0237e0.f1133a = m24450a;
        }
        PorterDuff.Mode m24449b = C0503e.m24449b(this.f1178a);
        if (m24449b != null) {
            c0237e0.f1135c = true;
            c0237e0.f1134b = m24449b;
        }
        if (c0237e0.f1136d || c0237e0.f1135c) {
            C0240g.m25729i(drawable, c0237e0, this.f1178a.getDrawableState());
            return true;
        }
        return false;
    }

    /* renamed from: j */
    private boolean m25675j() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f1179b != null : i == 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m25683b() {
        Drawable drawable = this.f1178a.getDrawable();
        if (drawable != null) {
            C0268r.m25544b(drawable);
        }
        if (drawable != null) {
            if (m25675j() && m25684a(drawable)) {
                return;
            }
            C0237e0 c0237e0 = this.f1180c;
            if (c0237e0 != null) {
                C0240g.m25729i(drawable, c0237e0, this.f1178a.getDrawableState());
                return;
            }
            C0237e0 c0237e02 = this.f1179b;
            if (c0237e02 == null) {
                return;
            }
            C0240g.m25729i(drawable, c0237e02, this.f1178a.getDrawableState());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ColorStateList m25682c() {
        C0237e0 c0237e0 = this.f1180c;
        if (c0237e0 != null) {
            return c0237e0.f1133a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public PorterDuff.Mode m25681d() {
        C0237e0 c0237e0 = this.f1180c;
        if (c0237e0 != null) {
            return c0237e0.f1134b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m25680e() {
        return Build.VERSION.SDK_INT < 21 || !(this.f1178a.getBackground() instanceof RippleDrawable);
    }

    /* renamed from: f */
    public void m25679f(AttributeSet attributeSet, int i) {
        int m25708n;
        Context context = this.f1178a.getContext();
        int[] iArr = C0872j.f4508T;
        C0242g0 m25700v = C0242g0.m25700v(context, attributeSet, iArr, i, 0);
        ImageView imageView = this.f1178a;
        C1150w.m21533l0(imageView, imageView.getContext(), iArr, attributeSet, m25700v.m25704r(), i, 0);
        try {
            Drawable drawable = this.f1178a.getDrawable();
            if (drawable == null && (m25708n = m25700v.m25708n(C0872j.f4513U, -1)) != -1 && (drawable = C0873a.m22740d(this.f1178a.getContext(), m25708n)) != null) {
                this.f1178a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                C0268r.m25544b(drawable);
            }
            int i2 = C0872j.f4518V;
            if (m25700v.m25703s(i2)) {
                C0503e.m24448c(this.f1178a, m25700v.m25719c(i2));
            }
            int i3 = C0872j.f4523W;
            if (m25700v.m25703s(i3)) {
                C0503e.m24447d(this.f1178a, C0268r.m25541e(m25700v.m25711k(i3, -1), null));
            }
        } finally {
            m25700v.m25699w();
        }
    }

    /* renamed from: g */
    public void m25678g(int i) {
        if (i != 0) {
            Drawable m22740d = C0873a.m22740d(this.f1178a.getContext(), i);
            if (m22740d != null) {
                C0268r.m25544b(m22740d);
            }
            this.f1178a.setImageDrawable(m22740d);
        } else {
            this.f1178a.setImageDrawable(null);
        }
        m25683b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m25677h(ColorStateList colorStateList) {
        if (this.f1180c == null) {
            this.f1180c = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1180c;
        c0237e0.f1133a = colorStateList;
        c0237e0.f1136d = true;
        m25683b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m25676i(PorterDuff.Mode mode) {
        if (this.f1180c == null) {
            this.f1180c = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1180c;
        c0237e0.f1134b = mode;
        c0237e0.f1135c = true;
        m25683b();
    }
}
