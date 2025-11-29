package com.slzhibo.library.ui.view.widget.pop.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import androidx.annotation.NonNull;
import com.eclipsesource.v8.Platform;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupSDK;
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import java.util.HashMap;
import java.util.Map;

public class PopupUiUtils {
    private static final Map<String, Void> NAVIGATION_BAR_NAMES = new HashMap();
    public static final String POPUP_BACKGROUNDVIEW = "android.widget.PopupWindow$PopupBackgroundView";
    public static final String POPUP_DECORVIEW = "android.widget.PopupWindow$PopupDecorView";
    public static final String POPUP_VIEWCONTAINER = "android.widget.PopupWindow$PopupViewContainer";
    private static int statusBarHeight;

    static {
        NAVIGATION_BAR_NAMES.put("navigationbarbackground", null);
        NAVIGATION_BAR_NAMES.put("immersion_navigation_bar_view", null);
    }

    public static void appendNavigationBarID(String str) {
        NAVIGATION_BAR_NAMES.put(str, null);
    }

    public static boolean isStatusBarVisible(Context context) {
        context = PopupUtils.getActivity(context);
        boolean z = true;
        if (context == null) {
            return true;
        }
        try {
            if ((context.getWindow().getAttributes().flags & 1024) != null) {
                z = false;
            }
            return z;
        } catch (Context context2) {
            PopupLog.e(context2);
            return true;
        }
    }

    public static boolean isPopupDecorView(View view) {
        return (view == null || TextUtils.equals(view.getClass().getName(), POPUP_DECORVIEW) == null) ? null : true;
    }

    public static boolean isPopupViewContainer(View view) {
        return (view == null || TextUtils.equals(view.getClass().getName(), POPUP_VIEWCONTAINER) == null) ? null : true;
    }

    public static boolean isPopupBackgroundView(View view) {
        return (view == null || TextUtils.equals(view.getClass().getName(), POPUP_BACKGROUNDVIEW) == null) ? null : true;
    }

    public static void requestFocus(View view) {
        if (view != null) {
            if (view.isInTouchMode()) {
                view.requestFocusFromTouch();
            } else {
                view.requestFocus();
            }
        }
    }

    @android.annotation.SuppressLint({"NewApi"})
    @androidx.annotation.NonNull
    public static void getNavigationBarBounds(android.graphics.Rect r6, android.content.Context r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = com.slzhibo.library.ui.view.widget.pop.util.PopupUtils.getActivity(r7);
        r0 = com.slzhibo.library.ui.view.widget.pop.util.PopupUtils.isActivityAlive(r7);
        if (r0 != 0) goto L_0x000b;
    L_0x000a:
        return;
    L_0x000b:
        r0 = r7.getWindow();
        r0 = r0.getDecorView();
        r0 = (android.view.ViewGroup) r0;
        r1 = r0.getChildCount();
        r1 = r1 + -1;
    L_0x001b:
        if (r1 < 0) goto L_0x005e;
    L_0x001d:
        r2 = r0.getChildAt(r1);
        r3 = r2.getId();
        r4 = -1;
        if (r3 == r4) goto L_0x005b;
    L_0x0028:
        r3 = r2.isShown();
        if (r3 != 0) goto L_0x002f;
    L_0x002e:
        goto L_0x005b;
    L_0x002f:
        r3 = r7.getResources();	 Catch:{ Exception -> 0x005b }
        r4 = r2.getId();	 Catch:{ Exception -> 0x005b }
        r3 = r3.getResourceEntryName(r4);	 Catch:{ Exception -> 0x005b }
        r4 = NAVIGATION_BAR_NAMES;	 Catch:{ Exception -> 0x005b }
        r3 = r3.toLowerCase();	 Catch:{ Exception -> 0x005b }
        r3 = r4.containsKey(r3);	 Catch:{ Exception -> 0x005b }
        if (r3 == 0) goto L_0x005b;	 Catch:{ Exception -> 0x005b }
    L_0x0047:
        r3 = r2.getLeft();	 Catch:{ Exception -> 0x005b }
        r4 = r2.getTop();	 Catch:{ Exception -> 0x005b }
        r5 = r2.getRight();	 Catch:{ Exception -> 0x005b }
        r2 = r2.getBottom();	 Catch:{ Exception -> 0x005b }
        r6.set(r3, r4, r5, r2);	 Catch:{ Exception -> 0x005b }
        return;
    L_0x005b:
        r1 = r1 + -1;
        goto L_0x001b;
    L_0x005e:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.pop.util.PopupUiUtils.getNavigationBarBounds(android.graphics.Rect, android.content.Context):void");
    }

    public static int getNavigationBarGravity(Rect rect) {
        if (rect != null) {
            if (!rect.isEmpty()) {
                if (rect.left > 0) {
                    return 5;
                }
                if (rect.top > 0) {
                    return 80;
                }
                return rect.width() > rect.height() ? 48 : 3;
            }
        }
        return null;
    }

    public static int getScreenOrientation() {
        return BasePopupSDK.getApplication().getResources().getConfiguration().orientation;
    }

    public static int getStatusBarHeight() {
        checkStatusBarHeight();
        return statusBarHeight;
    }

    private static void checkStatusBarHeight() {
        if (statusBarHeight == 0) {
            int i = 0;
            Resources system = Resources.getSystem();
            int identifier = system.getIdentifier("status_bar_height", "dimen", Platform.ANDROID);
            if (identifier > 0) {
                i = system.getDimensionPixelSize(identifier);
            }
            statusBarHeight = i;
        }
    }

    public static void setBackground(View view, Drawable drawable) {
        if (view != null) {
            if (VERSION.SDK_INT >= 16) {
                view.setBackground(drawable);
            } else {
                view.setBackgroundDrawable(drawable);
            }
        }
    }

    public static void safeAddGlobalLayoutListener(View view, OnGlobalLayoutListener onGlobalLayoutListener) {
        try {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        } catch (View view2) {
            PopupLog.e(new Object[]{view2});
        }
    }

    public static void safeRemoveGlobalLayoutListener(View view, OnGlobalLayoutListener onGlobalLayoutListener) {
        try {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        } catch (View view2) {
            PopupLog.e(new Object[]{view2});
        }
    }

    public static boolean isActivityFullScreen(Activity activity) {
        if (activity == null) {
            return false;
        }
        if (activity.getWindow() == null) {
            return false;
        }
        if ((activity.getWindow().getAttributes().flags & 1024) == 1024) {
            return true;
        }
        return false;
    }

    public static int computeGravity(@NonNull Rect rect, @NonNull Rect rect2) {
        int i;
        int centerX = rect.centerX() - rect2.centerX();
        rect = rect.centerY() - rect2.centerY();
        rect2 = 80;
        if (centerX != 0) {
            i = 0;
        } else if (rect == null) {
            i = 17;
        } else {
            i = (rect > null ? 80 : 48) | 1;
        }
        int i2 = 5;
        if (rect == null) {
            if (centerX == 0) {
                i = 17;
            } else {
                i = (centerX > 0 ? 5 : 3) | 16;
            }
        }
        if (i != 0) {
            return i;
        }
        if (centerX <= 0) {
            i2 = 3;
        }
        if (rect <= null) {
            rect2 = 48;
        }
        return i2 | rect2;
    }
}
