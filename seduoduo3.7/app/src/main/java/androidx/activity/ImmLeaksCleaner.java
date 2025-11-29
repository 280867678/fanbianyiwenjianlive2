package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class ImmLeaksCleaner implements LifecycleEventObserver {

    /* renamed from: a */
    public static int f40a;

    /* renamed from: b */
    public static Field f41b;

    /* renamed from: c */
    public static Field f42c;

    /* renamed from: d */
    public static Field f43d;

    /* renamed from: e */
    public Activity f44e;

    public ImmLeaksCleaner(Activity activity) {
        this.f44e = activity;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    /* renamed from: a */
    public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            if (f40a == 0) {
                m42791a();
            }
            if (f40a == 1) {
                InputMethodManager inputMethodManager = (InputMethodManager) this.f44e.getSystemService("input_method");
                try {
                    Object obj = f41b.get(inputMethodManager);
                    if (obj != null) {
                        synchronized (obj) {
                            try {
                                try {
                                    View view = (View) f42c.get(inputMethodManager);
                                    if (view != null) {
                                        if (!view.isAttachedToWindow()) {
                                            try {
                                                f43d.set(inputMethodManager, null);
                                                inputMethodManager.isActive();
                                            } catch (IllegalAccessException unused) {
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            } catch (ClassCastException unused2) {
                            } catch (IllegalAccessException unused3) {
                            }
                        }
                    }
                } catch (IllegalAccessException unused4) {
                }
            }
        }
    }

    @MainThread
    /* renamed from: a */
    public static void m42791a() {
        try {
            f40a = 2;
            f42c = InputMethodManager.class.getDeclaredField("mServedView");
            f42c.setAccessible(true);
            f43d = InputMethodManager.class.getDeclaredField("mNextServedView");
            f43d.setAccessible(true);
            f41b = InputMethodManager.class.getDeclaredField("mH");
            f41b.setAccessible(true);
            f40a = 1;
        } catch (NoSuchFieldException unused) {
        }
    }
}
