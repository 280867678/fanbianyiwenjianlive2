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
import androidx.annotation.RestrictTo;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.core.view.j */
/* loaded from: classes.dex */
public class KeyEventDispatcher {

    /* renamed from: a */
    private static boolean f5521a;

    /* renamed from: b */
    private static Method f5522b;

    /* renamed from: c */
    private static boolean f5523c;

    /* renamed from: d */
    private static Field f5524d;

    /* compiled from: KeyEventDispatcher.java */
    /* renamed from: androidx.core.view.j$a */
    /* loaded from: classes.dex */
    public interface AbstractC0640a {
        boolean superDispatchKeyEvent(KeyEvent keyEvent);
    }

    private KeyEventDispatcher() {
    }

    /* renamed from: a */
    public static boolean m38398a(@NonNull View view, @NonNull KeyEvent keyEvent) {
        return ViewCompat.m39066a(view, keyEvent);
    }

    /* renamed from: a */
    public static boolean m38397a(@NonNull AbstractC0640a aVar, @Nullable View view, @Nullable Window.Callback callback, @NonNull KeyEvent keyEvent) {
        if (aVar == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return aVar.superDispatchKeyEvent(keyEvent);
        }
        if (callback instanceof Activity) {
            return m38401a((Activity) callback, keyEvent);
        }
        if (callback instanceof Dialog) {
            return m38399a((Dialog) callback, keyEvent);
        }
        return (view != null && ViewCompat.m39009b(view, keyEvent)) || aVar.superDispatchKeyEvent(keyEvent);
    }

    /* renamed from: a */
    private static boolean m38402a(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f5521a) {
            try {
                f5522b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f5521a = true;
        }
        Method method = f5522b;
        if (method != null) {
            try {
                return ((Boolean) method.invoke(actionBar, keyEvent)).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m38401a(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m38402a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (ViewCompat.m39009b(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* renamed from: a */
    private static DialogInterface.OnKeyListener m38400a(Dialog dialog) {
        if (!f5523c) {
            try {
                f5524d = Dialog.class.getDeclaredField("mOnKeyListener");
                f5524d.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f5523c = true;
        }
        Field field = f5524d;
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
    private static boolean m38399a(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener a = m38400a(dialog);
        if (a != null && a.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (ViewCompat.m39009b(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }
}
