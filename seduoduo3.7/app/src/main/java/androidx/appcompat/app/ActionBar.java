package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.appcompat.C0072R;
import androidx.appcompat.view.ActionMode;
import androidx.fragment.app.FragmentTransaction;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class ActionBar {

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface DisplayOptions {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface NavigationMode {
    }

    /* loaded from: classes.dex */
    public interface OnMenuVisibilityListener {
        void onMenuVisibilityChanged(boolean z);
    }

    @Deprecated
    /* loaded from: classes.dex */
    public interface OnNavigationListener {
        boolean onNavigationItemSelected(int i, long j);
    }

    @Deprecated
    /* loaded from: classes.dex */
    public static abstract class Tab {
        /* renamed from: a */
        public abstract CharSequence mo42486a();

        /* renamed from: b */
        public abstract View mo42485b();

        /* renamed from: c */
        public abstract Drawable mo42484c();

        /* renamed from: d */
        public abstract int mo42483d();

        /* renamed from: e */
        public abstract CharSequence mo42482e();

        /* renamed from: f */
        public abstract void mo42481f();
    }

    @Deprecated
    /* loaded from: classes.dex */
    public interface TabListener {
        /* renamed from: a */
        void m42723a(Tab tab, FragmentTransaction fragmentTransaction);

        /* renamed from: b */
        void m42722b(Tab tab, FragmentTransaction fragmentTransaction);

        /* renamed from: c */
        void m42721c(Tab tab, FragmentTransaction fragmentTransaction);
    }

    /* renamed from: a */
    public ActionMode mo42513a(ActionMode.Callback callback) {
        return null;
    }

    /* renamed from: a */
    public void mo42516a(Configuration configuration) {
    }

    /* renamed from: a */
    public void mo42512a(CharSequence charSequence) {
    }

    /* renamed from: a */
    public boolean mo42517a(int i, KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: a */
    public boolean mo42535a(KeyEvent keyEvent) {
        return false;
    }

    /* renamed from: b */
    public void mo42510b(@StringRes int i) {
    }

    /* renamed from: b */
    public void mo42508b(boolean z) {
    }

    /* renamed from: c */
    public void mo42507c(boolean z) {
    }

    /* renamed from: d */
    public abstract void mo42506d(boolean z);

    /* renamed from: e */
    public void mo42505e(boolean z) {
    }

    /* renamed from: e */
    public boolean mo42534e() {
        return false;
    }

    /* renamed from: f */
    public boolean mo42504f() {
        return false;
    }

    /* renamed from: g */
    public abstract int mo42502g();

    /* renamed from: h */
    public Context mo42500h() {
        return null;
    }

    /* renamed from: i */
    public abstract void mo42498i();

    /* renamed from: j */
    public boolean mo42533j() {
        return false;
    }

    /* renamed from: k */
    public void mo42532k() {
    }

    /* renamed from: l */
    public boolean mo42531l() {
        return false;
    }

    /* renamed from: m */
    public abstract void mo42493m();

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f110a;

        public LayoutParams(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f110a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0072R.styleable.ActionBarLayout);
            this.f110a = obtainStyledAttributes.getInt(C0072R.styleable.ActionBarLayout_android_layout_gravity, 0);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f110a = 0;
            this.f110a = 8388627;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f110a = 0;
            this.f110a = layoutParams.f110a;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f110a = 0;
        }
    }
}
