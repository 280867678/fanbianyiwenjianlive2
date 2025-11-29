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
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* loaded from: classes.dex */
public abstract class QRCodeView extends RelativeLayout implements Camera.PreviewCallback {

    /* renamed from: i */
    private static final int f10502i = -1;

    /* renamed from: q */
    private static final long[] f10503q = {255, 255, 255, 255};

    /* renamed from: r */
    private static final int f10504r = 150;

    /* renamed from: s */
    private static final int f10505s = 60;

    /* renamed from: a */
    protected Camera f10506a;

    /* renamed from: b */
    protected CameraPreview f10507b;

    /* renamed from: c */
    protected ScanBoxView f10508c;

    /* renamed from: d */
    protected AbstractC1508a f10509d;

    /* renamed from: e */
    protected boolean f10510e;

    /* renamed from: f */
    protected ProcessDataTask f10511f;

    /* renamed from: g */
    protected int f10512g;

    /* renamed from: h */
    protected BarcodeType f10513h;

    /* renamed from: j */
    private PointF[] f10514j;

    /* renamed from: k */
    private Paint f10515k;

    /* renamed from: l */
    private long f10516l;

    /* renamed from: m */
    private ValueAnimator f10517m;

    /* renamed from: n */
    private long f10518n;

    /* renamed from: o */
    private long f10519o;

    /* renamed from: p */
    private int f10520p;

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$a */
    /* loaded from: classes.dex */
    public interface AbstractC1508a {
        /* renamed from: a */
        void mo7462a();

        /* renamed from: a */
        void mo7459a(String str);

        /* renamed from: a */
        void mo7458a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract ScanResult mo7465a(byte[] bArr, int i, int i2, boolean z);

    /* renamed from: a */
    protected abstract void mo33492a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public abstract ScanResult mo7464b(Bitmap bitmap);

    public QRCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QRCodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f10510e = false;
        this.f10512g = 0;
        this.f10513h = BarcodeType.HIGH_FREQUENCY;
        this.f10516l = 0L;
        this.f10518n = 0L;
        this.f10519o = System.currentTimeMillis();
        this.f10520p = 0;
        m33577a(context, attributeSet);
        mo33492a();
    }

