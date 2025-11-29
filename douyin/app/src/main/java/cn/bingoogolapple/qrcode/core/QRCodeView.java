package cn.bingoogolapple.qrcode.core;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import cn.bingoogolapple.qrcode.core.CameraPreview;

/* loaded from: classes.dex */
public abstract class QRCodeView extends RelativeLayout implements Camera.PreviewCallback {
    private static final int D0 = -1;
    private static final long[] E0 = {255, 255, 255, 255};
    private static final int F0 = 150;
    private static final int G0 = 60;
    private long A0;
    private long B0;
    private int C0;
    protected Camera o0;
    protected CameraPreview p0;
    protected ScanBoxView q0;
    protected f r0;
    protected boolean s0;
    protected cn.bingoogolapple.qrcode.core.d t0;
    protected int u0;
    private PointF[] v0;
    private Paint w0;
    protected BarcodeType x0;
    private long y0;
    private ValueAnimator z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements CameraPreview.b {
        a() {
        }

        @Override // cn.bingoogolapple.qrcode.core.CameraPreview.b
        public void a() {
            QRCodeView.this.q();
        }
    }

    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            QRCodeView.this.p0.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements Runnable {
        final /* synthetic */ int o0;
        final /* synthetic */ int p0;
        final /* synthetic */ int q0;
        final /* synthetic */ String r0;

        c(int i, int i2, int i3, String str) {
            this.o0 = i;
            this.p0 = i2;
            this.q0 = i3;
            this.r0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            QRCodeView qRCodeView = QRCodeView.this;
            int i = this.o0;
            qRCodeView.a(i, Math.min(this.p0 + i, this.q0), this.r0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CameraPreview cameraPreview = QRCodeView.this.p0;
            if (cameraPreview != null && cameraPreview.b()) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                Camera.Parameters parameters = QRCodeView.this.o0.getParameters();
                parameters.setZoom(intValue);
                QRCodeView.this.o0.setParameters(parameters);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class e extends AnimatorListenerAdapter {
        final /* synthetic */ String o0;

        e(String str) {
            this.o0 = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            QRCodeView.this.b(new cn.bingoogolapple.qrcode.core.e(this.o0));
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        void a();

        void a(String str);

        void a(boolean z);
    }

    public QRCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int b(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        for (int i2 = 0; i2 < Camera.getNumberOfCameras(); i2++) {
            try {
                Camera.getCameraInfo(i2, cameraInfo);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (cameraInfo.facing == i) {
                return i2;
            }
        }
        return -1;
    }

    private void c(int i) {
        try {
            this.u0 = i;
            this.o0 = Camera.open(i);
            this.p0.setCamera(this.o0);
        } catch (Exception e2) {
            e2.printStackTrace();
            f fVar = this.r0;
            if (fVar != null) {
                fVar.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        if (this.s0 && this.p0.b()) {
            try {
                this.o0.setOneShotPreviewCallback(this);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract cn.bingoogolapple.qrcode.core.e a(byte[] bArr, int i, int i2, boolean z);

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract cn.bingoogolapple.qrcode.core.e b(Bitmap bitmap);

    public void d() {
        ScanBoxView scanBoxView = this.q0;
        if (scanBoxView != null) {
            scanBoxView.setVisibility(8);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        PointF[] pointFArr;
        super.dispatchDraw(canvas);
        if (f() && (pointFArr = this.v0) != null) {
            for (PointF pointF : pointFArr) {
                canvas.drawCircle(pointF.x, pointF.y, 10.0f, this.w0);
            }
            this.v0 = null;
            postInvalidateDelayed(com.google.android.exoplayer2.trackselection.a.x);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean e() {
        ScanBoxView scanBoxView = this.q0;
        return scanBoxView != null && scanBoxView.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean f() {
        ScanBoxView scanBoxView = this.q0;
        return scanBoxView != null && scanBoxView.f();
    }

    public void g() {
        n();
        this.r0 = null;
    }

    public CameraPreview getCameraPreview() {
        return this.p0;
    }

    public boolean getIsScanBarcodeStyle() {
        return this.q0.getIsBarcode();
    }

    public ScanBoxView getScanBoxView() {
        return this.q0;
    }

    public void h() {
        postDelayed(new b(), this.p0.b() ? 0L : 500L);
    }

    protected abstract void i();

    public void j() {
        ScanBoxView scanBoxView = this.q0;
        if (scanBoxView != null) {
            scanBoxView.setVisibility(0);
        }
    }

    public void k() {
        a(this.u0);
    }

    public void l() {
        this.s0 = true;
        k();
        q();
    }

    public void m() {
        l();
        j();
    }

    public void n() {
        try {
            p();
            if (this.o0 != null) {
                this.p0.e();
                this.p0.setCamera(null);
                this.o0.release();
                this.o0 = null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void o() {
        this.s0 = false;
        cn.bingoogolapple.qrcode.core.d dVar = this.t0;
        if (dVar != null) {
            dVar.a();
            this.t0 = null;
        }
        Camera camera = this.o0;
        if (camera != null) {
            try {
                camera.setOneShotPreviewCallback(null);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (cn.bingoogolapple.qrcode.core.a.a()) {
            cn.bingoogolapple.qrcode.core.a.a("两次 onPreviewFrame 时间间隔：" + (System.currentTimeMillis() - this.y0));
            this.y0 = System.currentTimeMillis();
        }
        CameraPreview cameraPreview = this.p0;
        if (cameraPreview != null && cameraPreview.b()) {
            try {
                a(bArr, camera);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (this.s0) {
            cn.bingoogolapple.qrcode.core.d dVar = this.t0;
            if (dVar == null || !(dVar.getStatus() == AsyncTask.Status.PENDING || this.t0.getStatus() == AsyncTask.Status.RUNNING)) {
                this.t0 = new cn.bingoogolapple.qrcode.core.d(camera, bArr, this, cn.bingoogolapple.qrcode.core.a.c(getContext())).b();
            }
        }
    }

    public void p() {
        o();
        d();
    }

    public void setDelegate(f fVar) {
        this.r0 = fVar;
    }

    public QRCodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.s0 = false;
        this.u0 = 0;
        this.x0 = BarcodeType.HIGH_FREQUENCY;
        this.y0 = 0L;
        this.A0 = 0L;
        this.B0 = System.currentTimeMillis();
        this.C0 = 0;
        a(context, attributeSet);
        i();
    }

    private void a(Context context, AttributeSet attributeSet) {
        this.p0 = new CameraPreview(context);
        this.p0.setDelegate(new a());
        this.q0 = new ScanBoxView(context);
        this.q0.a(this, attributeSet);
        this.p0.setId(R.id.bgaqrcode_camera_preview);
        addView(this.p0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context, attributeSet);
        layoutParams.addRule(6, this.p0.getId());
        layoutParams.addRule(8, this.p0.getId());
        addView(this.q0, layoutParams);
        this.w0 = new Paint();
        this.w0.setColor(getScanBoxView().getCornerColor());
        this.w0.setStyle(Paint.Style.FILL);
    }

    public void b() {
        if (this.q0.getIsBarcode()) {
            this.q0.setIsBarcode(false);
        }
    }

    public void c() {
        this.p0.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(cn.bingoogolapple.qrcode.core.e eVar) {
        if (this.s0) {
            String str = eVar == null ? null : eVar.f2912a;
            if (TextUtils.isEmpty(str)) {
                try {
                    if (this.o0 != null) {
                        this.o0.setOneShotPreviewCallback(this);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } else {
                this.s0 = false;
                try {
                    if (this.r0 != null) {
                        this.r0.a(str);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    public void a(int i) {
        if (this.o0 == null && Camera.getNumberOfCameras() != 0) {
            int b2 = b(i);
            if (b2 != -1) {
                c(b2);
                return;
            }
            if (i == 0) {
                b2 = b(1);
            } else if (i == 1) {
                b2 = b(0);
            }
            if (b2 != -1) {
                c(b2);
            }
        }
    }

    public void a() {
        if (!this.q0.getIsBarcode()) {
            this.q0.setIsBarcode(true);
        }
    }

    private void a(byte[] bArr, Camera camera) {
        CameraPreview cameraPreview = this.p0;
        if (cameraPreview != null && cameraPreview.b()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.B0 >= 150) {
                this.B0 = currentTimeMillis;
                long j = 0;
                long j2 = camera.getParameters().getPreviewSize().width * camera.getParameters().getPreviewSize().height;
                if (Math.abs(bArr.length - (((float) j2) * 1.5f)) < 1.0E-5f) {
                    boolean z = false;
                    for (int i = 0; i < j2; i += 10) {
                        j += bArr[i] & 255;
                    }
                    long j3 = j / (j2 / 10);
                    long[] jArr = E0;
                    int length = this.C0 % jArr.length;
                    this.C0 = length;
                    jArr[length] = j3;
                    this.C0++;
                    int length2 = jArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            z = true;
                            break;
                        } else if (jArr[i2] > 60) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    cn.bingoogolapple.qrcode.core.a.a("摄像头环境亮度为：" + j3);
                    f fVar = this.r0;
                    if (fVar != null) {
                        fVar.a(z);
                    }
                }
            }
        }
    }

    public void a(String str) {
        this.t0 = new cn.bingoogolapple.qrcode.core.d(str, this).b();
    }

    public void a(Bitmap bitmap) {
        this.t0 = new cn.bingoogolapple.qrcode.core.d(bitmap, this).b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(cn.bingoogolapple.qrcode.core.e eVar) {
        if (this.r0 != null) {
            this.r0.a(eVar == null ? null : eVar.f2912a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Rect rect) {
        this.p0.a(rect);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(PointF[] pointFArr, Rect rect, boolean z, String str) {
        if (!(pointFArr == null || pointFArr.length == 0)) {
            try {
                Camera.Size previewSize = this.o0.getParameters().getPreviewSize();
                boolean z2 = this.u0 == 1;
                int b2 = cn.bingoogolapple.qrcode.core.a.b(getContext());
                PointF[] pointFArr2 = new PointF[pointFArr.length];
                int i = 0;
                for (PointF pointF : pointFArr) {
                    pointFArr2[i] = a(pointF.x, pointF.y, previewSize.width, previewSize.height, z2, b2, rect);
                    i++;
                }
                this.v0 = pointFArr2;
                postInvalidate();
                if (z) {
                    return a(pointFArr2, str);
                }
                return false;
            } catch (Exception e2) {
                this.v0 = null;
                e2.printStackTrace();
            }
        }
        return false;
    }

    private boolean a(PointF[] pointFArr, String str) {
        if (this.o0 == null || this.q0 == null || pointFArr == null || pointFArr.length < 1) {
            return false;
        }
        ValueAnimator valueAnimator = this.z0;
        if ((valueAnimator != null && valueAnimator.isRunning()) || System.currentTimeMillis() - this.A0 < 1200) {
            return true;
        }
        Camera.Parameters parameters = this.o0.getParameters();
        if (!parameters.isZoomSupported()) {
            return false;
        }
        float f2 = pointFArr[0].x;
        float f3 = pointFArr[0].y;
        float f4 = pointFArr[1].x;
        float f5 = pointFArr[1].y;
        float abs = Math.abs(f2 - f4);
        float abs2 = Math.abs(f3 - f5);
        if (((int) Math.sqrt((abs * abs) + (abs2 * abs2))) > this.q0.getRectWidth() / 4) {
            return false;
        }
        int maxZoom = parameters.getMaxZoom();
        post(new c(parameters.getZoom(), maxZoom / 4, maxZoom, str));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, String str) {
        this.z0 = ValueAnimator.ofInt(i, i2);
        this.z0.addUpdateListener(new d());
        this.z0.addListener(new e(str));
        this.z0.setDuration(600L);
        this.z0.setRepeatCount(0);
        this.z0.start();
        this.A0 = System.currentTimeMillis();
    }

    private PointF a(float f2, float f3, float f4, float f5, boolean z, int i, Rect rect) {
        PointF pointF;
        int width = getWidth();
        int height = getHeight();
        if (cn.bingoogolapple.qrcode.core.a.c(getContext())) {
            float f6 = width;
            float f7 = height;
            pointF = new PointF((f5 - f2) * (f6 / f5), (f4 - f3) * (f7 / f4));
            pointF.y = f7 - pointF.y;
            pointF.x = f6 - pointF.x;
            if (rect == null) {
                pointF.y += i;
            }
        } else {
            float f8 = width;
            pointF = new PointF(f2 * (f8 / f4), f3 * (height / f5));
            if (z) {
                pointF.x = f8 - pointF.x;
            }
        }
        if (rect != null) {
            pointF.y += rect.top;
            pointF.x += rect.left;
        }
        return pointF;
    }
}
