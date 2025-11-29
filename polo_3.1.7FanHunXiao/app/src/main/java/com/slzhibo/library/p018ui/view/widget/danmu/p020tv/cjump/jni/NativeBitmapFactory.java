package com.slzhibo.library.p018ui.view.widget.danmu.p020tv.cjump.jni;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Field;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.tv.cjump.jni.NativeBitmapFactory */
/* loaded from: classes2.dex */
public class NativeBitmapFactory {

    /* renamed from: a */
    public static Field f8533a = null;

    /* renamed from: b */
    public static boolean f8534b = false;

    /* renamed from: c */
    public static boolean f8535c = false;

    /* renamed from: a */
    public static void m14057a() {
        try {
            f8533a = Bitmap.Config.class.getDeclaredField("nativeInt");
            f8533a.setAccessible(true);
        } catch (NoSuchFieldException e) {
            f8533a = null;
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m14053b() {
        if (!f8535c) {
            if (!DeviceUtils.m14059g() && !DeviceUtils.m14058h()) {
                f8535c = true;
                f8534b = false;
            } else if (!f8534b) {
                try {
                    if (Build.VERSION.SDK_INT < 11 || Build.VERSION.SDK_INT >= 23) {
                        f8535c = true;
                        f8534b = false;
                    } else {
                        System.loadLibrary("ndkbitmap");
                        f8534b = true;
                    }
                } catch (Error e) {
                    e.printStackTrace();
                    f8535c = true;
                    f8534b = false;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    f8535c = true;
                    f8534b = false;
                }
                if (f8534b) {
                    if (!init()) {
                        release();
                        f8535c = true;
                        f8534b = false;
                    } else {
                        m14057a();
                        if (!m14050d()) {
                            release();
                            f8535c = true;
                            f8534b = false;
                        }
                    }
                }
                Log.e("NativeBitmapFactory", "loaded" + f8534b);
            }
        }
    }

    /* renamed from: c */
    public static synchronized void m14051c() {
        synchronized (NativeBitmapFactory.class) {
            boolean z = f8534b;
            f8533a = null;
            f8534b = false;
            if (z) {
                release();
            }
        }
    }

    public static native Bitmap createBitmap(int i, int i2, int i3, boolean z);

    public static native Bitmap createBitmap19(int i, int i2, int i3, boolean z);

    @SuppressLint({"NewApi"})
    /* renamed from: d */
    public static boolean m14050d() {
        if (f8533a == null) {
            return false;
        }
        Bitmap bitmap = null;
        try {
            try {
                bitmap = m14052b(2, 2, Bitmap.Config.ARGB_8888, true);
                boolean z = bitmap != null && bitmap.getWidth() == 2 && bitmap.getHeight() == 2;
                if (z) {
                    if (Build.VERSION.SDK_INT >= 17 && !bitmap.isPremultiplied()) {
                        bitmap.setPremultiplied(true);
                    }
                    Canvas canvas = new Canvas(bitmap);
                    Paint paint = new Paint();
                    paint.setColor(-65536);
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

    public static native boolean init();

    public static native boolean release();

    /* renamed from: a */
    public static int m14054a(Bitmap.Config config) {
        try {
            if (f8533a == null) {
                return 0;
            }
            return f8533a.getInt(config);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
            return 0;
        } catch (IllegalArgumentException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    /* renamed from: a */
    public static Bitmap m14056a(int i, int i2, Bitmap.Config config) {
        return m14055a(i, i2, config, config.equals(Bitmap.Config.ARGB_4444) || config.equals(Bitmap.Config.ARGB_8888));
    }

    /* renamed from: a */
    public static synchronized Bitmap m14055a(int i, int i2, Bitmap.Config config, boolean z) {
        synchronized (NativeBitmapFactory.class) {
            if (f8534b && f8533a != null) {
                return m14052b(i, i2, config, z);
            }
            return Bitmap.createBitmap(i, i2, config);
        }
    }

    /* renamed from: b */
    public static Bitmap m14052b(int i, int i2, Bitmap.Config config, boolean z) {
        int a = m14054a(config);
        return Build.VERSION.SDK_INT == 19 ? createBitmap19(i, i2, a, z) : createBitmap(i, i2, a, z);
    }
}
