package cn.bingoogolapple.qrcode.core;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.view.WindowManager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Iterator;
import java.util.List;

/* renamed from: cn.bingoogolapple.qrcode.core.c */
/* loaded from: classes.dex */
final class C3252c {

    /* renamed from: a */
    private final Context f13382a;

    /* renamed from: b */
    private Point f13383b;

    /* renamed from: c */
    private Point f13384c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3252c(Context context) {
        this.f13382a = context;
    }

    /* renamed from: a */
    private static Point m14658a(List<Camera.Size> list, Point point) {
        Iterator<Camera.Size> it = list.iterator();
        int i = 0;
        int i2 = 0;
        int i3 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Camera.Size next = it.next();
            int i4 = next.width;
            int i5 = next.height;
            int abs = Math.abs(i4 - point.x) + Math.abs(i5 - point.y);
            if (abs == 0) {
                i2 = i5;
                i = i4;
                break;
            } else if (abs < i3) {
                i2 = i5;
                i = i4;
                i3 = abs;
            }
        }
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        return new Point(i, i2);
    }

    /* renamed from: c */
    private int m14656c() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i = 0;
        Camera.getCameraInfo(0, cameraInfo);
        WindowManager windowManager = (WindowManager) this.f13382a.getSystemService("window");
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
                i = SubsamplingScaleImageView.ORIENTATION_270;
            }
        }
        int i2 = cameraInfo.facing;
        int i3 = cameraInfo.orientation;
        return (i2 == 1 ? 360 - ((i3 + i) % 360) : (i3 - i) + 360) % 360;
    }

    /* renamed from: d */
    private static Point m14655d(Camera.Parameters parameters, Point point) {
        Point m14658a = m14658a(parameters.getSupportedPreviewSizes(), point);
        return m14658a == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : m14658a;
    }

    /* renamed from: f */
    private int[] m14653f(Camera camera, float f) {
        int i = (int) (f * 1000.0f);
        int[] iArr = null;
        int i2 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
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
    /* renamed from: b */
    public Point m14657b() {
        return this.f13383b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m14654e(Camera camera) {
        Point point;
        Point m14665j = C3250a.m14665j(this.f13382a);
        Point point2 = new Point();
        point2.x = m14665j.x;
        point2.y = m14665j.y;
        if (C3250a.m14662m(this.f13382a)) {
            point2.x = m14665j.y;
            point2.y = m14665j.x;
        }
        this.f13384c = m14655d(camera.getParameters(), point2);
        if (C3250a.m14662m(this.f13382a)) {
            Point point3 = this.f13384c;
            point = new Point(point3.y, point3.x);
        } else {
            point = this.f13384c;
        }
        this.f13383b = point;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m14652g(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        Point point = this.f13384c;
        parameters.setPreviewSize(point.x, point.y);
        int[] m14653f = m14653f(camera, 60.0f);
        if (m14653f != null) {
            parameters.setPreviewFpsRange(m14653f[0], m14653f[1]);
        }
        camera.setDisplayOrientation(m14656c());
        camera.setParameters(parameters);
    }
}
