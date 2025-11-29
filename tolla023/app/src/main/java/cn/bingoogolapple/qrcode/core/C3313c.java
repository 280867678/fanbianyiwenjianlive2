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
final class C3313c {

    /* renamed from: a */
    private final Context f13524a;

    /* renamed from: b */
    private Point f13525b;

    /* renamed from: c */
    private Point f13526c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3313c(Context context) {
        this.f13524a = context;
    }

    /* renamed from: a */
    private static Point m15595a(List<Camera.Size> list, Point point) {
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
    private int m15593c() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i = 0;
        Camera.getCameraInfo(0, cameraInfo);
        WindowManager windowManager = (WindowManager) this.f13524a.getSystemService("window");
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
    private static Point m15592d(Camera.Parameters parameters, Point point) {
        Point m15595a = m15595a(parameters.getSupportedPreviewSizes(), point);
        return m15595a == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : m15595a;
    }

    /* renamed from: f */
    private int[] m15590f(Camera camera, float f) {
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
    public Point m15594b() {
        return this.f13525b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m15591e(Camera camera) {
        Point point;
        Point m15602j = C3311a.m15602j(this.f13524a);
        Point point2 = new Point();
        point2.x = m15602j.x;
        point2.y = m15602j.y;
        if (C3311a.m15599m(this.f13524a)) {
            point2.x = m15602j.y;
            point2.y = m15602j.x;
        }
        this.f13526c = m15592d(camera.getParameters(), point2);
        if (C3311a.m15599m(this.f13524a)) {
            Point point3 = this.f13526c;
            point = new Point(point3.y, point3.x);
        } else {
            point = this.f13526c;
        }
        this.f13525b = point;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void m15589g(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        Point point = this.f13526c;
        parameters.setPreviewSize(point.x, point.y);
        int[] m15590f = m15590f(camera, 60.0f);
        if (m15590f != null) {
            parameters.setPreviewFpsRange(m15590f[0], m15590f[1]);
        }
        camera.setDisplayOrientation(m15593c());
        camera.setParameters(parameters);
    }
}
