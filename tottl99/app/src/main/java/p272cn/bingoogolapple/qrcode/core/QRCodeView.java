package p272cn.bingoogolapple.qrcode.core;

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
import p272cn.bingoogolapple.qrcode.core.CameraPreview;

/* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView */
/* loaded from: classes.dex */
public abstract class QRCodeView extends RelativeLayout implements Camera.PreviewCallback {

    /* renamed from: a */
    private static final long[] f13295a = {255, 255, 255, 255};

    /* renamed from: b */
    protected Camera f13296b;

    /* renamed from: c */
    protected CameraPreview f13297c;

    /* renamed from: d */
    protected ScanBoxView f13298d;

    /* renamed from: e */
    protected AbstractC3231e f13299e;

    /* renamed from: f */
    protected boolean f13300f;

    /* renamed from: g */
    protected AsyncTaskC3235d f13301g;

    /* renamed from: h */
    protected int f13302h;

    /* renamed from: i */
    private PointF[] f13303i;

    /* renamed from: j */
    private Paint f13304j;

    /* renamed from: k */
    protected EnumC3233b f13305k;

    /* renamed from: l */
    private long f13306l;

    /* renamed from: m */
    private ValueAnimator f13307m;

    /* renamed from: n */
    private long f13308n;

    /* renamed from: o */
    private long f13309o;

    /* renamed from: p */
    private int f13310p;

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$a */
    /* loaded from: classes.dex */
    public class C3227a implements CameraPreview.AbstractC3226b {
        C3227a() {
            QRCodeView.this = r1;
        }

