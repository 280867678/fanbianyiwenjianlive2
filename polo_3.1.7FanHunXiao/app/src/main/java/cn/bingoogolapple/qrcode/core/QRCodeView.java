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
import p062d.p063a.p064a.p065a.BGAQRCodeUtil;
import p062d.p063a.p064a.p065a.ProcessDataTask;
import p062d.p063a.p064a.p065a.ScanResult;

/* loaded from: classes.dex */
public abstract class QRCodeView extends RelativeLayout implements Camera.PreviewCallback {

    /* renamed from: q */
    public static final long[] f135q = {255, 255, 255, 255};

    /* renamed from: b */
    public Camera f136b;

    /* renamed from: c */
    public CameraPreview f137c;

    /* renamed from: d */
    public ScanBoxView f138d;

    /* renamed from: e */
    public AbstractC0554e f139e;

    /* renamed from: f */
    public boolean f140f;

    /* renamed from: g */
    public ProcessDataTask f141g;

    /* renamed from: h */
    public int f142h;

    /* renamed from: i */
    public PointF[] f143i;

    /* renamed from: j */
    public Paint f144j;

    /* renamed from: k */
    public BarcodeType f145k;

    /* renamed from: l */
    public long f146l;

    /* renamed from: m */
    public ValueAnimator f147m;

    /* renamed from: n */
    public long f148n;

    /* renamed from: o */
    public long f149o;

    /* renamed from: p */
    public int f150p;

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$a */
    /* loaded from: classes.dex */
    public class C0550a implements CameraPreview.AbstractC0549b {
        public C0550a() {
        }

