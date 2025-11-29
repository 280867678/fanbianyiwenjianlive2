package com.blankj.utilcode.util;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.Log;
import java.io.IOException;

/* renamed from: com.blankj.utilcode.util.x */
/* loaded from: classes2.dex */
public final class C3713x {

    /* renamed from: a */
    private static Camera f11101a;

    /* renamed from: b */
    private static SurfaceTexture f11102b;

    private C3713x() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m58006a() {
        return Utils.m59791a().getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    /* renamed from: b */
    public static boolean m58004b() {
        if (!m58002d()) {
            return false;
        }
        return "torch".equals(f11101a.getParameters().getFlashMode());
    }

    /* renamed from: a */
    public static void m58005a(boolean z) {
        if (m58002d()) {
            Camera.Parameters parameters = f11101a.getParameters();
            if (z) {
                if (!"torch".equals(parameters.getFlashMode())) {
                    try {
                        f11101a.setPreviewTexture(f11102b);
                        f11101a.startPreview();
                        parameters.setFlashMode("torch");
                        f11101a.setParameters(parameters);
                    } catch (IOException e) {
                        Log.e("FlashlightUtils", "setFlashlightStatusOn: ", e);
                    }
                }
            } else if (!"off".equals(parameters.getFlashMode())) {
                parameters.setFlashMode("off");
                f11101a.setParameters(parameters);
            }
        }
    }

    /* renamed from: c */
    public static void m58003c() {
        Camera camera = f11101a;
        if (camera != null) {
            camera.release();
            f11102b = null;
            f11101a = null;
        }
    }

    /* renamed from: d */
    private static boolean m58002d() {
        if (f11101a == null) {
            try {
                f11101a = Camera.open(0);
                f11102b = new SurfaceTexture(0);
            } catch (Throwable th) {
                Log.e("FlashlightUtils", "init failed: ", th);
                return false;
            }
        }
        if (f11101a != null) {
            return true;
        }
        Log.e("FlashlightUtils", "init failed.");
        return false;
    }
}
