package com.cjt2325.cameralibrary;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.YuvImage;
import android.hardware.Camera;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.MediaRecorder;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.widget.ImageView;
import com.amap.api.maps.utils.SpatialRelationUtil;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.cjt2325.cameralibrary.p261a.ErrorListener;
import com.cjt2325.cameralibrary.p263c.AngleUtil;
import com.cjt2325.cameralibrary.p263c.CameraParamUtil;
import com.cjt2325.cameralibrary.p263c.CheckPermission;
import com.cjt2325.cameralibrary.p263c.DeviceUtil;
import com.cjt2325.cameralibrary.p263c.LogUtil;
import com.cjt2325.cameralibrary.p263c.ScreenUtils;
import com.p416ut.device.AidConstants;
import com.tencent.openqq.protocol.imsdk.im_common;
import com.tencent.qcloud.tim.uikit.component.video.JCameraView;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.cjt2325.cameralibrary.a */
/* loaded from: classes.dex */
public class CameraInterface implements Camera.PreviewCallback {

    /* renamed from: b */
    private static volatile CameraInterface f14459b;

    /* renamed from: E */
    private int f14464E;

    /* renamed from: c */
    private Camera f14466c;

    /* renamed from: d */
    private Camera.Parameters f14467d;

    /* renamed from: f */
    private int f14469f;

    /* renamed from: l */
    private MediaRecorder f14475l;

    /* renamed from: m */
    private String f14476m;

    /* renamed from: o */
    private String f14478o;

    /* renamed from: q */
    private ErrorListener f14480q;

    /* renamed from: r */
    private ImageView f14481r;

    /* renamed from: s */
    private ImageView f14482s;

    /* renamed from: t */
    private int f14483t;

    /* renamed from: u */
    private int f14484u;

    /* renamed from: y */
    private byte[] f14488y;

    /* renamed from: e */
    private boolean f14468e = false;

    /* renamed from: g */
    private int f14470g = -1;

    /* renamed from: h */
    private int f14471h = -1;

    /* renamed from: i */
    private SurfaceHolder f14472i = null;

    /* renamed from: j */
    private float f14473j = -1.0f;

    /* renamed from: k */
    private boolean f14474k = false;

    /* renamed from: p */
    private Bitmap f14479p = null;

    /* renamed from: v */
    private int f14485v = 0;

    /* renamed from: w */
    private int f14486w = 90;

    /* renamed from: x */
    private int f14487x = 0;

    /* renamed from: z */
    private int f14489z = 0;

    /* renamed from: A */
    private int f14460A = 0;

    /* renamed from: B */
    private int f14461B = JCameraView.MEDIA_QUALITY_MIDDLE;

    /* renamed from: C */
    private SensorManager f14462C = null;

