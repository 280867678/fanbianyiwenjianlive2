package p477jc.baseadapter;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0240n;
import android.util.Log;
import android.util.TypedValue;
import java.util.List;

/* renamed from: jc.baseadapter.BGABaseAdapterUtil */
/* loaded from: classes.dex */
public class BGABaseAdapterUtil {
    private static final Application sApp;

    static {
        Application application;
        Throwable th;
        Exception e;
        Application application2;
        try {
            try {
                application = (Application) Class.forName("android.app.AppGlobals").getMethod("getInitialApplication", new Class[0]).invoke(null, new Object[0]);
                if (application != null) {
                    sApp = application;
                    return;
                }
                try {
                    throw new IllegalStateException("Static initialization of Applications must be on main thread.");
                } catch (Exception e2) {
                    e = e2;
                    Log.e(BGABaseAdapterUtil.class.getSimpleName(), "Failed to get current application from AppGlobals." + e.getMessage());
                    try {
                        application2 = (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);
                    } catch (Exception unused) {
                        Log.e(BGABaseAdapterUtil.class.getSimpleName(), "Failed to get current application from ActivityThread." + e.getMessage());
                        application2 = application;
                    }
                    sApp = application2;
                }
            } catch (Throwable th2) {
                th = th2;
                sApp = application;
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            application = null;
        } catch (Throwable th3) {
            th = th3;
            application = null;
            sApp = application;
            throw th;
        }
    }

    private BGABaseAdapterUtil() {
    }

    public static Application getApp() {
        return sApp;
    }

    public static int dp2px(float f) {
        return (int) TypedValue.applyDimension(1, f, getApp().getResources().getDisplayMetrics());
    }

    public static int sp2px(float f) {
        return (int) TypedValue.applyDimension(2, f, getApp().getResources().getDisplayMetrics());
    }

    public static int getDimensionPixelOffset(@AbstractC0240n int i) {
        return getApp().getResources().getDimensionPixelOffset(i);
    }

    public static int getColor(@AbstractC0239m int i) {
        return getApp().getResources().getColor(i);
    }

    public static Drawable rotateBitmap(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.setRotate(90.0f, bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f);
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        matrix.postTranslate(bitmap.getHeight() - fArr[2], 0.0f - fArr[5]);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getHeight(), bitmap.getWidth(), Bitmap.Config.ARGB_8888);
        new Canvas(createBitmap).drawBitmap(bitmap, matrix, new Paint());
        return new BitmapDrawable((Resources) null, createBitmap);
    }

    public static boolean isListNotEmpty(List list) {
        return list != null && !list.isEmpty();
    }
}
