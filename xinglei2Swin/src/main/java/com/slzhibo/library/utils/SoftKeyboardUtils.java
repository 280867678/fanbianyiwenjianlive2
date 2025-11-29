package com.slzhibo.library.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsListView;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

public class SoftKeyboardUtils {
    public static void init(Activity activity) {
        SoftKeyboardUtils softKeyboardUtils = new SoftKeyboardUtils(activity, null);
    }

    public static void init(Activity activity, ViewGroup viewGroup) {
        SoftKeyboardUtils softKeyboardUtils = new SoftKeyboardUtils(activity, viewGroup);
    }

    public static void hideSoftKeyboard(Activity activity) {
        if (activity != null) {
            View currentFocus = activity.getCurrentFocus();
            if (currentFocus != null) {
                ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
            }
        }
    }

    public static void hideSoftKeyboard(View view) {
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 2);
        }
    }

    public static void showSoftKeyboard(View view) {
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
        }
    }

    public static void hideDialogSoftKeyboard(Dialog dialog) {
        if (dialog != null) {
            View currentFocus = dialog.getCurrentFocus();
            if (currentFocus != null) {
                ((InputMethodManager) dialog.getContext().getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
            }
        }
    }

    private SoftKeyboardUtils(final Activity activity, ViewGroup viewGroup) {
        if (viewGroup == null) {
            viewGroup = (ViewGroup) activity.findViewById(16908290);
        }
        getScrollView(viewGroup, activity);
        viewGroup.setOnTouchListener(new OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                SoftKeyboardUtils.this.dispatchTouchEvent(activity, motionEvent);
                return null;
            }
        });
    }

    private void getScrollView(ViewGroup viewGroup, final Activity activity) {
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt instanceof ScrollView) {
                    ((ScrollView) childAt).setOnTouchListener(new OnTouchListener() {
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            SoftKeyboardUtils.this.dispatchTouchEvent(activity, motionEvent);
                            return null;
                        }
                    });
                } else if (childAt instanceof AbsListView) {
                    ((AbsListView) childAt).setOnTouchListener(new OnTouchListener() {
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            SoftKeyboardUtils.this.dispatchTouchEvent(activity, motionEvent);
                            return null;
                        }
                    });
                } else if (childAt instanceof RecyclerView) {
                    ((RecyclerView) childAt).setOnTouchListener(new OnTouchListener() {
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            SoftKeyboardUtils.this.dispatchTouchEvent(activity, motionEvent);
                            return null;
                        }
                    });
                } else if (childAt instanceof ViewGroup) {
                    getScrollView((ViewGroup) childAt, activity);
                }
                if (childAt.isClickable() && (childAt instanceof TextView) && !(childAt instanceof EditText)) {
                    childAt.setOnTouchListener(new OnTouchListener() {
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            SoftKeyboardUtils.this.dispatchTouchEvent(activity, motionEvent);
                            return null;
                        }
                    });
                }
            }
        }
    }

    public boolean dispatchTouchEvent(Activity activity, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            View currentFocus = activity.getCurrentFocus();
            if (!(currentFocus == null || isShouldHideInput(currentFocus, motionEvent) == null)) {
                hideSoftInput(activity, currentFocus.getWindowToken());
            }
        }
        return null;
    }

    private boolean isShouldHideInput(View view, MotionEvent motionEvent) {
        if (!(view instanceof EditText)) {
            return true;
        }
        Rect rect = new Rect();
        view.getHitRect(rect);
        return rect.contains((int) motionEvent.getX(), (int) motionEvent.getY()) ^ 1;
    }

    private void hideSoftInput(Activity activity, IBinder iBinder) {
        if (iBinder != null) {
            ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(iBinder, 2);
        }
    }

    public static int getVirtualBarHeight(Context context) {
        context = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            Class.forName("android.view.Display").getMethod("getRealMetrics", new Class[]{DisplayMetrics.class}).invoke(context, new Object[]{displayMetrics});
            return displayMetrics.heightPixels - context.getHeight();
        } catch (Context context2) {
            context2.printStackTrace();
            return 0;
        }
    }
}
