package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;
import tencent.p052b1.Lifecycle;
import tencent.p052b1.LifecycleEventObserver;
import tencent.p052b1.LifecycleOwner;

/* loaded from: classes.dex */
public final class ImmLeaksCleaner implements LifecycleEventObserver {

    /* renamed from: b */
    public static int f48b;

    /* renamed from: c */
    public static Field f49c;

    /* renamed from: d */
    public static Field f50d;

    /* renamed from: e */
    public static Field f51e;

    /* renamed from: a */
    public Activity f52a;

    @Override // tencent.p052b1.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner gVar, Lifecycle.EnumC0983a aVar) {
        if (aVar == Lifecycle.EnumC0983a.ON_DESTROY) {
            if (f48b == 0) {
                try {
                    f48b = 2;
                    Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                    f50d = declaredField;
                    declaredField.setAccessible(true);
                    Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                    f51e = declaredField2;
                    declaredField2.setAccessible(true);
                    Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                    f49c = declaredField3;
                    declaredField3.setAccessible(true);
                    f48b = 1;
                } catch (NoSuchFieldException unused) {
                }
            }
            if (f48b == 1) {
                InputMethodManager inputMethodManager = (InputMethodManager) this.f52a.getSystemService("input_method");
                try {
                    Object obj = f49c.get(inputMethodManager);
                    if (obj != null) {
                        synchronized (obj) {
                            try {
                                try {
                                    View view = (View) f50d.get(inputMethodManager);
                                    if (view != null) {
                                        if (!view.isAttachedToWindow()) {
                                            try {
                                                f51e.set(inputMethodManager, null);
                                                inputMethodManager.isActive();
                                            } catch (IllegalAccessException unused2) {
                                            }
                                        }
                                    }
                                } catch (ClassCastException unused3) {
                                } catch (IllegalAccessException unused4) {
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (IllegalAccessException unused5) {
                }
            }
        }
    }
}