    /* renamed from: a */
    private void m33577a(Context context, AttributeSet attributeSet) {
        this.f10507b = new CameraPreview(context);
        this.f10507b.setDelegate(new CameraPreview.AbstractC1502a() { // from class: cn.bingoogolapple.qrcode.core.QRCodeView.1
            @Override // cn.bingoogolapple.qrcode.core.CameraPreview.AbstractC1502a
            /* renamed from: a */
            public void mo33548a() {
                QRCodeView.this.m33549q();
            }
        });
        this.f10508c = new ScanBoxView(context);
        this.f10508c.m33543a(this, attributeSet);
        this.f10507b.setId(C1509R.C1510id.bgaqrcode_camera_preview);
        addView(this.f10507b);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context, attributeSet);
        layoutParams.addRule(6, this.f10507b.getId());
        layoutParams.addRule(8, this.f10507b.getId());
        addView(this.f10508c, layoutParams);
        this.f10515k = new Paint();
        this.f10515k.setColor(getScanBoxView().getCornerColor());
        this.f10515k.setStyle(Paint.Style.FILL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m33549q() {
        if (this.f10510e && this.f10507b.m33584e()) {
            try {
                this.f10506a.setOneShotPreviewCallback(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setDelegate(AbstractC1508a aVar) {
        this.f10509d = aVar;
    }

    public CameraPreview getCameraPreview() {
        return this.f10507b;
    }

    public ScanBoxView getScanBoxView() {
        return this.f10508c;
    }

    /* renamed from: b */
    public void m33567b() {
        ScanBoxView scanBoxView = this.f10508c;
        if (scanBoxView != null) {
            scanBoxView.setVisibility(0);
        }
    }

    /* renamed from: c */
    public void m33564c() {
        ScanBoxView scanBoxView = this.f10508c;
        if (scanBoxView != null) {
            scanBoxView.setVisibility(8);
        }
    }

    /* renamed from: d */
    public void m33562d() {
        m33579a(this.f10512g);
    }

    /* renamed from: a */
    public void m33579a(int i) {
        if (this.f10506a == null && Camera.getNumberOfCameras() != 0) {
            int b = m33566b(i);
            if (b != -1) {
                m33563c(b);
                return;
            }
            if (i == 0) {
                b = m33566b(1);
            } else if (i == 1) {
                b = m33566b(0);
            }
            if (b != -1) {
                m33563c(b);
            }
        }
    }

    /* renamed from: b */
    private int m33566b(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        for (int i2 = 0; i2 < Camera.getNumberOfCameras(); i2++) {
            try {
                Camera.getCameraInfo(i2, cameraInfo);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (cameraInfo.facing == i) {
                return i2;
            }
        }
        return -1;
    }

    /* renamed from: c */
    private void m33563c(int i) {
        try {
            this.f10512g = i;
            this.f10506a = Camera.open(i);
            this.f10507b.setCamera(this.f10506a);
        } catch (Exception e) {
            e.printStackTrace();
            AbstractC1508a aVar = this.f10509d;
            if (aVar != null) {
                aVar.mo7462a();
            }
        }
    }

    /* renamed from: e */
    public void m33561e() {
        try {
            m33558h();
            if (this.f10506a != null) {
                this.f10507b.m33587b();
                this.f10507b.setCamera(null);
                this.f10506a.release();
                this.f10506a = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    public void m33560f() {
        this.f10510e = true;
        m33562d();
        m33549q();
    }

    /* renamed from: g */
    public void m33559g() {
        this.f10510e = false;
        ProcessDataTask dVar = this.f10511f;
        if (dVar != null) {
            dVar.m33493b();
            this.f10511f = null;
        }
        Camera camera = this.f10506a;
        if (camera != null) {
            try {
                camera.setOneShotPreviewCallback(null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: h */
    public void m33558h() {
        m33559g();
        m33564c();
    }

    /* renamed from: i */
    public void m33557i() {
        m33560f();
        m33567b();
    }

    /* renamed from: j */
    public void m33556j() {
        postDelayed(new Runnable() { // from class: cn.bingoogolapple.qrcode.core.QRCodeView.2
            @Override // java.lang.Runnable
            public void run() {
                QRCodeView.this.f10507b.m33586c();
            }
        }, this.f10507b.m33584e() ? 0L : 500L);
    }

    /* renamed from: k */
    public void m33555k() {
        this.f10507b.m33585d();
    }

    /* renamed from: l */
    public void m33554l() {
        m33561e();
        this.f10509d = null;
    }

    /* renamed from: m */
    public void m33553m() {
        if (!this.f10508c.getIsBarcode()) {
            this.f10508c.setIsBarcode(true);
        }
    }

    /* renamed from: n */
    public void m33552n() {
        if (this.f10508c.getIsBarcode()) {
            this.f10508c.setIsBarcode(false);
        }
    }

    public boolean getIsScanBarcodeStyle() {
        return this.f10508c.getIsBarcode();
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (BGAQRCodeUtil.m33526a()) {
            BGAQRCodeUtil.m33519a("两次 onPreviewFrame 时间间隔：" + (System.currentTimeMillis() - this.f10516l));
            this.f10516l = System.currentTimeMillis();
        }
        CameraPreview cameraPreview = this.f10507b;
        if (cameraPreview != null && cameraPreview.m33584e()) {
            try {
                m33570a(bArr, camera);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.f10510e) {
            ProcessDataTask dVar = this.f10511f;
            if (dVar == null || !(dVar.getStatus() == AsyncTask.Status.PENDING || this.f10511f.getStatus() == AsyncTask.Status.RUNNING)) {
                this.f10511f = new ProcessDataTask(camera, bArr, this, BGAQRCodeUtil.m33523a(getContext())).m33497a();
            }
        }
    }

    /* renamed from: a */
    private void m33570a(byte[] bArr, Camera camera) {
        CameraPreview cameraPreview = this.f10507b;
        if (cameraPreview != null && cameraPreview.m33584e()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f10519o >= 150) {
                this.f10519o = currentTimeMillis;
                long j = 0;
                long j2 = camera.getParameters().getPreviewSize().width * camera.getParameters().getPreviewSize().height;
                if (Math.abs(bArr.length - (((float) j2) * 1.5f)) < 1.0E-5f) {
                    boolean z = false;
                    for (int i = 0; i < j2; i += 10) {
                        j += bArr[i] & 255;
                    }
                    long j3 = j / (j2 / 10);
                    long[] jArr = f10503q;
                    int length = this.f10520p % jArr.length;
                    this.f10520p = length;
                    jArr[length] = j3;
                    this.f10520p++;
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
                    BGAQRCodeUtil.m33519a("摄像头环境亮度为：" + j3);
                    AbstractC1508a aVar = this.f10509d;
                    if (aVar != null) {
                        aVar.mo7458a(z);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m33571a(String str) {
        this.f10511f = new ProcessDataTask(str, this).m33497a();
    }

    /* renamed from: a */
    public void m33576a(Bitmap bitmap) {
        this.f10511f = new ProcessDataTask(bitmap, this).m33497a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33572a(ScanResult eVar) {
        if (this.f10510e) {
            String str = eVar == null ? null : eVar.f10603a;
            if (TextUtils.isEmpty(str)) {
                try {
                    if (this.f10506a != null) {
                        this.f10506a.setOneShotPreviewCallback(this);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                this.f10510e = false;
                try {
                    if (this.f10509d != null) {
                        this.f10509d.mo7459a(str);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m33565b(ScanResult eVar) {
        if (this.f10509d != null) {
            this.f10509d.mo7459a(eVar == null ? null : eVar.f10603a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33575a(Rect rect) {
        this.f10507b.m33590a(rect);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        PointF[] pointFArr;
        super.dispatchDraw(canvas);
        if (m33551o() && (pointFArr = this.f10514j) != null) {
            for (PointF pointF : pointFArr) {
                canvas.drawCircle(pointF.x, pointF.y, 10.0f, this.f10515k);
            }
            this.f10514j = null;
            postInvalidateDelayed(AdaptiveTrackSelection.f19676f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public boolean m33551o() {
        ScanBoxView scanBoxView = this.f10508c;
        return scanBoxView != null && scanBoxView.m33532h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public boolean m33550p() {
        ScanBoxView scanBoxView = this.f10508c;
        return scanBoxView != null && scanBoxView.m33531i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m33569a(PointF[] pointFArr, Rect rect, boolean z, String str) {
        if (pointFArr == null || pointFArr.length == 0) {
            return false;
        }
        try {
            Camera.Size previewSize = this.f10506a.getParameters().getPreviewSize();
            boolean z2 = this.f10512g == 1;
            int c = BGAQRCodeUtil.m33511c(getContext());
            PointF[] pointFArr2 = new PointF[pointFArr.length];
            int i = 0;
            for (PointF pointF : pointFArr) {
                pointFArr2[i] = m33580a(pointF.x, pointF.y, previewSize.width, previewSize.height, z2, c, rect);
                i++;
            }
            this.f10514j = pointFArr2;
            postInvalidate();
            if (z) {
                return m33568a(pointFArr2, str);
            }
            return false;
        } catch (Exception e) {
            this.f10514j = null;
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    private boolean m33568a(PointF[] pointFArr, final String str) {
        if (this.f10506a == null || this.f10508c == null || pointFArr == null || pointFArr.length < 1) {
            return false;
        }
        ValueAnimator valueAnimator = this.f10517m;
        if ((valueAnimator != null && valueAnimator.isRunning()) || System.currentTimeMillis() - this.f10518n < 1200) {
            return true;
        }
        Camera.Parameters parameters = this.f10506a.getParameters();
        if (!parameters.isZoomSupported()) {
            return false;
        }
        float f = pointFArr[0].x;
        float f2 = pointFArr[0].y;
        float f3 = pointFArr[1].x;
        float f4 = pointFArr[1].y;
        float abs = Math.abs(f - f3);
        float abs2 = Math.abs(f2 - f4);
        if (((int) Math.sqrt((abs * abs) + (abs2 * abs2))) > this.f10508c.getRectWidth() / 4) {
            return false;
        }
        final int maxZoom = parameters.getMaxZoom();
        final int i = maxZoom / 4;
        final int zoom = parameters.getZoom();
        post(new Runnable() { // from class: cn.bingoogolapple.qrcode.core.QRCodeView.3
            @Override // java.lang.Runnable
            public void run() {
                QRCodeView qRCodeView = QRCodeView.this;
                int i2 = zoom;
                qRCodeView.m33578a(i2, Math.min(i + i2, maxZoom), str);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m33578a(int i, int i2, final String str) {
        this.f10517m = ValueAnimator.ofInt(i, i2);
        this.f10517m.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cn.bingoogolapple.qrcode.core.QRCodeView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (QRCodeView.this.f10507b != null && QRCodeView.this.f10507b.m33584e()) {
                    int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    Camera.Parameters parameters = QRCodeView.this.f10506a.getParameters();
                    parameters.setZoom(intValue);
                    QRCodeView.this.f10506a.setParameters(parameters);
                }
            }
        });
        this.f10517m.addListener(new AnimatorListenerAdapter() { // from class: cn.bingoogolapple.qrcode.core.QRCodeView.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                QRCodeView.this.m33572a(new ScanResult(str));
            }
        });
        this.f10517m.setDuration(600L);
        this.f10517m.setRepeatCount(0);
        this.f10517m.start();
        this.f10518n = System.currentTimeMillis();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f10517m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    /* renamed from: a */
    private PointF m33580a(float f, float f2, float f3, float f4, boolean z, int i, Rect rect) {
        PointF pointF;
        int width = getWidth();
        int height = getHeight();
        if (BGAQRCodeUtil.m33523a(getContext())) {
            float f5 = width;
            float f6 = height;
            pointF = new PointF((f4 - f) * (f5 / f4), (f3 - f2) * (f6 / f3));
            pointF.y = f6 - pointF.y;
            pointF.x = f5 - pointF.x;
            if (rect == null) {
                pointF.y += i;
            }
        } else {
            float f7 = width;
            pointF = new PointF(f * (f7 / f3), f2 * (height / f4));
            if (z) {
                pointF.x = f7 - pointF.x;
            }
        }
        if (rect != null) {
            pointF.y += rect.top;
            pointF.x += rect.left;
        }
        return pointF;
    }
}
