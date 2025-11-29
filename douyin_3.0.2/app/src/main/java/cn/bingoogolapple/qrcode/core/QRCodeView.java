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
    private static final int f8978i = -1;

    /* renamed from: q */
    private static final long[] f8979q = {255, 255, 255, 255};

    /* renamed from: r */
    private static final int f8980r = 150;

    /* renamed from: s */
    private static final int f8981s = 60;

    /* renamed from: a */
    protected Camera f8982a;

    /* renamed from: b */
    protected CameraPreview f8983b;

    /* renamed from: c */
    protected ScanBoxView f8984c;

    /* renamed from: d */
    protected AbstractC1302a f8985d;

    /* renamed from: e */
    protected boolean f8986e;

    /* renamed from: f */
    protected ProcessDataTask f8987f;

    /* renamed from: g */
    protected int f8988g;

    /* renamed from: h */
    protected BarcodeType f8989h;

    /* renamed from: j */
    private PointF[] f8990j;

    /* renamed from: k */
    private Paint f8991k;

    /* renamed from: l */
    private long f8992l;

    /* renamed from: m */
    private ValueAnimator f8993m;

    /* renamed from: n */
    private long f8994n;

    /* renamed from: o */
    private long f8995o;

    /* renamed from: p */
    private int f8996p;

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$a */
    /* loaded from: classes.dex */
    public interface AbstractC1302a {
        /* renamed from: a */
        void mo7123a();

        /* renamed from: a */
        void mo7120a(String str);

        /* renamed from: a */
        void mo7119a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public abstract ScanResult mo7126a(byte[] bArr, int i, int i2, boolean z);

    /* renamed from: a */
    protected abstract void mo29635a();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public abstract ScanResult mo7125b(Bitmap bitmap);

    public QRCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QRCodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f8986e = false;
        this.f8988g = 0;
        this.f8989h = BarcodeType.HIGH_FREQUENCY;
        this.f8992l = 0L;
        this.f8994n = 0L;
        this.f8995o = System.currentTimeMillis();
        this.f8996p = 0;
        m29720a(context, attributeSet);
        mo29635a();
    }

    /* renamed from: a */
    private void m29720a(Context context, AttributeSet attributeSet) {
        this.f8983b = new CameraPreview(context);
        this.f8983b.setDelegate(new CameraPreview.AbstractC1296a() { // from class: cn.bingoogolapple.qrcode.core.QRCodeView.1
            @Override // cn.bingoogolapple.qrcode.core.CameraPreview.AbstractC1296a
            /* renamed from: a */
            public void mo29691a() {
                QRCodeView.this.m29692q();
            }
        });
        this.f8984c = new ScanBoxView(context);
        this.f8984c.m29686a(this, attributeSet);
        this.f8983b.setId(C1303R.C1304id.bgaqrcode_camera_preview);
        addView(this.f8983b);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context, attributeSet);
        layoutParams.addRule(6, this.f8983b.getId());
        layoutParams.addRule(8, this.f8983b.getId());
        addView(this.f8984c, layoutParams);
        this.f8991k = new Paint();
        this.f8991k.setColor(getScanBoxView().getCornerColor());
        this.f8991k.setStyle(Paint.Style.FILL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public void m29692q() {
        if (this.f8986e && this.f8983b.m29727e()) {
            try {
                this.f8982a.setOneShotPreviewCallback(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setDelegate(AbstractC1302a aVar) {
        this.f8985d = aVar;
    }

    public CameraPreview getCameraPreview() {
        return this.f8983b;
    }

    public ScanBoxView getScanBoxView() {
        return this.f8984c;
    }

    /* renamed from: b */
    public void m29710b() {
        ScanBoxView scanBoxView = this.f8984c;
        if (scanBoxView != null) {
            scanBoxView.setVisibility(0);
        }
    }

    /* renamed from: c */
    public void m29707c() {
        ScanBoxView scanBoxView = this.f8984c;
        if (scanBoxView != null) {
            scanBoxView.setVisibility(8);
        }
    }

    /* renamed from: d */
    public void m29705d() {
        m29722a(this.f8988g);
    }

    /* renamed from: a */
    public void m29722a(int i) {
        if (this.f8982a == null && Camera.getNumberOfCameras() != 0) {
            int b = m29709b(i);
            if (b != -1) {
                m29706c(b);
                return;
            }
            if (i == 0) {
                b = m29709b(1);
            } else if (i == 1) {
                b = m29709b(0);
            }
            if (b != -1) {
                m29706c(b);
            }
        }
    }

    /* renamed from: b */
    private int m29709b(int i) {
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
    private void m29706c(int i) {
        try {
            this.f8988g = i;
            this.f8982a = Camera.open(i);
            this.f8983b.setCamera(this.f8982a);
        } catch (Exception e) {
            e.printStackTrace();
            AbstractC1302a aVar = this.f8985d;
            if (aVar != null) {
                aVar.mo7123a();
            }
        }
    }

    /* renamed from: e */
    public void m29704e() {
        try {
            m29701h();
            if (this.f8982a != null) {
                this.f8983b.m29730b();
                this.f8983b.setCamera(null);
                this.f8982a.release();
                this.f8982a = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    public void m29703f() {
        this.f8986e = true;
        m29705d();
        m29692q();
    }

    /* renamed from: g */
    public void m29702g() {
        this.f8986e = false;
        ProcessDataTask dVar = this.f8987f;
        if (dVar != null) {
            dVar.m29636b();
            this.f8987f = null;
        }
        Camera camera = this.f8982a;
        if (camera != null) {
            try {
                camera.setOneShotPreviewCallback(null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: h */
    public void m29701h() {
        m29702g();
        m29707c();
    }

    /* renamed from: i */
    public void m29700i() {
        m29703f();
        m29710b();
    }

    /* renamed from: j */
    public void m29699j() {
        postDelayed(new Runnable() { // from class: cn.bingoogolapple.qrcode.core.QRCodeView.2
            @Override // java.lang.Runnable
            public void run() {
                QRCodeView.this.f8983b.m29729c();
            }
        }, this.f8983b.m29727e() ? 0L : 500L);
    }

    /* renamed from: k */
    public void m29698k() {
        this.f8983b.m29728d();
    }

    /* renamed from: l */
    public void m29697l() {
        m29704e();
        this.f8985d = null;
    }

    /* renamed from: m */
    public void m29696m() {
        if (!this.f8984c.getIsBarcode()) {
            this.f8984c.setIsBarcode(true);
        }
    }

    /* renamed from: n */
    public void m29695n() {
        if (this.f8984c.getIsBarcode()) {
            this.f8984c.setIsBarcode(false);
        }
    }

    public boolean getIsScanBarcodeStyle() {
        return this.f8984c.getIsBarcode();
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (BGAQRCodeUtil.m29669a()) {
            BGAQRCodeUtil.m29662a("两次 onPreviewFrame 时间间隔：" + (System.currentTimeMillis() - this.f8992l));
            this.f8992l = System.currentTimeMillis();
        }
        CameraPreview cameraPreview = this.f8983b;
        if (cameraPreview != null && cameraPreview.m29727e()) {
            try {
                m29713a(bArr, camera);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.f8986e) {
            ProcessDataTask dVar = this.f8987f;
            if (dVar == null || !(dVar.getStatus() == AsyncTask.Status.PENDING || this.f8987f.getStatus() == AsyncTask.Status.RUNNING)) {
                this.f8987f = new ProcessDataTask(camera, bArr, this, BGAQRCodeUtil.m29666a(getContext())).m29640a();
            }
        }
    }

    /* renamed from: a */
    private void m29713a(byte[] bArr, Camera camera) {
        CameraPreview cameraPreview = this.f8983b;
        if (cameraPreview != null && cameraPreview.m29727e()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f8995o >= 150) {
                this.f8995o = currentTimeMillis;
                long j = 0;
                long j2 = camera.getParameters().getPreviewSize().width * camera.getParameters().getPreviewSize().height;
                if (Math.abs(bArr.length - (((float) j2) * 1.5f)) < 1.0E-5f) {
                    boolean z = false;
                    for (int i = 0; i < j2; i += 10) {
                        j += bArr[i] & 255;
                    }
                    long j3 = j / (j2 / 10);
                    long[] jArr = f8979q;
                    int length = this.f8996p % jArr.length;
                    this.f8996p = length;
                    jArr[length] = j3;
                    this.f8996p++;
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
                    BGAQRCodeUtil.m29662a("摄像头环境亮度为：" + j3);
                    AbstractC1302a aVar = this.f8985d;
                    if (aVar != null) {
                        aVar.mo7119a(z);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m29714a(String str) {
        this.f8987f = new ProcessDataTask(str, this).m29640a();
    }

    /* renamed from: a */
    public void m29719a(Bitmap bitmap) {
        this.f8987f = new ProcessDataTask(bitmap, this).m29640a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m29715a(ScanResult eVar) {
        if (this.f8986e) {
            String str = eVar == null ? null : eVar.f9079a;
            if (TextUtils.isEmpty(str)) {
                try {
                    if (this.f8982a != null) {
                        this.f8982a.setOneShotPreviewCallback(this);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                this.f8986e = false;
                try {
                    if (this.f8985d != null) {
                        this.f8985d.mo7120a(str);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m29708b(ScanResult eVar) {
        if (this.f8985d != null) {
            this.f8985d.mo7120a(eVar == null ? null : eVar.f9079a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m29718a(Rect rect) {
        this.f8983b.m29733a(rect);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        PointF[] pointFArr;
        super.dispatchDraw(canvas);
        if (m29694o() && (pointFArr = this.f8990j) != null) {
            for (PointF pointF : pointFArr) {
                canvas.drawCircle(pointF.x, pointF.y, 10.0f, this.f8991k);
            }
            this.f8990j = null;
            postInvalidateDelayed(AdaptiveTrackSelection.f17650f);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public boolean m29694o() {
        ScanBoxView scanBoxView = this.f8984c;
        return scanBoxView != null && scanBoxView.m29675h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public boolean m29693p() {
        ScanBoxView scanBoxView = this.f8984c;
        return scanBoxView != null && scanBoxView.m29674i();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m29712a(PointF[] pointFArr, Rect rect, boolean z, String str) {
        if (pointFArr == null || pointFArr.length == 0) {
            return false;
        }
        try {
            Camera.Size previewSize = this.f8982a.getParameters().getPreviewSize();
            boolean z2 = this.f8988g == 1;
            int c = BGAQRCodeUtil.m29654c(getContext());
            PointF[] pointFArr2 = new PointF[pointFArr.length];
            int i = 0;
            for (PointF pointF : pointFArr) {
                pointFArr2[i] = m29723a(pointF.x, pointF.y, previewSize.width, previewSize.height, z2, c, rect);
                i++;
            }
            this.f8990j = pointFArr2;
            postInvalidate();
            if (z) {
                return m29711a(pointFArr2, str);
            }
            return false;
        } catch (Exception e) {
            this.f8990j = null;
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    private boolean m29711a(PointF[] pointFArr, final String str) {
        if (this.f8982a == null || this.f8984c == null || pointFArr == null || pointFArr.length < 1) {
            return false;
        }
        ValueAnimator valueAnimator = this.f8993m;
        if ((valueAnimator != null && valueAnimator.isRunning()) || System.currentTimeMillis() - this.f8994n < 1200) {
            return true;
        }
        Camera.Parameters parameters = this.f8982a.getParameters();
        if (!parameters.isZoomSupported()) {
            return false;
        }
        float f = pointFArr[0].x;
        float f2 = pointFArr[0].y;
        float f3 = pointFArr[1].x;
        float f4 = pointFArr[1].y;
        float abs = Math.abs(f - f3);
        float abs2 = Math.abs(f2 - f4);
        if (((int) Math.sqrt((abs * abs) + (abs2 * abs2))) > this.f8984c.getRectWidth() / 4) {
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
                qRCodeView.m29721a(i2, Math.min(i + i2, maxZoom), str);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m29721a(int i, int i2, final String str) {
        this.f8993m = ValueAnimator.ofInt(i, i2);
        this.f8993m.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cn.bingoogolapple.qrcode.core.QRCodeView.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (QRCodeView.this.f8983b != null && QRCodeView.this.f8983b.m29727e()) {
                    int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    Camera.Parameters parameters = QRCodeView.this.f8982a.getParameters();
                    parameters.setZoom(intValue);
                    QRCodeView.this.f8982a.setParameters(parameters);
                }
            }
        });
        this.f8993m.addListener(new AnimatorListenerAdapter() { // from class: cn.bingoogolapple.qrcode.core.QRCodeView.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                QRCodeView.this.m29715a(new ScanResult(str));
            }
        });
        this.f8993m.setDuration(600L);
        this.f8993m.setRepeatCount(0);
        this.f8993m.start();
        this.f8994n = System.currentTimeMillis();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f8993m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    /* renamed from: a */
    private PointF m29723a(float f, float f2, float f3, float f4, boolean z, int i, Rect rect) {
        PointF pointF;
        int width = getWidth();
        int height = getHeight();
        if (BGAQRCodeUtil.m29666a(getContext())) {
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
