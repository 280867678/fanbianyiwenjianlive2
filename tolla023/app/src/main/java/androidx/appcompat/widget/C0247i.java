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
import p006b.p007a.C0880j;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p038l.C1158w;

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
    private boolean m26719a(Drawable drawable) {
        if (this.f1181d == null) {
            this.f1181d = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1181d;
        c0237e0.m26781a();
        ColorStateList m25485a = C0503e.m25485a(this.f1178a);
        if (m25485a != null) {
            c0237e0.f1136d = true;
            c0237e0.f1133a = m25485a;
        }
        PorterDuff.Mode m25484b = C0503e.m25484b(this.f1178a);
        if (m25484b != null) {
            c0237e0.f1135c = true;
            c0237e0.f1134b = m25484b;
        }
        if (c0237e0.f1136d || c0237e0.f1135c) {
            C0240g.m26764i(drawable, c0237e0, this.f1178a.getDrawableState());
            return true;
        }
        return false;
    }

    /* renamed from: j */
    private boolean m26710j() {
        int i = Build.VERSION.SDK_INT;
        return i > 21 ? this.f1179b != null : i == 21;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m26718b() {
        Drawable drawable = this.f1178a.getDrawable();
        if (drawable != null) {
            C0268r.m26579b(drawable);
        }
        if (drawable != null) {
            if (m26710j() && m26719a(drawable)) {
                return;
            }
            C0237e0 c0237e0 = this.f1180c;
            if (c0237e0 != null) {
                C0240g.m26764i(drawable, c0237e0, this.f1178a.getDrawableState());
                return;
            }
            C0237e0 c0237e02 = this.f1179b;
            if (c0237e02 == null) {
                return;
            }
            C0240g.m26764i(drawable, c0237e02, this.f1178a.getDrawableState());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ColorStateList m26717c() {
        C0237e0 c0237e0 = this.f1180c;
        if (c0237e0 != null) {
            return c0237e0.f1133a;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public PorterDuff.Mode m26716d() {
        C0237e0 c0237e0 = this.f1180c;
        if (c0237e0 != null) {
            return c0237e0.f1134b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m26715e() {
        return Build.VERSION.SDK_INT < 21 || !(this.f1178a.getBackground() instanceof RippleDrawable);
    }

    /* renamed from: f */
    public void m26714f(AttributeSet attributeSet, int i) {
        int m26743n;
        Context context = this.f1178a.getContext();
        int[] iArr = C0880j.f4493T;
        C0242g0 m26735v = C0242g0.m26735v(context, attributeSet, iArr, i, 0);
        ImageView imageView = this.f1178a;
        C1158w.m22578l0(imageView, imageView.getContext(), iArr, attributeSet, m26735v.m26739r(), i, 0);
        try {
            Drawable drawable = this.f1178a.getDrawable();
            if (drawable == null && (m26743n = m26735v.m26743n(C0880j.f4498U, -1)) != -1 && (drawable = C0881a.m23785d(this.f1178a.getContext(), m26743n)) != null) {
                this.f1178a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                C0268r.m26579b(drawable);
            }
            int i2 = C0880j.f4503V;
            if (m26735v.m26738s(i2)) {
                C0503e.m25483c(this.f1178a, m26735v.m26754c(i2));
            }
            int i3 = C0880j.f4508W;
            if (m26735v.m26738s(i3)) {
                C0503e.m25482d(this.f1178a, C0268r.m26576e(m26735v.m26746k(i3, -1), null));
            }
        } finally {
            m26735v.m26734w();
        }
    }

    /* renamed from: g */
    public void m26713g(int i) {
        if (i != 0) {
            Drawable m23785d = C0881a.m23785d(this.f1178a.getContext(), i);
            if (m23785d != null) {
                C0268r.m26579b(m23785d);
            }
            this.f1178a.setImageDrawable(m23785d);
        } else {
            this.f1178a.setImageDrawable(null);
        }
        m26718b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m26712h(ColorStateList colorStateList) {
        if (this.f1180c == null) {
            this.f1180c = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1180c;
        c0237e0.f1133a = colorStateList;
        c0237e0.f1136d = true;
        m26718b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m26711i(PorterDuff.Mode mode) {
        if (this.f1180c == null) {
            this.f1180c = new C0237e0();
        }
        C0237e0 c0237e0 = this.f1180c;
        c0237e0.f1134b = mode;
        c0237e0.f1135c = true;
        m26718b();
    }
}
