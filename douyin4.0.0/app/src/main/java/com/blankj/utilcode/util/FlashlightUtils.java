package com.blankj.utilcode.util;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.Log;
import java.io.IOException;
import kotlinx.coroutines.C7025as;

/* renamed from: com.blankj.utilcode.util.z */
/* loaded from: classes.dex */
public final class FlashlightUtils {

    /* renamed from: a */
    private static Camera f12905a;

    /* renamed from: b */
    private static SurfaceTexture f12906b;

    private FlashlightUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m28770a() {
        return C1973bg.m29992a().getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    /* renamed from: b */
    public static boolean m28768b() {
        if (!m28766d()) {
            return false;
        }
        return "torch".equals(f12905a.getParameters().getFlashMode());
    }

    /* renamed from: a */
    public static void m28769a(boolean z) {
        if (m28766d()) {
            Camera.Parameters parameters = f12905a.getParameters();
            if (z) {
                if (!"torch".equals(parameters.getFlashMode())) {
                    try {
                        f12905a.setPreviewTexture(f12906b);
                        f12905a.startPreview();
                        parameters.setFlashMode("torch");
                        f12905a.setParameters(parameters);
                    } catch (IOException e) {
                        Log.e("FlashlightUtils", "setFlashlightStatusOn: ", e);
                    }
                }
            } else if (!C7025as.f35424e.equals(parameters.getFlashMode())) {
                parameters.setFlashMode(C7025as.f35424e);
                f12905a.setParameters(parameters);
            }
        }
    }

    /* renamed from: c */
    public static void m28767c() {
        Camera camera = f12905a;
        if (camera != null) {
            camera.release();
            f12906b = null;
            f12905a = null;
        }
    }

    /* renamed from: d */
    private static boolean m28766d() {
        if (f12905a == null) {
            try {
                f12905a = Camera.open(0);
                f12906b = new SurfaceTexture(0);
            } catch (Throwable th) {
                Log.e("FlashlightUtils", "init failed: ", th);
                return false;
            }
        }
        if (f12905a != null) {
            return true;
        }
        Log.e("FlashlightUtils", "init failed.");
        return false;
    }
}
