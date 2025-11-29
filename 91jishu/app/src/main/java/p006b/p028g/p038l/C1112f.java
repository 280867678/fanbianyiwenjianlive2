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
public class C1112f {

    /* renamed from: a */
    private static boolean f5711a = false;

    /* renamed from: b */
    private static Method f5712b = null;

    /* renamed from: c */
    private static boolean f5713c = false;

    /* renamed from: d */
    private static Field f5714d;

    /* renamed from: b.g.l.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC1113a {
        /* renamed from: D */
        boolean mo21757D(KeyEvent keyEvent);
    }

    /* renamed from: a */
    private static boolean m21763a(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f5711a) {
            try {
                f5712b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f5711a = true;
        }
        Method method = f5712b;
        if (method != null) {
            try {
                return ((Boolean) method.invoke(actionBar, keyEvent)).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m21762b(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m21763a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (C1150w.m21540i(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* renamed from: c */
    private static boolean m21761c(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener m21758f = m21758f(dialog);
        if (m21758f == null || !m21758f.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            Window window = dialog.getWindow();
            if (window.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView = window.getDecorView();
            if (C1150w.m21540i(decorView, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m21760d(View view, KeyEvent keyEvent) {
        return C1150w.m21538j(view, keyEvent);
    }

    /* renamed from: e */
    public static boolean m21759e(AbstractC1113a abstractC1113a, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (abstractC1113a == null) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 28 ? abstractC1113a.mo21757D(keyEvent) : callback instanceof Activity ? m21762b((Activity) callback, keyEvent) : callback instanceof Dialog ? m21761c((Dialog) callback, keyEvent) : (view != null && C1150w.m21540i(view, keyEvent)) || abstractC1113a.mo21757D(keyEvent);
    }

    /* renamed from: f */
    private static DialogInterface.OnKeyListener m21758f(Dialog dialog) {
        if (!f5713c) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f5714d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f5713c = true;
        }
        Field field = f5714d;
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
