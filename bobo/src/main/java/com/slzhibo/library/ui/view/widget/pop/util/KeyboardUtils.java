package com.slzhibo.library.ui.view.widget.pop.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupSDK;

public class KeyboardUtils {

    public interface OnKeyboardChangeListener {
        void onKeyboardChange(Rect rect, boolean z);
    }

    public static void open(View view) {
        if (view != null) {
            if (!view.hasFocus()) {
                view.requestFocus();
                view = view.findFocus();
            }
            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 1);
            }
        }
    }

    public static void open(Context context) {
        if (context != null) {
            ((InputMethodManager) context.getSystemService("input_method")).toggleSoftInput(0, 2);
        }
    }

    public static void open(final View view, long j) {
        if (view != null) {
            view.postDelayed(new Runnable() {
                /* class com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils.AnonymousClass1 */

                public void run() {
                    KeyboardUtils.open(view);
                }
            }, j);
        }
    }

    public static void close(Activity activity) {
        if (activity != null) {
            View rootView = activity.getWindow().getDecorView().getRootView();
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) rootView.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(rootView.getWindowToken(), 2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void close(View view) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isOpen() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) BasePopupSDK.getApplication().getSystemService("input_method");
            if (inputMethodManager != null) {
                return inputMethodManager.isActive();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isOpen(View view) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) BasePopupSDK.getApplication().getSystemService("input_method");
            if (inputMethodManager != null) {
                return inputMethodManager.isActive(view);
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static ViewTreeObserver.OnGlobalLayoutListener observerKeyboardWithView(final View view) {
        Activity activity;
        if (view == null || (activity = PopupUtils.getActivity(view.getContext())) == null) {
            return null;
        }
        return observerKeyboardChange(activity, new OnKeyboardChangeListener() {
            /* class com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils.AnonymousClass2 */
            private int[] location = {0, 0};

            @Override // com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils.OnKeyboardChangeListener
            public void onKeyboardChange(Rect rect, boolean z) {
                if (z) {
                    view.getLocationOnScreen(this.location);
                    int height = rect.top - (this.location[1] + view.getHeight());
                    View view = view;
                    view.setTranslationY(view.getTranslationY() + ((float) height));
                    return;
                }
                view.animate().translationY(0.0f).setDuration(300).setStartDelay(100).start();
            }
        });
    }

    public static ViewTreeObserver.OnGlobalLayoutListener observerKeyboardChange(Activity activity, final OnKeyboardChangeListener onKeyboardChangeListener) {
        if (activity == null || onKeyboardChangeListener == null) {
            return null;
        }
        final View decorView = activity.getWindow().getDecorView();
        AnonymousClass3 r0 = new ViewTreeObserver.OnGlobalLayoutListener() {
            /* class com.slzhibo.library.ui.view.widget.pop.util.KeyboardUtils.AnonymousClass3 */
            Rect keyboardRect = new Rect();
            int lastHeight;
            boolean lastVisible;
            Rect originalContentRect = new Rect();
            Rect rect = new Rect();

            public void onGlobalLayout() {
                View findViewById = decorView.findViewById(16908290);
                if (findViewById != null) {
                    if (this.originalContentRect.isEmpty()) {
                        ViewParent parent = findViewById.getParent();
                        while (parent.getParent() != decorView && (parent.getParent() instanceof View)) {
                            parent = parent.getParent();
                        }
                        View view = (View) parent;
                        this.originalContentRect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    }
                    decorView.getWindowVisibleDisplayFrame(this.rect);
                    this.keyboardRect.set(this.rect.left, this.rect.bottom, this.rect.right, this.originalContentRect.bottom);
                    boolean z = this.keyboardRect.height() > (this.originalContentRect.height() >> 2) && KeyboardUtils.isOpen();
                    if (z != this.lastVisible || this.keyboardRect.height() != this.lastHeight) {
                        this.lastVisible = z;
                        this.lastHeight = this.keyboardRect.height();
                        onKeyboardChangeListener.onKeyboardChange(this.keyboardRect, z);
                    }
                }
            }
        };
        PopupUiUtils.safeAddGlobalLayoutListener(decorView, r0);
        return r0;
    }
}
