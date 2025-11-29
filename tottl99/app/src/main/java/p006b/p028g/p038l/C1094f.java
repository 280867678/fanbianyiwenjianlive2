package p006b.p028g.p038l;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: b.g.l.f */
/* loaded from: classes.dex */
public class C1094f {

    /* renamed from: a */
    private static boolean f5705a = false;

    /* renamed from: b */
    private static Method f5706b = null;

    /* renamed from: c */
    private static boolean f5707c = false;

    /* renamed from: d */
    private static Field f5708d;

    /* renamed from: b.g.l.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC1095a {
        /* renamed from: D */
        boolean mo382D(KeyEvent keyEvent);
    }

    /* renamed from: a */
    private static boolean m6080a(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f5705a) {
            try {
                f5706b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f5705a = true;
        }
        Method method = f5706b;
        if (method != null) {
            try {
                return ((Boolean) method.invoke(actionBar, keyEvent)).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m6081b(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m6080a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (C1132w.m6308i(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* renamed from: c */
    private static boolean m6082c(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener m6085f = m6085f(dialog);
        if (m6085f == null || !m6085f.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            Window window = dialog.getWindow();
            if (window.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView = window.getDecorView();
            if (C1132w.m6308i(decorView, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m6083d(View view, KeyEvent keyEvent) {
        return C1132w.m6310j(view, keyEvent);
    }

    /* renamed from: e */
    public static boolean m6084e(AbstractC1095a abstractC1095a, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (abstractC1095a == null) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 28 ? abstractC1095a.mo382D(keyEvent) : callback instanceof Activity ? m6081b((Activity) callback, keyEvent) : callback instanceof Dialog ? m6082c((Dialog) callback, keyEvent) : (view != null && C1132w.m6308i(view, keyEvent)) || abstractC1095a.mo382D(keyEvent);
    }

    /* renamed from: f */
    private static DialogInterface.OnKeyListener m6085f(Dialog dialog) {
        if (!f5707c) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f5708d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f5707c = true;
        }
        Field field = f5708d;
        if (field != null) {
            try {
                return (DialogInterface.OnKeyListener) field.get(dialog);
            } catch (IllegalAccessException unused2) {
                return null;
            }
        }
        return null;
    }
}
