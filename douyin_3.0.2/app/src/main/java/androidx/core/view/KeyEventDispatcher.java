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
/* renamed from: androidx.core.view.i */
/* loaded from: classes.dex */
public class KeyEventDispatcher {

    /* renamed from: a */
    private static boolean f4093a;

    /* renamed from: b */
    private static Method f4094b;

    /* renamed from: c */
    private static boolean f4095c;

    /* renamed from: d */
    private static Field f4096d;

    /* compiled from: KeyEventDispatcher.java */
    /* renamed from: androidx.core.view.i$a */
    /* loaded from: classes.dex */
    public interface AbstractC0506a {
        boolean superDispatchKeyEvent(KeyEvent keyEvent);
    }

    private KeyEventDispatcher() {
    }

    /* renamed from: a */
    public static boolean m34694a(@NonNull View view, @NonNull KeyEvent keyEvent) {
        return ViewCompat.m35299a(view, keyEvent);
    }

    /* renamed from: a */
    public static boolean m34693a(@NonNull AbstractC0506a aVar, @Nullable View view, @Nullable Window.Callback callback, @NonNull KeyEvent keyEvent) {
        if (aVar == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return aVar.superDispatchKeyEvent(keyEvent);
        }
        if (callback instanceof Activity) {
            return m34697a((Activity) callback, keyEvent);
        }
        if (callback instanceof Dialog) {
            return m34695a((Dialog) callback, keyEvent);
        }
        return (view != null && ViewCompat.m35247b(view, keyEvent)) || aVar.superDispatchKeyEvent(keyEvent);
    }

    /* renamed from: a */
    private static boolean m34698a(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f4093a) {
            try {
                f4094b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f4093a = true;
        }
        Method method = f4094b;
        if (method != null) {
            try {
                return ((Boolean) method.invoke(actionBar, keyEvent)).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m34697a(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m34698a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (ViewCompat.m35247b(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* renamed from: a */
    private static DialogInterface.OnKeyListener m34696a(Dialog dialog) {
        if (!f4095c) {
            try {
                f4096d = Dialog.class.getDeclaredField("mOnKeyListener");
                f4096d.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f4095c = true;
        }
        Field field = f4096d;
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
    private static boolean m34695a(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener a = m34696a(dialog);
        if (a != null && a.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (ViewCompat.m35247b(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }
}
