package tv.cjump.jni;

import a.b.v.f.a.a;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.Log;
import com.yalantis.ucrop.view.CropImageView;
import java.lang.reflect.Field;

/* loaded from: classes.dex */
public class NativeBitmapFactory {

    /* renamed from: a  reason: collision with root package name */
    static Field f13319a;

    /* renamed from: b  reason: collision with root package name */
    static boolean f13320b;

    /* renamed from: c  reason: collision with root package name */
    static boolean f13321c;

    static void a() {
        try {
            f13319a = Bitmap.Config.class.getDeclaredField("nativeInt");
            f13319a.setAccessible(true);
        } catch (NoSuchFieldException e2) {
            f13319a = null;
            e2.printStackTrace();
        }
    }

    public static boolean b() {
        return Build.VERSION.SDK_INT < 11 || (f13320b && f13319a != null);
    }

    public static void c() {
        if (!f13321c) {
            if (!a.h() && !a.i()) {
                f13321c = true;
                f13320b = false;
            } else if (!f13320b) {
                try {
                    if (Build.VERSION.SDK_INT < 11 || Build.VERSION.SDK_INT >= 23) {
                        f13321c = true;
                        f13320b = false;
                    } else {
                        System.loadLibrary("ndkbitmap");
                        f13320b = true;
                    }
                } catch (Error e2) {
                    e2.printStackTrace();
                    f13321c = true;
                    f13320b = false;
                } catch (Exception e3) {
                    e3.printStackTrace();
                    f13321c = true;
                    f13320b = false;
                }
                if (f13320b) {
                    if (!init()) {
                        release();
                        f13321c = true;
                        f13320b = false;
                    } else {
                        a();
                        if (!e()) {
                            release();
                            f13321c = true;
                            f13320b = false;
                        }
                    }
                }
                Log.e("NativeBitmapFactory", "loaded" + f13320b);
            }
        }
    }

    private static native Bitmap createBitmap(int i2, int i3, int i4, boolean z);

    private static native Bitmap createBitmap19(int i2, int i3, int i4, boolean z);

    public static synchronized void d() {
        synchronized (NativeBitmapFactory.class) {
            boolean z = f13320b;
            f13319a = null;
            f13320b = false;
            if (z) {
                release();
            }
        }
    }

    @SuppressLint({"NewApi"})
    private static boolean e() {
        if (f13319a == null) {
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
                    paint.setColor(a.CATEGORY_MASK);
                    paint.setTextSize(20.0f);
                    canvas.drawRect(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, bitmap.getWidth(), bitmap.getHeight(), paint);
                    canvas.drawText("TestLib", CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, paint);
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
            } catch (Exception e2) {
                Log.e("NativeBitmapFactory", "exception:" + e2.toString());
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

    private static Bitmap b(int i2, int i3, Bitmap.Config config, boolean z) {
        int a2 = a(config);
        return Build.VERSION.SDK_INT == 19 ? createBitmap19(i2, i3, a2, z) : createBitmap(i2, i3, a2, z);
    }

    public static int a(Bitmap.Config config) {
        try {
            if (f13319a == null) {
                return 0;
            }
            return f13319a.getInt(config);
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
            return 0;
        } catch (IllegalArgumentException e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    public static Bitmap a(int i2, int i3, Bitmap.Config config) {
        return a(i2, i3, config, config.equals(Bitmap.Config.ARGB_4444) || config.equals(Bitmap.Config.ARGB_8888));
    }

    public static void a(Bitmap bitmap) {
        bitmap.recycle();
    }

    public static synchronized Bitmap a(int i2, int i3, Bitmap.Config config, boolean z) {
        synchronized (NativeBitmapFactory.class) {
            if (f13320b && f13319a != null) {
                return b(i2, i3, config, z);
            }
            return Bitmap.createBitmap(i2, i3, config);
        }
    }
}
