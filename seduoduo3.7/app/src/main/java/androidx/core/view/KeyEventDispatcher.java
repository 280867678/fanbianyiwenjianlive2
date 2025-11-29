package androidx.core.view;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class KeyEventDispatcher {

    /* renamed from: a */
    public static boolean f3581a;

    /* renamed from: b */
    public static Method f3582b;

    /* renamed from: c */
    public static boolean f3583c;

    /* renamed from: d */
    public static Field f3584d;

    /* loaded from: classes.dex */
    public interface Component {
        boolean superDispatchKeyEvent(KeyEvent keyEvent);
    }

    /* renamed from: a */
    public static boolean m39728a(@NonNull View view, @NonNull KeyEvent keyEvent) {
        return ViewCompat.m39622b(view, keyEvent);
    }

    /* renamed from: a */
    public static boolean m39727a(@NonNull Component component, @Nullable View view, @Nullable Window.Callback callback, @NonNull KeyEvent keyEvent) {
        if (component == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return component.superDispatchKeyEvent(keyEvent);
        }
        if (callback instanceof Activity) {
            return m39731a((Activity) callback, keyEvent);
        }
        if (callback instanceof Dialog) {
            return m39729a((Dialog) callback, keyEvent);
        }
        return (view != null && ViewCompat.m39643a(view, keyEvent)) || component.superDispatchKeyEvent(keyEvent);
    }

    /* renamed from: a */
    public static boolean m39732a(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f3581a) {
            try {
                f3582b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f3581a = true;
        }
        Method method = f3582b;
        if (method != null) {
            try {
                return ((Boolean) method.invoke(actionBar, keyEvent)).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m39731a(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m39732a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (ViewCompat.m39643a(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* renamed from: a */
    public static DialogInterface.OnKeyListener m39730a(Dialog dialog) {
        if (!f3583c) {
            try {
                f3584d = Dialog.class.getDeclaredField("mOnKeyListener");
                f3584d.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f3583c = true;
        }
        Field field = f3584d;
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
    public static boolean m39729a(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener a = m39730a(dialog);
        if (a != null && a.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (ViewCompat.m39643a(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }
}
