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
    public static final long[] q = {255, 255, 255, 255};

    /* renamed from: b  reason: collision with root package name */
    public Camera f75b;

    /* renamed from: c  reason: collision with root package name */
    public CameraPreview f76c;

    /* renamed from: d  reason: collision with root package name */
    public ScanBoxView f77d;

    /* renamed from: e  reason: collision with root package name */
    public e f78e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f79f;

    /* renamed from: g  reason: collision with root package name */
    public d.a.a.a.c f80g;

    /* renamed from: h  reason: collision with root package name */
    public int f81h;

    /* renamed from: i  reason: collision with root package name */
    public PointF[] f82i;
    public Paint j;
    public BarcodeType k;
    public long l;
    public ValueAnimator m;
    public long n;
    public long o;
    public int p;

    /* loaded from: classes.dex */
    public class a implements CameraPreview.b {
        public a() {
        }

        @Override // cn.bingoogolapple.qrcode.core.CameraPreview.b
        public void a() {
            QRCodeView.this.c();
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f84b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ int f85c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ int f86d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ String f87e;

        public b(int i2, int i3, int i4, String str) {
            this.f84b = i2;
            this.f85c = i3;
            this.f86d = i4;
            this.f87e = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            QRCodeView qRCodeView = QRCodeView.this;
            int i2 = this.f84b;
            qRCodeView.a(i2, Math.min(this.f85c + i2, this.f86d), this.f87e);
        }
    }

    /* loaded from: classes.dex */
    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CameraPreview cameraPreview = QRCodeView.this.f76c;
            if (cameraPreview != null && cameraPreview.a()) {
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                Camera.Parameters parameters = QRCodeView.this.f75b.getParameters();
                parameters.setZoom(intValue);
                QRCodeView.this.f75b.setParameters(parameters);
            }
        }
    }

    /* loaded from: classes.dex */
    public class d extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f90b;

        public d(String str) {
            this.f90b = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            QRCodeView.this.b(new d.a.a.a.d(this.f90b));
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a(String str);

        void a(boolean z);
    }

    public QRCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public abstract d.a.a.a.d a(Bitmap bitmap);

    public abstract d.a.a.a.d a(byte[] bArr, int i2, int i3, boolean z);

    public void b(d.a.a.a.d dVar) {
        if (this.f79f) {
            String str = dVar == null ? null : dVar.f7505a;
            if (TextUtils.isEmpty(str)) {
                try {
                    if (this.f75b != null) {
                        this.f75b.setOneShotPreviewCallback(this);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } else {
                this.f79f = false;
                try {
                    if (this.f78e != null) {
                        this.f78e.a(str);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    public final void c() {
        if (this.f79f && this.f76c.a()) {
            try {
                this.f75b.setOneShotPreviewCallback(this);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public abstract void d();

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        PointF[] pointFArr;
        super.dispatchDraw(canvas);
        if (b() && (pointFArr = this.f82i) != null) {
            for (PointF pointF : pointFArr) {
                canvas.drawCircle(pointF.x, pointF.y, 10.0f, this.j);
            }
            this.f82i = null;
            postInvalidateDelayed(2000L);
        }
    }

    public CameraPreview getCameraPreview() {
        return this.f76c;
    }

    public boolean getIsScanBarcodeStyle() {
        return this.f77d.getIsBarcode();
    }

    public ScanBoxView getScanBoxView() {
        return this.f77d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (d.a.a.a.a.a()) {
            d.a.a.a.a.a("两次 onPreviewFrame 时间间隔：" + (System.currentTimeMillis() - this.l));
            this.l = System.currentTimeMillis();
        }
        CameraPreview cameraPreview = this.f76c;
        if (cameraPreview != null && cameraPreview.a()) {
            try {
                a(bArr, camera);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (this.f79f) {
            d.a.a.a.c cVar = this.f80g;
            if (cVar == null || !(cVar.getStatus() == AsyncTask.Status.PENDING || this.f80g.getStatus() == AsyncTask.Status.RUNNING)) {
                d.a.a.a.c cVar2 = new d.a.a.a.c(camera, bArr, this, d.a.a.a.a.c(getContext()));
                cVar2.a();
                this.f80g = cVar2;
            }
        }
    }

    public void setDelegate(e eVar) {
        this.f78e = eVar;
    }

    public QRCodeView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f79f = false;
        this.f81h = 0;
        this.k = BarcodeType.HIGH_FREQUENCY;
        this.l = 0L;
        this.n = 0L;
        this.o = System.currentTimeMillis();
        this.p = 0;
        a(context, attributeSet);
        d();
    }

    public final void a(Context context, AttributeSet attributeSet) {
        this.f76c = new CameraPreview(context);
        this.f76c.setDelegate(new a());
        this.f77d = new ScanBoxView(context);
        this.f77d.a(this, attributeSet);
        this.f76c.setId(R$id.bgaqrcode_camera_preview);
        addView(this.f76c);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context, attributeSet);
        layoutParams.addRule(6, this.f76c.getId());
        layoutParams.addRule(8, this.f76c.getId());
        addView(this.f77d, layoutParams);
        this.j = new Paint();
        this.j.setColor(getScanBoxView().getCornerColor());
        this.j.setStyle(Paint.Style.FILL);
    }

    public boolean b() {
        ScanBoxView scanBoxView = this.f77d;
        return scanBoxView != null && scanBoxView.e();
    }

    public final void a(byte[] bArr, Camera camera) {
        CameraPreview cameraPreview = this.f76c;
        if (cameraPreview != null && cameraPreview.a()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.o >= 150) {
                this.o = currentTimeMillis;
                long j = 0;
                long j2 = camera.getParameters().getPreviewSize().width * camera.getParameters().getPreviewSize().height;
                if (Math.abs(bArr.length - (((float) j2) * 1.5f)) < 1.0E-5f) {
                    boolean z = false;
                    for (int i2 = 0; i2 < j2; i2 += 10) {
                        j += bArr[i2] & 255;
                    }
                    long j3 = j / (j2 / 10);
                    long[] jArr = q;
                    int length = this.p % jArr.length;
                    this.p = length;
                    jArr[length] = j3;
                    this.p++;
                    int length2 = jArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length2) {
                            z = true;
                            break;
                        } else if (jArr[i3] > 60) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    d.a.a.a.a.a("摄像头环境亮度为：" + j3);
                    e eVar = this.f78e;
                    if (eVar != null) {
                        eVar.a(z);
                    }
                }
            }
        }
    }

    public void a(d.a.a.a.d dVar) {
        if (this.f78e != null) {
            this.f78e.a(dVar == null ? null : dVar.f7505a);
        }
    }

    public void a(Rect rect) {
        this.f76c.a(rect);
    }

    public boolean a() {
        ScanBoxView scanBoxView = this.f77d;
        return scanBoxView != null && scanBoxView.c();
    }

    public boolean a(PointF[] pointFArr, Rect rect, boolean z, String str) {
        if (!(pointFArr == null || pointFArr.length == 0)) {
            try {
                Camera.Size previewSize = this.f75b.getParameters().getPreviewSize();
                boolean z2 = this.f81h == 1;
                int b2 = d.a.a.a.a.b(getContext());
                PointF[] pointFArr2 = new PointF[pointFArr.length];
                int i2 = 0;
                for (PointF pointF : pointFArr) {
                    pointFArr2[i2] = a(pointF.x, pointF.y, previewSize.width, previewSize.height, z2, b2, rect);
                    i2++;
                }
                this.f82i = pointFArr2;
                postInvalidate();
                if (z) {
                    return a(pointFArr2, str);
                }
                return false;
            } catch (Exception e2) {
                this.f82i = null;
                e2.printStackTrace();
            }
        }
        return false;
    }

    public final boolean a(PointF[] pointFArr, String str) {
        if (this.f75b == null || this.f77d == null || pointFArr == null || pointFArr.length < 1) {
            return false;
        }
        ValueAnimator valueAnimator = this.m;
        if ((valueAnimator != null && valueAnimator.isRunning()) || System.currentTimeMillis() - this.n < 1200) {
            return true;
        }
        Camera.Parameters parameters = this.f75b.getParameters();
        if (!parameters.isZoomSupported()) {
            return false;
        }
        float f2 = pointFArr[0].x;
        float f3 = pointFArr[0].y;
        float f4 = pointFArr[1].x;
        float f5 = pointFArr[1].y;
        float abs = Math.abs(f2 - f4);
        float abs2 = Math.abs(f3 - f5);
        if (((int) Math.sqrt((abs * abs) + (abs2 * abs2))) > this.f77d.getRectWidth() / 4) {
            return false;
        }
        int maxZoom = parameters.getMaxZoom();
        post(new b(parameters.getZoom(), maxZoom / 4, maxZoom, str));
        return true;
    }

    public final void a(int i2, int i3, String str) {
        this.m = ValueAnimator.ofInt(i2, i3);
        this.m.addUpdateListener(new c());
        this.m.addListener(new d(str));
        this.m.setDuration(600L);
        this.m.setRepeatCount(0);
        this.m.start();
        this.n = System.currentTimeMillis();
    }

    public final PointF a(float f2, float f3, float f4, float f5, boolean z, int i2, Rect rect) {
        PointF pointF;
        int width = getWidth();
        int height = getHeight();
        if (d.a.a.a.a.c(getContext())) {
            float f6 = width;
            float f7 = height;
            pointF = new PointF((f5 - f2) * (f6 / f5), (f4 - f3) * (f7 / f4));
            pointF.y = f7 - pointF.y;
            pointF.x = f6 - pointF.x;
            if (rect == null) {
                pointF.y += i2;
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
