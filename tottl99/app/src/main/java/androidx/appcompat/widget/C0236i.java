package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.widget.C0492e;
import p006b.p007a.C0854j;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p038l.C1132w;

/* renamed from: androidx.appcompat.widget.i */
/* loaded from: classes.dex */
public class C0236i {

    /* renamed from: a */
    private final ImageView f1178a;

    /* renamed from: b */
    private C0226e0 f1179b;

    /* renamed from: c */
    private C0226e0 f1180c;

    /* renamed from: d */
    private C0226e0 f1181d;

    public C0236i(ImageView imageView) {
        this.f1178a = imageView;
    }

    /* renamed from: a */
    private boolean m1255a(Drawable drawable) {
        if (this.f1181d == null) {
            this.f1181d = new C0226e0();
        }
        C0226e0 c0226e0 = this.f1181d;
        c0226e0.mo1681a();
        ColorStateList m2680a = C0492e.m2680a(this.f1178a);
        if (m2680a != null) {
            c0226e0.f1136d = true;
            c0226e0.f1133a = m2680a;
        }
        PorterDuff.Mode m2681b = C0492e.m2681b(this.f1178a);
        if (m2681b != null) {
            c0226e0.f1135c = true;
            c0226e0.f1134b = m2681b;
        }
        if (c0226e0.f1136d || c0226e0.f1135c) {
            C0229g.m1174i(drawable, c0226e0, this.f1178a.getDrawableState());
            return true;
        }
        return false;
    }

    /* renamed from: j */
    private boolean m1256j() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f1179b != null : i == 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo1759b() {
        Drawable drawable = this.f1178a.getDrawable();
        if (drawable != null) {
            C0257r.m1401b(drawable);
        }
        if (drawable != null) {
            if (m1256j() && m1255a(drawable)) {
                return;
            }
            C0226e0 c0226e0 = this.f1180c;
            if (c0226e0 != null) {
                C0229g.m1174i(drawable, c0226e0, this.f1178a.getDrawableState());
                return;
            }
            C0226e0 c0226e02 = this.f1179b;
            if (c0226e02 == null) {
                return;
            }
            C0229g.m1174i(drawable, c0226e02, this.f1178a.getDrawableState());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ColorStateList mo1760c() {
        C0226e0 c0226e0 = this.f1180c;
        if (c0226e0 != null) {
            return c0226e0.f1133a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public PorterDuff.Mode mo1761d() {
        C0226e0 c0226e0 = this.f1180c;
        if (c0226e0 != null) {
            return c0226e0.f1134b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean mo1762e() {
        return Build.VERSION.SDK_INT < 21 || !(this.f1178a.getBackground() instanceof RippleDrawable);
    }

    /* renamed from: f */
    public void mo1763f(AttributeSet attributeSet, int i) {
        int mo1713n;
        Context context = this.f1178a.getContext();
        int[] iArr = C0854j.f4502T;
        C0231g0 m1193v = C0231g0.m1193v(context, attributeSet, iArr, i, 0);
        ImageView imageView = this.f1178a;
        C1132w.m6315l0(imageView, imageView.getContext(), iArr, attributeSet, m1193v.mo1717r(), i, 0);
        try {
            Drawable drawable = this.f1178a.getDrawable();
            if (drawable == null && (mo1713n = m1193v.mo1713n(C0854j.f4507U, -1)) != -1 && (drawable = C0855a.m4860d(this.f1178a.getContext(), mo1713n)) != null) {
                this.f1178a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                C0257r.m1401b(drawable);
            }
            int i2 = C0854j.f4512V;
            if (m1193v.mo1718s(i2)) {
                C0492e.m2682c(this.f1178a, m1193v.mo1702c(i2));
            }
            int i3 = C0854j.f4517W;
            if (m1193v.mo1718s(i3)) {
                C0492e.m2683d(this.f1178a, C0257r.m1404e(m1193v.mo1710k(i3, -1), null));
            }
        } finally {
            m1193v.mo1719w();
        }
    }

    /* renamed from: g */
    public void mo1764g(int i) {
        if (i != 0) {
            Drawable m4860d = C0855a.m4860d(this.f1178a.getContext(), i);
            if (m4860d != null) {
                C0257r.m1401b(m4860d);
            }
            this.f1178a.setImageDrawable(m4860d);
        } else {
            this.f1178a.setImageDrawable(null);
        }
        mo1759b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void mo1765h(ColorStateList colorStateList) {
        if (this.f1180c == null) {
            this.f1180c = new C0226e0();
        }
        C0226e0 c0226e0 = this.f1180c;
        c0226e0.f1133a = colorStateList;
        c0226e0.f1136d = true;
        mo1759b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void mo1766i(PorterDuff.Mode mode) {
        if (this.f1180c == null) {
            this.f1180c = new C0226e0();
        }
        C0226e0 c0226e0 = this.f1180c;
        c0226e0.f1134b = mode;
        c0226e0.f1135c = true;
        mo1759b();
    }
}
