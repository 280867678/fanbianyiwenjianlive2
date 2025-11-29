package p272cn.bingoogolapple.qrcode.core;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.view.WindowManager;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.Iterator;
import java.util.List;

/* renamed from: cn.bingoogolapple.qrcode.core.c */
/* loaded from: classes.dex */
final class C3234c {

    /* renamed from: a */
    private final Context f13376a;

    /* renamed from: b */
    private Point f13377b;

    /* renamed from: c */
    private Point f13378c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3234c(Context context) {
        this.f13376a = context;
    }

    /* renamed from: a */
    private static Point m15136a(List<Camera.Size> list, Point point) {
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
    private int m15137c() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i = 0;
        Camera.getCameraInfo(0, cameraInfo);
        WindowManager windowManager = (WindowManager) this.f13376a.getSystemService("window");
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
    private static Point m15138d(Camera.Parameters parameters, Point point) {
        Point m15136a = m15136a(parameters.getSupportedPreviewSizes(), point);
        return m15136a == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : m15136a;
    }

    /* renamed from: f */
    private int[] m15139f(Camera camera, float f) {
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
    public Point mo10848b() {
        return this.f13377b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo10849e(Camera camera) {
        Point point;
        Point m15129j = C3232a.m15129j(this.f13376a);
        Point point2 = new Point();
        point2.x = m15129j.x;
        point2.y = m15129j.y;
        if (C3232a.m15132m(this.f13376a)) {
            point2.x = m15129j.y;
            point2.y = m15129j.x;
        }
        this.f13378c = m15138d(camera.getParameters(), point2);
        if (C3232a.m15132m(this.f13376a)) {
            Point point3 = this.f13378c;
            point = new Point(point3.y, point3.x);
        } else {
            point = this.f13378c;
        }
        this.f13377b = point;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public void mo10850g(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        Point point = this.f13378c;
        parameters.setPreviewSize(point.x, point.y);
        int[] m15139f = m15139f(camera, 60.0f);
        if (m15139f != null) {
            parameters.setPreviewFpsRange(m15139f[0], m15139f[1]);
        }
        camera.setDisplayOrientation(m15137c());
        camera.setParameters(parameters);
    }
}
