package com.blankj.utilcode.util;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.Log;
import java.io.IOException;
import kotlinx.coroutines.Debug;

/* renamed from: com.blankj.utilcode.util.x */
/* loaded from: classes.dex */
public final class FlashlightUtils {

    /* renamed from: a */
    private static Camera f11142a;

    /* renamed from: b */
    private static SurfaceTexture f11143b;

    private FlashlightUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m25753a() {
        return Utils.m27424a().getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    /* renamed from: b */
    public static boolean m25751b() {
        if (!m25749d()) {
            return false;
        }
        return "torch".equals(f11142a.getParameters().getFlashMode());
    }

    /* renamed from: a */
    public static void m25752a(boolean z) {
        if (m25749d()) {
            Camera.Parameters parameters = f11142a.getParameters();
            if (z) {
                if (!"torch".equals(parameters.getFlashMode())) {
                    try {
                        f11142a.setPreviewTexture(f11143b);
                        f11142a.startPreview();
                        parameters.setFlashMode("torch");
                        f11142a.setParameters(parameters);
                    } catch (IOException e) {
                        Log.e("FlashlightUtils", "setFlashlightStatusOn: ", e);
                    }
                }
            } else if (!Debug.f31906e.equals(parameters.getFlashMode())) {
                parameters.setFlashMode(Debug.f31906e);
                f11142a.setParameters(parameters);
            }
        }
    }

    /* renamed from: c */
    public static void m25750c() {
        Camera camera = f11142a;
        if (camera != null) {
            camera.release();
            f11143b = null;
            f11142a = null;
        }
    }

    /* renamed from: d */
    private static boolean m25749d() {
        if (f11142a == null) {
            try {
                f11142a = Camera.open(0);
                f11143b = new SurfaceTexture(0);
            } catch (Throwable th) {
                Log.e("FlashlightUtils", "init failed: ", th);
                return false;
            }
        }
        if (f11142a != null) {
            return true;
        }
        Log.e("FlashlightUtils", "init failed.");
        return false;
    }
}
