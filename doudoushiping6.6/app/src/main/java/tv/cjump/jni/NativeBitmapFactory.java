package tv.cjump.jni;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.support.p019v4.internal.view.SupportMenu;
import android.util.Log;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class NativeBitmapFactory {

    /* renamed from: a */
    static Field f67714a;

    /* renamed from: b */
    static boolean f67715b;

    /* renamed from: c */
    static boolean f67716c;

    private static native Bitmap createBitmap(int i, int i2, int i3, boolean z);

    private static native Bitmap createBitmap19(int i, int i2, int i3, boolean z);

    private static native boolean init();

    private static native boolean release();

    /* renamed from: a */
    public static boolean m171a() {
        return Build.VERSION.SDK_INT < 11 || (f67715b && f67714a != null);
    }

    /* renamed from: b */
    public static void m166b() {
        if (!f67716c) {
            if (!DeviceUtils.m173j() && !DeviceUtils.m172k()) {
                f67716c = true;
                f67715b = false;
            } else if (!f67715b) {
                try {
                    if (Build.VERSION.SDK_INT < 11 || Build.VERSION.SDK_INT >= 23) {
                        f67716c = true;
                        f67715b = false;
                    } else {
                        System.loadLibrary("ndkbitmap");
                        f67715b = true;
                    }
                } catch (Error e) {
                    e.printStackTrace();
                    f67716c = true;
                    f67715b = false;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    f67716c = true;
                    f67715b = false;
                }
                if (f67715b) {
                    if (!init()) {
                        release();
                        f67716c = true;
                        f67715b = false;
                    } else {
                        m163d();
                        if (!m162e()) {
                            release();
                            f67716c = true;
                            f67715b = false;
                        }
                    }
                }
                Log.e("NativeBitmapFactory", "loaded" + f67715b);
            }
        }
    }

    /* renamed from: c */
    public static synchronized void m164c() {
        synchronized (NativeBitmapFactory.class) {
            boolean z = f67715b;
            f67714a = null;
            f67715b = false;
            if (z) {
                release();
            }
        }
    }

    /* renamed from: d */
    static void m163d() {
        try {
            f67714a = Bitmap.Config.class.getDeclaredField("nativeInt");
            f67714a.setAccessible(true);
        } catch (NoSuchFieldException e) {
            f67714a = null;
            e.printStackTrace();
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: e */
    private static boolean m162e() {
        if (f67714a == null) {
            return false;
        }
        Bitmap bitmap = null;
        try {
            try {
                bitmap = m165b(2, 2, Bitmap.Config.ARGB_8888, true);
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

    /* renamed from: a */
    public static int m168a(Bitmap.Config config) {
        try {
            if (f67714a == null) {
                return 0;
            }
            return f67714a.getInt(config);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return 0;
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public static Bitmap m170a(int i, int i2, Bitmap.Config config) {
        return m169a(i, i2, config, config.equals(Bitmap.Config.ARGB_4444) || config.equals(Bitmap.Config.ARGB_8888));
    }

    /* renamed from: a */
    public static void m167a(Bitmap bitmap) {
        bitmap.recycle();
    }

    /* renamed from: a */
    public static synchronized Bitmap m169a(int i, int i2, Bitmap.Config config, boolean z) {
        synchronized (NativeBitmapFactory.class) {
            if (f67715b && f67714a != null) {
                return m165b(i, i2, config, z);
            }
            return Bitmap.createBitmap(i, i2, config);
        }
    }

    /* renamed from: b */
    private static Bitmap m165b(int i, int i2, Bitmap.Config config, boolean z) {
        int a = m168a(config);
        return Build.VERSION.SDK_INT == 19 ? createBitmap19(i, i2, a, z) : createBitmap(i, i2, a, z);
    }
}
