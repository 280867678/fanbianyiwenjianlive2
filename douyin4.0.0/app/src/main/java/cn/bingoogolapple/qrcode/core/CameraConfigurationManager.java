package cn.bingoogolapple.qrcode.core;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.view.WindowManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.C7025as;

/* renamed from: cn.bingoogolapple.qrcode.core.c */
/* loaded from: classes.dex */
final class CameraConfigurationManager {

    /* renamed from: a */
    private final Context f10593a;

    /* renamed from: b */
    private Point f10594b;

    /* renamed from: c */
    private Point f10595c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CameraConfigurationManager(Context context) {
        this.f10593a = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33507a(Camera camera) {
        Point b = BGAQRCodeUtil.m33515b(this.f10593a);
        Point point = new Point();
        point.x = b.x;
        point.y = b.y;
        if (BGAQRCodeUtil.m33523a(this.f10593a)) {
            point.x = b.y;
            point.y = b.x;
        }
        this.f10595c = m33508a(camera.getParameters(), point);
        if (BGAQRCodeUtil.m33523a(this.f10593a)) {
            this.f10594b = new Point(this.f10595c.y, this.f10595c.x);
        } else {
            this.f10594b = this.f10595c;
        }
    }

    /* renamed from: e */
    private static boolean m33498e(Camera camera) {
        return m33504a(camera.getParameters().getSupportedFocusModes(), C7025as.f35422c) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Point m33509a() {
        return this.f10594b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m33501b(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        parameters.setPreviewSize(this.f10595c.x, this.f10595c.y);
        int[] a = m33506a(camera, 60.0f);
        if (a != null) {
            parameters.setPreviewFpsRange(a[0], a[1]);
        }
        camera.setDisplayOrientation(m33502b());
        camera.setParameters(parameters);
    }

    /* renamed from: a */
    private int[] m33506a(Camera camera, float f) {
        int i = (int) (f * 1000.0f);
        int[] iArr = null;
        int i2 = Integer.MAX_VALUE;
        for (int[] iArr2 : camera.getParameters().getSupportedPreviewFpsRange()) {
            int abs = Math.abs(i - iArr2[0]) + Math.abs(i - iArr2[1]);
            if (abs < i2) {
                iArr = iArr2;
                i2 = abs;
            }
        }
        return iArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m33500c(Camera camera) {
        m33505a(camera, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m33499d(Camera camera) {
        m33505a(camera, false);
    }

    /* renamed from: a */
    private void m33505a(Camera camera, boolean z) {
        String str;
        Camera.Parameters parameters = camera.getParameters();
        if (z) {
            str = m33504a(parameters.getSupportedFlashModes(), "torch", C7025as.f35423d);
        } else {
            str = m33504a(parameters.getSupportedFlashModes(), C7025as.f35424e);
        }
        if (str != null) {
            parameters.setFlashMode(str);
        }
        camera.setParameters(parameters);
    }

    /* renamed from: a */
    private static String m33504a(Collection<String> collection, String... strArr) {
        if (collection != null) {
            for (String str : strArr) {
                if (collection.contains(str)) {
                    return str;
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    private int m33502b() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i = 0;
        Camera.getCameraInfo(0, cameraInfo);
        WindowManager windowManager = (WindowManager) this.f10593a.getSystemService("window");
        if (windowManager == null) {
            return 0;
        }
        switch (windowManager.getDefaultDisplay().getRotation()) {
            case 1:
                i = 90;
                break;
            case 2:
                i = 180;
                break;
            case 3:
                i = 270;
                break;
        }
        if (cameraInfo.facing == 1) {
            return (360 - ((cameraInfo.orientation + i) % 360)) % 360;
        }
        return ((cameraInfo.orientation - i) + 360) % 360;
    }

    /* renamed from: a */
    private static Point m33508a(Camera.Parameters parameters, Point point) {
        Point a = m33503a(parameters.getSupportedPreviewSizes(), point);
        return a == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : a;
    }

    /* renamed from: a */
    private static Point m33503a(List<Camera.Size> list, Point point) {
        Iterator<Camera.Size> it = list.iterator();
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Camera.Size next = it.next();
            int i4 = next.width;
            int i5 = next.height;
            int abs = Math.abs(i4 - point.x) + Math.abs(i5 - point.y);
            if (abs == 0) {
                i3 = i5;
                i = i4;
                break;
            } else if (abs < i2) {
                i3 = i5;
                i = i4;
                i2 = abs;
            }
        }
        if (i <= 0 || i3 <= 0) {
            return null;
        }
        return new Point(i, i3);
    }
}
