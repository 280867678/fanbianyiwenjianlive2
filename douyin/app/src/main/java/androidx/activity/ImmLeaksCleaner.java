package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import androidx.lifecycle.i;
import java.lang.reflect.Field;

@RequiresApi(19)
/* loaded from: classes.dex */
final class ImmLeaksCleaner implements g {
    private static final int p0 = 0;
    private static final int q0 = 1;
    private static final int r0 = 2;
    private static int s0;
    private static Field t0;
    private static Field u0;
    private static Field v0;
    private Activity o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImmLeaksCleaner(Activity activity) {
        this.o0 = activity;
    }

    @MainThread
    private static void a() {
        try {
            s0 = 2;
            u0 = InputMethodManager.class.getDeclaredField("mServedView");
            u0.setAccessible(true);
            v0 = InputMethodManager.class.getDeclaredField("mNextServedView");
            v0.setAccessible(true);
            t0 = InputMethodManager.class.getDeclaredField("mH");
            t0.setAccessible(true);
            s0 = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.g
    public void onStateChanged(@NonNull i iVar, @NonNull Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            if (s0 == 0) {
                a();
            }
            if (s0 == 1) {
                InputMethodManager inputMethodManager = (InputMethodManager) this.o0.getSystemService("input_method");
                try {
                    Object obj = t0.get(inputMethodManager);
                    if (obj != null) {
                        synchronized (obj) {
                            try {
                                try {
                                    View view = (View) u0.get(inputMethodManager);
                                    if (view != null) {
                                        if (!view.isAttachedToWindow()) {
                                            try {
                                                v0.set(inputMethodManager, null);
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
}
