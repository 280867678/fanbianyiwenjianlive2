package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import p006b.p007a.C0872j;
import p006b.p007a.p014o.AbstractC0894b;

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
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0872j.f4639t);
            this.f226a = obtainStyledAttributes.getInt(C0872j.f4644u, 0);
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
        void m26438a(boolean z);
    }

    @Deprecated
    /* renamed from: androidx.appcompat.app.a$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0064c {
        /* renamed from: a */
        public abstract CharSequence m26437a();

        /* renamed from: b */
        public abstract View m26436b();

        /* renamed from: c */
        public abstract Drawable m26435c();

        /* renamed from: d */
        public abstract CharSequence m26434d();

        /* renamed from: e */
        public abstract void m26433e();
    }

    /* renamed from: g */
    public boolean mo26280g() {
        return false;
    }

    /* renamed from: h */
    public abstract boolean mo26249h();

    /* renamed from: i */
    public abstract void mo26248i(boolean z);

    /* renamed from: j */
    public abstract int mo26247j();

    /* renamed from: k */
    public abstract Context mo26246k();

    /* renamed from: l */
    public abstract void mo26245l();

    /* renamed from: m */
    public boolean mo26279m() {
        return false;
    }

    /* renamed from: n */
    public void mo26244n(Configuration configuration) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void mo26278o() {
    }

    /* renamed from: p */
    public abstract boolean mo26243p(int i, KeyEvent keyEvent);

    /* renamed from: q */
    public boolean mo26277q(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: r */
    public boolean mo26276r() {
        return false;
    }

    /* renamed from: s */
    public abstract void mo26242s(boolean z);

    /* renamed from: t */
    public abstract void mo26241t(boolean z);

    /* renamed from: u */
    public abstract void mo26240u(boolean z);

    /* renamed from: v */
    public abstract void mo26239v(CharSequence charSequence);

    /* renamed from: w */
    public abstract void mo26238w();

    /* renamed from: x */
    public AbstractC0894b mo26237x(AbstractC0894b.AbstractC0895a abstractC0895a) {
        return null;
    }
}
