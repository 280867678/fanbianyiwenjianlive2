package cn.bingoogolapple.qrcode.core;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.view.WindowManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.s0;

/* compiled from: CameraConfigurationManager.java */
/* loaded from: classes.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private final Context f2905a;

    /* renamed from: b  reason: collision with root package name */
    private Point f2906b;

    /* renamed from: c  reason: collision with root package name */
    private Point f2907c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Context context) {
        this.f2905a = context;
    }

    private static boolean e(Camera camera) {
        return a(camera.getParameters().getSupportedFocusModes(), s0.f10237c) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Point a() {
        return this.f2906b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(Camera camera) {
        Point a2 = a.a(this.f2905a);
        Point point = new Point();
        point.x = a2.x;
        point.y = a2.y;
        if (a.c(this.f2905a)) {
            point.x = a2.y;
            point.y = a2.x;
        }
        this.f2907c = a(camera.getParameters(), point);
        if (a.c(this.f2905a)) {
            Point point2 = this.f2907c;
            this.f2906b = new Point(point2.y, point2.x);
            return;
        }
        this.f2906b = this.f2907c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(Camera camera) {
        a(camera, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        Point point = this.f2907c;
        parameters.setPreviewSize(point.x, point.y);
        int[] a2 = a(camera, 60.0f);
        if (a2 != null) {
            parameters.setPreviewFpsRange(a2[0], a2[1]);
        }
        camera.setDisplayOrientation(b());
        camera.setParameters(parameters);
    }

    private int[] a(Camera camera, float f) {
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
    public void a(Camera camera) {
        a(camera, false);
    }

    private void a(Camera camera, boolean z) {
        String str;
        Camera.Parameters parameters = camera.getParameters();
        if (z) {
            str = a(parameters.getSupportedFlashModes(), "torch", s0.f10238d);
        } else {
            str = a(parameters.getSupportedFlashModes(), s0.e);
        }
        if (str != null) {
            parameters.setFlashMode(str);
        }
        camera.setParameters(parameters);
    }

    private int b() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i = 0;
        Camera.getCameraInfo(0, cameraInfo);
        WindowManager windowManager = (WindowManager) this.f2905a.getSystemService("window");
        if (windowManager == null) {
            return 0;
        }
        int rotation = windowManager.getDefaultDisplay().getRotation();
        if (rotation != 0) {
            if (rotation == 1) {
                i = 90;
            } else if (rotation == 2) {
                i = 180;
            } else if (rotation == 3) {
                i = 270;
            }
        }
        if (cameraInfo.facing == 1) {
            return (360 - ((cameraInfo.orientation + i) % 360)) % 360;
        }
        return ((cameraInfo.orientation - i) + 360) % 360;
    }

    private static String a(Collection<String> collection, String... strArr) {
        if (collection != null) {
            for (String str : strArr) {
                if (collection.contains(str)) {
                    return str;
                }
            }
        }
        return null;
    }

    private static Point a(Camera.Parameters parameters, Point point) {
        Point a2 = a(parameters.getSupportedPreviewSizes(), point);
        return a2 == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : a2;
    }

    private static Point a(List<Camera.Size> list, Point point) {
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
