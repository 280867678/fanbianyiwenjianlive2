package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0215am;
import android.support.annotation.AbstractC0237k;
import android.support.p019v4.widget.DrawerLayout;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.KeyCharacterMap;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.one.cucumber.utils.C10678bc;

/* renamed from: com.blankj.utilcode.util.d */
/* loaded from: classes2.dex */
public final class C3671d {

    /* renamed from: a */
    private static final String f11026a = "TAG_STATUS_BAR";

    /* renamed from: b */
    private static final String f11027b = "TAG_OFFSET";

    /* renamed from: c */
    private static final int f11028c = -123;

    private C3671d() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static int m58709a() {
        Resources system = Resources.getSystem();
        return system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", "android"));
    }

    /* renamed from: a */
    public static void m58705a(@AbstractC0208af Activity activity, boolean z) {
        if (activity != null) {
            m58698a(activity.getWindow(), z);
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58698a(@AbstractC0208af Window window, boolean z) {
        if (window == null) {
            throw new NullPointerException("Argument 'window' of type Window (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (z) {
            window.clearFlags(1024);
            m58672g(window);
            m58677d(window);
        } else {
            window.addFlags(1024);
            m58673f(window);
            m58675e(window);
        }
    }

    /* renamed from: a */
    public static boolean m58708a(@AbstractC0208af Activity activity) {
        if (activity != null) {
            return (activity.getWindow().getAttributes().flags & 1024) == 0;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m58691b(@AbstractC0208af Activity activity, boolean z) {
        if (activity != null) {
            m58688b(activity.getWindow(), z);
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static void m58688b(@AbstractC0208af Window window, boolean z) {
        View decorView;
        if (window == null) {
            throw new NullPointerException("Argument 'window' of type Window (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (Build.VERSION.SDK_INT >= 23 && (decorView = window.getDecorView()) != null) {
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
        }
    }

    /* renamed from: b */
    public static boolean m58694b(@AbstractC0208af Activity activity) {
        if (activity != null) {
            return m58700a(activity.getWindow());
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static boolean m58700a(@AbstractC0208af Window window) {
        View decorView;
        if (window != null) {
            return (Build.VERSION.SDK_INT < 23 || (decorView = window.getDecorView()) == null || (decorView.getSystemUiVisibility() & 8192) == 0) ? false : true;
        }
        throw new NullPointerException("Argument 'window' of type Window (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m58702a(@AbstractC0208af View view) {
        if (view == null) {
            throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (Build.VERSION.SDK_INT >= 19) {
            view.setTag(f11027b);
            Object tag = view.getTag(f11028c);
            if (tag == null || !((Boolean) tag).booleanValue()) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin + m58709a(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                view.setTag(f11028c, true);
            }
        }
    }

    /* renamed from: b */
    public static void m58690b(@AbstractC0208af View view) {
        Object tag;
        if (view == null) {
            throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (Build.VERSION.SDK_INT >= 19 && (tag = view.getTag(f11028c)) != null && ((Boolean) tag).booleanValue()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin - m58709a(), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            view.setTag(f11028c, false);
        }
    }

    /* renamed from: d */
    private static void m58677d(Window window) {
        View findViewWithTag;
        if (Build.VERSION.SDK_INT >= 19 && (findViewWithTag = window.getDecorView().findViewWithTag(f11027b)) != null) {
            m58702a(findViewWithTag);
        }
    }

    /* renamed from: e */
    private static void m58675e(Window window) {
        View findViewWithTag;
        if (Build.VERSION.SDK_INT >= 19 && (findViewWithTag = window.getDecorView().findViewWithTag(f11027b)) != null) {
            m58690b(findViewWithTag);
        }
    }

    /* renamed from: a */
    public static View m58707a(@AbstractC0208af Activity activity, @AbstractC0237k int i) {
        if (activity != null) {
            return m58706a(activity, i, false);
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static View m58706a(@AbstractC0208af Activity activity, @AbstractC0237k int i, boolean z) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (Build.VERSION.SDK_INT < 19) {
            return null;
        } else {
            m58674f(activity);
            return m58692b(activity, i, z);
        }
    }

    /* renamed from: a */
    public static void m58701a(@AbstractC0208af View view, @AbstractC0237k int i) {
        Activity d;
        if (view == null) {
            throw new NullPointerException("Argument 'fakeStatusBar' of type View (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (Build.VERSION.SDK_INT >= 19 && (d = m58678d(view)) != null) {
            m58674f(d);
            view.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = m58709a();
            view.setBackgroundColor(i);
        }
    }

    /* renamed from: c */
    public static void m58683c(@AbstractC0208af View view) {
        Activity d;
        if (view == null) {
            throw new NullPointerException("Argument 'fakeStatusBar' of type View (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (Build.VERSION.SDK_INT >= 19 && (d = m58678d(view)) != null) {
            m58674f(d);
            view.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-1, m58709a()));
                return;
            }
            layoutParams.width = -1;
            layoutParams.height = m58709a();
        }
    }

    /* renamed from: a */
    public static void m58704a(@AbstractC0208af DrawerLayout drawerLayout, @AbstractC0208af View view, @AbstractC0237k int i) {
        if (drawerLayout == null) {
            throw new NullPointerException("Argument 'drawer' of type DrawerLayout (#0 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (view != null) {
            m58703a(drawerLayout, view, i, false);
        } else {
            throw new NullPointerException("Argument 'fakeStatusBar' of type View (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        }
    }

    /* renamed from: a */
    public static void m58703a(@AbstractC0208af DrawerLayout drawerLayout, @AbstractC0208af View view, @AbstractC0237k int i, boolean z) {
        Activity d;
        if (drawerLayout == null) {
            throw new NullPointerException("Argument 'drawer' of type DrawerLayout (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (view == null) {
            throw new NullPointerException("Argument 'fakeStatusBar' of type View (#1 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (Build.VERSION.SDK_INT >= 19 && (d = m58678d(view)) != null) {
            m58674f(d);
            drawerLayout.setFitsSystemWindows(false);
            m58701a(view, i);
            int childCount = drawerLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                drawerLayout.getChildAt(i2).setFitsSystemWindows(false);
            }
            if (z) {
                m58676e(d);
            } else {
                m58706a(d, i, false);
            }
        }
    }

    /* renamed from: b */
    private static View m58692b(Activity activity, int i, boolean z) {
        ViewGroup viewGroup;
        if (z) {
            viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        } else {
            viewGroup = (ViewGroup) activity.findViewById(16908290);
        }
        View findViewWithTag = viewGroup.findViewWithTag(f11026a);
        if (findViewWithTag != null) {
            if (findViewWithTag.getVisibility() == 8) {
                findViewWithTag.setVisibility(0);
            }
            findViewWithTag.setBackgroundColor(i);
            return findViewWithTag;
        }
        View c = m58685c(activity, i);
        viewGroup.addView(c);
        return c;
    }

    /* renamed from: e */
    private static void m58676e(Activity activity) {
        m58673f(activity.getWindow());
    }

    /* renamed from: f */
    private static void m58673f(Window window) {
        View findViewWithTag = ((ViewGroup) window.getDecorView()).findViewWithTag(f11026a);
        if (findViewWithTag != null) {
            findViewWithTag.setVisibility(8);
        }
    }

    /* renamed from: g */
    private static void m58672g(Window window) {
        View findViewWithTag = ((ViewGroup) window.getDecorView()).findViewWithTag(f11026a);
        if (findViewWithTag != null) {
            findViewWithTag.setVisibility(0);
        }
    }

    /* renamed from: c */
    private static View m58685c(Activity activity, int i) {
        View view = new View(activity);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, m58709a()));
        view.setBackgroundColor(i);
        view.setTag(f11026a);
        return view;
    }

    /* renamed from: f */
    private static void m58674f(Activity activity) {
        if (Build.VERSION.SDK_INT >= 19) {
            Window window = activity.getWindow();
            if (Build.VERSION.SDK_INT >= 21) {
                window.addFlags(Integer.MIN_VALUE);
                if (Build.VERSION.SDK_INT >= 23) {
                    window.getDecorView().setSystemUiVisibility(1280 | (window.getDecorView().getSystemUiVisibility() & 8192));
                } else {
                    window.getDecorView().setSystemUiVisibility(C10678bc.f36266a);
                }
                window.setStatusBarColor(0);
                return;
            }
            window.addFlags(67108864);
        }
    }

    /* renamed from: b */
    public static int m58695b() {
        TypedValue typedValue = new TypedValue();
        if (Utils.m59791a().getTheme().resolveAttribute(16843499, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, Utils.m59791a().getResources().getDisplayMetrics());
        }
        return 0;
    }

    @AbstractC0215am(m72225a = "android.permission.EXPAND_STATUS_BAR")
    /* renamed from: a */
    public static void m58696a(boolean z) {
        m58697a(z ? Build.VERSION.SDK_INT <= 16 ? "expand" : "expandNotificationsPanel" : Build.VERSION.SDK_INT <= 16 ? "collapse" : "collapsePanels");
    }

    /* renamed from: a */
    private static void m58697a(String str) {
        try {
            Class.forName("android.app.StatusBarManager").getMethod(str, new Class[0]).invoke(Utils.m59791a().getSystemService("statusbar"), new Object[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public static int m58687c() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: c */
    public static void m58684c(@AbstractC0208af Activity activity, boolean z) {
        if (activity == null) {
            throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (Build.VERSION.SDK_INT >= 19) {
            m58681c(activity.getWindow(), z);
        }
    }

    /* renamed from: c */
    public static void m58681c(@AbstractC0208af Window window, boolean z) {
        if (window == null) {
            throw new NullPointerException("Argument 'window' of type Window (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (Build.VERSION.SDK_INT >= 19) {
            ViewGroup viewGroup = (ViewGroup) window.getDecorView();
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                int id = childAt.getId();
                if (id != -1 && "navigationBarBackground".equals(Utils.m59791a().getResources().getResourceEntryName(id))) {
                    childAt.setVisibility(z ? 0 : 4);
                }
            }
            if (z) {
                viewGroup.setSystemUiVisibility(viewGroup.getSystemUiVisibility() & (-4611));
            } else {
                viewGroup.setSystemUiVisibility(viewGroup.getSystemUiVisibility() | 4610);
            }
        }
    }

    /* renamed from: c */
    public static boolean m58686c(@AbstractC0208af Activity activity) {
        if (activity != null) {
            return m58689b(activity.getWindow());
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static boolean m58689b(@AbstractC0208af Window window) {
        boolean z;
        if (window != null) {
            ViewGroup viewGroup = (ViewGroup) window.getDecorView();
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    z = false;
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                int id = childAt.getId();
                if (id != -1 && "navigationBarBackground".equals(Utils.m59791a().getResources().getResourceEntryName(id)) && childAt.getVisibility() == 0) {
                    z = true;
                    break;
                }
                i++;
            }
            return z ? (viewGroup.getSystemUiVisibility() & 2) == 0 : z;
        }
        throw new NullPointerException("Argument 'window' of type Window (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @AbstractC0213ak(m72229a = 21)
    /* renamed from: b */
    public static void m58693b(@AbstractC0208af Activity activity, @AbstractC0237k int i) {
        if (activity != null) {
            m58699a(activity.getWindow(), i);
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @AbstractC0213ak(m72229a = 21)
    /* renamed from: a */
    public static void m58699a(@AbstractC0208af Window window, @AbstractC0237k int i) {
        if (window != null) {
            window.setNavigationBarColor(i);
            return;
        }
        throw new NullPointerException("Argument 'window' of type Window (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @AbstractC0213ak(m72229a = 21)
    /* renamed from: d */
    public static int m58679d(@AbstractC0208af Activity activity) {
        if (activity != null) {
            return m58682c(activity.getWindow());
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @AbstractC0213ak(m72229a = 21)
    /* renamed from: c */
    public static int m58682c(@AbstractC0208af Window window) {
        if (window != null) {
            return window.getNavigationBarColor();
        }
        throw new NullPointerException("Argument 'window' of type Window (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: d */
    public static boolean m58680d() {
        if (Build.VERSION.SDK_INT >= 17) {
            WindowManager windowManager = (WindowManager) Utils.m59791a().getSystemService("window");
            if (windowManager == null) {
                return false;
            }
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            Point point2 = new Point();
            defaultDisplay.getSize(point);
            defaultDisplay.getRealSize(point2);
            return (point2.y == point.y && point2.x == point.x) ? false : true;
        }
        return !ViewConfiguration.get(Utils.m59791a()).hasPermanentMenuKey() && !KeyCharacterMap.deviceHasKey(4);
    }

    /* renamed from: d */
    private static Activity m58678d(@AbstractC0208af View view) {
        if (view != null) {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
            }
            Log.e("BarUtils", "the view's Context is not an Activity.");
            return null;
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }
}