        @Override // p272cn.bingoogolapple.qrcode.core.CameraPreview.AbstractC3226b
        /* renamed from: a */
        public void mo10740a() {
            QRCodeView.this.m15078q();
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$b */
    /* loaded from: classes.dex */
    public class RunnableC3228b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f13312a;

        /* renamed from: b */
        final /* synthetic */ int f13313b;

        /* renamed from: c */
        final /* synthetic */ int f13314c;

        /* renamed from: d */
        final /* synthetic */ String f13315d;

        RunnableC3228b(int i, int i2, int i3, String str) {
            QRCodeView.this = r1;
            this.f13312a = i;
            this.f13313b = i2;
            this.f13314c = i3;
            this.f13315d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            QRCodeView qRCodeView = QRCodeView.this;
            int i = this.f13312a;
            qRCodeView.m15079t(i, Math.min(this.f13313b + i, this.f13314c), this.f13315d);
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$c */
    /* loaded from: classes.dex */
    public class C3229c implements ValueAnimator.AnimatorUpdateListener {
        C3229c() {
            QRCodeView.this = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CameraPreview cameraPreview = QRCodeView.this.f13297c;
            if (cameraPreview == null || !cameraPreview.mo10729d()) {
                return;
            }
            int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            Camera.Parameters parameters = QRCodeView.this.f13296b.getParameters();
            parameters.setZoom(intValue);
            QRCodeView.this.f13296b.setParameters(parameters);
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$d */
    /* loaded from: classes.dex */
    public class C3230d extends AnimatorListenerAdapter {

        /* renamed from: a */
        final /* synthetic */ String f13318a;

        C3230d(String str) {
            QRCodeView.this = r1;
            this.f13318a = str;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            QRCodeView.this.mo10754m(new C3239h(this.f13318a));
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.QRCodeView$e */
    /* loaded from: classes.dex */
    public interface AbstractC3231e {
        /* renamed from: p */
        void mo10771p();

        /* renamed from: w */
        void mo10772w(String str);

        /* renamed from: z */
        void mo10773z(boolean z);
    }

    public QRCodeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public QRCodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f13300f = false;
        this.f13302h = 0;
        this.f13305k = EnumC3233b.HIGH_FREQUENCY;
        this.f13306l = 0L;
        this.f13308n = 0L;
        this.f13309o = System.currentTimeMillis();
        this.f13310p = 0;
        m15077h(context, attributeSet);
        mo10760r();
    }

    /* renamed from: C */
    private PointF m15071C(float f, float f2, float f3, float f4, boolean z, int i, Rect rect) {
        PointF pointF;
        int width = getWidth();
        int height = getHeight();
        if (C3232a.m15132m(getContext())) {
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
    private int m15074d(int i) {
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
    private void m15075e(byte[] bArr, Camera camera) {
        CameraPreview cameraPreview = this.f13297c;
        if (cameraPreview == null || !cameraPreview.mo10729d()) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f13309o < 150) {
            return;
        }
        this.f13309o = currentTimeMillis;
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
        long[] jArr = f13295a;
        int length = this.f13310p % jArr.length;
        this.f13310p = length;
        jArr[length] = j3;
        this.f13310p = length + 1;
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
        C3232a.m15124e("摄像头环境亮度为：" + j3);
        AbstractC3231e abstractC3231e = this.f13299e;
        if (abstractC3231e == null) {
            return;
        }
        abstractC3231e.mo10773z(z);
    }

    /* renamed from: f */
    private boolean m15076f(PointF[] pointFArr, String str) {
        if (this.f13296b == null || this.f13298d == null || pointFArr == null || pointFArr.length < 1) {
            return false;
        }
        ValueAnimator valueAnimator = this.f13307m;
        if ((valueAnimator != null && valueAnimator.isRunning()) || System.currentTimeMillis() - this.f13308n < 1200) {
            return true;
        }
        Camera.Parameters parameters = this.f13296b.getParameters();
        if (!parameters.isZoomSupported()) {
            return false;
        }
        float f = pointFArr[0].x;
        float f2 = pointFArr[0].y;
        float f3 = pointFArr[1].x;
        float f4 = pointFArr[1].y;
        float abs = Math.abs(f - f3);
        float abs2 = Math.abs(f2 - f4);
        if (((int) Math.sqrt((abs * abs) + (abs2 * abs2))) > this.f13298d.getRectWidth() / 4) {
            return false;
        }
        int maxZoom = parameters.getMaxZoom();
        post(new RunnableC3228b(parameters.getZoom(), maxZoom / 4, maxZoom, str));
        return true;
    }

    /* renamed from: h */
    private void m15077h(Context context, AttributeSet attributeSet) {
        CameraPreview cameraPreview = new CameraPreview(context);
        this.f13297c = cameraPreview;
        cameraPreview.setDelegate(new C3227a());
        ScanBoxView scanBoxView = new ScanBoxView(context);
        this.f13298d = scanBoxView;
        scanBoxView.mo10804i(this, attributeSet);
        this.f13297c.setId(C3236e.f13386a);
        addView(this.f13297c);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context, attributeSet);
        layoutParams.addRule(6, this.f13297c.getId());
        layoutParams.addRule(8, this.f13297c.getId());
        addView(this.f13298d, layoutParams);
        Paint paint = new Paint();
        this.f13304j = paint;
        paint.setColor(getScanBoxView().getCornerColor());
        this.f13304j.setStyle(Paint.Style.FILL);
    }

    /* renamed from: q */
    public void m15078q() {
        if (!this.f13300f || !this.f13297c.mo10729d()) {
            return;
        }
        try {
            this.f13296b.setOneShotPreviewCallback(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: t */
    public void m15079t(int i, int i2, String str) {
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        this.f13307m = ofInt;
        ofInt.addUpdateListener(new C3229c());
        this.f13307m.addListener(new C3230d(str));
        this.f13307m.setDuration(600L);
        this.f13307m.setRepeatCount(0);
        this.f13307m.start();
        this.f13308n = System.currentTimeMillis();
    }

    /* renamed from: w */
    private void m15080w(int i) {
        try {
            this.f13302h = i;
            Camera open = Camera.open(i);
            this.f13296b = open;
            this.f13297c.setCamera(open);
        } catch (Exception e) {
            e.printStackTrace();
            AbstractC3231e abstractC3231e = this.f13299e;
            if (abstractC3231e == null) {
                return;
            }
            abstractC3231e.mo10771p();
        }
    }

    /* renamed from: A */
    public void mo10741A() {
        this.f13300f = false;
        AsyncTaskC3235d asyncTaskC3235d = this.f13301g;
        if (asyncTaskC3235d != null) {
            asyncTaskC3235d.mo10851a();
            this.f13301g = null;
        }
        Camera camera = this.f13296b;
        if (camera != null) {
            try {
                camera.setOneShotPreviewCallback(null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: B */
    public void mo10742B() {
        mo10741A();
        mo10746g();
    }

    /* renamed from: D */
    public boolean mo10743D(PointF[] pointFArr, Rect rect, boolean z, String str) {
        if (pointFArr != null && pointFArr.length != 0) {
            try {
                Camera.Size previewSize = this.f13296b.getParameters().getPreviewSize();
                boolean z2 = this.f13302h == 1;
                int m15130k = C3232a.m15130k(getContext());
                PointF[] pointFArr2 = new PointF[pointFArr.length];
                int i = 0;
                for (PointF pointF : pointFArr) {
                    pointFArr2[i] = m15071C(pointF.x, pointF.y, previewSize.width, previewSize.height, z2, m15130k, rect);
                    i++;
                }
                this.f13303i = pointFArr2;
                postInvalidate();
                if (!z) {
                    return false;
                }
                return m15076f(pointFArr2, str);
            } catch (Exception e) {
                this.f13303i = null;
                e.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: c */
    public void mo10744c(String str) {
        this.f13301g = new AsyncTaskC3235d(str, this).mo10854d();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        PointF[] pointFArr;
        super.dispatchDraw(canvas);
        if (!mo10751j() || (pointFArr = this.f13303i) == null) {
            return;
        }
        for (PointF pointF : pointFArr) {
            canvas.drawCircle(pointF.x, pointF.y, 10.0f, this.f13304j);
        }
        this.f13303i = null;
        postInvalidateDelayed(2000L);
    }

    /* renamed from: g */
    public void mo10746g() {
        ScanBoxView scanBoxView = this.f13298d;
        if (scanBoxView != null) {
            scanBoxView.setVisibility(8);
        }
    }

    public CameraPreview getCameraPreview() {
        return this.f13297c;
    }

    public boolean getIsScanBarcodeStyle() {
        return this.f13298d.getIsBarcode();
    }

    public ScanBoxView getScanBoxView() {
        return this.f13298d;
    }

    /* renamed from: i */
    public boolean mo10750i() {
        ScanBoxView scanBoxView = this.f13298d;
        return scanBoxView != null && scanBoxView.mo10805k();
    }

    /* renamed from: j */
    public boolean mo10751j() {
        ScanBoxView scanBoxView = this.f13298d;
        return scanBoxView != null && scanBoxView.mo10807m();
    }

    /* renamed from: k */
    public void mo10752k() {
        mo10767z();
        this.f13299e = null;
    }

    /* renamed from: l */
    public void mo10753l(C3239h c3239h) {
        AbstractC3231e abstractC3231e = this.f13299e;
        if (abstractC3231e != null) {
            abstractC3231e.mo10772w(c3239h == null ? null : c3239h.f13424a);
        }
    }

    /* renamed from: m */
    public void mo10754m(C3239h c3239h) {
        if (!this.f13300f) {
            return;
        }
        String str = c3239h == null ? null : c3239h.f13424a;
        try {
            if (TextUtils.isEmpty(str)) {
                Camera camera = this.f13296b;
                if (camera != null) {
                    camera.setOneShotPreviewCallback(this);
                }
            } else {
                this.f13300f = false;
                AbstractC3231e abstractC3231e = this.f13299e;
                if (abstractC3231e != null) {
                    abstractC3231e.mo10772w(str);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: n */
    public void mo10755n(Rect rect) {
        this.f13297c.mo10730e(rect);
    }

    /* renamed from: o */
    public abstract C3239h mo10756o(Bitmap bitmap);

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f13307m;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (C3232a.m15131l()) {
            C3232a.m15124e("两次 onPreviewFrame 时间间隔：" + (System.currentTimeMillis() - this.f13306l));
            this.f13306l = System.currentTimeMillis();
        }
        CameraPreview cameraPreview = this.f13297c;
        if (cameraPreview != null && cameraPreview.mo10729d()) {
            try {
                m15075e(bArr, camera);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (this.f13300f) {
            AsyncTaskC3235d asyncTaskC3235d = this.f13301g;
            if (asyncTaskC3235d != null && (asyncTaskC3235d.getStatus() == AsyncTask.Status.PENDING || this.f13301g.getStatus() == AsyncTask.Status.RUNNING)) {
                return;
            }
            this.f13301g = new AsyncTaskC3235d(camera, bArr, this, C3232a.m15132m(getContext())).mo10854d();
        }
    }

    /* renamed from: p */
    public abstract C3239h mo10759p(byte[] bArr, int i, int i2, boolean z);

    /* renamed from: r */
    protected abstract void mo10760r();

    /* renamed from: s */
    public void mo10761s() {
        ScanBoxView scanBoxView = this.f13298d;
        if (scanBoxView != null) {
            scanBoxView.setVisibility(0);
        }
    }

    public void setDelegate(AbstractC3231e abstractC3231e) {
        this.f13299e = abstractC3231e;
    }

    /* renamed from: u */
    public void mo10763u() {
        mo10764v(this.f13302h);
    }

    /* renamed from: v */
    public void mo10764v(int i) {
        if (this.f13296b != null || Camera.getNumberOfCameras() == 0) {
            return;
        }
        int m15074d = m15074d(i);
        if (m15074d != -1) {
            m15080w(m15074d);
            return;
        }
        if (i == 0) {
            m15074d = m15074d(1);
        } else if (i == 1) {
            m15074d = m15074d(0);
        }
        if (m15074d == -1) {
            return;
        }
        m15080w(m15074d);
    }

    /* renamed from: x */
    public void mo10765x() {
        this.f13300f = true;
        mo10763u();
        m15078q();
    }

    /* renamed from: y */
    public void mo10766y() {
        mo10765x();
        mo10761s();
    }

    /* renamed from: z */
    public void mo10767z() {
        try {
            mo10742B();
            if (this.f13296b == null) {
                return;
            }
            this.f13297c.mo10731h();
            this.f13297c.setCamera(null);
            this.f13296b.release();
            this.f13296b = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
