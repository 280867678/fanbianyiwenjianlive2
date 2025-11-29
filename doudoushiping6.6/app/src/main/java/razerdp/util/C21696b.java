package razerdp.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;

/* renamed from: razerdp.util.b */
/* loaded from: classes.dex */
public class C21696b {

    /* renamed from: a */
    private static final int f67375a = 0;

    /* renamed from: b */
    private static final int f67376b = 1;

    /* renamed from: c */
    private static volatile Point[] f67377c = new Point[2];

    /* renamed from: d */
    private static final Point f67378d = new Point();

    /* renamed from: e */
    private static Rect f67379e = new Rect();

    /* renamed from: f */
    private static int f67380f;

    /* renamed from: a */
    public static int m486a(Context context) {
        if (!m485b(context)) {
            return 0;
        }
        return m480g(context);
    }

    /* renamed from: g */
    private static int m480g(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public static boolean m485b(Context context) {
        f67379e.setEmpty();
        Activity a = C21697c.m472a(context, 15);
        if (a == null) {
            return false;
        }
        Configuration configuration = context.getResources().getConfiguration();
        if (Build.VERSION.SDK_INT < 21) {
            Window window = a.getWindow();
            if (window == null) {
                return false;
            }
            window.getWindowManager().getDefaultDisplay().getRealSize(f67378d);
            View decorView = window.getDecorView();
            if (2 == configuration.orientation) {
                boolean z = f67378d.x != decorView.findViewById(16908290).getWidth();
                if (z) {
                    if (decorView.getLeft() > 0) {
                        f67379e.set(1, 0, 0, 0);
                    } else {
                        f67379e.set(0, 0, 1, 0);
                    }
                }
                return z;
            }
            decorView.getWindowVisibleDisplayFrame(f67379e);
            boolean z2 = f67379e.bottom != f67378d.y;
            f67379e.setEmpty();
            if (z2) {
                f67379e.set(0, 0, 0, 1);
            }
            return z2;
        }
        ViewGroup viewGroup = (ViewGroup) a.getWindow().getDecorView();
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getId() != -1) {
                try {
                    String resourceEntryName = a.getResources().getResourceEntryName(childAt.getId());
                    if (!TextUtils.isEmpty(resourceEntryName) && childAt.getId() != -1 && childAt.isShown() && (TextUtils.equals("navigationbarbackground", resourceEntryName.toLowerCase()) || TextUtils.equals("immersion_navigation_bar_view", resourceEntryName.toLowerCase()))) {
                        if (configuration.orientation != 2) {
                            f67379e.set(0, 0, 0, 1);
                        } else if (childAt.getWidth() > childAt.getHeight()) {
                            f67379e.set(0, 0, 0, 1);
                        } else if (childAt.getLeft() == 0) {
                            f67379e.set(1, 0, 0, 0);
                        } else {
                            f67379e.set(0, 0, 1, 0);
                        }
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public static int m484c(Context context) {
        char c = 1;
        int i = 0;
        if (context.getResources().getConfiguration().orientation == 1) {
            c = 0;
        }
        if (Build.VERSION.SDK_INT < 17) {
            int i2 = context.getResources().getDisplayMetrics().heightPixels;
            if (c == 0) {
                i = m479h(context);
            }
            return i2 + i;
        }
        if (f67377c[c] == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null) {
                int i3 = context.getResources().getDisplayMetrics().heightPixels;
                if (c == 0) {
                    i = m479h(context);
                }
                return i3 + i;
            }
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            f67377c[c] = point;
        }
        if (m485b(context) && f67379e.bottom != 0) {
            i = m480g(context);
        }
        return f67377c[c].y - i;
    }

    /* renamed from: d */
    public static int m483d(Context context) {
        int i = 0;
        char c = context.getResources().getConfiguration().orientation == 1 ? (char) 0 : (char) 1;
        if (Build.VERSION.SDK_INT < 17) {
            int i2 = context.getResources().getDisplayMetrics().widthPixels;
            if (c == 1) {
                i = m478i(context);
            }
            return i2 + i;
        }
        if (f67377c[c] == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null) {
                int i3 = context.getResources().getDisplayMetrics().widthPixels;
                if (c == 1) {
                    i = m478i(context);
                }
                return i3 + i;
            }
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            f67377c[c] = point;
        }
        if (m485b(context) && f67379e.right != 0) {
            i = m480g(context);
        }
        return f67377c[c].x - i;
    }

    /* renamed from: h */
    private static int m479h(Context context) {
        if (m485b(context) || f67379e.bottom == 0) {
            return 0;
        }
        return m480g(context);
    }

    /* renamed from: i */
    private static int m478i(Context context) {
        if (m485b(context) || f67379e.right == 0) {
            return 0;
        }
        return m480g(context);
    }

    /* renamed from: e */
    public static int m482e(Context context) {
        if (context == null) {
            return 1;
        }
        return context.getResources().getConfiguration().orientation;
    }

    /* renamed from: f */
    public static int m481f(Context context) {
        m477j(context);
        return f67380f;
    }

    /* renamed from: j */
    private static void m477j(Context context) {
        if (f67380f == 0 && context != null) {
            int i = 0;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                i = context.getResources().getDimensionPixelSize(identifier);
            }
            f67380f = i;
        }
    }
}
