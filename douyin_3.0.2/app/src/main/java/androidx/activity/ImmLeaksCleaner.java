package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.lang.reflect.Field;

@RequiresApi(19)
/* loaded from: classes.dex */
final class ImmLeaksCleaner implements LifecycleEventObserver {

    /* renamed from: a */
    private static final int f39a = 0;

    /* renamed from: b */
    private static final int f40b = 1;

    /* renamed from: c */
    private static final int f41c = 2;

    /* renamed from: d */
    private static int f42d;

    /* renamed from: e */
    private static Field f43e;

    /* renamed from: f */
    private static Field f44f;

    /* renamed from: g */
    private static Field f45g;

    /* renamed from: h */
    private Activity f46h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImmLeaksCleaner(Activity activity) {
        this.f46h = activity;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    /* renamed from: a */
    public void mo31869a(@NonNull LifecycleOwner kVar, @NonNull Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            if (f42d == 0) {
                m38918a();
            }
            if (f42d == 1) {
                InputMethodManager inputMethodManager = (InputMethodManager) this.f46h.getSystemService("input_method");
                try {
                    Object obj = f43e.get(inputMethodManager);
                    if (obj != null) {
                        synchronized (obj) {
                            try {
                                try {
                                    View view = (View) f44f.get(inputMethodManager);
                                    if (view != null) {
                                        if (!view.isAttachedToWindow()) {
                                            try {
                                                f45g.set(inputMethodManager, null);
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
    private static void m38918a() {
        try {
            f42d = 2;
            f44f = InputMethodManager.class.getDeclaredField("mServedView");
            f44f.setAccessible(true);
            f45g = InputMethodManager.class.getDeclaredField("mNextServedView");
            f45g.setAccessible(true);
            f43e = InputMethodManager.class.getDeclaredField("mH");
            f43e.setAccessible(true);
            f42d = 1;
        } catch (NoSuchFieldException unused) {
        }
    }
}
