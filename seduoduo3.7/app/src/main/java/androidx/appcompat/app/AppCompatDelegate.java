package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.CallSuper;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import androidx.collection.ArraySet;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class AppCompatDelegate {

    /* renamed from: a */
    public static int f238a = -100;

    /* renamed from: b */
    public static final ArraySet<WeakReference<AppCompatDelegate>> f239b = new ArraySet<>();

    /* renamed from: c */
    public static final Object f240c = new Object();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface NightMode {
    }

    @NonNull
    /* renamed from: a */
    public static AppCompatDelegate m42679a(@NonNull Activity activity, @Nullable AppCompatCallback appCompatCallback) {
        return new AppCompatDelegateImpl(activity, appCompatCallback);
    }

    /* renamed from: c */
    public static int m42673c() {
        return f238a;
    }

    /* renamed from: d */
    public static void m42671d(int i) {
        if (i != -1 && i != 0 && i != 1 && i != 2 && i != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (f238a != i) {
            f238a = i;
            m42675b();
        }
    }

    @Nullable
    /* renamed from: a */
    public abstract <T extends View> T mo42663a(@IdRes int i);

    @Nullable
    /* renamed from: a */
    public abstract ActionMode mo42641a(@NonNull ActionMode.Callback callback);

    @Deprecated
    /* renamed from: a */
    public void m42677a(Context context) {
    }

    /* renamed from: a */
    public abstract void mo42656a(Configuration configuration);

    /* renamed from: a */
    public abstract void mo42654a(Bundle bundle);

    /* renamed from: a */
    public abstract void mo42651a(View view);

    /* renamed from: a */
    public abstract void mo42650a(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: a */
    public abstract void mo42640a(@Nullable Toolbar toolbar);

    /* renamed from: a */
    public abstract void mo42638a(@Nullable CharSequence charSequence);

    /* renamed from: a */
    public abstract boolean mo42664a();

    @NonNull
    @CallSuper
    /* renamed from: b */
    public Context mo42633b(@NonNull Context context) {
        m42677a(context);
        return context;
    }

    /* renamed from: b */
    public abstract void mo42632b(Bundle bundle);

    /* renamed from: b */
    public abstract void mo42630b(View view, ViewGroup.LayoutParams layoutParams);

    /* renamed from: b */
    public abstract boolean mo42636b(int i);

    /* renamed from: c */
    public abstract void mo42624c(@LayoutRes int i);

    /* renamed from: c */
    public abstract void mo42621c(Bundle bundle);

    @Nullable
    /* renamed from: d */
    public abstract ActionBarDrawerToggle.Delegate mo42619d();

    /* renamed from: e */
    public int mo42616e() {
        return -100;
    }

    /* renamed from: e */
    public void mo42615e(@StyleRes int i) {
    }

    /* renamed from: f */
    public abstract MenuInflater mo42613f();

    @Nullable
    /* renamed from: g */
    public abstract ActionBar mo42611g();

    /* renamed from: h */
    public abstract void mo42609h();

    /* renamed from: i */
    public abstract void mo42607i();

    /* renamed from: j */
    public abstract void mo42605j();

    /* renamed from: k */
    public abstract void mo42603k();

    /* renamed from: l */
    public abstract void mo42601l();

    /* renamed from: m */
    public abstract void mo42600m();

    @NonNull
    /* renamed from: a */
    public static AppCompatDelegate m42678a(@NonNull Dialog dialog, @Nullable AppCompatCallback appCompatCallback) {
        return new AppCompatDelegateImpl(dialog, appCompatCallback);
    }

    /* renamed from: b */
    public static void m42674b(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f240c) {
            m42672c(appCompatDelegate);
        }
    }

    /* renamed from: c */
    public static void m42672c(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f240c) {
            Iterator<WeakReference<AppCompatDelegate>> it = f239b.iterator();
            while (it.hasNext()) {
                AppCompatDelegate appCompatDelegate2 = it.next().get();
                if (appCompatDelegate2 == appCompatDelegate || appCompatDelegate2 == null) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: a */
    public static void m42676a(@NonNull AppCompatDelegate appCompatDelegate) {
        synchronized (f240c) {
            m42672c(appCompatDelegate);
            f239b.add(new WeakReference<>(appCompatDelegate));
        }
    }

    /* renamed from: b */
    public static void m42675b() {
        synchronized (f240c) {
            Iterator<WeakReference<AppCompatDelegate>> it = f239b.iterator();
            while (it.hasNext()) {
                AppCompatDelegate appCompatDelegate = it.next().get();
                if (appCompatDelegate != null) {
                    appCompatDelegate.mo42664a();
                }
            }
        }
    }
}
