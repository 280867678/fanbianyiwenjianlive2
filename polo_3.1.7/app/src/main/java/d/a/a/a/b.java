package d.a.a.a;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.view.WindowManager;
import java.util.Iterator;
import java.util.List;

/* compiled from: CameraConfigurationManager.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7495a;

    /* renamed from: b  reason: collision with root package name */
    public Point f7496b;

    /* renamed from: c  reason: collision with root package name */
    public Point f7497c;

    public b(Context context) {
        this.f7495a = context;
    }

    public void a(Camera camera) {
        Point a2 = a.a(this.f7495a);
        Point point = new Point();
        point.x = a2.x;
        point.y = a2.y;
        if (a.c(this.f7495a)) {
            point.x = a2.y;
            point.y = a2.x;
        }
        this.f7497c = a(camera.getParameters(), point);
        if (a.c(this.f7495a)) {
            Point point2 = this.f7497c;
            this.f7496b = new Point(point2.y, point2.x);
            return;
        }
        this.f7496b = this.f7497c;
    }

    public void b(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        Point point = this.f7497c;
        parameters.setPreviewSize(point.x, point.y);
        int[] a2 = a(camera, 60.0f);
        if (a2 != null) {
            parameters.setPreviewFpsRange(a2[0], a2[1]);
        }
        camera.setDisplayOrientation(b());
        camera.setParameters(parameters);
    }

    public final int b() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i2 = 0;
        Camera.getCameraInfo(0, cameraInfo);
        WindowManager windowManager = (WindowManager) this.f7495a.getSystemService("window");
        if (windowManager == null) {
            return 0;
        }
        int rotation = windowManager.getDefaultDisplay().getRotation();
        if (rotation != 0) {
            if (rotation == 1) {
                i2 = 90;
            } else if (rotation == 2) {
                i2 = 180;
            } else if (rotation == 3) {
                i2 = 270;
            }
        }
        if (cameraInfo.facing == 1) {
            return (360 - ((cameraInfo.orientation + i2) % 360)) % 360;
        }
        return ((cameraInfo.orientation - i2) + 360) % 360;
    }

    public Point a() {
        return this.f7496b;
    }

    public final int[] a(Camera camera, float f2) {
        int i2 = (int) (f2 * 1000.0f);
        int[] iArr = null;
        int i3 = Integer.MAX_VALUE;
        for (int[] iArr2 : camera.getParameters().getSupportedPreviewFpsRange()) {
            int abs = Math.abs(i2 - iArr2[0]) + Math.abs(i2 - iArr2[1]);
            if (abs < i3) {
                iArr = iArr2;
                i3 = abs;
            }
        }
        return iArr;
    }

    public static Point a(Camera.Parameters parameters, Point point) {
        Point a2 = a(parameters.getSupportedPreviewSizes(), point);
        return a2 == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : a2;
    }

    public static Point a(List<Camera.Size> list, Point point) {
        Iterator<Camera.Size> it = list.iterator();
        int i2 = 0;
        int i3 = Integer.MAX_VALUE;
        int i4 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Camera.Size next = it.next();
            int i5 = next.width;
            int i6 = next.height;
            int abs = Math.abs(i5 - point.x) + Math.abs(i6 - point.y);
            if (abs == 0) {
                i4 = i6;
                i2 = i5;
                break;
            } else if (abs < i3) {
                i4 = i6;
                i2 = i5;
                i3 = abs;
            }
        }
        if (i2 <= 0 || i4 <= 0) {
            return null;
        }
        return new Point(i2, i4);
    }
}