        @Override // cn.bingoogolapple.qrcode.core.CameraPreview.AbstractC0549b
        /* renamed from: a */
        public void mo21474a() {
            QRCodeView.this.m21475c();
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$b */
    /* loaded from: classes.dex */
    public class RunnableC0551b implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ int f152b;

        /* renamed from: c */
        public final /* synthetic */ int f153c;

        /* renamed from: d */
        public final /* synthetic */ int f154d;

        /* renamed from: e */
        public final /* synthetic */ String f155e;

        public RunnableC0551b(int i, int i2, int i3, String str) {
            this.f152b = i;
            this.f153c = i2;
            this.f154d = i3;
            this.f155e = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            QRCodeView qRCodeView = QRCodeView.this;
            int i = this.f152b;
            qRCodeView.m21486a(i, Math.min(this.f153c + i, this.f154d), this.f155e);
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$c */
    /* loaded from: classes.dex */
    public class C0552c implements ValueAnimator.AnimatorUpdateListener {
        public C0552c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CameraPreview cameraPreview = QRCodeView.this.f137c;
            if (cameraPreview != null && cameraPreview.m21496a()) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                Camera.Parameters parameters = QRCodeView.this.f136b.getParameters();
                parameters.setZoom(intValue);
                QRCodeView.this.f136b.setParameters(parameters);
            }
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$d */
    /* loaded from: classes.dex */
    public class C0553d extends AnimatorListenerAdapter {

        /* renamed from: b */
        public final /* synthetic */ String f158b;

        public C0553d(String str) {
            this.f158b = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            QRCodeView.this.m21476b(new ScanResult(this.f158b));
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$e */
    /* loaded from: classes.dex */
    public interface AbstractC0554e {
        /* renamed from: a */
        void m21473a(String str);

        /* renamed from: a */
        void m21472a(boolean z);
    }

    public QRCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public abstract ScanResult mo21456a(Bitmap bitmap);

    /* renamed from: a */
    public abstract ScanResult mo21454a(byte[] bArr, int i, int i2, boolean z);

    /* renamed from: b */
    public void m21476b(ScanResult dVar) {
        if (this.f140f) {
            String str = dVar == null ? null : dVar.f11714a;
            if (TextUtils.isEmpty(str)) {
                try {
                    if (this.f136b != null) {
                        this.f136b.setOneShotPreviewCallback(this);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                this.f140f = false;
                try {
                    if (this.f139e != null) {
                        this.f139e.m21473a(str);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* renamed from: c */
    public final void m21475c() {
        if (this.f140f && this.f137c.m21496a()) {
            try {
                this.f136b.setOneShotPreviewCallback(this);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: d */
    public abstract void mo21453d();

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        PointF[] pointFArr;
        super.dispatchDraw(canvas);
        if (m21477b() && (pointFArr = this.f143i) != null) {
            for (PointF pointF : pointFArr) {
                canvas.drawCircle(pointF.x, pointF.y, 10.0f, this.f144j);
            }
            this.f143i = null;
            postInvalidateDelayed(2000L);
        }
    }

    public CameraPreview getCameraPreview() {
        return this.f137c;
    }

    public boolean getIsScanBarcodeStyle() {
        return this.f138d.getIsBarcode();
    }

    public ScanBoxView getScanBoxView() {
        return this.f138d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f147m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (BGAQRCodeUtil.m11053a()) {
            BGAQRCodeUtil.m11046a("两次 onPreviewFrame 时间间隔：" + (System.currentTimeMillis() - this.f146l));
            this.f146l = System.currentTimeMillis();
        }
        CameraPreview cameraPreview = this.f137c;
        if (cameraPreview != null && cameraPreview.m21496a()) {
            try {
                m21480a(bArr, camera);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.f140f) {
            ProcessDataTask cVar = this.f141g;
            if (cVar == null || !(cVar.getStatus() == AsyncTask.Status.PENDING || this.f141g.getStatus() == AsyncTask.Status.RUNNING)) {
                ProcessDataTask cVar2 = new ProcessDataTask(camera, bArr, this, BGAQRCodeUtil.m11039c(getContext()));
                cVar2.m11030a();
                this.f141g = cVar2;
            }
        }
    }

    public void setDelegate(AbstractC0554e eVar) {
        this.f139e = eVar;
    }

    public QRCodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f140f = false;
        this.f142h = 0;
        this.f145k = BarcodeType.HIGH_FREQUENCY;
        this.f146l = 0L;
        this.f148n = 0L;
        this.f149o = System.currentTimeMillis();
        this.f150p = 0;
        m21485a(context, attributeSet);
        mo21453d();
    }

    /* renamed from: a */
    public final void m21485a(Context context, AttributeSet attributeSet) {
        this.f137c = new CameraPreview(context);
        this.f137c.setDelegate(new C0550a());
        this.f138d = new ScanBoxView(context);
        this.f138d.m21467a(this, attributeSet);
        this.f137c.setId(R$id.bgaqrcode_camera_preview);
        addView(this.f137c);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context, attributeSet);
        layoutParams.addRule(6, this.f137c.getId());
        layoutParams.addRule(8, this.f137c.getId());
        addView(this.f138d, layoutParams);
        this.f144j = new Paint();
        this.f144j.setColor(getScanBoxView().getCornerColor());
        this.f144j.setStyle(Paint.Style.FILL);
    }

    /* renamed from: b */
    public boolean m21477b() {
        ScanBoxView scanBoxView = this.f138d;
        return scanBoxView != null && scanBoxView.m21460e();
    }

    /* renamed from: a */
    public final void m21480a(byte[] bArr, Camera camera) {
        CameraPreview cameraPreview = this.f137c;
        if (cameraPreview != null && cameraPreview.m21496a()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f149o >= 150) {
                this.f149o = currentTimeMillis;
                long j = 0;
                long j2 = camera.getParameters().getPreviewSize().width * camera.getParameters().getPreviewSize().height;
                if (Math.abs(bArr.length - (((float) j2) * 1.5f)) < 1.0E-5f) {
                    boolean z = false;
                    for (int i = 0; i < j2; i += 10) {
                        j += bArr[i] & 255;
                    }
                    long j3 = j / (j2 / 10);
                    long[] jArr = f135q;
                    int length = this.f150p % jArr.length;
                    this.f150p = length;
                    jArr[length] = j3;
                    this.f150p++;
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
                    BGAQRCodeUtil.m11046a("摄像头环境亮度为：" + j3);
                    AbstractC0554e eVar = this.f139e;
                    if (eVar != null) {
                        eVar.m21472a(z);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m21481a(ScanResult dVar) {
        if (this.f139e != null) {
            this.f139e.m21473a(dVar == null ? null : dVar.f11714a);
        }
    }

    /* renamed from: a */
    public void m21484a(Rect rect) {
        this.f137c.m21494a(rect);
    }

    /* renamed from: a */
    public boolean m21488a() {
        ScanBoxView scanBoxView = this.f138d;
        return scanBoxView != null && scanBoxView.m21464c();
    }

    /* renamed from: a */
    public boolean m21479a(PointF[] pointFArr, Rect rect, boolean z, String str) {
        if (!(pointFArr == null || pointFArr.length == 0)) {
            try {
                Camera.Size previewSize = this.f136b.getParameters().getPreviewSize();
                boolean z2 = this.f142h == 1;
                int b = BGAQRCodeUtil.m11043b(getContext());
                PointF[] pointFArr2 = new PointF[pointFArr.length];
                int i = 0;
                for (PointF pointF : pointFArr) {
                    pointFArr2[i] = m21487a(pointF.x, pointF.y, previewSize.width, previewSize.height, z2, b, rect);
                    i++;
                }
                this.f143i = pointFArr2;
                postInvalidate();
                if (z) {
                    return m21478a(pointFArr2, str);
                }
                return false;
            } catch (Exception e) {
                this.f143i = null;
                e.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m21478a(PointF[] pointFArr, String str) {
        if (this.f136b == null || this.f138d == null || pointFArr == null || pointFArr.length < 1) {
            return false;
        }
        ValueAnimator valueAnimator = this.f147m;
        if ((valueAnimator != null && valueAnimator.isRunning()) || System.currentTimeMillis() - this.f148n < 1200) {
            return true;
        }
        Camera.Parameters parameters = this.f136b.getParameters();
        if (!parameters.isZoomSupported()) {
            return false;
        }
        float f = pointFArr[0].x;
        float f2 = pointFArr[0].y;
        float f3 = pointFArr[1].x;
        float f4 = pointFArr[1].y;
        float abs = Math.abs(f - f3);
        float abs2 = Math.abs(f2 - f4);
        if (((int) Math.sqrt((abs * abs) + (abs2 * abs2))) > this.f138d.getRectWidth() / 4) {
            return false;
        }
        int maxZoom = parameters.getMaxZoom();
        post(new RunnableC0551b(parameters.getZoom(), maxZoom / 4, maxZoom, str));
        return true;
    }

    /* renamed from: a */
    public final void m21486a(int i, int i2, String str) {
        this.f147m = ValueAnimator.ofInt(i, i2);
        this.f147m.addUpdateListener(new C0552c());
        this.f147m.addListener(new C0553d(str));
        this.f147m.setDuration(600L);
        this.f147m.setRepeatCount(0);
        this.f147m.start();
        this.f148n = System.currentTimeMillis();
    }

    /* renamed from: a */
    public final PointF m21487a(float f, float f2, float f3, float f4, boolean z, int i, Rect rect) {
        PointF pointF;
        int width = getWidth();
        int height = getHeight();
        if (BGAQRCodeUtil.m11039c(getContext())) {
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