    /* renamed from: D */
    private SensorEventListener f14463D = new SensorEventListener() { // from class: com.cjt2325.cameralibrary.a.1
        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (1 == sensorEvent.sensor.getType()) {
                float[] fArr = sensorEvent.values;
                CameraInterface.this.f14485v = AngleUtil.m10287a(fArr[0], fArr[1]);
                CameraInterface.this.m10338d();
            }
        }
    };

    /* renamed from: a */
    int f14465a = 0;

    /* renamed from: n */
    private String f14477n = "";

    /* compiled from: CameraInterface.java */
    /* renamed from: com.cjt2325.cameralibrary.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2934a {
        /* renamed from: a */
        void mo10334a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CameraInterface.java */
    /* renamed from: com.cjt2325.cameralibrary.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC2935b {
    }

    /* compiled from: CameraInterface.java */
    /* renamed from: com.cjt2325.cameralibrary.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC2936c {
        /* renamed from: a */
        void mo10365a();
    }

    /* compiled from: CameraInterface.java */
    /* renamed from: com.cjt2325.cameralibrary.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC2937d {
        /* renamed from: a */
        void mo10298a(String str, Bitmap bitmap);
    }

    /* compiled from: CameraInterface.java */
    /* renamed from: com.cjt2325.cameralibrary.a$e */
    /* loaded from: classes.dex */
    public interface AbstractC2938e {
        /* renamed from: a */
        void mo10299a(Bitmap bitmap, boolean z);
    }

    /* renamed from: a */
    private static int m10360a(int i, int i2, int i3) {
        return i > i3 ? i3 : i < i2 ? i2 : i;
    }

    /* renamed from: a */
    public static synchronized CameraInterface m10364a() {
        CameraInterface aVar;
        synchronized (CameraInterface.class) {
            if (f14459b == null) {
                synchronized (CameraInterface.class) {
                    if (f14459b == null) {
                        f14459b = new CameraInterface();
                    }
                }
            }
            aVar = f14459b;
        }
        return aVar;
    }

    /* renamed from: a */
    public void m10355a(ImageView imageView, ImageView imageView2) {
        this.f14481r = imageView;
        this.f14482s = imageView2;
        if (imageView != null) {
            this.f14486w = CameraParamUtil.m10286a().m10285a(imageView.getContext(), this.f14469f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m10338d() {
        int i;
        int i2;
        if (this.f14481r != null && (i = this.f14487x) != (i2 = this.f14485v)) {
            int i3 = im_common.WPA_QZONE;
            i3 = 180;
            int i4 = 90;
            if (i == 0) {
                i3 = i2 != 90 ? i2 != 270 ? 0 : 90 : -90;
                i4 = 0;
            } else if (i == 90) {
                i3 = i2 != 0 ? i2 != 180 ? 0 : AMapEngineUtils.MIN_LONGITUDE_DEGREE : 0;
                i4 = -90;
            } else if (i == 180) {
                if (i2 != 90) {
                    i3 = i2 != 270 ? 0 : 90;
                }
                i4 = 180;
            } else if (i != 270) {
                i3 = 0;
                i4 = 0;
            } else if (i2 == 0) {
                i3 = 0;
            } else if (i2 != 180) {
                i3 = 0;
            }
            float f = i4;
            float f2 = i3;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f14481r, "rotation", f, f2);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f14482s, "rotation", f, f2);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofFloat, ofFloat2);
            animatorSet.setDuration(500L);
            animatorSet.start();
            this.f14487x = this.f14485v;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10349a(String str) {
        this.f14477n = str;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    /* renamed from: a */
    public void m10362a(float f, int i) {
        int i2;
        Camera camera = this.f14466c;
        if (camera != null) {
            if (this.f14467d == null) {
                this.f14467d = camera.getParameters();
            }
            if (this.f14467d.isZoomSupported() && this.f14467d.isSmoothZoomSupported()) {
                switch (i) {
                    case com.tencent.qcloud.tim.uikit.component.video.CameraInterface.TYPE_RECORDER /* 144 */:
                        if (this.f14474k && f >= 0.0f && (i2 = (int) (f / 40.0f)) <= this.f14467d.getMaxZoom() && i2 >= this.f14489z && this.f14460A != i2) {
                            this.f14467d.setZoom(i2);
                            this.f14466c.setParameters(this.f14467d);
                            this.f14460A = i2;
                            return;
                        }
                        return;
                    case com.tencent.qcloud.tim.uikit.component.video.CameraInterface.TYPE_CAPTURE /* 145 */:
                        if (!this.f14474k) {
                            int i3 = (int) (f / 50.0f);
                            if (i3 < this.f14467d.getMaxZoom()) {
                                this.f14489z += i3;
                                int i4 = this.f14489z;
                                if (i4 < 0) {
                                    this.f14489z = 0;
                                } else if (i4 > this.f14467d.getMaxZoom()) {
                                    this.f14489z = this.f14467d.getMaxZoom();
                                }
                                this.f14467d.setZoom(this.f14489z);
                                this.f14466c.setParameters(this.f14467d);
                            }
                            LogUtil.m10272a("setZoom = " + this.f14489z);
                            return;
                        }
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10361a(int i) {
        this.f14461B = i;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        this.f14488y = bArr;
    }

    /* renamed from: b */
    public void m10341b(String str) {
        Camera camera = this.f14466c;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            parameters.setFlashMode(str);
            this.f14466c.setParameters(parameters);
        }
    }

    private CameraInterface() {
        this.f14469f = -1;
        m10336e();
        this.f14469f = this.f14470g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10354a(AbstractC2934a aVar) {
        ErrorListener cVar;
        if (Build.VERSION.SDK_INT >= 23 || CheckPermission.m10276a(this.f14469f) || (cVar = this.f14480q) == null) {
            if (this.f14466c == null) {
                m10345b(this.f14469f);
            }
            aVar.mo10334a();
            return;
        }
        cVar.mo4747a();
    }

    /* renamed from: b */
    private synchronized void m10345b(int i) {
        try {
            this.f14466c = Camera.open(i);
        } catch (Exception e) {
            e.printStackTrace();
            if (this.f14480q != null) {
                this.f14480q.mo4747a();
            }
        }
        if (Build.VERSION.SDK_INT > 17 && this.f14466c != null) {
            try {
                this.f14466c.enableShutterSound(false);
            } catch (Exception e2) {
                e2.printStackTrace();
                Log.e("CJT", "enable shutter sound faild");
            }
        }
    }

    /* renamed from: a */
    public synchronized void m10356a(SurfaceHolder surfaceHolder, float f) {
        if (this.f14469f == this.f14470g) {
            this.f14469f = this.f14471h;
        } else {
            this.f14469f = this.f14470g;
        }
        m10340c();
        LogUtil.m10272a("open start");
        m10345b(this.f14469f);
        if (Build.VERSION.SDK_INT > 17 && this.f14466c != null) {
            try {
                this.f14466c.enableShutterSound(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        LogUtil.m10272a("open end");
        m10343b(surfaceHolder, f);
    }

    /* renamed from: b */
    public void m10343b(SurfaceHolder surfaceHolder, float f) {
        if (this.f14468e) {
            LogUtil.m10272a("doStartPreview isPreviewing");
        }
        if (this.f14473j < 0.0f) {
            this.f14473j = f;
        }
        if (surfaceHolder != null) {
            this.f14472i = surfaceHolder;
            Camera camera = this.f14466c;
            if (camera != null) {
                try {
                    this.f14467d = camera.getParameters();
                    Camera.Size a = CameraParamUtil.m10286a().m10281a(this.f14467d.getSupportedPreviewSizes(), AidConstants.EVENT_REQUEST_STARTED, f);
                    Camera.Size b = CameraParamUtil.m10286a().m10279b(this.f14467d.getSupportedPictureSizes(), 1200, f);
                    this.f14467d.setPreviewSize(a.width, a.height);
                    this.f14483t = a.width;
                    this.f14484u = a.height;
                    this.f14467d.setPictureSize(b.width, b.height);
                    if (CameraParamUtil.m10286a().m10280a(this.f14467d.getSupportedFocusModes(), "auto")) {
                        this.f14467d.setFocusMode("auto");
                    }
                    if (CameraParamUtil.m10286a().m10282a(this.f14467d.getSupportedPictureFormats(), 256)) {
                        this.f14467d.setPictureFormat(256);
                        this.f14467d.setJpegQuality(100);
                    }
                    this.f14466c.setParameters(this.f14467d);
                    this.f14467d = this.f14466c.getParameters();
                    this.f14466c.setPreviewDisplay(surfaceHolder);
                    this.f14466c.setDisplayOrientation(this.f14486w);
                    this.f14466c.setPreviewCallback(this);
                    this.f14466c.startPreview();
                    this.f14468e = true;
                    Log.i("CJT", "=== Start Preview ===");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /* renamed from: b */
    public void m10346b() {
        Camera camera = this.f14466c;
        if (camera != null) {
            try {
                camera.setPreviewCallback(null);
                this.f14466c.stopPreview();
                this.f14466c.setPreviewDisplay(null);
                this.f14468e = false;
                Log.i("CJT", "=== Stop Preview ===");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m10340c() {
        this.f14480q = null;
        Camera camera = this.f14466c;
        if (camera != null) {
            try {
                camera.setPreviewCallback(null);
                this.f14481r = null;
                this.f14482s = null;
                this.f14466c.stopPreview();
                this.f14466c.setPreviewDisplay(null);
                this.f14472i = null;
                this.f14468e = false;
                this.f14466c.release();
                this.f14466c = null;
                Log.i("CJT", "=== Destroy Camera ===");
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            Log.i("CJT", "=== Camera  Null===");
        }
    }

    /* renamed from: a */
    public void m10353a(final AbstractC2938e eVar) {
        if (this.f14466c != null) {
            int i = this.f14486w;
            if (i == 90) {
                this.f14464E = Math.abs(this.f14485v + i) % SpatialRelationUtil.A_CIRCLE_DEGREE;
            } else if (i == 270) {
                this.f14464E = Math.abs(i - this.f14485v);
            }
            Log.i("CJT", this.f14485v + " = " + this.f14486w + " = " + this.f14464E);
            this.f14466c.takePicture(null, null, new Camera.PictureCallback() { // from class: com.cjt2325.cameralibrary.a.2
                @Override // android.hardware.Camera.PictureCallback
                public void onPictureTaken(byte[] bArr, Camera camera) {
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                    Matrix matrix = new Matrix();
                    if (CameraInterface.this.f14469f == CameraInterface.this.f14470g) {
                        matrix.setRotate(CameraInterface.this.f14464E);
                    } else if (CameraInterface.this.f14469f == CameraInterface.this.f14471h) {
                        matrix.setRotate(360 - CameraInterface.this.f14464E);
                        matrix.postScale(-1.0f, 1.0f);
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, true);
                    if (eVar == null) {
                        return;
                    }
                    if (CameraInterface.this.f14464E == 90 || CameraInterface.this.f14464E == 270) {
                        eVar.mo10299a(createBitmap, true);
                    } else {
                        eVar.mo10299a(createBitmap, false);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m10357a(Surface surface, float f, AbstractC2935b bVar) {
        Camera.Size size;
        this.f14466c.setPreviewCallback(null);
        int i = (this.f14485v + 90) % SpatialRelationUtil.A_CIRCLE_DEGREE;
        Camera.Parameters parameters = this.f14466c.getParameters();
        int i2 = parameters.getPreviewSize().width;
        int i3 = parameters.getPreviewSize().height;
        YuvImage yuvImage = new YuvImage(this.f14488y, parameters.getPreviewFormat(), i2, i3, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, i2, i3), 50, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        this.f14479p = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
        Matrix matrix = new Matrix();
        int i4 = this.f14469f;
        if (i4 == this.f14470g) {
            matrix.setRotate(i);
        } else if (i4 == this.f14471h) {
            matrix.setRotate(270.0f);
        }
        Bitmap bitmap = this.f14479p;
        this.f14479p = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), this.f14479p.getHeight(), matrix, true);
        if (!this.f14474k) {
            if (this.f14466c == null) {
                m10345b(this.f14469f);
            }
            if (this.f14475l == null) {
                this.f14475l = new MediaRecorder();
            }
            if (this.f14467d == null) {
                this.f14467d = this.f14466c.getParameters();
            }
            if (this.f14467d.getSupportedFocusModes().contains("continuous-video")) {
                this.f14467d.setFocusMode("continuous-video");
            }
            this.f14466c.setParameters(this.f14467d);
            this.f14466c.unlock();
            this.f14475l.reset();
            this.f14475l.setCamera(this.f14466c);
            this.f14475l.setVideoSource(1);
            this.f14475l.setAudioSource(1);
            this.f14475l.setOutputFormat(2);
            this.f14475l.setVideoEncoder(2);
            this.f14475l.setAudioEncoder(3);
            if (this.f14467d.getSupportedVideoSizes() == null) {
                size = CameraParamUtil.m10286a().m10281a(this.f14467d.getSupportedPreviewSizes(), 600, f);
            } else {
                size = CameraParamUtil.m10286a().m10281a(this.f14467d.getSupportedVideoSizes(), 600, f);
            }
            Log.i("CJT", "setVideoSize    width = " + size.width + "height = " + size.height);
            if (size.width == size.height) {
                this.f14475l.setVideoSize(this.f14483t, this.f14484u);
            } else {
                this.f14475l.setVideoSize(size.width, size.height);
            }
            if (this.f14469f != this.f14471h) {
                this.f14475l.setOrientationHint(i);
            } else if (this.f14486w == 270) {
                if (i == 0) {
                    this.f14475l.setOrientationHint(180);
                } else if (i == 270) {
                    this.f14475l.setOrientationHint(im_common.WPA_QZONE);
                } else {
                    this.f14475l.setOrientationHint(90);
                }
            } else if (i == 90) {
                this.f14475l.setOrientationHint(im_common.WPA_QZONE);
            } else if (i == 270) {
                this.f14475l.setOrientationHint(90);
            } else {
                this.f14475l.setOrientationHint(i);
            }
            if (DeviceUtil.m10274b()) {
                this.f14475l.setVideoEncodingBitRate(JCameraView.MEDIA_QUALITY_FUNNY);
            } else {
                this.f14475l.setVideoEncodingBitRate(this.f14461B);
            }
            this.f14475l.setPreviewDisplay(surface);
            this.f14476m = "video_" + System.currentTimeMillis() + ".mp4";
            if (this.f14477n.equals("")) {
                this.f14477n = Environment.getExternalStorageDirectory().getPath();
            }
            this.f14478o = this.f14477n + File.separator + this.f14476m;
            this.f14475l.setOutputFile(this.f14478o);
            try {
                this.f14475l.prepare();
                this.f14475l.start();
                this.f14474k = true;
            } catch (IOException e) {
                e.printStackTrace();
                Log.i("CJT", "startRecord IOException");
                ErrorListener cVar = this.f14480q;
                if (cVar != null) {
                    cVar.mo4747a();
                }
            } catch (IllegalStateException e2) {
                e2.printStackTrace();
                Log.i("CJT", "startRecord IllegalStateException");
                ErrorListener cVar2 = this.f14480q;
                if (cVar2 != null) {
                    cVar2.mo4747a();
                }
            } catch (RuntimeException unused) {
                Log.i("CJT", "startRecord RuntimeException");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
        if (r2 == null) goto L_0x0024;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
        if (r4 == false) goto L_0x004b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        if (com.cjt2325.cameralibrary.p263c.FileUtil.m10273a(r3.f14478o) == false) goto L_?;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
        r5.mo10298a(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
        m10346b();
        r5.mo10298a(r3.f14477n + java.io.File.separator + r3.f14476m, r3.f14479p);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:?, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m10347a(boolean r4, com.cjt2325.cameralibrary.CameraInterface.AbstractC2937d r5) {
        /*
            r3 = this;
            boolean r0 = r3.f14474k
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            android.media.MediaRecorder r0 = r3.f14475l
            if (r0 == 0) goto L_0x0078
            r1 = 0
            r0.setOnErrorListener(r1)
            android.media.MediaRecorder r0 = r3.f14475l
            r0.setOnInfoListener(r1)
            android.media.MediaRecorder r0 = r3.f14475l
            r0.setPreviewDisplay(r1)
            r0 = 0
            android.media.MediaRecorder r2 = r3.f14475l     // Catch: all -> 0x0029, RuntimeException -> 0x002b
            r2.stop()     // Catch: all -> 0x0029, RuntimeException -> 0x002b
            android.media.MediaRecorder r2 = r3.f14475l
            if (r2 == 0) goto L_0x0024
        L_0x0021:
            r2.release()
        L_0x0024:
            r3.f14475l = r1
            r3.f14474k = r0
            goto L_0x003d
        L_0x0029:
            r4 = move-exception
            goto L_0x006c
        L_0x002b:
            r2 = move-exception
            r2.printStackTrace()     // Catch: all -> 0x0029
            r3.f14475l = r1     // Catch: all -> 0x0029
            android.media.MediaRecorder r2 = new android.media.MediaRecorder     // Catch: all -> 0x0029
            r2.<init>()     // Catch: all -> 0x0029
            r3.f14475l = r2     // Catch: all -> 0x0029
            android.media.MediaRecorder r2 = r3.f14475l
            if (r2 == 0) goto L_0x0024
            goto L_0x0021
        L_0x003d:
            if (r4 == 0) goto L_0x004b
            java.lang.String r4 = r3.f14478o
            boolean r4 = com.cjt2325.cameralibrary.p263c.FileUtil.m10273a(r4)
            if (r4 == 0) goto L_0x004a
            r5.mo10298a(r1, r1)
        L_0x004a:
            return
        L_0x004b:
            r3.m10346b()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = r3.f14477n
            r4.append(r0)
            java.lang.String r0 = java.io.File.separator
            r4.append(r0)
            java.lang.String r0 = r3.f14476m
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            android.graphics.Bitmap r0 = r3.f14479p
            r5.mo10298a(r4, r0)
            goto L_0x0078
        L_0x006c:
            android.media.MediaRecorder r5 = r3.f14475l
            if (r5 == 0) goto L_0x0073
            r5.release()
        L_0x0073:
            r3.f14475l = r1
            r3.f14474k = r0
            throw r4
        L_0x0078:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cjt2325.cameralibrary.CameraInterface.m10347a(boolean, com.cjt2325.cameralibrary.a$d):void");
    }

    /* renamed from: e */
    private void m10336e() {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        int numberOfCameras = Camera.getNumberOfCameras();
        for (int i = 0; i < numberOfCameras; i++) {
            Camera.getCameraInfo(i, cameraInfo);
            switch (cameraInfo.facing) {
                case 0:
                    this.f14470g = cameraInfo.facing;
                    break;
                case 1:
                    this.f14471h = cameraInfo.facing;
                    break;
            }
        }
    }

    /* renamed from: a */
    public void m10358a(final Context context, final float f, final float f2, final AbstractC2936c cVar) {
        Camera camera = this.f14466c;
        if (camera != null) {
            Camera.Parameters parameters = camera.getParameters();
            Rect a = m10363a(f, f2, 1.0f, context);
            this.f14466c.cancelAutoFocus();
            if (parameters.getMaxNumFocusAreas() > 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Camera.Area(a, GLMapStaticValue.ANIMATION_MOVE_TIME));
                parameters.setFocusAreas(arrayList);
                final String focusMode = parameters.getFocusMode();
                try {
                    parameters.setFocusMode("auto");
                    this.f14466c.setParameters(parameters);
                    this.f14466c.autoFocus(new Camera.AutoFocusCallback() { // from class: com.cjt2325.cameralibrary.a.3
                        @Override // android.hardware.Camera.AutoFocusCallback
                        public void onAutoFocus(boolean z, Camera camera2) {
                            if (z || CameraInterface.this.f14465a > 10) {
                                Camera.Parameters parameters2 = camera2.getParameters();
                                parameters2.setFocusMode(focusMode);
                                camera2.setParameters(parameters2);
                                CameraInterface.this.f14465a = 0;
                                cVar.mo10365a();
                                return;
                            }
                            CameraInterface.this.f14465a++;
                            CameraInterface.this.m10358a(context, f, f2, cVar);
                        }
                    });
                } catch (Exception unused) {
                    Log.e("CJT", "autoFocus failer");
                }
            } else {
                Log.i("CJT", "focus areas not supported");
                cVar.mo10365a();
            }
        }
    }

    /* renamed from: a */
    private static Rect m10363a(float f, float f2, float f3, Context context) {
        int intValue = Float.valueOf(f3 * 300.0f).intValue();
        int i = intValue / 2;
        int a = m10360a(((int) (((f / ScreenUtils.m10269b(context)) * 2000.0f) - 1000.0f)) - i, -1000, (int) AidConstants.EVENT_REQUEST_STARTED);
        int a2 = m10360a(((int) (((f2 / ScreenUtils.m10270a(context)) * 2000.0f) - 1000.0f)) - i, -1000, (int) AidConstants.EVENT_REQUEST_STARTED);
        RectF rectF = new RectF(a, a2, a + intValue, a2 + intValue);
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10352a(ErrorListener cVar) {
        this.f14480q = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10359a(Context context) {
        if (this.f14462C == null) {
            this.f14462C = (SensorManager) context.getSystemService("sensor");
        }
        SensorManager sensorManager = this.f14462C;
        sensorManager.registerListener(this.f14463D, sensorManager.getDefaultSensor(1), 3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m10344b(Context context) {
        if (this.f14462C == null) {
            this.f14462C = (SensorManager) context.getSystemService("sensor");
        }
        this.f14462C.unregisterListener(this.f14463D);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m10348a(boolean z) {
        this.f14468e = z;
    }
}
