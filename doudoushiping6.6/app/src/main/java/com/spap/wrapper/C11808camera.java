package com.spap.wrapper;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;

/* renamed from: com.spap.wrapper.camera */
/* loaded from: classes5.dex */
public class C11808camera implements SurfaceTexture.OnFrameAvailableListener, Camera.PreviewCallback {

    /* renamed from: k */
    static int f40073k = -1;

    /* renamed from: l */
    static int f40074l = -1;

    /* renamed from: m */
    static int f40075m;

    /* renamed from: a */
    int f40076a;

    /* renamed from: b */
    int f40077b;

    /* renamed from: c */
    int f40078c;

    /* renamed from: d */
    Camera f40079d;

    /* renamed from: e */
    Camera.Size f40080e;

    /* renamed from: f */
    SurfaceTexture f40081f;

    /* renamed from: h */
    int f40083h;

    /* renamed from: i */
    int f40084i;

    /* renamed from: g */
    float f40082g = 0.0f;

    /* renamed from: j */
    int f40085j = 0;

    public static native void sendresult(int i, byte[] bArr, int i2, int i3);

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (this.f40078c == 0 && this.f40077b > 0) {
            try {
                this.f40081f.updateTexImage();
            } catch (Exception unused) {
            }
            this.f40077b = 0;
        }
        sendresult(this.f40076a, bArr, this.f40080e.width, this.f40080e.height);
    }

    /* renamed from: a */
    public int m32768a() {
        if (this.f40077b <= 0) {
            return 0;
        }
        try {
            this.f40081f.updateTexImage();
        } catch (Exception unused) {
        }
        this.f40077b = 0;
        return 1;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f40077b = 1;
    }

    /* renamed from: a */
    public int m32767a(double d) {
        if (d == 0.0d) {
            return 0;
        }
        double d2 = this.f40082g;
        Double.isNaN(d2);
        int exposureCompensation = ((int) (d / d2)) + this.f40079d.getParameters().getExposureCompensation();
        int i = this.f40084i;
        if (exposureCompensation > i) {
            exposureCompensation = i;
        }
        int i2 = this.f40083h;
        if (exposureCompensation < i2) {
            exposureCompensation = i2;
        }
        Camera.Parameters parameters = this.f40079d.getParameters();
        parameters.setExposureCompensation(exposureCompensation);
        this.f40079d.setParameters(parameters);
        return exposureCompensation;
    }

    /* renamed from: a */
    public int m32766a(int i, int i2, int i3, int i4, int i5, int i6) {
        if (this.f40079d == null) {
            this.f40079d = Camera.open(i);
            this.f40076a = i;
        }
        if (this.f40079d == null) {
            return 0;
        }
        try {
            if (this.f40081f == null) {
                this.f40081f = new SurfaceTexture(i5);
            }
            this.f40079d.setPreviewCallback(this);
            this.f40081f.setOnFrameAvailableListener(this);
            this.f40079d.setPreviewTexture(this.f40081f);
            Camera.Parameters parameters = this.f40079d.getParameters();
            parameters.setPreviewFormat(17);
            if (!(i2 == 0 || i3 == 0)) {
                parameters.setPreviewSize(i2, i3);
            }
            if (i4 != 0) {
                parameters.setPreviewFrameRate(i4);
            }
            this.f40079d.setParameters(parameters);
            this.f40079d.startPreview();
            this.f40080e = this.f40079d.getParameters().getPreviewSize();
            this.f40078c = i6;
            this.f40082g = this.f40079d.getParameters().getExposureCompensationStep();
            this.f40083h = this.f40079d.getParameters().getMinExposureCompensation();
            this.f40084i = this.f40079d.getParameters().getMaxExposureCompensation();
            return 1;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: b */
    public int m32765b() {
        Camera camera = this.f40079d;
        if (camera == null) {
            return 0;
        }
        camera.stopPreview();
        this.f40079d.release();
        this.f40079d = null;
        return 1;
    }

    /* renamed from: c */
    public static final void m32764c() {
        if (f40075m == 0) {
            f40075m = 1;
            int numberOfCameras = Camera.getNumberOfCameras();
            for (int i = 0; i < numberOfCameras; i++) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i, cameraInfo);
                if (f40073k < 0 && cameraInfo.facing == 1) {
                    f40073k = i;
                }
                if (f40074l < 0 && cameraInfo.facing == 0) {
                    f40074l = i;
                }
            }
        }
    }

    /* renamed from: d */
    public static final int m32763d() {
        m32764c();
        return f40073k;
    }

    /* renamed from: e */
    public static final int m32762e() {
        m32764c();
        return f40074l;
    }
}
