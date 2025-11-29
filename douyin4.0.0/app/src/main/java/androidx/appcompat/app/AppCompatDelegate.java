package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.CallSuper;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.VectorEnabledTintResources;
import androidx.p013b.ArraySet;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class AppCompatDelegate {

    /* renamed from: a */
    static final boolean f197a = false;

    /* renamed from: b */
    static final String f198b = "AppCompatDelegate";

    /* renamed from: c */
    public static final int f199c = -1;
    @Deprecated

    /* renamed from: d */
    public static final int f200d = 0;
    @Deprecated

    /* renamed from: e */
    public static final int f201e = 0;

    /* renamed from: f */
    public static final int f202f = 1;

    /* renamed from: g */
    public static final int f203g = 2;

    /* renamed from: h */
    public static final int f204h = 3;

    /* renamed from: i */
    public static final int f205i = -100;

    /* renamed from: j */
    public static final int f206j = 108;

    /* renamed from: k */
    public static final int f207k = 109;

    /* renamed from: l */
    public static final int f208l = 10;

    /* renamed from: m */
    private static int f209m = -100;

    /* renamed from: n */
    private static final ArraySet<WeakReference<AppCompatDelegate>> f210n = new ArraySet<>();

    /* renamed from: o */
    private static final Object f211o = new Object();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface NightMode {
    }

    /* renamed from: a */
    public abstract View mo43757a(@Nullable View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet);

    @Nullable
    /* renamed from: a */
    public abstract ActionBar mo43772a();

    @Nullable
    /* renamed from: a */
    public abstract ActionMode mo43749a(@NonNull ActionMode.AbstractC0141a aVar);

    /* renamed from: a */
    public void mo43771a(@StyleRes int i) {
    }

    @Deprecated
    /* renamed from: a */
    public void m43791a(Context context) {
    }

    /* renamed from: a */
    public abstract void mo43764a(Configuration configuration);

    /* renamed from: a */
    public abstract void mo43762a(Bundle bundle);

    /* renamed from: a */
    public abstract void mo43759a(View view);

    /* renamed from: a */
    public abstract void mo43758a(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: a */
    public abstract void mo43748a(@Nullable Toolbar toolbar);

    /* renamed from: a */
    public abstract void mo43746a(@Nullable CharSequence charSequence);

    /* renamed from: a */
    public abstract void mo43745a(boolean z);

    /* renamed from: b */
    public abstract MenuInflater mo43744b();

    @Nullable
    /* renamed from: b */
    public abstract <T extends View> T mo43743b(@IdRes int i);

    /* renamed from: b */
    public abstract void mo43739b(Bundle bundle);

    /* renamed from: b */
    public abstract void mo43737b(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: c */
    public abstract void mo43732c();

    /* renamed from: c */
    public abstract void mo43731c(@LayoutRes int i);

    /* renamed from: c */
    public abstract void mo43728c(Bundle bundle);

    /* renamed from: d */
    public abstract void mo43725d();

    /* renamed from: d */
    public abstract boolean mo43724d(int i);

    /* renamed from: e */
    public abstract void mo43720e();

    /* renamed from: e */
    public abstract boolean mo43719e(int i);

    /* renamed from: f */
    public abstract void mo43717f();

    @RequiresApi(17)
    /* renamed from: f */
    public abstract void mo43716f(int i);

    /* renamed from: g */
    public abstract void mo43715g();

    @Nullable
    /* renamed from: h */
    public abstract ActionBarDrawerToggle.AbstractC0107a mo43714h();

    /* renamed from: i */
    public abstract void mo43712i();

    /* renamed from: j */
    public abstract boolean mo43710j();

    /* renamed from: k */
    public abstract boolean mo43708k();

    /* renamed from: l */
    public int mo43706l() {
        return -100;
    }

    @NonNull
    /* renamed from: a */
    public static AppCompatDelegate m43793a(@NonNull Activity activity, @Nullable AppCompatCallback dVar) {
        return new AppCompatDelegateImpl(activity, dVar);
    }

    @NonNull
    /* renamed from: a */
    public static AppCompatDelegate m43792a(@NonNull Dialog dialog, @Nullable AppCompatCallback dVar) {
        return new AppCompatDelegateImpl(dialog, dVar);
    }

    @NonNull
    /* renamed from: a */
    public static AppCompatDelegate m43789a(@NonNull Context context, @NonNull Window window, @Nullable AppCompatCallback dVar) {
        return new AppCompatDelegateImpl(context, window, dVar);
    }

    @NonNull
    /* renamed from: a */
    public static AppCompatDelegate m43790a(@NonNull Context context, @NonNull Activity activity, @Nullable AppCompatCallback dVar) {
        return new AppCompatDelegateImpl(context, activity, dVar);
    }

    @NonNull
    @CallSuper
    /* renamed from: b */
    public Context mo43740b(@NonNull Context context) {
        m43791a(context);
        return context;
    }

    /* renamed from: g */
    public static void m43784g(int i) {
        switch (i) {
            case -1:
            case 0:
            case 1:
            case 2:
            case 3:
                if (f209m != i) {
                    f209m = i;
                    m43781o();
                    return;
                }
                return;
            default:
                Log.d(f198b, "setDefaultNightMode() called with an unknown mode");
                return;
        }
    }

    /* renamed from: m */
    public static int m43783m() {
        return f209m;
    }

    /* renamed from: b */
    public static void m43786b(boolean z) {
        VectorEnabledTintResources.m42662a(z);
    }

    /* renamed from: n */
    public static boolean m43782n() {
        return VectorEnabledTintResources.m42661b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m43788a(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f211o) {
            m43785c(appCompatDelegate);
            f210n.add(new WeakReference<>(appCompatDelegate));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m43787b(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f211o) {
            m43785c(appCompatDelegate);
        }
    }

    /* renamed from: c */
    private static void m43785c(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f211o) {
            Iterator<WeakReference<AppCompatDelegate>> it = f210n.iterator();
            while (it.hasNext()) {
                AppCompatDelegate appCompatDelegate2 = it.next().get();
                if (appCompatDelegate2 == appCompatDelegate || appCompatDelegate2 == null) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: o */
    private static void m43781o() {
        synchronized (f211o) {
            Iterator<WeakReference<AppCompatDelegate>> it = f210n.iterator();
            while (it.hasNext()) {
                AppCompatDelegate appCompatDelegate = it.next().get();
                if (appCompatDelegate != null) {
                    appCompatDelegate.mo43708k();
                }
            }
        }
    }
}
