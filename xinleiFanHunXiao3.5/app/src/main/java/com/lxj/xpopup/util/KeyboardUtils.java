package com.lxj.xpopup.util;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.eclipsesource.p029v8.Platform;
import com.lxj.xpopup.core.BasePopupView;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class KeyboardUtils {
    private static ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
    public static int sDecorViewInvisibleHeightPre;
    private static HashMap<View, OnSoftInputChangedListener> listenerMap = new HashMap<>();
    private static int sDecorViewDelta = 0;

    /* loaded from: classes7.dex */
    public interface OnSoftInputChangedListener {
        void onSoftInputChanged(int i);
    }

    private KeyboardUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getDecorViewInvisibleHeight(Window window) {
        View decorView = window.getDecorView();
        if (decorView == null) {
            return sDecorViewInvisibleHeightPre;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        int abs = Math.abs(decorView.getBottom() - rect.bottom);
        if (abs > getNavBarHeight()) {
            return abs - sDecorViewDelta;
        }
        sDecorViewDelta = abs;
        return 0;
    }

    public static void registerSoftInputChangedListener(final Window window, BasePopupView basePopupView, OnSoftInputChangedListener onSoftInputChangedListener) {
        if ((window.getAttributes().flags & 512) != 0) {
            window.clearFlags(512);
        }
        sDecorViewInvisibleHeightPre = getDecorViewInvisibleHeight(window);
        listenerMap.put(basePopupView, onSoftInputChangedListener);
        ((FrameLayout) window.findViewById(16908290)).getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.lxj.xpopup.util.KeyboardUtils.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int decorViewInvisibleHeight = KeyboardUtils.getDecorViewInvisibleHeight(window);
                if (KeyboardUtils.sDecorViewInvisibleHeightPre != decorViewInvisibleHeight) {
                    for (OnSoftInputChangedListener onSoftInputChangedListener2 : KeyboardUtils.listenerMap.values()) {
                        onSoftInputChangedListener2.onSoftInputChanged(decorViewInvisibleHeight);
                    }
                    KeyboardUtils.sDecorViewInvisibleHeightPre = decorViewInvisibleHeight;
                }
            }
        });
    }

    public static void removeLayoutChangeListener(View view, BasePopupView basePopupView) {
        View findViewById;
        onGlobalLayoutListener = null;
        if (view != null && (findViewById = view.findViewById(16908290)) != null) {
            findViewById.getViewTreeObserver().removeGlobalOnLayoutListener(onGlobalLayoutListener);
            listenerMap.remove(basePopupView);
        }
    }

    private static int getNavBarHeight() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", Platform.ANDROID);
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static void showSoftInput(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 2);
    }

    public static void hideSoftInput(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}
