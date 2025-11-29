package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import p006b.p007a.C0880j;
import p006b.p007a.p014o.AbstractC0902b;

/* renamed from: androidx.appcompat.app.a */
/* loaded from: classes.dex */
public abstract class AbstractC0061a {

    /* renamed from: androidx.appcompat.app.a$a */
    /* loaded from: classes.dex */
    public static class C0062a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f226a;

        public C0062a(int i, int i2) {
            super(i, i2);
            this.f226a = 0;
            this.f226a = 8388627;
        }

        public C0062a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f226a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0880j.f4624t);
            this.f226a = obtainStyledAttributes.getInt(C0880j.f4629u, 0);
            obtainStyledAttributes.recycle();
        }

        public C0062a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f226a = 0;
        }

        public C0062a(C0062a c0062a) {
            super((ViewGroup.MarginLayoutParams) c0062a);
            this.f226a = 0;
            this.f226a = c0062a.f226a;
        }
    }

    /* renamed from: androidx.appcompat.app.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC0063b {
        /* renamed from: a */
        void m27473a(boolean z);
    }

    @Deprecated
    /* renamed from: androidx.appcompat.app.a$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0064c {
        /* renamed from: a */
        public abstract CharSequence m27472a();

        /* renamed from: b */
        public abstract View m27471b();

        /* renamed from: c */
        public abstract Drawable m27470c();

        /* renamed from: d */
        public abstract CharSequence m27469d();

        /* renamed from: e */
        public abstract void m27468e();
    }

    /* renamed from: g */
    public boolean mo27315g() {
        return false;
    }

    /* renamed from: h */
    public abstract boolean mo27284h();

    /* renamed from: i */
    public abstract void mo27283i(boolean z);

    /* renamed from: j */
    public abstract int mo27282j();

    /* renamed from: k */
    public abstract Context mo27281k();

    /* renamed from: l */
    public abstract void mo27280l();

    /* renamed from: m */
    public boolean mo27314m() {
        return false;
    }

    /* renamed from: n */
    public void mo27279n(Configuration configuration) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void mo27313o() {
    }

    /* renamed from: p */
    public abstract boolean mo27278p(int i, KeyEvent keyEvent);

    /* renamed from: q */
    public boolean mo27312q(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: r */
    public boolean mo27311r() {
        return false;
    }

    /* renamed from: s */
    public abstract void mo27277s(boolean z);

    /* renamed from: t */
    public abstract void mo27276t(boolean z);

    /* renamed from: u */
    public abstract void mo27275u(boolean z);

    /* renamed from: v */
    public abstract void mo27274v(CharSequence charSequence);

    /* renamed from: w */
    public abstract void mo27273w();

    /* renamed from: x */
    public AbstractC0902b mo27272x(AbstractC0902b.AbstractC0903a abstractC0903a) {
        return null;
    }
}
