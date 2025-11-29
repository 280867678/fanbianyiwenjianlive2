package com.blankj.utilcode.util;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.util.Log;
import java.io.IOException;
import kotlinx.coroutines.s0;

/* compiled from: FlashlightUtils.java */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    private static Camera f3533a;

    /* renamed from: b  reason: collision with root package name */
    private static SurfaceTexture f3534b;

    private b0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void a(boolean z) {
        if (b()) {
            Camera.Parameters parameters = f3533a.getParameters();
            if (z) {
                if (!"torch".equals(parameters.getFlashMode())) {
                    try {
                        f3533a.setPreviewTexture(f3534b);
                        f3533a.startPreview();
                        parameters.setFlashMode("torch");
                        f3533a.setParameters(parameters);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            } else if (!s0.e.equals(parameters.getFlashMode())) {
                parameters.setFlashMode(s0.e);
                f3533a.setParameters(parameters);
            }
        }
    }

    private static boolean b() {
        if (f3533a == null) {
            try {
                f3533a = Camera.open(0);
                f3534b = new SurfaceTexture(0);
            } catch (Throwable th) {
                Log.e("FlashlightUtils", "init failed: ", th);
                return false;
            }
        }
        if (f3533a != null) {
            return true;
        }
        Log.e("FlashlightUtils", "init failed.");
        return false;
    }

    public static boolean c() {
        return g1.a().getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    public static boolean d() {
        if (!b()) {
            return false;
        }
        return "torch".equals(f3533a.getParameters().getFlashMode());
    }

    public static void a() {
        Camera camera = f3533a;
        if (camera != null) {
            camera.release();
            f3534b = null;
            f3533a = null;
        }
    }
}
