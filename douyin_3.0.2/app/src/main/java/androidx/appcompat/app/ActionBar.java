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
import androidx.appcompat.C0060R;
import androidx.appcompat.view.ActionMode;
import androidx.fragment.app.FragmentTransaction;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class ActionBar {
    @Deprecated

    /* renamed from: a */
    public static final int f70a = 0;
    @Deprecated

    /* renamed from: b */
    public static final int f71b = 1;
    @Deprecated

    /* renamed from: c */
    public static final int f72c = 2;

    /* renamed from: d */
    public static final int f73d = 1;

    /* renamed from: e */
    public static final int f74e = 2;

    /* renamed from: f */
    public static final int f75f = 4;

    /* renamed from: g */
    public static final int f76g = 8;

    /* renamed from: h */
    public static final int f77h = 16;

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

    /* renamed from: androidx.appcompat.app.ActionBar$a */
    /* loaded from: classes.dex */
    public interface AbstractC0065a {
        /* renamed from: a */
        void m38897a(boolean z);
    }

    @Deprecated
    /* renamed from: androidx.appcompat.app.ActionBar$b */
    /* loaded from: classes.dex */
    public interface AbstractC0066b {
        /* renamed from: a */
        boolean m38896a(int i, long j);
    }

    @Deprecated
    /* renamed from: androidx.appcompat.app.ActionBar$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0067c {

        /* renamed from: a */
        public static final int f79a = -1;

        /* renamed from: a */
        public abstract int mo38541a();

        /* renamed from: a */
        public abstract AbstractC0067c mo38540a(@DrawableRes int i);

        /* renamed from: a */
        public abstract AbstractC0067c mo38539a(Drawable drawable);

        /* renamed from: a */
        public abstract AbstractC0067c mo38538a(View view);

        /* renamed from: a */
        public abstract AbstractC0067c mo38537a(AbstractC0068d dVar);

        /* renamed from: a */
        public abstract AbstractC0067c mo38536a(CharSequence charSequence);

        /* renamed from: a */
        public abstract AbstractC0067c mo38535a(Object obj);

        /* renamed from: b */
        public abstract Drawable mo38534b();

        /* renamed from: b */
        public abstract AbstractC0067c mo38533b(int i);

        /* renamed from: b */
        public abstract AbstractC0067c mo38532b(CharSequence charSequence);

        /* renamed from: c */
        public abstract AbstractC0067c mo38530c(int i);

        /* renamed from: c */
        public abstract CharSequence mo38531c();

        /* renamed from: d */
        public abstract View mo38529d();

        /* renamed from: d */
        public abstract AbstractC0067c mo38528d(@StringRes int i);

        /* renamed from: e */
        public abstract Object mo38527e();

        /* renamed from: f */
        public abstract void mo38525f();

        /* renamed from: g */
        public abstract CharSequence mo38524g();
    }

    @Deprecated
    /* renamed from: androidx.appcompat.app.ActionBar$d */
    /* loaded from: classes.dex */
    public interface AbstractC0068d {
        /* renamed from: a */
        void m38895a(AbstractC0067c cVar, FragmentTransaction mVar);

        /* renamed from: b */
        void m38894b(AbstractC0067c cVar, FragmentTransaction mVar);

        /* renamed from: c */
        void m38893c(AbstractC0067c cVar, FragmentTransaction mVar);
    }

    @Deprecated
    /* renamed from: a */
    public abstract int mo38625a();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public ActionMode mo38610a(ActionMode.AbstractC0137a aVar) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo38623a(int i);

    /* renamed from: a */
    public abstract void mo38622a(int i, int i2);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void mo38620a(Configuration configuration) {
    }

    /* renamed from: a */
    public abstract void mo38619a(Drawable drawable);

    /* renamed from: a */
    public abstract void mo38618a(View view);

    /* renamed from: a */
    public abstract void mo38617a(View view, LayoutParams layoutParams);

    @Deprecated
    /* renamed from: a */
    public abstract void mo38616a(SpinnerAdapter spinnerAdapter, AbstractC0066b bVar);

    /* renamed from: a */
    public abstract void mo38615a(AbstractC0065a aVar);

    @Deprecated
    /* renamed from: a */
    public abstract void mo38614a(AbstractC0067c cVar);

    @Deprecated
    /* renamed from: a */
    public abstract void mo38613a(AbstractC0067c cVar, int i);

    @Deprecated
    /* renamed from: a */
    public abstract void mo38612a(AbstractC0067c cVar, int i, boolean z);

    @Deprecated
    /* renamed from: a */
    public abstract void mo38611a(AbstractC0067c cVar, boolean z);

    /* renamed from: a */
    public abstract void mo38609a(CharSequence charSequence);

    /* renamed from: a */
    public abstract void mo38608a(boolean z);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public boolean mo38621a(int i, KeyEvent keyEvent) {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public boolean mo38647a(KeyEvent keyEvent) {
        return false;
    }

    @Deprecated
    /* renamed from: b */
    public abstract int mo38606b();

    /* renamed from: b */
    public abstract void mo38605b(@DrawableRes int i);

    /* renamed from: b */
    public abstract void mo38604b(Drawable drawable);

    /* renamed from: b */
    public abstract void mo38602b(AbstractC0065a aVar);

    @Deprecated
    /* renamed from: b */
    public abstract void mo38601b(AbstractC0067c cVar);

    /* renamed from: b */
    public abstract void mo38599b(CharSequence charSequence);

    /* renamed from: b */
    public abstract void mo38598b(boolean z);

    /* renamed from: c */
    public abstract View mo38597c();

    /* renamed from: c */
    public abstract void mo38596c(@DrawableRes int i);

    /* renamed from: c */
    public abstract void mo38595c(@Nullable Drawable drawable);

    @Deprecated
    /* renamed from: c */
    public abstract void mo38593c(AbstractC0067c cVar);

    /* renamed from: c */
    public void mo38592c(@Nullable CharSequence charSequence) {
    }

    /* renamed from: c */
    public abstract void mo38591c(boolean z);

    @Nullable
    /* renamed from: d */
    public abstract CharSequence mo38590d();

    @Deprecated
    /* renamed from: d */
    public abstract void mo38589d(int i);

    /* renamed from: d */
    public void mo38588d(Drawable drawable) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public void mo38587d(CharSequence charSequence) {
    }

    /* renamed from: d */
    public abstract void mo38586d(boolean z);

    @Nullable
    /* renamed from: e */
    public abstract CharSequence mo38585e();

    /* renamed from: e */
    public abstract void mo38584e(@StringRes int i);

    /* renamed from: e */
    public void mo38583e(Drawable drawable) {
    }

    /* renamed from: e */
    public abstract void mo38582e(boolean z);

    @Deprecated
    /* renamed from: f */
    public abstract int mo38581f();

    /* renamed from: f */
    public abstract void mo38580f(int i);

    /* renamed from: f */
    public void mo38579f(@Nullable Drawable drawable) {
    }

    /* renamed from: f */
    public void mo38578f(boolean z) {
    }

    /* renamed from: g */
    public abstract int mo38577g();

    /* renamed from: g */
    public abstract void mo38576g(int i);

    @Deprecated
    /* renamed from: h */
    public abstract AbstractC0067c mo38574h();

    @Deprecated
    /* renamed from: h */
    public abstract void mo38573h(int i);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: h */
    public void mo38572h(boolean z) {
    }

    @Deprecated
    /* renamed from: i */
    public abstract void mo38571i();

    @Deprecated
    /* renamed from: i */
    public abstract void mo38570i(int i);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: i */
    public void mo38569i(boolean z) {
    }

    @Nullable
    @Deprecated
    /* renamed from: j */
    public abstract AbstractC0067c mo38568j();

    @Deprecated
    /* renamed from: j */
    public abstract AbstractC0067c mo38567j(int i);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: j */
    public void mo38566j(boolean z) {
    }

    @Deprecated
    /* renamed from: k */
    public abstract int mo38565k();

    /* renamed from: k */
    public void mo38564k(@DrawableRes int i) {
    }

    /* renamed from: l */
    public abstract int mo38563l();

    /* renamed from: l */
    public void mo38562l(@StringRes int i) {
    }

    /* renamed from: m */
    public abstract void mo38560m();

    /* renamed from: n */
    public abstract void mo38557n();

    /* renamed from: o */
    public abstract boolean mo38555o();

    /* renamed from: p */
    public Context mo38553p() {
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: q */
    public boolean mo38551q() {
        return false;
    }

    /* renamed from: r */
    public boolean mo38550r() {
        return false;
    }

    /* renamed from: s */
    public int mo38549s() {
        return 0;
    }

    /* renamed from: t */
    public float mo38548t() {
        return 0.0f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: u */
    public boolean mo38646u() {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: v */
    public boolean mo38645v() {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: w */
    public boolean mo38644w() {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: x */
    public boolean mo38547x() {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: y */
    boolean mo38546y() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public void mo38643z() {
    }

    /* renamed from: g */
    public void mo38575g(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
        }
    }

    /* renamed from: m */
    public void mo38559m(int i) {
        if (i != 0) {
            throw new UnsupportedOperationException("Setting an explicit action bar hide offset is not supported in this action bar configuration.");
        }
    }

    /* renamed from: a */
    public void mo38624a(float f) {
        if (f != 0.0f) {
            throw new UnsupportedOperationException("Setting a non-zero elevation is not supported in this action bar configuration.");
        }
    }

    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* renamed from: a */
        public int f78a;

        public LayoutParams(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f78a = 0;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0060R.styleable.ActionBarLayout);
            this.f78a = obtainStyledAttributes.getInt(C0060R.styleable.ActionBarLayout_android_layout_gravity, 0);
            obtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f78a = 0;
            this.f78a = 8388627;
        }

        public LayoutParams(int i, int i2, int i3) {
            super(i, i2);
            this.f78a = 0;
            this.f78a = i3;
        }

        public LayoutParams(int i) {
            this(-2, -1, i);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.f78a = 0;
            this.f78a = layoutParams.f78a;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f78a = 0;
        }
    }
}
