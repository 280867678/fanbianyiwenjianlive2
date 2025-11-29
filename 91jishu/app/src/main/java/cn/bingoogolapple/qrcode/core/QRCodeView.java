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

    /* renamed from: a */
    private static final long[] f13301a = {255, 255, 255, 255};

    /* renamed from: b */
    protected Camera f13302b;

    /* renamed from: c */
    protected CameraPreview f13303c;

    /* renamed from: d */
    protected ScanBoxView f13304d;

    /* renamed from: e */
    protected AbstractC3249e f13305e;

    /* renamed from: f */
    protected boolean f13306f;

    /* renamed from: g */
    protected AsyncTaskC3253d f13307g;

    /* renamed from: h */
    protected int f13308h;

    /* renamed from: i */
    private PointF[] f13309i;

    /* renamed from: j */
    private Paint f13310j;

    /* renamed from: k */
    protected EnumC3251b f13311k;

    /* renamed from: l */
    private long f13312l;

    /* renamed from: m */
    private ValueAnimator f13313m;

    /* renamed from: n */
    private long f13314n;

    /* renamed from: o */
    private long f13315o;

    /* renamed from: p */
    private int f13316p;

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$a */
    /* loaded from: classes.dex */
    public class C3245a implements CameraPreview.AbstractC3244b {
        C3245a() {
            QRCodeView.this = r1;
        }

        @Override // cn.bingoogolapple.qrcode.core.CameraPreview.AbstractC3244b
        /* renamed from: a */
        public void mo14691a() {
            QRCodeView.this.m14700q();
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$b */
    /* loaded from: classes.dex */
    public class RunnableC3246b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f13318a;

        /* renamed from: b */
        final /* synthetic */ int f13319b;

        /* renamed from: c */
        final /* synthetic */ int f13320c;

        /* renamed from: d */
        final /* synthetic */ String f13321d;

        RunnableC3246b(int i, int i2, int i3, String str) {
            QRCodeView.this = r1;
            this.f13318a = i;
            this.f13319b = i2;
            this.f13320c = i3;
            this.f13321d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            QRCodeView qRCodeView = QRCodeView.this;
            int i = this.f13318a;
            qRCodeView.m14698t(i, Math.min(this.f13319b + i, this.f13320c), this.f13321d);
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$c */
    /* loaded from: classes.dex */
    public class C3247c implements ValueAnimator.AnimatorUpdateListener {
        C3247c() {
            QRCodeView.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CameraPreview cameraPreview = QRCodeView.this.f13303c;
            if (cameraPreview == null || !cameraPreview.m14723d()) {
                return;
            }
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            Camera.Parameters parameters = QRCodeView.this.f13302b.getParameters();
            parameters.setZoom(intValue);
            QRCodeView.this.f13302b.setParameters(parameters);
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$d */
    /* loaded from: classes.dex */
    public class C3248d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ String f13324a;

        C3248d(String str) {
            QRCodeView.this = r1;
            this.f13324a = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            QRCodeView.this.m14702m(new C3257h(this.f13324a));
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$e */
    /* loaded from: classes.dex */
    public interface AbstractC3249e {
        /* renamed from: p */
        void mo6115p();

        /* renamed from: w */
        void mo6114w(String str);

        /* renamed from: z */
        void mo6113z(boolean z);
    }

    public QRCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QRCodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13306f = false;
        this.f13308h = 0;
        this.f13311k = EnumC3251b.HIGH_FREQUENCY;
        this.f13312l = 0L;
        this.f13314n = 0L;
        this.f13315o = System.currentTimeMillis();
        this.f13316p = 0;
        m14707h(context, attributeSet);
        mo14643r();
    }

    /* renamed from: C */
    private PointF m14716C(float f, float f2, float f3, float f4, boolean z, int i, Rect rect) {
        PointF pointF;
        int width = getWidth();
        int height = getHeight();
        if (C3250a.m14662m(getContext())) {
            float f5 = width;
            float f6 = height;
            pointF = new PointF((f4 - f) * (f5 / f4), (f3 - f2) * (f6 / f3));
            float f7 = f6 - pointF.y;
            pointF.y = f7;
            pointF.x = f5 - pointF.x;
            if (rect == null) {
                pointF.y = f7 + i;
            }
        } else {
            float f8 = width;
            pointF = new PointF(f * (f8 / f3), f2 * (height / f4));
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

    /* renamed from: d */
    private int m14711d(int i) {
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

    /* renamed from: e */
    private void m14710e(byte[] bArr, Camera camera) {
        CameraPreview cameraPreview = this.f13303c;
        if (cameraPreview == null || !cameraPreview.m14723d()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f13315o < 150) {
            return;
        }
        this.f13315o = currentTimeMillis;
        long j = 0;
        long j2 = camera.getParameters().getPreviewSize().width * camera.getParameters().getPreviewSize().height;
        if (Math.abs(bArr.length - (((float) j2) * 1.5f)) >= 1.0E-5f) {
            return;
        }
        boolean z = false;
        for (int i = 0; i < j2; i += 10) {
            j += bArr[i] & 255;
        }
        long j3 = j / (j2 / 10);
        long[] jArr = f13301a;
        int length = this.f13316p % jArr.length;
        this.f13316p = length;
        jArr[length] = j3;
        this.f13316p = length + 1;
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
        C3250a.m14670e("摄像头环境亮度为：" + j3);
        AbstractC3249e abstractC3249e = this.f13305e;
        if (abstractC3249e == null) {
            return;
        }
        abstractC3249e.mo6113z(z);
    }

    /* renamed from: f */
    private boolean m14709f(PointF[] pointFArr, String str) {
        if (this.f13302b == null || this.f13304d == null || pointFArr == null || pointFArr.length < 1) {
            return false;
        }
        ValueAnimator valueAnimator = this.f13313m;
        if ((valueAnimator != null && valueAnimator.isRunning()) || System.currentTimeMillis() - this.f13314n < 1200) {
            return true;
        }
        Camera.Parameters parameters = this.f13302b.getParameters();
        if (!parameters.isZoomSupported()) {
            return false;
        }
        float f = pointFArr[0].x;
        float f2 = pointFArr[0].y;
        float f3 = pointFArr[1].x;
        float f4 = pointFArr[1].y;
        float abs = Math.abs(f - f3);
        float abs2 = Math.abs(f2 - f4);
        if (((int) Math.sqrt((abs * abs) + (abs2 * abs2))) > this.f13304d.getRectWidth() / 4) {
            return false;
        }
        int maxZoom = parameters.getMaxZoom();
        post(new RunnableC3246b(parameters.getZoom(), maxZoom / 4, maxZoom, str));
        return true;
    }

    /* renamed from: h */
    private void m14707h(Context context, AttributeSet attributeSet) {
        CameraPreview cameraPreview = new CameraPreview(context);
        this.f13303c = cameraPreview;
        cameraPreview.setDelegate(new C3245a());
        ScanBoxView scanBoxView = new ScanBoxView(context);
        this.f13304d = scanBoxView;
        scanBoxView.m14682i(this, attributeSet);
        this.f13303c.setId(C3254e.f13392a);
        addView(this.f13303c);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context, attributeSet);
        layoutParams.addRule(6, this.f13303c.getId());
        layoutParams.addRule(8, this.f13303c.getId());
        addView(this.f13304d, layoutParams);
        Paint paint = new Paint();
        this.f13310j = paint;
        paint.setColor(getScanBoxView().getCornerColor());
        this.f13310j.setStyle(Paint.Style.FILL);
    }

    /* renamed from: q */
    public void m14700q() {
        if (!this.f13306f || !this.f13303c.m14723d()) {
            return;
        }
        try {
            this.f13302b.setOneShotPreviewCallback(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: t */
    public void m14698t(int i, int i2, String str) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        this.f13313m = ofInt;
        ofInt.addUpdateListener(new C3247c());
        this.f13313m.addListener(new C3248d(str));
        this.f13313m.setDuration(600L);
        this.f13313m.setRepeatCount(0);
        this.f13313m.start();
        this.f13314n = System.currentTimeMillis();
    }

    /* renamed from: w */
    private void m14695w(int i) {
        try {
            this.f13308h = i;
            Camera open = Camera.open(i);
            this.f13302b = open;
            this.f13303c.setCamera(open);
        } catch (Exception e) {
            e.printStackTrace();
            AbstractC3249e abstractC3249e = this.f13305e;
            if (abstractC3249e == null) {
                return;
            }
            abstractC3249e.mo6115p();
        }
    }

    /* renamed from: A */
    public void m14718A() {
        this.f13306f = false;
        AsyncTaskC3253d asyncTaskC3253d = this.f13307g;
        if (asyncTaskC3253d != null) {
            asyncTaskC3253d.m14651a();
            this.f13307g = null;
        }
        Camera camera = this.f13302b;
        if (camera != null) {
            try {
                camera.setOneShotPreviewCallback(null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: B */
    public void m14717B() {
        m14718A();
        m14708g();
    }

    /* renamed from: D */
    public boolean m14715D(PointF[] pointFArr, Rect rect, boolean z, String str) {
        if (pointFArr != null && pointFArr.length != 0) {
            try {
                Camera.Size previewSize = this.f13302b.getParameters().getPreviewSize();
                boolean z2 = this.f13308h == 1;
                int m14664k = C3250a.m14664k(getContext());
                PointF[] pointFArr2 = new PointF[pointFArr.length];
                int i = 0;
                for (PointF pointF : pointFArr) {
                    pointFArr2[i] = m14716C(pointF.x, pointF.y, previewSize.width, previewSize.height, z2, m14664k, rect);
                    i++;
                }
                this.f13309i = pointFArr2;
                postInvalidate();
                if (!z) {
                    return false;
                }
                return m14709f(pointFArr2, str);
            } catch (Exception e) {
                this.f13309i = null;
                e.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: c */
    public void m14712c(String str) {
        this.f13307g = new AsyncTaskC3253d(str, this).m14648d();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        PointF[] pointFArr;
        super.dispatchDraw(canvas);
        if (!m14705j() || (pointFArr = this.f13309i) == null) {
            return;
        }
        for (PointF pointF : pointFArr) {
            canvas.drawCircle(pointF.x, pointF.y, 10.0f, this.f13310j);
        }
        this.f13309i = null;
        postInvalidateDelayed(2000L);
    }

    /* renamed from: g */
    public void m14708g() {
        ScanBoxView scanBoxView = this.f13304d;
        if (scanBoxView != null) {
            scanBoxView.setVisibility(8);
        }
    }

    public CameraPreview getCameraPreview() {
        return this.f13303c;
    }

    public boolean getIsScanBarcodeStyle() {
        return this.f13304d.getIsBarcode();
    }

    public ScanBoxView getScanBoxView() {
        return this.f13304d;
    }

    /* renamed from: i */
    public boolean m14706i() {
        ScanBoxView scanBoxView = this.f13304d;
        return scanBoxView != null && scanBoxView.m14680k();
    }

    /* renamed from: j */
    public boolean m14705j() {
        ScanBoxView scanBoxView = this.f13304d;
        return scanBoxView != null && scanBoxView.m14678m();
    }

    /* renamed from: k */
    public void m14704k() {
        m14692z();
        this.f13305e = null;
    }

    /* renamed from: l */
    public void m14703l(C3257h c3257h) {
        AbstractC3249e abstractC3249e = this.f13305e;
        if (abstractC3249e != null) {
            abstractC3249e.mo6114w(c3257h == null ? null : c3257h.f13430a);
        }
    }

    /* renamed from: m */
    public void m14702m(C3257h c3257h) {
        if (!this.f13306f) {
            return;
        }
        String str = c3257h == null ? null : c3257h.f13430a;
        try {
            if (TextUtils.isEmpty(str)) {
                Camera camera = this.f13302b;
                if (camera != null) {
                    camera.setOneShotPreviewCallback(this);
                }
            } else {
                this.f13306f = false;
                AbstractC3249e abstractC3249e = this.f13305e;
                if (abstractC3249e != null) {
                    abstractC3249e.mo6114w(str);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: n */
    public void m14701n(Rect rect) {
        this.f13303c.m14722e(rect);
    }

    /* renamed from: o */
    public abstract C3257h mo14645o(Bitmap bitmap);

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f13313m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (C3250a.m14663l()) {
            C3250a.m14670e("两次 onPreviewFrame 时间间隔：" + (System.currentTimeMillis() - this.f13312l));
            this.f13312l = System.currentTimeMillis();
        }
        CameraPreview cameraPreview = this.f13303c;
        if (cameraPreview != null && cameraPreview.m14723d()) {
            try {
                m14710e(bArr, camera);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.f13306f) {
            AsyncTaskC3253d asyncTaskC3253d = this.f13307g;
            if (asyncTaskC3253d != null && (asyncTaskC3253d.getStatus() == AsyncTask.Status.PENDING || this.f13307g.getStatus() == AsyncTask.Status.RUNNING)) {
                return;
            }
            this.f13307g = new AsyncTaskC3253d(camera, bArr, this, C3250a.m14662m(getContext())).m14648d();
        }
    }

    /* renamed from: p */
    public abstract C3257h mo14644p(byte[] bArr, int i, int i2, boolean z);

    /* renamed from: r */
    protected abstract void mo14643r();

    /* renamed from: s */
    public void m14699s() {
        ScanBoxView scanBoxView = this.f13304d;
        if (scanBoxView != null) {
            scanBoxView.setVisibility(0);
        }
    }

    public void setDelegate(AbstractC3249e abstractC3249e) {
        this.f13305e = abstractC3249e;
    }

    /* renamed from: u */
    public void m14697u() {
        m14696v(this.f13308h);
    }

    /* renamed from: v */
    public void m14696v(int i) {
        if (this.f13302b != null || Camera.getNumberOfCameras() == 0) {
            return;
        }
        int m14711d = m14711d(i);
        if (m14711d != -1) {
            m14695w(m14711d);
            return;
        }
        if (i == 0) {
            m14711d = m14711d(1);
        } else if (i == 1) {
            m14711d = m14711d(0);
        }
        if (m14711d == -1) {
            return;
        }
        m14695w(m14711d);
    }

    /* renamed from: x */
    public void m14694x() {
        this.f13306f = true;
        m14697u();
        m14700q();
    }

    /* renamed from: y */
    public void m14693y() {
        m14694x();
        m14699s();
    }

    /* renamed from: z */
    public void m14692z() {
        try {
            m14717B();
            if (this.f13302b == null) {
                return;
            }
            this.f13303c.m14719h();
            this.f13303c.setCamera(null);
            this.f13302b.release();
            this.f13302b = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
