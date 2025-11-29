package a.b.c;

import a.b.h.a;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a.b.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0000a extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f16a;

        public C0000a(int i, int i2) {
            super(i, i2);
            this.f16a = 0;
            this.f16a = 8388627;
        }

        public C0000a(C0000a aVar) {
            super((ViewGroup.MarginLayoutParams) aVar);
            this.f16a = 0;
            this.f16a = aVar.f16a;
        }

        public C0000a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f16a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.b.b.f10b);
            this.f16a = obtainStyledAttributes.getInt(0, 0);
            obtainStyledAttributes.recycle();
        }

        public C0000a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f16a = 0;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(boolean z);
    }

    @Deprecated
    /* loaded from: classes.dex */
    public static abstract class c {
        public abstract void a();
    }

    public boolean a() {
        return false;
    }

    public abstract boolean b();

    public abstract void c(boolean z);

    public abstract int d();

    public abstract Context e();

    public boolean f() {
        return false;
    }

    public abstract void g(Configuration configuration);

    public void h() {
    }

    public abstract boolean i(int i, KeyEvent keyEvent);

    public boolean j(KeyEvent keyEvent) {
        return false;
    }

    public boolean k() {
        return false;
    }

    public abstract void l(boolean z);

    public abstract void m(int i);

    public abstract void n(Drawable drawable);

    public abstract void o(boolean z);

    public abstract void p(CharSequence charSequence);

    public a.b.h.a q(a.AbstractC0005a aVar) {
        return null;
    }
}
