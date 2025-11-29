package com.tencent.liteav.capturer;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Build;
import com.one.cucumber.utils.C10678bc;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p364f.C12451b;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.tencent.liteav.capturer.a */
/* loaded from: classes5.dex */
public class C12576a implements Camera.AutoFocusCallback, Camera.ErrorCallback {

    /* renamed from: c */
    private static final String f43386c = "a";

    /* renamed from: d */
    private Camera f43389d;

    /* renamed from: g */
    private int f43392g;

    /* renamed from: i */
    private int f43394i;

    /* renamed from: j */
    private int f43395j;

    /* renamed from: k */
    private int f43396k;

    /* renamed from: l */
    private int f43397l;

    /* renamed from: m */
    private SurfaceTexture f43398m;

    /* renamed from: n */
    private boolean f43399n;

    /* renamed from: o */
    private boolean f43400o;

    /* renamed from: p */
    private boolean f43401p;

    /* renamed from: a */
    private Matrix f43387a = new Matrix();

    /* renamed from: b */
    private int f43388b = 0;

    /* renamed from: e */
    private boolean f43390e = true;

    /* renamed from: f */
    private int f43391f = 15;

    /* renamed from: h */
    private int f43393h = 1;

    /* renamed from: q */
    private boolean f43402q = false;

    /* renamed from: a */
    public void m29404a(SurfaceTexture surfaceTexture) {
        this.f43398m = surfaceTexture;
    }

    /* renamed from: a */
    public boolean m29403a(boolean z) {
        this.f43401p = z;
        Camera camera = this.f43389d;
        if (camera == null) {
            return false;
        }
        boolean z2 = true;
        Camera.Parameters parameters = camera.getParameters();
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        if (z) {
            try {
                if (supportedFlashModes != null && supportedFlashModes.contains("torch")) {
                    TXCLog.m29915i(f43386c, "set FLASH_MODE_TORCH");
                    parameters.setFlashMode("torch");
                    this.f43389d.setParameters(parameters);
                    return z2;
                }
                this.f43389d.setParameters(parameters);
                return z2;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
            z2 = false;
        } else {
            if (supportedFlashModes != null && supportedFlashModes.contains("off")) {
                TXCLog.m29915i(f43386c, "set FLASH_MODE_OFF");
                parameters.setFlashMode("off");
                this.f43389d.setParameters(parameters);
                return z2;
            }
            z2 = false;
            this.f43389d.setParameters(parameters);
            return z2;
        }
    }

    /* renamed from: a */
    public void m29405a(int i) {
        this.f43392g = i;
    }

    /* renamed from: b */
    public void m29401b(int i) {
        this.f43391f = i;
    }

    /* renamed from: a */
    public void m29407a(float f, float f2) {
        if (this.f43402q) {
            try {
                this.f43389d.cancelAutoFocus();
                Camera.Parameters parameters = this.f43389d.getParameters();
                if (this.f43399n) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new Camera.Area(m29406a(f, f2, 2.0f), 1000));
                    parameters.setFocusAreas(arrayList);
                }
                if (this.f43400o) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new Camera.Area(m29406a(f, f2, 3.0f), 1000));
                    parameters.setMeteringAreas(arrayList2);
                }
                this.f43389d.setParameters(parameters);
                this.f43389d.autoFocus(this);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    public void m29400b(boolean z) {
        this.f43402q = z;
    }

