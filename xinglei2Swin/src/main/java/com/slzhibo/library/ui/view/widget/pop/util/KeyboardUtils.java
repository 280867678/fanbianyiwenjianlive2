package com.slzhibo.library.ui.view.widget.pop.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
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
                public void run() {
                    KeyboardUtils.open(view);
                }
            }, j);
        }
    }

    public static void close(Activity activity) {
        if (activity != null) {
            activity = activity.getWindow().getDecorView().getRootView();
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) activity.getContext().getSystemService("input_method");
                if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(activity.getWindowToken(), 2);
                }
            } catch (Activity activity2) {
                activity2.printStackTrace();
            }
        }
    }

    public static void close(View view) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        } catch (View view2) {
            view2.printStackTrace();
        }
    }

    public static boolean isOpen() {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) BasePopupSDK.getApplication().getSystemService("input_method");
            if (inputMethodManager != null) {
                return inputMethodManager.isActive();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean isOpen(View view) {
        try {
            InputMethodManager inputMethodManager = (InputMethodManager) BasePopupSDK.getApplication().getSystemService("input_method");
            if (inputMethodManager != null) {
                return inputMethodManager.isActive(view);
            }
        } catch (View view2) {
            view2.printStackTrace();
        }
        return null;
    }

    public static OnGlobalLayoutListener observerKeyboardWithView(final View view) {
        if (view == null) {
            return null;
        }
        Activity activity = PopupUtils.getActivity(view.getContext());
        if (activity == null) {
            return null;
        }
        return observerKeyboardChange(activity, new OnKeyboardChangeListener() {
            private int[] location = new int[]{0, 0};

            public void onKeyboardChange(Rect rect, boolean z) {
                if (z) {
                    view.getLocationOnScreen(this.location);
                    rect = rect.top - (this.location[1] + view.getHeight());
                    z = view;
                    z.setTranslationY(z.getTranslationY() + ((float) rect));
                    return;
                }
                view.animate().translationY(false).setDuration(300).setStartDelay(100).start();
            }
        });
    }

    public static OnGlobalLayoutListener observerKeyboardChange(Activity activity, final OnKeyboardChangeListener onKeyboardChangeListener) {
        if (activity != null) {
            if (onKeyboardChangeListener != null) {
                activity = activity.getWindow().getDecorView();
                OnGlobalLayoutListener anonymousClass3 = new OnGlobalLayoutListener() {
                    Rect keyboardRect = new Rect();
                    int lastHeight;
                    boolean lastVisible;
                    Rect originalContentRect = new Rect();
                    Rect rect = new Rect();

                    public void onGlobalLayout() {
                        View findViewById = activity.findViewById(16908290);
                        if (findViewById != null) {
                            if (this.originalContentRect.isEmpty()) {
                                ViewParent parent = findViewById.getParent();
                                while (parent.getParent() != activity) {
                                    if (!(parent.getParent() instanceof View)) {
                                        break;
                                    }
                                    parent = parent.getParent();
                                }
                                findViewById = (View) parent;
                                this.originalContentRect.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
                            }
                            activity.getWindowVisibleDisplayFrame(this.rect);
                            Rect rect = this.keyboardRect;
                            Rect rect2 = this.rect;
                            rect.set(rect2.left, rect2.bottom, rect2.right, this.originalContentRect.bottom);
                            boolean z = this.keyboardRect.height() > (this.originalContentRect.height() >> 2) && KeyboardUtils.isOpen();
                            if (z != this.lastVisible || this.keyboardRect.height() != this.lastHeight) {
                                this.lastVisible = z;
                                this.lastHeight = this.keyboardRect.height();
                                onKeyboardChangeListener.onKeyboardChange(this.keyboardRect, z);
                            }
                        }
                    }
                };
                PopupUiUtils.safeAddGlobalLayoutListener(activity, anonymousClass3);
                return anonymousClass3;
            }
        }
        return null;
    }
}
