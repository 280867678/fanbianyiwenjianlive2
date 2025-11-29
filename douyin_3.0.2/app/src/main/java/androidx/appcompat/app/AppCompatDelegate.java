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
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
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
    static final String f197a = "AppCompatDelegate";

    /* renamed from: b */
    public static final int f198b = -1;
    @Deprecated

    /* renamed from: c */
    public static final int f199c = 0;
    @Deprecated

    /* renamed from: d */
    public static final int f200d = 0;

    /* renamed from: e */
    public static final int f201e = 1;

    /* renamed from: f */
    public static final int f202f = 2;

    /* renamed from: g */
    public static final int f203g = 3;

    /* renamed from: h */
    public static final int f204h = -100;

    /* renamed from: i */
    public static final int f205i = 108;

    /* renamed from: j */
    public static final int f206j = 109;

    /* renamed from: k */
    public static final int f207k = 10;

    /* renamed from: l */
    private static int f208l = -100;

    /* renamed from: m */
    private static final ArraySet<WeakReference<AppCompatDelegate>> f209m = new ArraySet<>();

    /* renamed from: n */
    private static final Object f210n = new Object();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* loaded from: classes.dex */
    public @interface NightMode {
    }

    /* renamed from: a */
    public abstract View mo38827a(@Nullable View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet);

    @Nullable
    /* renamed from: a */
    public abstract ActionBar mo38839a();

    @Nullable
    /* renamed from: a */
    public abstract ActionMode mo38819a(@NonNull ActionMode.AbstractC0137a aVar);

    /* renamed from: a */
    public void mo38838a(@StyleRes int i) {
    }

    /* renamed from: a */
    public void mo38834a(Context context) {
    }

    /* renamed from: a */
    public abstract void mo38833a(Configuration configuration);

    /* renamed from: a */
    public abstract void mo38832a(Bundle bundle);

    /* renamed from: a */
    public abstract void mo38829a(View view);

    /* renamed from: a */
    public abstract void mo38828a(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: a */
    public abstract void mo38817a(@Nullable Toolbar toolbar);

    /* renamed from: a */
    public abstract void mo38816a(@Nullable CharSequence charSequence);

    /* renamed from: a */
    public abstract void mo38815a(boolean z);

    /* renamed from: b */
    public abstract MenuInflater mo38814b();

    @Nullable
    /* renamed from: b */
    public abstract <T extends View> T mo38813b(@IdRes int i);

    /* renamed from: b */
    public abstract void mo38810b(Bundle bundle);

    /* renamed from: b */
    public abstract void mo38809b(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: c */
    public abstract void mo38804c();

    /* renamed from: c */
    public abstract void mo38803c(@LayoutRes int i);

    /* renamed from: c */
    public abstract void mo38800c(Bundle bundle);

    /* renamed from: d */
    public abstract void mo38797d();

    /* renamed from: d */
    public abstract boolean mo38796d(int i);

    /* renamed from: e */
    public abstract void mo38794e();

    /* renamed from: e */
    public abstract boolean mo38793e(int i);

    /* renamed from: f */
    public abstract void mo38791f();

    /* renamed from: f */
    public abstract void mo38790f(int i);

    /* renamed from: g */
    public abstract void mo38789g();

    @Nullable
    /* renamed from: h */
    public abstract ActionBarDrawerToggle.AbstractC0104a mo38788h();

    /* renamed from: i */
    public abstract void mo38786i();

    /* renamed from: j */
    public abstract boolean mo38784j();

    /* renamed from: k */
    public abstract boolean mo38782k();

    /* renamed from: l */
    public int mo38780l() {
        return -100;
    }

    @NonNull
    /* renamed from: a */
    public static AppCompatDelegate m38860a(@NonNull Activity activity, @Nullable AppCompatCallback dVar) {
        return new AppCompatDelegateImpl(activity, dVar);
    }

    @NonNull
    /* renamed from: a */
    public static AppCompatDelegate m38859a(@NonNull Dialog dialog, @Nullable AppCompatCallback dVar) {
        return new AppCompatDelegateImpl(dialog, dVar);
    }

    @NonNull
    /* renamed from: a */
    public static AppCompatDelegate m38857a(@NonNull Context context, @NonNull Window window, @Nullable AppCompatCallback dVar) {
        return new AppCompatDelegateImpl(context, window, dVar);
    }

    @NonNull
    /* renamed from: a */
    public static AppCompatDelegate m38858a(@NonNull Context context, @NonNull Activity activity, @Nullable AppCompatCallback dVar) {
        return new AppCompatDelegateImpl(context, activity, dVar);
    }

    /* renamed from: g */
    public static void m38852g(int i) {
        switch (i) {
            case -1:
            case 0:
            case 1:
            case 2:
            case 3:
                if (f208l != i) {
                    f208l = i;
                    m38849o();
                    return;
                }
                return;
            default:
                Log.d(f197a, "setDefaultNightMode() called with an unknown mode");
                return;
        }
    }

    /* renamed from: m */
    public static int m38851m() {
        return f208l;
    }

    /* renamed from: b */
    public static void m38854b(boolean z) {
        VectorEnabledTintResources.m37742a(z);
    }

    /* renamed from: n */
    public static boolean m38850n() {
        return VectorEnabledTintResources.m37741b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m38856a(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f210n) {
            m38853c(appCompatDelegate);
            f209m.add(new WeakReference<>(appCompatDelegate));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m38855b(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f210n) {
            m38853c(appCompatDelegate);
        }
    }

    /* renamed from: c */
    private static void m38853c(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f210n) {
            Iterator<WeakReference<AppCompatDelegate>> it = f209m.iterator();
            while (it.hasNext()) {
                AppCompatDelegate appCompatDelegate2 = it.next().get();
                if (appCompatDelegate2 == appCompatDelegate || appCompatDelegate2 == null) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: o */
    private static void m38849o() {
        synchronized (f210n) {
            Iterator<WeakReference<AppCompatDelegate>> it = f209m.iterator();
            while (it.hasNext()) {
                AppCompatDelegate appCompatDelegate = it.next().get();
                if (appCompatDelegate != null) {
                    appCompatDelegate.mo38782k();
                }
            }
        }
    }
}