    /* renamed from: a */
    private Rect m29406a(float f, float f2, float f3) {
        float f4 = f3 * 200.0f;
        if (this.f43390e) {
            f = 1.0f - f;
        }
        for (int i = 0; i < this.f43396k / 90; i++) {
            float f5 = -(f - 0.5f);
            f = (-(-(f2 - 0.5f))) + 0.5f;
            f2 = f5 + 0.5f;
        }
        int i2 = (int) ((f * 2000.0f) - 1000.0f);
        int i3 = (int) ((f2 * 2000.0f) - 1000.0f);
        if (i2 < -1000) {
            i2 = -1000;
        }
        if (i3 < -1000) {
            i3 = -1000;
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

    /* renamed from: a */
    public int m29409a() {
        Camera camera = this.f43389d;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            if (parameters.getMaxZoom() > 0 && parameters.isZoomSupported()) {
                return parameters.getMaxZoom();
            }
        }
        return 0;
    }

    /* renamed from: c */
    public boolean m29398c(int i) {
        Camera camera = this.f43389d;
        if (camera == null) {
            return false;
        }
        Camera.Parameters parameters = camera.getParameters();
        if (parameters.getMaxZoom() <= 0 || !parameters.isZoomSupported()) {
            TXCLog.m29916e(f43386c, "camera not support zoom!");
            return false;
        } else if (i < 0 || i > parameters.getMaxZoom()) {
            String str = f43386c;
            TXCLog.m29916e(str, "invalid zoom value : " + i + ", while max zoom is " + parameters.getMaxZoom());
            return false;
        } else {
            try {
                parameters.setZoom(i);
                this.f43389d.setParameters(parameters);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }
    }

    /* renamed from: a */
    public void m29408a(float f) {
        if (this.f43389d != null) {
            if (f > 1.0f) {
                f = 1.0f;
            }
            if (f < -1.0f) {
                f = -1.0f;
            }
            Camera.Parameters parameters = this.f43389d.getParameters();
            int minExposureCompensation = parameters.getMinExposureCompensation();
            int maxExposureCompensation = parameters.getMaxExposureCompensation();
            if (minExposureCompensation == 0 || maxExposureCompensation == 0) {
                TXCLog.m29916e(f43386c, "camera not support setExposureCompensation!");
            } else {
                int d = C12451b.m29990a().m29968d();
                float f2 = maxExposureCompensation;
                float f3 = f * f2;
                if (d != 0 && d <= maxExposureCompensation && d >= minExposureCompensation) {
                    TXCLog.m29917d(f43386c, "camera setExposureCompensation: " + d);
                    parameters.setExposureCompensation(d);
                } else if (f3 <= f2 && f3 >= minExposureCompensation) {
                    TXCLog.m29917d(f43386c, "camera setExposureCompensation: " + f3);
                    parameters.setExposureCompensation((int) f3);
                }
            }
            try {
                this.f43389d.setParameters(parameters);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public void m29395d(int i) {
        this.f43393h = i;
        this.f43396k = (((this.f43397l - 90) + (this.f43393h * 90)) + 360) % 360;
    }

    /* renamed from: c */
    public int m29397c(boolean z) {
        try {
            if (this.f43398m == null) {
                return -2;
            }
            if (this.f43389d != null) {
                m29402b();
            }
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < Camera.getNumberOfCameras(); i3++) {
                Camera.getCameraInfo(i3, cameraInfo);
                TXCLog.m29915i(f43386c, "camera index " + i3 + ", facing = " + cameraInfo.facing);
                if (cameraInfo.facing == 1) {
                    i = i3;
                }
                if (cameraInfo.facing == 0) {
                    i2 = i3;
                }
            }
            TXCLog.m29915i(f43386c, "camera front, id = " + i);
            TXCLog.m29915i(f43386c, "camera back , id = " + i2);
            if (i == -1 && i2 != -1) {
                i = i2;
            }
            if (i2 == -1 && i != -1) {
                i2 = i;
            }
            this.f43390e = z;
            if (this.f43390e) {
                this.f43389d = Camera.open(i);
            } else {
                this.f43389d = Camera.open(i2);
            }
            Camera.Parameters parameters = this.f43389d.getParameters();
            List<String> supportedFocusModes = parameters.getSupportedFocusModes();
            if (this.f43402q && supportedFocusModes != null && supportedFocusModes.contains("auto")) {
                TXCLog.m29915i(f43386c, "support FOCUS_MODE_AUTO");
                parameters.setFocusMode("auto");
            } else if (supportedFocusModes != null && supportedFocusModes.contains("continuous-video")) {
                TXCLog.m29915i(f43386c, "support FOCUS_MODE_CONTINUOUS_VIDEO");
                parameters.setFocusMode("continuous-video");
            }
            if (Build.VERSION.SDK_INT >= 14) {
                if (parameters.getMaxNumFocusAreas() > 0) {
                    this.f43399n = true;
                }
                if (parameters.getMaxNumMeteringAreas() > 0) {
                    this.f43400o = true;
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
            C12578a e = m29393e(this.f43392g);
            if (e == null) {
                this.f43389d.release();
                this.f43389d = null;
                TXCLog.m29917d(f43386c, "不支持的视频分辨率");
                return -3;
            }
            TXCLog.m29915i(f43386c, str + String.format("choose preview size %d x %d ", Integer.valueOf(e.f43404a), Integer.valueOf(e.f43405b)));
            this.f43394i = e.f43404a;
            this.f43395j = e.f43405b;
            parameters.setPreviewSize(e.f43404a, e.f43405b);
            int[] g = m29390g(this.f43391f);
            if (g != null) {
                parameters.setPreviewFpsRange(g[0], g[1]);
            } else {
                parameters.setPreviewFrameRate(m29391f(this.f43391f));
            }
            if (!this.f43390e) {
                i = i2;
            }
            this.f43397l = m29389h(i);
            this.f43396k = (((this.f43397l - 90) + (this.f43393h * 90)) + 360) % 360;
            this.f43389d.setDisplayOrientation(0);
            this.f43389d.setPreviewTexture(this.f43398m);
            this.f43389d.setParameters(parameters);
            this.f43389d.setErrorCallback(this);
            this.f43389d.startPreview();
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
    /* renamed from: b */
    public void m29402b() {
        Camera camera = this.f43389d;
        if (camera != null) {
            try {
                try {
                    camera.setErrorCallback(null);
                    this.f43389d.setPreviewCallback(null);
                    this.f43389d.stopPreview();
                    this.f43389d.release();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } finally {
                this.f43389d = null;
                this.f43398m = null;
            }
        }
    }

    /* renamed from: c */
    public int m29399c() {
        return this.f43396k;
    }

    /* renamed from: d */
    public boolean m29396d() {
        return this.f43390e;
    }

    /* renamed from: e */
    public int m29394e() {
        return this.f43394i;
    }

    /* renamed from: f */
    public int m29392f() {
        return this.f43395j;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: e */
    private C12578a m29393e(int i) {
        List<Camera.Size> supportedPreviewSizes = this.f43389d.getParameters().getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        switch (i) {
            case 1:
            case 2:
            case 4:
                arrayList.add(new C12578a(640, 360));
                arrayList.add(new C12578a(Opcodes.FILL_ARRAY_DATA_PAYLOAD, 432));
                arrayList.add(new C12578a(960, 544));
                arrayList.add(new C12578a(960, 540));
                arrayList.add(new C12578a(800, 480));
                arrayList.add(new C12578a(640, 480));
                arrayList.add(new C12578a(960, 720));
                arrayList.add(new C12578a(C10678bc.f36266a, 720));
                break;
            case 3:
                arrayList.add(new C12578a(480, 320));
                arrayList.add(new C12578a(640, 360));
                arrayList.add(new C12578a(640, 480));
                arrayList.add(new C12578a(Opcodes.FILL_ARRAY_DATA_PAYLOAD, 432));
                break;
            case 5:
                arrayList.add(new C12578a(960, 544));
                arrayList.add(new C12578a(960, 540));
                arrayList.add(new C12578a(960, 720));
                arrayList.add(new C12578a(C10678bc.f36266a, 720));
                arrayList.add(new C12578a(800, 480));
                arrayList.add(new C12578a(640, 360));
                arrayList.add(new C12578a(640, 480));
                break;
            case 6:
                arrayList.add(new C12578a(C10678bc.f36266a, 720));
                arrayList.add(new C12578a(1920, 1088));
                arrayList.add(new C12578a(1920, 1080));
                arrayList.add(new C12578a(960, 544));
                arrayList.add(new C12578a(960, 540));
                arrayList.add(new C12578a(960, 720));
                arrayList.add(new C12578a(800, 480));
                arrayList.add(new C12578a(640, 360));
                arrayList.add(new C12578a(640, 480));
                arrayList.add(new C12578a(480, 320));
                arrayList.add(new C12578a(640, 360));
                arrayList.add(new C12578a(640, 480));
                arrayList.add(new C12578a(Opcodes.FILL_ARRAY_DATA_PAYLOAD, 432));
                break;
            case 7:
                arrayList.add(new C12578a(1920, 1088));
                arrayList.add(new C12578a(1920, 1080));
                arrayList.add(new C12578a(C10678bc.f36266a, 720));
                arrayList.add(new C12578a(960, 544));
                arrayList.add(new C12578a(960, 540));
                arrayList.add(new C12578a(960, 720));
                arrayList.add(new C12578a(800, 480));
                arrayList.add(new C12578a(Opcodes.FILL_ARRAY_DATA_PAYLOAD, 432));
                arrayList.add(new C12578a(640, 360));
                arrayList.add(new C12578a(640, 480));
                break;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            C12578a aVar = (C12578a) arrayList.get(i2);
            for (int i3 = 0; i3 < supportedPreviewSizes.size(); i3++) {
                Camera.Size size = supportedPreviewSizes.get(i3);
                if (size.width == aVar.f43404a && size.height == aVar.f43405b) {
                    String str = f43386c;
                    TXCLog.m29913w(str, "wanted:" + aVar.f43404a + "*" + aVar.f43405b);
                    return aVar;
                }
            }
        }
        return null;
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public void onAutoFocus(boolean z, Camera camera) {
        if (z) {
            TXCLog.m29915i(f43386c, "AUTO focus success");
        } else {
            TXCLog.m29915i(f43386c, "AUTO focus failed");
        }
    }

    @Override // android.hardware.Camera.ErrorCallback
    public void onError(int i, Camera camera) {
        String str = f43386c;
        TXCLog.m29913w(str, "camera catch error " + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.liteav.capturer.a$a */
    /* loaded from: classes5.dex */
    public class C12578a {

        /* renamed from: a */
        public int f43404a;

        /* renamed from: b */
        public int f43405b;

        C12578a(int i, int i2) {
            this.f43404a = C10678bc.f36266a;
            this.f43405b = 720;
            this.f43404a = i;
            this.f43405b = i2;
        }
    }

    /* renamed from: f */
    private int m29391f(int i) {
        List<Integer> supportedPreviewFrameRates = this.f43389d.getParameters().getSupportedPreviewFrameRates();
        if (supportedPreviewFrameRates == null) {
            TXCLog.m29916e(f43386c, "getSupportedFPS error");
            return 1;
        }
        int intValue = supportedPreviewFrameRates.get(0).intValue();
        for (int i2 = 0; i2 < supportedPreviewFrameRates.size(); i2++) {
            int intValue2 = supportedPreviewFrameRates.get(i2).intValue();
            if (Math.abs(intValue2 - i) - Math.abs(intValue - i) < 0) {
                intValue = intValue2;
            }
        }
        String str = f43386c;
        TXCLog.m29915i(str, "choose fpts=" + intValue);
        return intValue;
    }

    /* renamed from: g */
    private int[] m29390g(int i) {
        int i2 = i * 1000;
        String str = "camera supported preview fps range: wantFPS = " + i2 + "\n";
        List<int[]> supportedPreviewFpsRange = this.f43389d.getParameters().getSupportedPreviewFpsRange();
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
        TXCLog.m29915i(f43386c, str + "choose preview fps range: " + iArr[0] + " - " + iArr[1]);
        return iArr;
    }

    /* renamed from: h */
    private int m29389h(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(i, cameraInfo);
        if (cameraInfo.facing == 1) {
            return (360 - cameraInfo.orientation) % 360;
        }
        return (cameraInfo.orientation + 360) % 360;
    }
}
