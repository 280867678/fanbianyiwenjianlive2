package cn.ycbjie.ycstatusbarlib;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import cn.ycbjie.ycstatusbarlib.p039a.C1141c;

/* renamed from: cn.ycbjie.ycstatusbarlib.b */
/* loaded from: classes2.dex */
public class C1142b {

    /* renamed from: a */
    private static final String f3505a = "StatusBarHeightUtils";

    /* renamed from: a */
    public static int m68617a(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: a */
    public static boolean m68619a(Activity activity) {
        if ((activity.getWindow().getAttributes().flags & 1024) == 0) {
            Log.d(f3505a, "status bar is visible");
            return true;
        }
        Log.d(f3505a, "status bar is not visible");
        return false;
    }

    /* renamed from: b */
    public static int m68616b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 19) {
            if (C1141c.m68622b(activity, true)) {
                return 1;
            }
            if (C1141c.m68620c(activity, true)) {
                return 2;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                activity.getWindow().getDecorView().setSystemUiVisibility(9216);
                return 3;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static void m68618a(Activity activity, int i) {
        if (i == 1) {
            C1141c.m68622b(activity, true);
        } else if (i == 2) {
            C1141c.m68620c(activity, true);
        } else if (i == 3 && Build.VERSION.SDK_INT >= 16 && Build.VERSION.SDK_INT >= 23) {
            activity.getWindow().getDecorView().setSystemUiVisibility(9216);
        }
    }

    /* renamed from: b */
    public static void m68615b(Activity activity, int i) {
        if (i == 1) {
            C1141c.m68622b(activity, false);
        } else if (i == 2) {
            C1141c.m68620c(activity, false);
        } else if (i == 3) {
            activity.getWindow().getDecorView().setSystemUiVisibility(0);
        }
    }
}
