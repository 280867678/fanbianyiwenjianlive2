package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SpinnerAdapter;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.R;
import androidx.appcompat.c.b;
import androidx.fragment.app.m;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class ActionBar {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public static final int f38a = 0;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public static final int f39b = 1;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public static final int f40c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f41d = 1;
    public static final int e = 2;
    public static final int f = 4;
    public static final int g = 8;
    public static final int h = 16;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface DisplayOptions {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface NavigationMode {
    }

    /* loaded from: classes.dex */
    public interface a {
        void a(boolean z);
    }

    @Deprecated
    /* loaded from: classes.dex */
    public interface b {
        boolean a(int i, long j);
    }

    @Deprecated
    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a  reason: collision with root package name */
        public static final int f43a = -1;

        public abstract c a(@StringRes int i);

        public abstract c a(Drawable drawable);

        public abstract c a(View view);

        public abstract c a(d dVar);

        public abstract c a(CharSequence charSequence);

        public abstract c a(Object obj);

        public abstract CharSequence a();

        public abstract View b();

        public abstract c b(int i);

        public abstract c b(CharSequence charSequence);

        public abstract Drawable c();

        public abstract c c(@DrawableRes int i);

        public abstract int d();

        public abstract c d(int i);

        public abstract Object e();

        public abstract CharSequence f();

        public abstract void g();
    }

    @Deprecated
    /* loaded from: classes.dex */
    public interface d {
        void a(c cVar, m mVar);

        void b(c cVar, m mVar);

        void c(c cVar, m mVar);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean A() {
        return false;
    }

    @Deprecated
    public abstract void B();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    boolean C() {
        return false;
    }

    public abstract void D();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public androidx.appcompat.c.b a(b.a aVar) {
        return null;
    }

    public void a(float f2) {
        if (f2 != 0.0f) {
            throw new UnsupportedOperationException("Setting a non-zero elevation is not supported in this action bar configuration.");
        }
    }

    public abstract void a(int i, int i2);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void a(Configuration configuration) {
    }

    public abstract void a(@Nullable Drawable drawable);

    public abstract void a(View view);

    public abstract void a(View view, LayoutParams layoutParams);

    @Deprecated
    public abstract void a(SpinnerAdapter spinnerAdapter, b bVar);

    public abstract void a(a aVar);

    @Deprecated
    public abstract void a(c cVar);

    @Deprecated
    public abstract void a(c cVar, int i);

    @Deprecated
    public abstract void a(c cVar, int i, boolean z);

    @Deprecated
    public abstract void a(c cVar, boolean z);

    public void a(@Nullable CharSequence charSequence) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean a(int i, KeyEvent keyEvent) {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean a(KeyEvent keyEvent) {
        return false;
    }

    @Deprecated
    public abstract c b(int i);

    public void b(@Nullable Drawable drawable) {
    }

    public abstract void b(a aVar);

    @Deprecated
    public abstract void b(c cVar);

    public abstract void b(CharSequence charSequence);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void b(boolean z) {
    }

    @Deprecated
    public abstract void c(int i);

    public abstract void c(Drawable drawable);

    @Deprecated
    public abstract void c(c cVar);

    public abstract void c(CharSequence charSequence);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void c(boolean z) {
    }

    public abstract void d(int i);

    public abstract void d(Drawable drawable);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void d(CharSequence charSequence) {
    }

    public abstract void d(boolean z);

    public abstract void e(int i);

    public void e(Drawable drawable) {
    }

    public abstract void e(boolean z);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean e() {
        return false;
    }

    public void f(int i) {
        if (i != 0) {
            throw new UnsupportedOperationException("Setting an explicit action bar hide offset is not supported in this action bar configuration.");
        }
    }

    public void f(Drawable drawable) {
    }

    public abstract void f(boolean z);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean f() {
        return false;
    }

    public abstract View g();

    public void g(@StringRes int i) {
    }

    public abstract void g(boolean z);

    public abstract int h();

    public void h(@DrawableRes int i) {
    }

    public abstract void h(boolean z);

    public float i() {
        return 0.0f;
    }

    public abstract void i(@DrawableRes int i);

    public void i(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
        }
    }

    public abstract int j();

    public abstract void j(@DrawableRes int i);

    public void j(boolean z) {
    }

    public int k() {
        return 0;
    }

    @Deprecated
    public abstract void k(int i);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void k(boolean z) {
    }

    @Deprecated
    public abstract int l();

    @Deprecated
    public abstract void l(int i);

    @Deprecated
    public abstract int m();

    public abstract void m(int i);

    @Deprecated
    public abstract int n();

    public abstract void n(@StringRes int i);

    @Nullable
    @Deprecated
    public abstract c o();

    @Nullable
    public abstract CharSequence p();

    @Deprecated
    public abstract int q();

    public Context r() {
        return null;
    }

    @Nullable
    public abstract CharSequence s();

    public abstract void t();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean u() {
        return false;
    }

    public boolean v() {
        return false;
    }

    public abstract boolean w();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public boolean x() {
        return false;
    }

    @Deprecated
    public abstract c y();

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z() {
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a  reason: collision with root package name */
        public int f42a;

        public LayoutParams(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f42a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActionBarLayout);
            this.f42a = obtainStyledAttributes.getInt(R.styleable.ActionBarLayout_android_layout_gravity, 0);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f42a = 0;
            this.f42a = 8388627;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2);
            this.f42a = 0;
            this.f42a = i3;
        }

        public LayoutParams(int i) {
            this(-2, -1, i);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f42a = 0;
            this.f42a = layoutParams.f42a;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f42a = 0;
        }
    }
}
