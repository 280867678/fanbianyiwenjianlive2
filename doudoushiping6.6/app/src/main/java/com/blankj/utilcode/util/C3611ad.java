package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.support.annotation.AbstractC0208af;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import java.lang.reflect.Field;

/* renamed from: com.blankj.utilcode.util.ad */
/* loaded from: classes2.dex */
public final class C3611ad {

    /* renamed from: a */
    private static int f10855a;

    /* renamed from: com.blankj.utilcode.util.ad$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3614a {
        /* renamed from: a */
        void m59460a(int i);
    }

    private C3611ad() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m59480a() {
        InputMethodManager inputMethodManager = (InputMethodManager) Utils.m59791a().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(2, 1);
        }
    }

    /* renamed from: a */
    public static void m59477a(View view) {
        m59476a(view, 2);
    }

    /* renamed from: a */
    public static void m59476a(View view, int i) {
        InputMethodManager inputMethodManager = (InputMethodManager) Utils.m59791a().getSystemService("input_method");
        if (inputMethodManager != null) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            final Handler handler = new Handler();
            inputMethodManager.showSoftInput(view, i, new ResultReceiver(handler) { // from class: com.blankj.utilcode.util.KeyboardUtils$1
                @Override // android.os.ResultReceiver
                protected void onReceiveResult(int i2, Bundle bundle) {
                    if (i2 == 1 || i2 == 3) {
                        C3611ad.m59473b();
                    }
                }
            });
            inputMethodManager.toggleSoftInput(2, 1);
        }
    }

    /* renamed from: a */
    public static void m59479a(Activity activity) {
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(activity);
        }
        m59471b(currentFocus);
    }

    /* renamed from: b */
    public static void m59471b(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) Utils.m59791a().getSystemService("input_method");
        if (inputMethodManager != null) {
            IBinder windowToken = view.getWindowToken();
            final Handler handler = new Handler();
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0, new ResultReceiver(handler) { // from class: com.blankj.utilcode.util.KeyboardUtils$2
                @Override // android.os.ResultReceiver
                protected void onReceiveResult(int i, Bundle bundle) {
                    if (i == 0 || i == 2) {
                        C3611ad.m59473b();
                    }
                }
            });
        }
    }

    /* renamed from: b */
    public static void m59473b() {
        InputMethodManager inputMethodManager = (InputMethodManager) Utils.m59791a().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(2, 0);
        }
    }

    /* renamed from: b */
    public static boolean m59472b(@AbstractC0208af Activity activity) {
        if (activity != null) {
            return m59462e(activity.getWindow()) > 0;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static int m59462e(@AbstractC0208af Window window) {
        if (window != null) {
            View decorView = window.getDecorView();
            if (decorView == null) {
                return 0;
            }
            Rect rect = new Rect();
            decorView.getWindowVisibleDisplayFrame(rect);
            Log.d("KeyboardUtils", "getDecorViewInvisibleHeight: " + (decorView.getBottom() - rect.bottom));
            int abs = Math.abs(decorView.getBottom() - rect.bottom);
            if (abs > m59463e()) {
                return abs - f10855a;
            }
            f10855a = abs;
            return 0;
        }
        throw new NullPointerException("Argument 'window' of type Window (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m59478a(@AbstractC0208af Activity activity, @AbstractC0208af AbstractC3614a aVar) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (aVar != null) {
            m59474a(activity.getWindow(), aVar);
        } else {
            throw new NullPointerException("Argument 'listener' of type OnSoftInputChangedListener (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m59474a(@AbstractC0208af final Window window, @AbstractC0208af final AbstractC3614a aVar) {
        if (window == null) {
            throw new NullPointerException("Argument 'window' of type Window (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (aVar != null) {
            if ((window.getAttributes().flags & 512) != 0) {
                window.clearFlags(512);
            }
            final int[] iArr = {m59462e(window)};
            ((FrameLayout) window.findViewById(16908290)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.blankj.utilcode.util.ad.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    int e = C3611ad.m59462e(window);
                    if (iArr[0] != e) {
                        aVar.m59460a(e);
                        iArr[0] = e;
                    }
                }
            });
        } else {
            throw new NullPointerException("Argument 'listener' of type OnSoftInputChangedListener (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: c */
    public static void m59468c(@AbstractC0208af Activity activity) {
        if (activity != null) {
            m59475a(activity.getWindow());
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m59475a(@AbstractC0208af final Window window) {
        if (window != null) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(16908290);
            final View childAt = frameLayout.getChildAt(0);
            final int paddingBottom = childAt.getPaddingBottom();
            final int[] iArr = {m59461f(window)};
            frameLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.blankj.utilcode.util.ad.2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    int f = C3611ad.m59461f(window);
                    if (iArr[0] != f) {
                        View view = childAt;
                        view.setPadding(view.getPaddingLeft(), childAt.getPaddingTop(), childAt.getPaddingRight(), paddingBottom + C3611ad.m59462e(window));
                        iArr[0] = f;
                    }
                }
            });
            return;
        }
        throw new NullPointerException("Argument 'window' of type Window (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static int m59461f(Window window) {
        View findViewById = window.findViewById(16908290);
        if (findViewById == null) {
            return 0;
        }
        Rect rect = new Rect();
        findViewById.getWindowVisibleDisplayFrame(rect);
        Log.d("KeyboardUtils", "getContentViewInvisibleHeight: " + (findViewById.getBottom() - rect.bottom));
        int abs = Math.abs(findViewById.getBottom() - rect.bottom);
        if (abs <= m59466d() + m59463e()) {
            return 0;
        }
        return abs;
    }

    /* renamed from: d */
    public static void m59465d(@AbstractC0208af Activity activity) {
        if (activity != null) {
            m59470b(activity.getWindow());
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m59470b(@AbstractC0208af Window window) {
        if (window != null) {
            InputMethodManager inputMethodManager = (InputMethodManager) Utils.m59791a().getSystemService("input_method");
            if (inputMethodManager != null) {
                for (String str : new String[]{"mLastSrvView", "mCurRootView", "mServedView", "mNextServedView"}) {
                    try {
                        Field declaredField = InputMethodManager.class.getDeclaredField(str);
                        if (declaredField != null) {
                            if (!declaredField.isAccessible()) {
                                declaredField.setAccessible(true);
                            }
                            Object obj = declaredField.get(inputMethodManager);
                            if ((obj instanceof View) && ((View) obj).getRootView() == window.getDecorView().getRootView()) {
                                declaredField.set(inputMethodManager, null);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'window' of type Window (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    public static void m59469c() {
        Log.i("KeyboardUtils", "Please refer to the following code.");
    }

    /* renamed from: d */
    private static int m59466d() {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: e */
    private static int m59463e() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }
}
