package com.tencent.liteav.capturer;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Build;
import android.support.v4.app.NotificationManagerCompat;
import com.tencent.liteav.basic.f.b;
import com.tencent.liteav.basic.log.TXCLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Marker;

/* compiled from: TXCCameraCapturer.java */
/* loaded from: classes3.dex */
public class a implements Camera.AutoFocusCallback, Camera.ErrorCallback {
    private static final String c = a.class.getSimpleName();
    private Camera d;
    private int g;
    private int i;
    private int j;
    private int k;
    private int l;
    private SurfaceTexture m;
    private boolean n;
    private boolean o;
    private boolean p;

    /* renamed from: a  reason: collision with root package name */
    private Matrix f980a = new Matrix();

    /* renamed from: b  reason: collision with root package name */
    private int f981b = 0;
    private boolean e = true;
    private int f = 15;
    private int h = 1;
    private boolean q = false;

    public void a(SurfaceTexture surfaceTexture) {
        this.m = surfaceTexture;
    }

    public boolean a(boolean z) {
        this.p = z;
        Camera camera = this.d;
        if (camera == null) {
            return false;
        }
        boolean z2 = true;
        Camera.Parameters parameters = camera.getParameters();
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (z) {
            try {
                if (supportedFlashModes != null && supportedFlashModes.contains("torch")) {
                    TXCLog.i(c, "set FLASH_MODE_TORCH");
                    parameters.setFlashMode("torch");
                    this.d.setParameters(parameters);
                    return z2;
                }
                this.d.setParameters(parameters);
                return z2;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
            z2 = false;
        } else {
            if (supportedFlashModes != null && supportedFlashModes.contains("off")) {
                TXCLog.i(c, "set FLASH_MODE_OFF");
                parameters.setFlashMode("off");
                this.d.setParameters(parameters);
                return z2;
            }
            z2 = false;
            this.d.setParameters(parameters);
            return z2;
        }
    }

    public void a(int i) {
        this.g = i;
    }

    public void b(int i) {
        this.f = i;
    }

    public void a(float f, float f2) {
        if (this.q) {
            try {
                this.d.cancelAutoFocus();
                Camera.Parameters parameters = this.d.getParameters();
                if (this.n) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new Camera.Area(a(f, f2, 2.0f), 1000));
                    parameters.setFocusAreas(arrayList);
                }
                if (this.o) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new Camera.Area(a(f, f2, 3.0f), 1000));
                    parameters.setMeteringAreas(arrayList2);
                }
                this.d.setParameters(parameters);
                this.d.autoFocus(this);
            } catch (Exception unused) {
            }
        }
    }

    public void b(boolean z) {
        this.q = z;
    }

    private Rect a(float f, float f2, float f3) {
        float f4 = f3 * 200.0f;
        if (this.e) {
            f = 1.0f - f;
        }
        for (int i = 0; i < this.k / 90; i++) {
            float f5 = -(f - 0.5f);
            f = (-(-(f2 - 0.5f))) + 0.5f;
            f2 = f5 + 0.5f;
        }
        int i2 = (int) ((f * 2000.0f) - 1000.0f);
        int i3 = (int) ((f2 * 2000.0f) - 1000.0f);
        if (i2 < -1000) {
            i2 = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        }
        if (i3 < -1000) {
            i3 = NotificationManagerCompat.IMPORTANCE_UNSPECIFIED;
        }
        int i4 = (int) f4;
        int i5 = i2 + i4;
        int i6 = i4 + i3;
        if (i5 > 1000) {
            i5 = 1000;
        }
        if (i6 > 1000) {
            i6 = 1000;
        }
        return new Rect(i2, i3, i5, i6);
    }

    public int a() {
        Camera camera = this.d;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            if (parameters.getMaxZoom() > 0 && parameters.isZoomSupported()) {
                return parameters.getMaxZoom();
            }
        }
        return 0;
    }

    public boolean c(int i) {
        Camera camera = this.d;
        if (camera == null) {
            return false;
        }
        Camera.Parameters parameters = camera.getParameters();
        if (parameters.getMaxZoom() <= 0 || !parameters.isZoomSupported()) {
            TXCLog.e(c, "camera not support zoom!");
            return false;
        } else if (i < 0 || i > parameters.getMaxZoom()) {
            String str = c;
            TXCLog.e(str, "invalid zoom value : " + i + ", while max zoom is " + parameters.getMaxZoom());
            return false;
        } else {
            try {
                parameters.setZoom(i);
                this.d.setParameters(parameters);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    public void a(float f) {
        if (this.d != null) {
            if (f > 1.0f) {
                f = 1.0f;
            }
            if (f < -1.0f) {
                f = -1.0f;
            }
            Camera.Parameters parameters = this.d.getParameters();
            int minExposureCompensation = parameters.getMinExposureCompensation();
            int maxExposureCompensation = parameters.getMaxExposureCompensation();
            if (minExposureCompensation == 0 || maxExposureCompensation == 0) {
                TXCLog.e(c, "camera not support setExposureCompensation!");
            } else {
                int d = b.a().d();
                float f2 = maxExposureCompensation;
                float f3 = f * f2;
                if (d != 0 && d <= maxExposureCompensation && d >= minExposureCompensation) {
                    TXCLog.d(c, "camera setExposureCompensation: " + d);
                    parameters.setExposureCompensation(d);
                } else if (f3 <= f2 && f3 >= minExposureCompensation) {
                    TXCLog.d(c, "camera setExposureCompensation: " + f3);
                    parameters.setExposureCompensation((int) f3);
                }
            }
            try {
                this.d.setParameters(parameters);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void d(int i) {
        this.h = i;
        this.k = (((this.l - 90) + (this.h * 90)) + 360) % 360;
    }

    public int c(boolean z) {
        try {
            if (this.m == null) {
                return -2;
            }
            if (this.d != null) {
                b();
            }
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < Camera.getNumberOfCameras(); i3++) {
                Camera.getCameraInfo(i3, cameraInfo);
                TXCLog.i(c, "camera index " + i3 + ", facing = " + cameraInfo.facing);
                if (cameraInfo.facing == 1) {
                    i = i3;
                }
                if (cameraInfo.facing == 0) {
                    i2 = i3;
                }
            }
            TXCLog.i(c, "camera front, id = " + i);
            TXCLog.i(c, "camera back , id = " + i2);
            if (i == -1 && i2 != -1) {
                i = i2;
            }
            if (i2 == -1 && i != -1) {
                i2 = i;
            }
            this.e = z;
            if (this.e) {
                this.d = Camera.open(i);
            } else {
                this.d = Camera.open(i2);
            }
            Camera.Parameters parameters = this.d.getParameters();
            List<String> supportedFocusModes = parameters.getSupportedFocusModes();
            if (this.q && supportedFocusModes != null && supportedFocusModes.contains("auto")) {
                TXCLog.i(c, "support FOCUS_MODE_AUTO");
                parameters.setFocusMode("auto");
            } else if (supportedFocusModes != null && supportedFocusModes.contains("continuous-video")) {
                TXCLog.i(c, "support FOCUS_MODE_CONTINUOUS_VIDEO");
                parameters.setFocusMode("continuous-video");
            }
            if (Build.VERSION.SDK_INT >= 14) {
                if (parameters.getMaxNumFocusAreas() > 0) {
                    this.n = true;
                }
                if (parameters.getMaxNumMeteringAreas() > 0) {
                    this.o = true;
                }
            }
            String str = "";
            List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
            if (supportedPreviewSizes != null) {
                String str2 = str;
                for (int i4 = 0; i4 < supportedPreviewSizes.size(); i4++) {
                    Camera.Size size = supportedPreviewSizes.get(i4);
                    str2 = str2 + String.format("camera supported preview size %d x %d\n", Integer.valueOf(size.width), Integer.valueOf(size.height));
                }
                str = str2;
            }
            C0079a e = e(this.g);
            if (e == null) {
                this.d.release();
                this.d = null;
                TXCLog.d(c, "不支持的视频分辨率");
                return -3;
            }
            TXCLog.i(c, str + String.format("choose preview size %d x %d ", Integer.valueOf(e.f983a), Integer.valueOf(e.f984b)));
            this.i = e.f983a;
            this.j = e.f984b;
            parameters.setPreviewSize(e.f983a, e.f984b);
            int[] g = g(this.f);
            if (g != null) {
                parameters.setPreviewFpsRange(g[0], g[1]);
            } else {
                parameters.setPreviewFrameRate(f(this.f));
            }
            if (!this.e) {
                i = i2;
            }
            this.l = h(i);
            this.k = (((this.l - 90) + (this.h * 90)) + 360) % 360;
            this.d.setDisplayOrientation(0);
            this.d.setPreviewTexture(this.m);
            this.d.setParameters(parameters);
            this.d.setErrorCallback(this);
            this.d.startPreview();
            return 0;
        } catch (IOException e2) {
            e2.printStackTrace();
            return -1;
        } catch (Exception e3) {
            e3.printStackTrace();
            return -1;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.graphics.SurfaceTexture, android.hardware.Camera] */
    public void b() {
        Camera camera = this.d;
        if (camera != null) {
            try {
                try {
                    camera.setErrorCallback(null);
                    this.d.setPreviewCallback(null);
                    this.d.stopPreview();
                    this.d.release();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                this.d = null;
                this.m = null;
            }
        }
    }

    public int c() {
        return this.k;
    }

    public boolean d() {
        return this.e;
    }

    public int e() {
        return this.i;
    }

    public int f() {
        return this.j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private C0079a e(int i) {
        List<Camera.Size> supportedPreviewSizes = this.d.getParameters().getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        switch (i) {
            case 1:
            case 2:
            case 4:
                arrayList.add(new C0079a(640, 360));
                arrayList.add(new C0079a(768, 432));
                arrayList.add(new C0079a(960, 544));
                arrayList.add(new C0079a(960, 540));
                arrayList.add(new C0079a(800, 480));
                arrayList.add(new C0079a(640, 480));
                arrayList.add(new C0079a(960, 720));
                arrayList.add(new C0079a(1280, 720));
                break;
            case 3:
                arrayList.add(new C0079a(480, 320));
                arrayList.add(new C0079a(640, 360));
                arrayList.add(new C0079a(640, 480));
                arrayList.add(new C0079a(768, 432));
                break;
            case 5:
                arrayList.add(new C0079a(960, 544));
                arrayList.add(new C0079a(960, 540));
                arrayList.add(new C0079a(960, 720));
                arrayList.add(new C0079a(1280, 720));
                arrayList.add(new C0079a(800, 480));
                arrayList.add(new C0079a(640, 360));
                arrayList.add(new C0079a(640, 480));
                break;
            case 6:
                arrayList.add(new C0079a(1280, 720));
                arrayList.add(new C0079a(1920, 1088));
                arrayList.add(new C0079a(1920, 1080));
                arrayList.add(new C0079a(960, 544));
                arrayList.add(new C0079a(960, 540));
                arrayList.add(new C0079a(960, 720));
                arrayList.add(new C0079a(800, 480));
                arrayList.add(new C0079a(640, 360));
                arrayList.add(new C0079a(640, 480));
                arrayList.add(new C0079a(480, 320));
                arrayList.add(new C0079a(640, 360));
                arrayList.add(new C0079a(640, 480));
                arrayList.add(new C0079a(768, 432));
                break;
            case 7:
                arrayList.add(new C0079a(1920, 1088));
                arrayList.add(new C0079a(1920, 1080));
                arrayList.add(new C0079a(1280, 720));
                arrayList.add(new C0079a(960, 544));
                arrayList.add(new C0079a(960, 540));
                arrayList.add(new C0079a(960, 720));
                arrayList.add(new C0079a(800, 480));
                arrayList.add(new C0079a(768, 432));
                arrayList.add(new C0079a(640, 360));
                arrayList.add(new C0079a(640, 480));
                break;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            C0079a aVar = (C0079a) arrayList.get(i2);
            for (int i3 = 0; i3 < supportedPreviewSizes.size(); i3++) {
                Camera.Size size = supportedPreviewSizes.get(i3);
                if (size.width == aVar.f983a && size.height == aVar.f984b) {
                    String str = c;
                    TXCLog.w(str, "wanted:" + aVar.f983a + Marker.ANY_MARKER + aVar.f984b);
                    return aVar;
                }
            }
        }
        return null;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z, Camera camera) {
        if (z) {
            TXCLog.i(c, "AUTO focus success");
        } else {
            TXCLog.i(c, "AUTO focus failed");
        }
    }

    @Override // android.hardware.Camera.ErrorCallback
    public void onError(int i, Camera camera) {
        String str = c;
        TXCLog.w(str, "camera catch error " + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TXCCameraCapturer.java */
    /* renamed from: com.tencent.liteav.capturer.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class C0079a {

        /* renamed from: a  reason: collision with root package name */
        public int f983a;

        /* renamed from: b  reason: collision with root package name */
        public int f984b;

        C0079a(int i, int i2) {
            this.f983a = 1280;
            this.f984b = 720;
            this.f983a = i;
            this.f984b = i2;
        }
    }

    private int f(int i) {
        List<Integer> supportedPreviewFrameRates = this.d.getParameters().getSupportedPreviewFrameRates();
        if (supportedPreviewFrameRates == null) {
            TXCLog.e(c, "getSupportedFPS error");
            return 1;
        }
        int intValue = supportedPreviewFrameRates.get(0).intValue();
        for (int i2 = 0; i2 < supportedPreviewFrameRates.size(); i2++) {
            int intValue2 = supportedPreviewFrameRates.get(i2).intValue();
            if (Math.abs(intValue2 - i) - Math.abs(intValue - i) < 0) {
                intValue = intValue2;
            }
        }
        String str = c;
        TXCLog.i(str, "choose fpts=" + intValue);
        return intValue;
    }

    private int[] g(int i) {
        int i2 = i * 1000;
        String str = "camera supported preview fps range: wantFPS = " + i2 + "\n";
        List<int[]> supportedPreviewFpsRange = this.d.getParameters().getSupportedPreviewFpsRange();
        if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.size() <= 0) {
            return null;
        }
        int[] iArr = supportedPreviewFpsRange.get(0);
        Collections.sort(supportedPreviewFpsRange, new Comparator<int[]>() { // from class: com.tencent.liteav.capturer.a.1
            /* renamed from: a */
            public int compare(int[] iArr2, int[] iArr3) {
                return iArr2[1] - iArr3[1];
            }
        });
        for (int[] iArr2 : supportedPreviewFpsRange) {
            str = str + "camera supported preview fps range: " + iArr2[0] + " - " + iArr2[1] + "\n";
        }
        Iterator<int[]> it2 = supportedPreviewFpsRange.iterator();
        while (it2.hasNext()) {
            iArr = it2.next();
            if (iArr[0] <= i2 && i2 <= iArr[1]) {
                break;
            }
        }
        TXCLog.i(c, str + "choose preview fps range: " + iArr[0] + " - " + iArr[1]);
        return iArr;
    }

    private int h(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        if (cameraInfo.facing == 1) {
            return (360 - cameraInfo.orientation) % 360;
        }
        return (cameraInfo.orientation + 360) % 360;
    }
}
