package androidx.activity;

import a.n.d;
import a.n.e;
import a.n.g;
import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public final class ImmLeaksCleaner implements e {

    /* renamed from: b  reason: collision with root package name */
    public static int f1548b;

    /* renamed from: c  reason: collision with root package name */
    public static Field f1549c;

    /* renamed from: d  reason: collision with root package name */
    public static Field f1550d;

    /* renamed from: e  reason: collision with root package name */
    public static Field f1551e;

    /* renamed from: a  reason: collision with root package name */
    public Activity f1552a;

    public ImmLeaksCleaner(Activity activity) {
        this.f1552a = activity;
    }

    @Override // a.n.e
    public void d(g gVar, d.a aVar) {
        if (aVar == d.a.ON_DESTROY) {
            if (f1548b == 0) {
                try {
                    f1548b = 2;
                    Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                    f1550d = declaredField;
                    declaredField.setAccessible(true);
                    Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                    f1551e = declaredField2;
                    declaredField2.setAccessible(true);
                    Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                    f1549c = declaredField3;
                    declaredField3.setAccessible(true);
                    f1548b = 1;
                } catch (NoSuchFieldException unused) {
                }
            }
            if (f1548b == 1) {
                InputMethodManager inputMethodManager = (InputMethodManager) this.f1552a.getSystemService("input_method");
                try {
                    Object obj = f1549c.get(inputMethodManager);
                    if (obj != null) {
                        synchronized (obj) {
                            try {
                                try {
                                    View view = (View) f1550d.get(inputMethodManager);
                                    if (view != null) {
                                        if (!view.isAttachedToWindow()) {
                                            try {
                                                f1551e.set(inputMethodManager, null);
                                                inputMethodManager.isActive();
                                            } catch (IllegalAccessException unused2) {
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            } catch (ClassCastException unused3) {
                            } catch (IllegalAccessException unused4) {
                            }
                        }
                    }
                } catch (IllegalAccessException unused5) {
                }
            }
        }
    }
}
