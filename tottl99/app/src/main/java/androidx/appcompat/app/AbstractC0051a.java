package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import p006b.p007a.C0854j;
import p006b.p007a.p014o.AbstractC0876b;

/* renamed from: androidx.appcompat.app.a */
/* loaded from: classes.dex */
public abstract class AbstractC0051a {

    /* renamed from: androidx.appcompat.app.a$a */
    /* loaded from: classes.dex */
    public static class C0052a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f226a;

        public C0052a(int i, int i2) {
            super(i, i2);
            this.f226a = 0;
            this.f226a = 8388627;
        }

        public C0052a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f226a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0854j.f4633t);
            this.f226a = obtainStyledAttributes.getInt(C0854j.f4638u, 0);
            obtainStyledAttributes.recycle();
        }

        public C0052a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f226a = 0;
        }

        public C0052a(C0052a c0052a) {
            super((ViewGroup.MarginLayoutParams) c0052a);
            this.f226a = 0;
            this.f226a = c0052a.f226a;
        }
    }

    /* renamed from: androidx.appcompat.app.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC0053b {
        /* renamed from: a */
        void mo243a(boolean z);
    }

    @Deprecated
    /* renamed from: androidx.appcompat.app.a$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0054c {
        /* renamed from: a */
        public abstract CharSequence mo244a();

        /* renamed from: b */
        public abstract View mo245b();

        /* renamed from: c */
        public abstract Drawable mo246c();

        /* renamed from: d */
        public abstract CharSequence mo247d();

        /* renamed from: e */
        public abstract void mo248e();
    }

    /* renamed from: g */
    public boolean mo225g() {
        return false;
    }

    /* renamed from: h */
    public abstract boolean mo226h();

    /* renamed from: i */
    public abstract void mo227i(boolean z);

    /* renamed from: j */
    public abstract int mo228j();

    /* renamed from: k */
    public abstract Context mo229k();

    /* renamed from: l */
    public abstract void mo230l();

    /* renamed from: m */
    public boolean mo231m() {
        return false;
    }

    /* renamed from: n */
    public void mo232n(Configuration configuration) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public void mo233o() {
    }

    /* renamed from: p */
    public abstract boolean mo234p(int i, KeyEvent keyEvent);

    /* renamed from: q */
    public boolean mo235q(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: r */
    public boolean mo236r() {
        return false;
    }

    /* renamed from: s */
    public abstract void mo237s(boolean z);

    /* renamed from: t */
    public abstract void mo238t(boolean z);

    /* renamed from: u */
    public abstract void mo239u(boolean z);

    /* renamed from: v */
    public abstract void mo240v(CharSequence charSequence);

    /* renamed from: w */
    public abstract void mo241w();

    /* renamed from: x */
    public AbstractC0876b mo242x(AbstractC0876b.AbstractC0877a abstractC0877a) {
        return null;
    }
}
