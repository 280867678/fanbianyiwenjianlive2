package e.t.a.h.f.k.y.c;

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
import com.slzhibo.library.ui.view.widget.pop.util.log.PopupLog;
import e.t.a.h.f.k.y.a.c;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PopupUiUtils.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, Void> f13807a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public static int f13808b;

    static {
        f13807a.put("navigationbarbackground", null);
        f13807a.put("immersion_navigation_bar_view", null);
    }

    public static boolean a(Context context) {
        Activity a2 = c.a(context);
        if (a2 == null) {
            return true;
        }
        try {
            return (a2.getWindow().getAttributes().flags & 1024) == 0;
        } catch (Exception e2) {
            PopupLog.a(e2);
            return true;
        }
    }

    public static boolean b(View view) {
        return view != null && TextUtils.equals(view.getClass().getName(), "android.widget.PopupWindow$PopupDecorView");
    }

    public static boolean c(View view) {
        return view != null && TextUtils.equals(view.getClass().getName(), "android.widget.PopupWindow$PopupViewContainer");
    }

    public static void d(View view) {
        if (view != null) {
            if (view.isInTouchMode()) {
                view.requestFocusFromTouch();
            } else {
                view.requestFocus();
            }
        }
    }

    public static int b() {
        return c.c().getResources().getConfiguration().orientation;
    }

    public static int c() {
        a();
        return f13808b;
    }

    public static void b(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        try {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
        } catch (Exception e2) {
            PopupLog.a(e2);
        }
    }

    public static boolean a(View view) {
        return view != null && TextUtils.equals(view.getClass().getName(), "android.widget.PopupWindow$PopupBackgroundView");
    }

    @NonNull
    @SuppressLint({"NewApi"})
    public static void a(Rect rect, Context context) {
        Activity a2 = c.a(context);
        if (c.a(a2)) {
            ViewGroup viewGroup = (ViewGroup) a2.getWindow().getDecorView();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt.getId() != -1 && childAt.isShown()) {
                    try {
                        if (f13807a.containsKey(a2.getResources().getResourceEntryName(childAt.getId()).toLowerCase())) {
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

    public static int a(Rect rect) {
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

    public static void a() {
        if (f13808b == 0) {
            int i2 = 0;
            Resources system = Resources.getSystem();
            int identifier = system.getIdentifier("status_bar_height", "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
            if (identifier > 0) {
                i2 = system.getDimensionPixelSize(identifier);
            }
            f13808b = i2;
        }
    }

    public static void a(View view, Drawable drawable) {
        if (view != null) {
            if (Build.VERSION.SDK_INT >= 16) {
                view.setBackground(drawable);
            } else {
                view.setBackgroundDrawable(drawable);
            }
        }
    }

    public static void a(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        try {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
            view.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        } catch (Exception e2) {
            PopupLog.a(e2);
        }
    }

    public static boolean a(Activity activity) {
        return (activity == null || activity.getWindow() == null || (activity.getWindow().getAttributes().flags & 1024) != 1024) ? false : true;
    }

    public static int a(@NonNull Rect rect, @NonNull Rect rect2) {
        int i2;
        int centerX = rect.centerX() - rect2.centerX();
        int centerY = rect.centerY() - rect2.centerY();
        int i3 = 80;
        if (centerX != 0) {
            i2 = 0;
        } else if (centerY == 0) {
            i2 = 17;
        } else {
            i2 = (centerY > 0 ? 80 : 48) | 1;
        }
        int i4 = 5;
        if (centerY == 0) {
            if (centerX == 0) {
                i2 = 17;
            } else {
                i2 = (centerX > 0 ? 5 : 3) | 16;
            }
        }
        if (i2 != 0) {
            return i2;
        }
        if (centerX <= 0) {
            i4 = 3;
        }
        if (centerY <= 0) {
            i3 = 48;
        }
        return i4 | i3;
    }
}
