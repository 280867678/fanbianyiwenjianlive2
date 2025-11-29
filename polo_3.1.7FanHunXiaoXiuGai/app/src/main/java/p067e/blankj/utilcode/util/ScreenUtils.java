package p067e.blankj.utilcode.util;

import android.graphics.Point;
import android.os.Build;
import android.view.WindowManager;
import com.blankj.utilcode.util.Utils;

/* renamed from: e.b.a.b.n */
/* loaded from: classes.dex */
public final class ScreenUtils {
    /* renamed from: a */
    public static int m10232a() {
        WindowManager windowManager = (WindowManager) Utils.m21318c().getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        windowManager.getDefaultDisplay().getSize(point);
        return point.x;
    }

    /* renamed from: b */
    public static int m10231b() {
        WindowManager windowManager = (WindowManager) Utils.m21318c().getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            windowManager.getDefaultDisplay().getRealSize(point);
        } else {
            windowManager.getDefaultDisplay().getSize(point);
        }
        return point.y;
    }

    /* renamed from: c */
    public static int m10230c() {
        WindowManager windowManager = (WindowManager) Utils.m21318c().getSystemService("window");
        if (windowManager == null) {
            return -1;
        }
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            windowManager.getDefaultDisplay().getRealSize(point);
        } else {
            windowManager.getDefaultDisplay().getSize(point);
        }
        return point.x;
    }
}
