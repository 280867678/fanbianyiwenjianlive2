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
    private static final long[] f13443a = {255, 255, 255, 255};

    /* renamed from: b */
    protected Camera f13444b;

    /* renamed from: c */
    protected CameraPreview f13445c;

    /* renamed from: d */
    protected ScanBoxView f13446d;

    /* renamed from: e */
    protected AbstractC3310e f13447e;

    /* renamed from: f */
    protected boolean f13448f;

    /* renamed from: g */
    protected AsyncTaskC3314d f13449g;

    /* renamed from: h */
    protected int f13450h;

    /* renamed from: i */
    private PointF[] f13451i;

    /* renamed from: j */
    private Paint f13452j;

    /* renamed from: k */
    protected EnumC3312b f13453k;

    /* renamed from: l */
    private long f13454l;

    /* renamed from: m */
    private ValueAnimator f13455m;

    /* renamed from: n */
    private long f13456n;

    /* renamed from: o */
    private long f13457o;

    /* renamed from: p */
    private int f13458p;

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$a */
    /* loaded from: classes.dex */
    public class C3306a implements CameraPreview.AbstractC3305b {
        C3306a() {
            QRCodeView.this = r1;
        }

        @Override // cn.bingoogolapple.qrcode.core.CameraPreview.AbstractC3305b
        /* renamed from: a */
        public void mo15628a() {
            QRCodeView.this.m15637q();
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$b */
    /* loaded from: classes.dex */
    public class RunnableC3307b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f13460a;

        /* renamed from: b */
        final /* synthetic */ int f13461b;

        /* renamed from: c */
        final /* synthetic */ int f13462c;

        /* renamed from: d */
        final /* synthetic */ String f13463d;

        RunnableC3307b(int i, int i2, int i3, String str) {
            QRCodeView.this = r1;
            this.f13460a = i;
            this.f13461b = i2;
            this.f13462c = i3;
            this.f13463d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            QRCodeView qRCodeView = QRCodeView.this;
            int i = this.f13460a;
            qRCodeView.m15635t(i, Math.min(this.f13461b + i, this.f13462c), this.f13463d);
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$c */
    /* loaded from: classes.dex */
    public class C3308c implements ValueAnimator.AnimatorUpdateListener {
        C3308c() {
            QRCodeView.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CameraPreview cameraPreview = QRCodeView.this.f13445c;
            if (cameraPreview == null || !cameraPreview.m15660d()) {
                return;
            }
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            Camera.Parameters parameters = QRCodeView.this.f13444b.getParameters();
            parameters.setZoom(intValue);
            QRCodeView.this.f13444b.setParameters(parameters);
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$d */
    /* loaded from: classes.dex */
    public class C3309d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ String f13466a;

        C3309d(String str) {
            QRCodeView.this = r1;
            this.f13466a = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            QRCodeView.this.m15639m(new C3318h(this.f13466a));
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$e */
    /* loaded from: classes.dex */
    public interface AbstractC3310e {
        /* renamed from: C */
        void mo6418C(String str);

        /* renamed from: G */
        void mo6417G(boolean z);

        /* renamed from: s */
        void mo6410s();
    }

    public QRCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QRCodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13448f = false;
        this.f13450h = 0;
        this.f13453k = EnumC3312b.HIGH_FREQUENCY;
        this.f13454l = 0L;
        this.f13456n = 0L;
        this.f13457o = System.currentTimeMillis();
        this.f13458p = 0;
        m15644h(context, attributeSet);
        mo15580r();
    }

    /* renamed from: C */
    private PointF m15653C(float f, float f2, float f3, float f4, boolean z, int i, Rect rect) {
        PointF pointF;
        int width = getWidth();
        int height = getHeight();
        if (C3311a.m15599m(getContext())) {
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
    private int m15648d(int i) {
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
    private void m15647e(byte[] bArr, Camera camera) {
        CameraPreview cameraPreview = this.f13445c;
        if (cameraPreview == null || !cameraPreview.m15660d()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f13457o < 150) {
            return;
        }
        this.f13457o = currentTimeMillis;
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
        long[] jArr = f13443a;
        int length = this.f13458p % jArr.length;
        this.f13458p = length;
        jArr[length] = j3;
        this.f13458p = length + 1;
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
        C3311a.m15607e("摄像头环境亮度为：" + j3);
        AbstractC3310e abstractC3310e = this.f13447e;
        if (abstractC3310e == null) {
            return;
        }
        abstractC3310e.mo6417G(z);
    }

    /* renamed from: f */
    private boolean m15646f(PointF[] pointFArr, String str) {
        if (this.f13444b == null || this.f13446d == null || pointFArr == null || pointFArr.length < 1) {
            return false;
        }
        ValueAnimator valueAnimator = this.f13455m;
        if ((valueAnimator != null && valueAnimator.isRunning()) || System.currentTimeMillis() - this.f13456n < 1200) {
            return true;
        }
        Camera.Parameters parameters = this.f13444b.getParameters();
        if (!parameters.isZoomSupported()) {
            return false;
        }
        float f = pointFArr[0].x;
        float f2 = pointFArr[0].y;
        float f3 = pointFArr[1].x;
        float f4 = pointFArr[1].y;
        float abs = Math.abs(f - f3);
        float abs2 = Math.abs(f2 - f4);
        if (((int) Math.sqrt((abs * abs) + (abs2 * abs2))) > this.f13446d.getRectWidth() / 4) {
            return false;
        }
        int maxZoom = parameters.getMaxZoom();
        post(new RunnableC3307b(parameters.getZoom(), maxZoom / 4, maxZoom, str));
        return true;
    }

    /* renamed from: h */
    private void m15644h(Context context, AttributeSet attributeSet) {
        CameraPreview cameraPreview = new CameraPreview(context);
        this.f13445c = cameraPreview;
        cameraPreview.setDelegate(new C3306a());
        ScanBoxView scanBoxView = new ScanBoxView(context);
        this.f13446d = scanBoxView;
        scanBoxView.m15619i(this, attributeSet);
        this.f13445c.setId(C3315e.f13534a);
        addView(this.f13445c);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context, attributeSet);
        layoutParams.addRule(6, this.f13445c.getId());
        layoutParams.addRule(8, this.f13445c.getId());
        addView(this.f13446d, layoutParams);
        Paint paint = new Paint();
        this.f13452j = paint;
        paint.setColor(getScanBoxView().getCornerColor());
        this.f13452j.setStyle(Paint.Style.FILL);
    }

    /* renamed from: q */
    public void m15637q() {
        if (!this.f13448f || !this.f13445c.m15660d()) {
            return;
        }
        try {
            this.f13444b.setOneShotPreviewCallback(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: t */
    public void m15635t(int i, int i2, String str) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        this.f13455m = ofInt;
        ofInt.addUpdateListener(new C3308c());
        this.f13455m.addListener(new C3309d(str));
        this.f13455m.setDuration(600L);
        this.f13455m.setRepeatCount(0);
        this.f13455m.start();
        this.f13456n = System.currentTimeMillis();
    }

    /* renamed from: w */
    private void m15632w(int i) {
        try {
            this.f13450h = i;
            Camera open = Camera.open(i);
            this.f13444b = open;
            this.f13445c.setCamera(open);
        } catch (Exception e) {
            e.printStackTrace();
            AbstractC3310e abstractC3310e = this.f13447e;
            if (abstractC3310e == null) {
                return;
            }
            abstractC3310e.mo6410s();
        }
    }

    /* renamed from: A */
    public void m15655A() {
        this.f13448f = false;
        AsyncTaskC3314d asyncTaskC3314d = this.f13449g;
        if (asyncTaskC3314d != null) {
            asyncTaskC3314d.m15588a();
            this.f13449g = null;
        }
        Camera camera = this.f13444b;
        if (camera != null) {
            try {
                camera.setOneShotPreviewCallback(null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: B */
    public void m15654B() {
        m15655A();
        m15645g();
    }

    /* renamed from: D */
    public boolean m15652D(PointF[] pointFArr, Rect rect, boolean z, String str) {
        if (pointFArr != null && pointFArr.length != 0) {
            try {
                Camera.Size previewSize = this.f13444b.getParameters().getPreviewSize();
                boolean z2 = this.f13450h == 1;
                int m15601k = C3311a.m15601k(getContext());
                PointF[] pointFArr2 = new PointF[pointFArr.length];
                int i = 0;
                for (PointF pointF : pointFArr) {
                    pointFArr2[i] = m15653C(pointF.x, pointF.y, previewSize.width, previewSize.height, z2, m15601k, rect);
                    i++;
                }
                this.f13451i = pointFArr2;
                postInvalidate();
                if (!z) {
                    return false;
                }
                return m15646f(pointFArr2, str);
            } catch (Exception e) {
                this.f13451i = null;
                e.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: c */
    public void m15649c(String str) {
        this.f13449g = new AsyncTaskC3314d(str, this).m15585d();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        PointF[] pointFArr;
        super.dispatchDraw(canvas);
        if (!m15642j() || (pointFArr = this.f13451i) == null) {
            return;
        }
        for (PointF pointF : pointFArr) {
            canvas.drawCircle(pointF.x, pointF.y, 10.0f, this.f13452j);
        }
        this.f13451i = null;
        postInvalidateDelayed(2000L);
    }

    /* renamed from: g */
    public void m15645g() {
        ScanBoxView scanBoxView = this.f13446d;
        if (scanBoxView != null) {
            scanBoxView.setVisibility(8);
        }
    }

    public CameraPreview getCameraPreview() {
        return this.f13445c;
    }

    public boolean getIsScanBarcodeStyle() {
        return this.f13446d.getIsBarcode();
    }

    public ScanBoxView getScanBoxView() {
        return this.f13446d;
    }

    /* renamed from: i */
    public boolean m15643i() {
        ScanBoxView scanBoxView = this.f13446d;
        return scanBoxView != null && scanBoxView.m15617k();
    }

    /* renamed from: j */
    public boolean m15642j() {
        ScanBoxView scanBoxView = this.f13446d;
        return scanBoxView != null && scanBoxView.m15615m();
    }

    /* renamed from: k */
    public void m15641k() {
        m15629z();
        this.f13447e = null;
    }

    /* renamed from: l */
    public void m15640l(C3318h c3318h) {
        AbstractC3310e abstractC3310e = this.f13447e;
        if (abstractC3310e != null) {
            abstractC3310e.mo6418C(c3318h == null ? null : c3318h.f13572a);
        }
    }

    /* renamed from: m */
    public void m15639m(C3318h c3318h) {
        if (!this.f13448f) {
            return;
        }
        String str = c3318h == null ? null : c3318h.f13572a;
        try {
            if (TextUtils.isEmpty(str)) {
                Camera camera = this.f13444b;
                if (camera != null) {
                    camera.setOneShotPreviewCallback(this);
                }
            } else {
                this.f13448f = false;
                AbstractC3310e abstractC3310e = this.f13447e;
                if (abstractC3310e != null) {
                    abstractC3310e.mo6418C(str);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: n */
    public void m15638n(Rect rect) {
        this.f13445c.m15659e(rect);
    }

    /* renamed from: o */
    public abstract C3318h mo15582o(Bitmap bitmap);

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f13455m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (C3311a.m15600l()) {
            C3311a.m15607e("两次 onPreviewFrame 时间间隔：" + (System.currentTimeMillis() - this.f13454l));
            this.f13454l = System.currentTimeMillis();
        }
        CameraPreview cameraPreview = this.f13445c;
        if (cameraPreview != null && cameraPreview.m15660d()) {
            try {
                m15647e(bArr, camera);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.f13448f) {
            AsyncTaskC3314d asyncTaskC3314d = this.f13449g;
            if (asyncTaskC3314d != null && (asyncTaskC3314d.getStatus() == AsyncTask.Status.PENDING || this.f13449g.getStatus() == AsyncTask.Status.RUNNING)) {
                return;
            }
            this.f13449g = new AsyncTaskC3314d(camera, bArr, this, C3311a.m15599m(getContext())).m15585d();
        }
    }

    /* renamed from: p */
    public abstract C3318h mo15581p(byte[] bArr, int i, int i2, boolean z);

    /* renamed from: r */
    protected abstract void mo15580r();

    /* renamed from: s */
    public void m15636s() {
        ScanBoxView scanBoxView = this.f13446d;
        if (scanBoxView != null) {
            scanBoxView.setVisibility(0);
        }
    }

    public void setDelegate(AbstractC3310e abstractC3310e) {
        this.f13447e = abstractC3310e;
    }

    /* renamed from: u */
    public void m15634u() {
        m15633v(this.f13450h);
    }

    /* renamed from: v */
    public void m15633v(int i) {
        if (this.f13444b != null || Camera.getNumberOfCameras() == 0) {
            return;
        }
        int m15648d = m15648d(i);
        if (m15648d != -1) {
            m15632w(m15648d);
            return;
        }
        if (i == 0) {
            m15648d = m15648d(1);
        } else if (i == 1) {
            m15648d = m15648d(0);
        }
        if (m15648d == -1) {
            return;
        }
        m15632w(m15648d);
    }

    /* renamed from: x */
    public void m15631x() {
        this.f13448f = true;
        m15634u();
        m15637q();
    }

    /* renamed from: y */
    public void m15630y() {
        m15631x();
        m15636s();
    }

    /* renamed from: z */
    public void m15629z() {
        try {
            m15654B();
            if (this.f13444b == null) {
                return;
            }
            this.f13445c.m15656h();
            this.f13445c.setCamera(null);
            this.f13444b.release();
            this.f13444b = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
