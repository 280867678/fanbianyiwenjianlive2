package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.AbstractC0618e;
import androidx.lifecycle.AbstractC0621f;
import androidx.lifecycle.AbstractC0623h;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
final class ImmLeaksCleaner implements AbstractC0621f {

    /* renamed from: a */
    private static int f94a;

    /* renamed from: b */
    private static Field f95b;

    /* renamed from: c */
    private static Field f96c;

    /* renamed from: d */
    private static Field f97d;

    /* renamed from: e */
    private Activity f98e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImmLeaksCleaner(Activity activity) {
        this.f98e = activity;
    }

    /* renamed from: h */
    private static void m26488h() {
        try {
            f94a = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            f96c = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            f97d = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            f95b = declaredField3;
            declaredField3.setAccessible(true);
            f94a = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.AbstractC0621f
    /* renamed from: c */
    public void mo22826c(AbstractC0623h abstractC0623h, AbstractC0618e.EnumC0619a enumC0619a) {
        if (enumC0619a != AbstractC0618e.EnumC0619a.ON_DESTROY) {
            return;
        }
        if (f94a == 0) {
            m26488h();
        }
        if (f94a != 1) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) this.f98e.getSystemService("input_method");
        try {
            Object obj = f95b.get(inputMethodManager);
            if (obj == null) {
                return;
            }
            synchronized (obj) {
                try {
                    try {
                        View view = (View) f96c.get(inputMethodManager);
                        if (view == null) {
                            return;
                        }
                        if (view.isAttachedToWindow()) {
                            return;
                        }
                        try {
                            f97d.set(inputMethodManager, null);
                            inputMethodManager.isActive();
                        } catch (IllegalAccessException unused) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (ClassCastException unused2) {
                } catch (IllegalAccessException unused3) {
                }
            }
        } catch (IllegalAccessException unused4) {
        }
    }
}
