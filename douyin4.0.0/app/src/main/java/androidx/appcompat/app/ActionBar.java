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
        void m43830a(boolean z);
    }

    @Deprecated
    /* renamed from: androidx.appcompat.app.ActionBar$b */
    /* loaded from: classes.dex */
    public interface AbstractC0066b {
        /* renamed from: a */
        boolean m43829a(int i, long j);
    }

    @Deprecated
    /* renamed from: androidx.appcompat.app.ActionBar$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0067c {

        /* renamed from: a */
        public static final int f79a = -1;

        /* renamed from: a */
        public abstract int mo43465a();

        /* renamed from: a */
        public abstract AbstractC0067c mo43464a(@DrawableRes int i);

        /* renamed from: a */
        public abstract AbstractC0067c mo43463a(Drawable drawable);

        /* renamed from: a */
        public abstract AbstractC0067c mo43462a(View view);

        /* renamed from: a */
        public abstract AbstractC0067c mo43461a(AbstractC0068d dVar);

        /* renamed from: a */
        public abstract AbstractC0067c mo43460a(CharSequence charSequence);

        /* renamed from: a */
        public abstract AbstractC0067c mo43459a(Object obj);

        /* renamed from: b */
        public abstract Drawable mo43458b();

        /* renamed from: b */
        public abstract AbstractC0067c mo43457b(int i);

        /* renamed from: b */
        public abstract AbstractC0067c mo43456b(CharSequence charSequence);

        /* renamed from: c */
        public abstract AbstractC0067c mo43454c(int i);

        /* renamed from: c */
        public abstract CharSequence mo43455c();

        /* renamed from: d */
        public abstract View mo43453d();

        /* renamed from: d */
        public abstract AbstractC0067c mo43452d(@StringRes int i);

        /* renamed from: e */
        public abstract Object mo43451e();

        /* renamed from: f */
        public abstract void mo43449f();

        /* renamed from: g */
        public abstract CharSequence mo43448g();
    }

    @Deprecated
    /* renamed from: androidx.appcompat.app.ActionBar$d */
    /* loaded from: classes.dex */
    public interface AbstractC0068d {
        /* renamed from: a */
        void m43828a(AbstractC0067c cVar, FragmentTransaction mVar);

        /* renamed from: b */
        void m43827b(AbstractC0067c cVar, FragmentTransaction mVar);

        /* renamed from: c */
        void m43826c(AbstractC0067c cVar, FragmentTransaction mVar);
    }

    @Deprecated
    /* renamed from: a */
    public abstract int mo43549a();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public ActionMode mo43534a(ActionMode.AbstractC0141a aVar) {
        return null;
    }

    /* renamed from: a */
    public abstract void mo43547a(int i);

    /* renamed from: a */
    public abstract void mo43546a(int i, int i2);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public void mo43544a(Configuration configuration) {
    }

    /* renamed from: a */
    public abstract void mo43543a(Drawable drawable);

    /* renamed from: a */
    public abstract void mo43542a(View view);

    /* renamed from: a */
    public abstract void mo43541a(View view, LayoutParams layoutParams);

    @Deprecated
    /* renamed from: a */
    public abstract void mo43540a(SpinnerAdapter spinnerAdapter, AbstractC0066b bVar);

    /* renamed from: a */
    public abstract void mo43539a(AbstractC0065a aVar);

    @Deprecated
    /* renamed from: a */
    public abstract void mo43538a(AbstractC0067c cVar);

    @Deprecated
    /* renamed from: a */
    public abstract void mo43537a(AbstractC0067c cVar, int i);

    @Deprecated
    /* renamed from: a */
    public abstract void mo43536a(AbstractC0067c cVar, int i, boolean z);

    @Deprecated
    /* renamed from: a */
    public abstract void mo43535a(AbstractC0067c cVar, boolean z);

    /* renamed from: a */
    public abstract void mo43533a(CharSequence charSequence);

    /* renamed from: a */
    public abstract void mo43532a(boolean z);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public boolean mo43545a(int i, KeyEvent keyEvent) {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public boolean mo43571a(KeyEvent keyEvent) {
        return false;
    }

    @Deprecated
    /* renamed from: b */
    public abstract int mo43530b();

    /* renamed from: b */
    public abstract void mo43529b(@DrawableRes int i);

    /* renamed from: b */
    public abstract void mo43528b(Drawable drawable);

    /* renamed from: b */
    public abstract void mo43526b(AbstractC0065a aVar);

    @Deprecated
    /* renamed from: b */
    public abstract void mo43525b(AbstractC0067c cVar);

    /* renamed from: b */
    public abstract void mo43523b(CharSequence charSequence);

    /* renamed from: b */
    public abstract void mo43522b(boolean z);

    /* renamed from: c */
    public abstract View mo43521c();

    /* renamed from: c */
    public abstract void mo43520c(@DrawableRes int i);

    /* renamed from: c */
    public abstract void mo43519c(@Nullable Drawable drawable);

    @Deprecated
    /* renamed from: c */
    public abstract void mo43517c(AbstractC0067c cVar);

    /* renamed from: c */
    public void mo43516c(@Nullable CharSequence charSequence) {
    }

    /* renamed from: c */
    public abstract void mo43515c(boolean z);

    @Nullable
    /* renamed from: d */
    public abstract CharSequence mo43514d();

    @Deprecated
    /* renamed from: d */
    public abstract void mo43513d(int i);

    /* renamed from: d */
    public void mo43512d(Drawable drawable) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: d */
    public void mo43511d(CharSequence charSequence) {
    }

    /* renamed from: d */
    public abstract void mo43510d(boolean z);

    @Nullable
    /* renamed from: e */
    public abstract CharSequence mo43509e();

    /* renamed from: e */
    public abstract void mo43508e(@StringRes int i);

    /* renamed from: e */
    public void mo43507e(Drawable drawable) {
    }

    /* renamed from: e */
    public abstract void mo43506e(boolean z);

    @Deprecated
    /* renamed from: f */
    public abstract int mo43505f();

    /* renamed from: f */
    public abstract void mo43504f(int i);

    /* renamed from: f */
    public void mo43503f(@Nullable Drawable drawable) {
    }

    /* renamed from: f */
    public void mo43502f(boolean z) {
    }

    /* renamed from: g */
    public abstract int mo43501g();

    /* renamed from: g */
    public abstract void mo43500g(int i);

    @Deprecated
    /* renamed from: h */
    public abstract AbstractC0067c mo43498h();

    @Deprecated
    /* renamed from: h */
    public abstract void mo43497h(int i);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: h */
    public void mo43496h(boolean z) {
    }

    @Deprecated
    /* renamed from: i */
    public abstract void mo43495i();

    @Deprecated
    /* renamed from: i */
    public abstract void mo43494i(int i);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: i */
    public void mo43493i(boolean z) {
    }

    @Nullable
    @Deprecated
    /* renamed from: j */
    public abstract AbstractC0067c mo43492j();

    @Deprecated
    /* renamed from: j */
    public abstract AbstractC0067c mo43491j(int i);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: j */
    public void mo43490j(boolean z) {
    }

    @Deprecated
    /* renamed from: k */
    public abstract int mo43489k();

    /* renamed from: k */
    public void mo43488k(@DrawableRes int i) {
    }

    /* renamed from: l */
    public abstract int mo43487l();

    /* renamed from: l */
    public void mo43486l(@StringRes int i) {
    }

    /* renamed from: m */
    public abstract void mo43484m();

    /* renamed from: n */
    public abstract void mo43481n();

    /* renamed from: o */
    public abstract boolean mo43479o();

    /* renamed from: p */
    public Context mo43477p() {
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: q */
    public boolean mo43475q() {
        return false;
    }

    /* renamed from: r */
    public boolean mo43474r() {
        return false;
    }

    /* renamed from: s */
    public int mo43473s() {
        return 0;
    }

    /* renamed from: t */
    public float mo43472t() {
        return 0.0f;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: u */
    public boolean mo43570u() {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: v */
    public boolean mo43569v() {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: w */
    public boolean mo43568w() {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: x */
    public boolean mo43471x() {
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: y */
    boolean mo43470y() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: z */
    public void mo43567z() {
    }

    /* renamed from: g */
    public void mo43499g(boolean z) {
        if (z) {
            throw new UnsupportedOperationException("Hide on content scroll is not supported in this action bar configuration.");
        }
    }

    /* renamed from: m */
    public void mo43483m(int i) {
        if (i != 0) {
            throw new UnsupportedOperationException("Setting an explicit action bar hide offset is not supported in this action bar configuration.");
        }
    }

    /* renamed from: a */
    public void mo43548a(float f) {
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
