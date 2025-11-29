package tv.cjump.jni;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.support.v4.internal.view.SupportMenu;
import android.util.Log;
import java.lang.reflect.Field;

/* loaded from: classes2.dex */
public class NativeBitmapFactory {
    static Field a = null;
    static boolean b = false;
    static boolean c = false;

    static void a() {
        try {
            a = Bitmap.Config.class.getDeclaredField("nativeInt");
            a.setAccessible(true);
        } catch (NoSuchFieldException e) {
            a = null;
            e.printStackTrace();
        }
    }

    public static void b() {
        if (!c) {
            if (!DeviceUtils.g() && !DeviceUtils.h()) {
                c = true;
                b = false;
            } else if (!b) {
                try {
                    if (Build.VERSION.SDK_INT < 11 || Build.VERSION.SDK_INT >= 23) {
                        c = true;
                        b = false;
                    } else {
                        System.loadLibrary("ndkbitmap");
                        b = true;
                    }
                } catch (Error e) {
                    e.printStackTrace();
                    c = true;
                    b = false;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    c = true;
                    b = false;
                }
                if (b) {
                    if (!init()) {
                        release();
                        c = true;
                        b = false;
                    } else {
                        a();
                        if (!d()) {
                            release();
                            c = true;
                            b = false;
                        }
                    }
                }
                Log.e("NativeBitmapFactory", "loaded" + b);
            }
        }
    }

    public static synchronized void c() {
        synchronized (NativeBitmapFactory.class) {
            boolean z = b;
            a = null;
            b = false;
            if (z) {
                release();
            }
        }
    }

    private static native Bitmap createBitmap(int i, int i2, int i3, boolean z);

    private static native Bitmap createBitmap19(int i, int i2, int i3, boolean z);

    @SuppressLint({"NewApi"})
    private static boolean d() {
        if (a == null) {
            return false;
        }
        Bitmap bitmap = null;
        try {
            try {
                bitmap = b(2, 2, Bitmap.Config.ARGB_8888, true);
                boolean z = bitmap != null && bitmap.getWidth() == 2 && bitmap.getHeight() == 2;
                if (z) {
                    if (Build.VERSION.SDK_INT >= 17 && !bitmap.isPremultiplied()) {
                        bitmap.setPremultiplied(true);
                    }
                    Canvas canvas = new Canvas(bitmap);
                    Paint paint = new Paint();
                    paint.setColor(SupportMenu.CATEGORY_MASK);
                    paint.setTextSize(20.0f);
                    canvas.drawRect(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight(), paint);
                    canvas.drawText("TestLib", 0.0f, 0.0f, paint);
                    if (Build.VERSION.SDK_INT >= 17) {
                        z = bitmap.isPremultiplied();
                    }
                }
                if (bitmap != null) {
                    bitmap.recycle();
                }
                return z;
            } catch (Error unused) {
                if (bitmap != null) {
                    bitmap.recycle();
                }
                return false;
            } catch (Exception e) {
                Log.e("NativeBitmapFactory", "exception:" + e.toString());
                if (bitmap != null) {
                    bitmap.recycle();
                }
                return false;
            }
        } catch (Throwable th) {
            if (bitmap != null) {
                bitmap.recycle();
            }
            throw th;
        }
    }

    private static native boolean init();

    private static native boolean release();

    public static int a(Bitmap.Config config) {
        try {
            if (a == null) {
                return 0;
            }
            return a.getInt(config);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return 0;
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static Bitmap a(int i, int i2, Bitmap.Config config) {
        return a(i, i2, config, config.equals(Bitmap.Config.ARGB_4444) || config.equals(Bitmap.Config.ARGB_8888));
    }

    public static synchronized Bitmap a(int i, int i2, Bitmap.Config config, boolean z) {
        synchronized (NativeBitmapFactory.class) {
            if (b && a != null) {
                return b(i, i2, config, z);
            }
            return Bitmap.createBitmap(i, i2, config);
        }
    }

    private static Bitmap b(int i, int i2, Bitmap.Config config, boolean z) {
        int a2 = a(config);
        return Build.VERSION.SDK_INT == 19 ? createBitmap19(i, i2, a2, z) : createBitmap(i, i2, a2, z);
    }
}
