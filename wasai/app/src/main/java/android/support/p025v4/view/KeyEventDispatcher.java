package android.support.p025v4.view;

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

/* renamed from: android.support.v4.view.e */
/* loaded from: classes.dex */
public class KeyEventDispatcher {

    /* renamed from: a */
    private static boolean f2433a = false;

    /* renamed from: b */
    private static Method f2434b = null;

    /* renamed from: c */
    private static boolean f2435c = false;

    /* renamed from: d */
    private static Field f2436d;

    /* compiled from: KeyEventDispatcher.java */
    /* renamed from: android.support.v4.view.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC0485a {
        boolean superDispatchKeyEvent(KeyEvent keyEvent);
    }

    /* renamed from: a */
    public static boolean m23746a(View view, KeyEvent keyEvent) {
        return ViewCompat.m23687a(view, keyEvent);
    }

    /* renamed from: a */
    public static boolean m23747a(AbstractC0485a aVar, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (aVar == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return aVar.superDispatchKeyEvent(keyEvent);
        }
        if (callback instanceof Activity) {
            return m23750a((Activity) callback, keyEvent);
        }
        if (callback instanceof Dialog) {
            return m23748a((Dialog) callback, keyEvent);
        }
        return (view != null && ViewCompat.m23679b(view, keyEvent)) || aVar.superDispatchKeyEvent(keyEvent);
    }

    /* renamed from: a */
    private static boolean m23751a(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f2433a) {
            try {
                f2434b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f2433a = true;
        }
        Method method = f2434b;
        if (method != null) {
            try {
                return ((Boolean) method.invoke(actionBar, keyEvent)).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m23750a(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m23751a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (ViewCompat.m23679b(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* renamed from: a */
    private static DialogInterface.OnKeyListener m23749a(Dialog dialog) {
        if (!f2435c) {
            try {
                f2436d = Dialog.class.getDeclaredField("mOnKeyListener");
                f2436d.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f2435c = true;
        }
        Field field = f2436d;
        if (field == null) {
            return null;
        }
        try {
            return (DialogInterface.OnKeyListener) field.get(dialog);
        } catch (IllegalAccessException unused2) {
            return null;
        }
    }

    /* renamed from: a */
    private static boolean m23748a(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener a = m23749a(dialog);
        if (a != null && a.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (ViewCompat.m23679b(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }
}
