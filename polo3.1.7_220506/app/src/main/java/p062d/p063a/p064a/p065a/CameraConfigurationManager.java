package p062d.p063a.p064a.p065a;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.view.WindowManager;
import java.util.Iterator;
import java.util.List;

/* renamed from: d.a.a.a.b */
/* loaded from: classes.dex */
public final class CameraConfigurationManager {

    /* renamed from: a */
    public final Context f11704a;

    /* renamed from: b */
    public Point f11705b;

    /* renamed from: c */
    public Point f11706c;

    public CameraConfigurationManager(Context context) {
        this.f11704a = context;
    }

    /* renamed from: a */
    public void m11035a(Camera camera) {
        Point a = BGAQRCodeUtil.m11050a(this.f11704a);
        Point point = new Point();
        point.x = a.x;
        point.y = a.y;
        if (BGAQRCodeUtil.m11039c(this.f11704a)) {
            point.x = a.y;
            point.y = a.x;
        }
        this.f11706c = m11036a(camera.getParameters(), point);
        if (BGAQRCodeUtil.m11039c(this.f11704a)) {
            Point point2 = this.f11706c;
            this.f11705b = new Point(point2.y, point2.x);
            return;
        }
        this.f11705b = this.f11706c;
    }

    /* renamed from: b */
    public void m11031b(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        Point point = this.f11706c;
        parameters.setPreviewSize(point.x, point.y);
        int[] a = m11034a(camera, 60.0f);
        if (a != null) {
            parameters.setPreviewFpsRange(a[0], a[1]);
        }
        camera.setDisplayOrientation(m11032b());
        camera.setParameters(parameters);
    }

    /* renamed from: b */
    public final int m11032b() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i = 0;
        Camera.getCameraInfo(0, cameraInfo);
        WindowManager windowManager = (WindowManager) this.f11704a.getSystemService("window");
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

    /* renamed from: a */
    public Point m11037a() {
        return this.f11705b;
    }

    /* renamed from: a */
    public final int[] m11034a(Camera camera, float f) {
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

    /* renamed from: a */
    public static Point m11036a(Camera.Parameters parameters, Point point) {
        Point a = m11033a(parameters.getSupportedPreviewSizes(), point);
        return a == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : a;
    }

    /* renamed from: a */
    public static Point m11033a(List<Camera.Size> list, Point point) {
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
