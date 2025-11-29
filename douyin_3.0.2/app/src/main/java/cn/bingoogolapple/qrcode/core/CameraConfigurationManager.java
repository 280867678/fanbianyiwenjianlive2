package cn.bingoogolapple.qrcode.core;

import android.content.Context;
import android.graphics.Point;
import android.hardware.Camera;
import android.view.WindowManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.Debug;

/* renamed from: cn.bingoogolapple.qrcode.core.c */
/* loaded from: classes.dex */
final class CameraConfigurationManager {

    /* renamed from: a */
    private final Context f9069a;

    /* renamed from: b */
    private Point f9070b;

    /* renamed from: c */
    private Point f9071c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CameraConfigurationManager(Context context) {
        this.f9069a = context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m29650a(Camera camera) {
        Point b = BGAQRCodeUtil.m29658b(this.f9069a);
        Point point = new Point();
        point.x = b.x;
        point.y = b.y;
        if (BGAQRCodeUtil.m29666a(this.f9069a)) {
            point.x = b.y;
            point.y = b.x;
        }
        this.f9071c = m29651a(camera.getParameters(), point);
        if (BGAQRCodeUtil.m29666a(this.f9069a)) {
            this.f9070b = new Point(this.f9071c.y, this.f9071c.x);
        } else {
            this.f9070b = this.f9071c;
        }
    }

    /* renamed from: e */
    private static boolean m29641e(Camera camera) {
        return m29647a(camera.getParameters().getSupportedFocusModes(), Debug.f31904c) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public Point m29652a() {
        return this.f9070b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m29644b(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        parameters.setPreviewSize(this.f9071c.x, this.f9071c.y);
        int[] a = m29649a(camera, 60.0f);
        if (a != null) {
            parameters.setPreviewFpsRange(a[0], a[1]);
        }
        camera.setDisplayOrientation(m29645b());
        camera.setParameters(parameters);
    }

    /* renamed from: a */
    private int[] m29649a(Camera camera, float f) {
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
    public void m29643c(Camera camera) {
        m29648a(camera, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m29642d(Camera camera) {
        m29648a(camera, false);
    }

    /* renamed from: a */
    private void m29648a(Camera camera, boolean z) {
        String str;
        Camera.Parameters parameters = camera.getParameters();
        if (z) {
            str = m29647a(parameters.getSupportedFlashModes(), "torch", Debug.f31905d);
        } else {
            str = m29647a(parameters.getSupportedFlashModes(), Debug.f31906e);
        }
        if (str != null) {
            parameters.setFlashMode(str);
        }
        camera.setParameters(parameters);
    }

    /* renamed from: a */
    private static String m29647a(Collection<String> collection, String... strArr) {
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
    private int m29645b() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int i = 0;
        Camera.getCameraInfo(0, cameraInfo);
        WindowManager windowManager = (WindowManager) this.f9069a.getSystemService("window");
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
    private static Point m29651a(Camera.Parameters parameters, Point point) {
        Point a = m29646a(parameters.getSupportedPreviewSizes(), point);
        return a == null ? new Point((point.x >> 3) << 3, (point.y >> 3) << 3) : a;
    }

    /* renamed from: a */
    private static Point m29646a(List<Camera.Size> list, Point point) {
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
