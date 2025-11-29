package com.blankj.utilcode.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import java.lang.reflect.Field;

/* renamed from: com.blankj.utilcode.util.ad */
/* loaded from: classes.dex */
public final class KeyboardUtils {

    /* renamed from: a */
    private static int f10963a;

    /* renamed from: b */
    private static ViewTreeObserver.OnGlobalLayoutListener f10964b;

    /* renamed from: c */
    private static AbstractC1680a f10965c;

    /* renamed from: d */
    private static int f10966d;

    /* renamed from: e */
    private static int f10967e;

    /* compiled from: KeyboardUtils.java */
    /* renamed from: com.blankj.utilcode.util.ad$a */
    /* loaded from: classes.dex */
    public interface AbstractC1680a {
        /* renamed from: a */
        void m27107a(int i);
    }

    private KeyboardUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m27129a(Activity activity) {
        m27128a(activity, 2);
    }

    /* renamed from: a */
    public static void m27128a(Activity activity, int i) {
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(activity);
        }
        m27125a(currentFocus, i);
    }

    /* renamed from: a */
    public static void m27126a(View view) {
        m27125a(view, 2);
    }

    /* renamed from: a */
    public static void m27125a(View view, int i) {
        InputMethodManager inputMethodManager = (InputMethodManager) Utils.m27424a().getSystemService("input_method");
        if (inputMethodManager != null) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            final Handler handler = new Handler();
            inputMethodManager.showSoftInput(view, i, new ResultReceiver(handler) { // from class: com.blankj.utilcode.util.KeyboardUtils$1
                @Override // android.os.ResultReceiver
                protected void onReceiveResult(int i2, Bundle bundle) {
                    if (i2 == 1 || i2 == 3) {
                        KeyboardUtils.m27131a();
                    }
                }
            });
        }
    }

    /* renamed from: b */
    public static void m27122b(Activity activity) {
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(activity);
        }
        m27121b(currentFocus);
    }

    /* renamed from: b */
    public static void m27121b(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) Utils.m27424a().getSystemService("input_method");
        if (inputMethodManager != null) {
            IBinder windowToken = view.getWindowToken();
            final Handler handler = new Handler();
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0, new ResultReceiver(handler) { // from class: com.blankj.utilcode.util.KeyboardUtils$2
                @Override // android.os.ResultReceiver
                protected void onReceiveResult(int i, Bundle bundle) {
                    if (i == 0 || i == 2) {
                        KeyboardUtils.m27131a();
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public static void m27131a() {
        ((InputMethodManager) Utils.m27424a().getSystemService("input_method")).toggleSoftInput(2, 0);
    }

    /* renamed from: c */
    public static boolean m27119c(Activity activity) {
        return m27109i(activity) > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static int m27109i(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        if (decorView == null) {
            return f10963a;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        Log.d("KeyboardUtils", "getDecorViewInvisibleHeight: " + (decorView.getBottom() - rect.bottom));
        int abs = Math.abs(decorView.getBottom() - rect.bottom);
        if (abs > m27112g()) {
            return abs - f10967e;
        }
        f10967e = abs;
        return 0;
    }

    /* renamed from: a */
    public static void m27127a(final Activity activity, AbstractC1680a aVar) {
        if ((activity.getWindow().getAttributes().flags & 512) != 0) {
            activity.getWindow().clearFlags(512);
        }
        f10963a = m27109i(activity);
        f10965c = aVar;
        f10964b = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.blankj.utilcode.util.ad.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int i;
                if (KeyboardUtils.f10965c != null && KeyboardUtils.f10963a != (i = KeyboardUtils.m27109i(activity))) {
                    KeyboardUtils.f10965c.m27107a(i);
                    int unused = KeyboardUtils.f10963a = i;
                }
            }
        };
        ((FrameLayout) activity.findViewById(16908290)).getViewTreeObserver().addOnGlobalLayoutListener(f10964b);
    }

    @TargetApi(16)
    /* renamed from: d */
    public static void m27117d(Activity activity) {
        activity.findViewById(16908290).getViewTreeObserver().removeOnGlobalLayoutListener(f10964b);
        f10965c = null;
        f10964b = null;
    }

    /* renamed from: e */
    public static void m27115e(final Activity activity) {
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(16908290);
        final View childAt = frameLayout.getChildAt(0);
        final int paddingBottom = childAt.getPaddingBottom();
        f10966d = m27108j(activity);
        frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.blankj.utilcode.util.ad.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int j = KeyboardUtils.m27108j(activity);
                if (KeyboardUtils.f10966d != j) {
                    View view = childAt;
                    view.setPadding(view.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), paddingBottom + KeyboardUtils.m27109i(activity));
                    int unused = KeyboardUtils.f10966d = j;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public static int m27108j(Activity activity) {
        View findViewById = activity.findViewById(16908290);
        if (findViewById == null) {
            return f10966d;
        }
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        Log.d("KeyboardUtils", "getContentViewInvisibleHeight: " + (findViewById.getBottom() - rect.bottom));
        int abs = Math.abs(findViewById.getBottom() - rect.bottom);
        if (abs <= m27114f() + m27112g()) {
            return 0;
        }
        return abs;
    }

    /* renamed from: f */
    public static void m27113f(Activity activity) {
        InputMethodManager inputMethodManager;
        if (!(activity == null || (inputMethodManager = (InputMethodManager) Utils.m27424a().getSystemService("input_method")) == null)) {
            for (String str : new String[]{"mLastSrvView", "mCurRootView", "mServedView", "mNextServedView"}) {
                try {
                    Field declaredField = InputMethodManager.class.getDeclaredField(str);
                    if (declaredField != null) {
                        if (!declaredField.isAccessible()) {
                            declaredField.setAccessible(true);
                        }
                        Object obj = declaredField.get(inputMethodManager);
                        if ((obj instanceof View) && ((View) obj).getRootView() == activity.getWindow().getDecorView().getRootView()) {
                            declaredField.set(inputMethodManager, null);
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* renamed from: b */
    public static void m27124b() {
        Log.i("KeyboardUtils", "Please refer to the following code.");
    }

    /* renamed from: f */
    private static int m27114f() {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: g */
    private static int m27112g() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }
}
