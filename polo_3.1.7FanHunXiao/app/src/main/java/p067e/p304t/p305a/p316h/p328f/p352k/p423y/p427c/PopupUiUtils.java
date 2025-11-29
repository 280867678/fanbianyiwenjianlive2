package p067e.p304t.p305a.p316h.p328f.p352k.p423y.p427c;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.slzhibo.library.p018ui.view.widget.pop.util.log.PopupLog;
import java.util.HashMap;
import java.util.Map;
import p067e.p304t.p305a.p316h.p328f.p352k.p423y.p424a.BasePopupSDK;

/* renamed from: e.t.a.h.f.k.y.c.b */
/* loaded from: classes2.dex */
public class PopupUiUtils {

    /* renamed from: a */
    public static final Map<String, Void> f19997a = new HashMap();

    /* renamed from: b */
    public static int f19998b;

    static {
        f19997a.put("navigationbarbackground", null);
        f19997a.put("immersion_navigation_bar_view", null);
    }

    /* renamed from: a */
    public static boolean m1690a(Context context) {
        Activity a = PopupUtils.m1675a(context);
        if (a == null) {
            return true;
        }
        try {
            return (a.getWindow().getAttributes().flags & 1024) == 0;
        } catch (Exception e) {
            PopupLog.m13482a(e);
            return true;
        }
    }

    /* renamed from: b */
    public static boolean m1682b(View view) {
        return view != null && TextUtils.equals(view.getClass().getName(), "android.widget.PopupWindow$PopupDecorView");
    }

    /* renamed from: c */
    public static boolean m1679c(View view) {
        return view != null && TextUtils.equals(view.getClass().getName(), "android.widget.PopupWindow$PopupViewContainer");
    }

    /* renamed from: d */
    public static void m1678d(View view) {
        if (view != null) {
            if (view.isInTouchMode()) {
                view.requestFocusFromTouch();
            } else {
                view.requestFocus();
            }
        }
    }

    /* renamed from: b */
    public static int m1683b() {
        return BasePopupSDK.m1816c().getResources().getConfiguration().orientation;
    }

    /* renamed from: c */
    public static int m1680c() {
        m1692a();
        return f19998b;
    }

    /* renamed from: b */
    public static void m1681b(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        try {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        } catch (Exception e) {
            PopupLog.m13482a(e);
        }
    }

    /* renamed from: a */
    public static boolean m1686a(View view) {
        return view != null && TextUtils.equals(view.getClass().getName(), "android.widget.PopupWindow$PopupBackgroundView");
    }

    @NonNull
    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public static void m1688a(Rect rect, Context context) {
        Activity a = PopupUtils.m1675a(context);
        if (PopupUtils.m1676a(a)) {
            ViewGroup viewGroup = (ViewGroup) a.getWindow().getDecorView();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt.getId() != -1 && childAt.isShown()) {
                    try {
                        if (f19997a.containsKey(a.getResources().getResourceEntryName(childAt.getId()).toLowerCase())) {
                            rect.set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            return;
                        }
                        continue;
                    } catch (Exception unused) {
                        continue;
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static int m1689a(Rect rect) {
        if (rect == null || rect.isEmpty()) {
            return 0;
        }
        if (rect.left > 0) {
            return 5;
        }
        if (rect.top <= 0) {
            return rect.width() > rect.height() ? 48 : 3;
        }
        return 80;
    }

    /* renamed from: a */
    public static void m1692a() {
        if (f19998b == 0) {
            int i = 0;
            Resources system = Resources.getSystem();
            int identifier = system.getIdentifier("status_bar_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
            if (identifier > 0) {
                i = system.getDimensionPixelSize(identifier);
            }
            f19998b = i;
        }
    }

    /* renamed from: a */
    public static void m1685a(View view, Drawable drawable) {
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.setBackground(drawable);
            } else {
                view.setBackgroundDrawable(drawable);
            }
        }
    }

    /* renamed from: a */
    public static void m1684a(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        try {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        } catch (Exception e) {
            PopupLog.m13482a(e);
        }
    }

    /* renamed from: a */
    public static boolean m1691a(Activity activity) {
        return (activity == null || activity.getWindow() == null || (activity.getWindow().getAttributes().flags & 1024) != 1024) ? false : true;
    }

    /* renamed from: a */
    public static int m1687a(@NonNull Rect rect, @NonNull Rect rect2) {
        int i;
        int centerX = rect.centerX() - rect2.centerX();
        int centerY = rect.centerY() - rect2.centerY();
        int i2 = 80;
        if (centerX != 0) {
            i = 0;
        } else if (centerY == 0) {
            i = 17;
        } else {
            i = (centerY > 0 ? 80 : 48) | 1;
        }
        int i3 = 5;
        if (centerY == 0) {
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
            i3 = 3;
        }
        if (centerY <= 0) {
            i2 = 48;
        }
        return i3 | i2;
    }
}
