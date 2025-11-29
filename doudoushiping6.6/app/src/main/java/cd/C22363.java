package cd;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̗̖̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22363 {
    private static final String TAG = "UtilsScreen";

    /* renamed from: ̗̗̗  reason: not valid java name and contains not printable characters */
    public static int m72650(Context context) {
        return m69623(context, (Point) null).x;
    }

    /* renamed from: ̗̗̖  reason: not valid java name and contains not printable characters */
    public static int m72649(Context context) {
        return m69623(context, (Point) null).y;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: ̗ */
    public static Point m69623(Context context, Point point) {
        WindowManager windowManager = (WindowManager) context.getSystemService(CryptoBox.decrypt("5DA63932EC22E896"));
        if (point == null) {
            point = new Point();
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (Build.VERSION.SDK_INT >= 13) {
            defaultDisplay.getSize(point);
        } else {
            point.x = defaultDisplay.getWidth();
            point.y = defaultDisplay.getHeight();
        }
        return point;
    }

    /* renamed from: ̗ */
    public static float m69626(float f, Context context) {
        return f * (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    /* renamed from: ̖ */
    public static float m69628(float f, Context context) {
        return f / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    /* renamed from: ̗̖̙  reason: not valid java name and contains not printable characters */
    public static float m72648(Context context) {
        if (context == null) {
            return 0.0f;
        }
        try {
            return context.getResources().getDisplayMetrics().density;
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    /* renamed from: ̗ */
    public static boolean m69625(Activity activity, int i, int i2) {
        if (Build.VERSION.SDK_INT <= 16) {
            return m72647(activity) == i && m72646(activity) == i2;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels == i && displayMetrics.heightPixels == i2;
    }

    /* renamed from: ̗̖̗  reason: not valid java name and contains not printable characters */
    public static int m72647(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: ̗̖̖  reason: not valid java name and contains not printable characters */
    public static int m72646(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* renamed from: ̗̗̗  reason: not valid java name and contains not printable characters */
    public static int m72651(Context context, int i) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: ̗ */
    public static int m69624(Context context, float f) {
        return (int) ((f / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: ̖ */
    public static int m69627(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    /* renamed from: ̖̙̙  reason: not valid java name and contains not printable characters */
    public static void m72644(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService(CryptoBox.decrypt("18504195CB08533C97F59685CDAE8BEA"));
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* renamed from: ̙̙̖  reason: not valid java name and contains not printable characters */
    public static void m72652(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService(CryptoBox.decrypt("18504195CB08533C97F59685CDAE8BEA"));
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 1);
        }
    }

    /* renamed from: ̗ */
    public static void m69622(View view, long j) {
        new Handler().postDelayed(new RunnableC22362(view), j);
    }

    /* renamed from: ̖̙̙  reason: not valid java name and contains not printable characters */
    public static boolean m72645(Context context) {
        return !((KeyguardManager) context.getSystemService(CryptoBox.decrypt("5973240BF0813B78E1727C9F54D288F4"))).inKeyguardRestrictedInputMode();
    }

    /* renamed from: ̖̖̙  reason: not valid java name and contains not printable characters */
    public static int m72642(Context context) {
        try {
            Class<?> cls = Class.forName(CryptoBox.decrypt("DD2C128842403852C7D98FD676D78F746E380C18DA5E850D1271B1A123DDCFF3"));
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField(CryptoBox.decrypt("509EA580A437C0FD7AC93DFEFE3294E88BF36076E7202E2A")).get(cls.newInstance()).toString()));
        } catch (Exception e) {
            e.printStackTrace();
            return 38;
        }
    }

    /* renamed from: ̖̙̗  reason: not valid java name and contains not printable characters */
    public static Point m72643(Context context) {
        Point point = m69623(context, (Point) null);
        Point point2 = m72653(context);
        if (point.y < point2.y) {
            return new Point(point.x, point2.y - point.y);
        }
        return new Point();
    }

    /* renamed from: ̙̙̙  reason: not valid java name and contains not printable characters */
    public static Point m72653(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService(CryptoBox.decrypt("5DA63932EC22E896"))).getDefaultDisplay();
        Point point = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealSize(point);
        } else if (Build.VERSION.SDK_INT >= 14) {
            try {
                point.x = ((Integer) Display.class.getMethod(CryptoBox.decrypt("E2616D0288EF3965715637EA11E4B725"), new Class[0]).invoke(defaultDisplay, new Object[0])).intValue();
                point.y = ((Integer) Display.class.getMethod(CryptoBox.decrypt("82FEBEA9DDB5090F5BFA1B2DB3F7A900"), new Class[0]).invoke(defaultDisplay, new Object[0])).intValue();
            } catch (Exception unused) {
            }
        }
        return point;
    }
}
