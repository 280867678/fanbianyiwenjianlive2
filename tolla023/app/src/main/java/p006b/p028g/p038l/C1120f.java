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
public class C1120f {

    /* renamed from: a */
    private static boolean f5696a = false;

    /* renamed from: b */
    private static Method f5697b = null;

    /* renamed from: c */
    private static boolean f5698c = false;

    /* renamed from: d */
    private static Field f5699d;

    /* renamed from: b.g.l.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC1121a {
        /* renamed from: K */
        boolean mo22802K(KeyEvent keyEvent);
    }

    /* renamed from: a */
    private static boolean m22808a(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f5696a) {
            try {
                f5697b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f5696a = true;
        }
        Method method = f5697b;
        if (method != null) {
            try {
                return ((Boolean) method.invoke(actionBar, keyEvent)).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* renamed from: b */
    private static boolean m22807b(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m22808a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (C1158w.m22585i(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* renamed from: c */
    private static boolean m22806c(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener m22803f = m22803f(dialog);
        if (m22803f == null || !m22803f.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            Window window = dialog.getWindow();
            if (window.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
            View decorView = window.getDecorView();
            if (C1158w.m22585i(decorView, keyEvent)) {
                return true;
            }
            return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
        }
        return true;
    }

    /* renamed from: d */
    public static boolean m22805d(View view, KeyEvent keyEvent) {
        return C1158w.m22583j(view, keyEvent);
    }

    /* renamed from: e */
    public static boolean m22804e(AbstractC1121a abstractC1121a, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (abstractC1121a == null) {
            return false;
        }
        return Build.VERSION.SDK_INT >= 28 ? abstractC1121a.mo22802K(keyEvent) : callback instanceof Activity ? m22807b((Activity) callback, keyEvent) : callback instanceof Dialog ? m22806c((Dialog) callback, keyEvent) : (view != null && C1158w.m22585i(view, keyEvent)) || abstractC1121a.mo22802K(keyEvent);
    }

    /* renamed from: f */
    private static DialogInterface.OnKeyListener m22803f(Dialog dialog) {
        if (!f5698c) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f5699d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f5698c = true;
        }
        Field field = f5699d;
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
