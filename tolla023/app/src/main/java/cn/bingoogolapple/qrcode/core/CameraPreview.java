package cn.bingoogolapple.qrcode.core;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import java.util.Collections;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public class CameraPreview extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a */
    private Camera f13435a;

    /* renamed from: b */
    private boolean f13436b = false;

    /* renamed from: c */
    private boolean f13437c = false;

    /* renamed from: d */
    private boolean f13438d = false;

    /* renamed from: e */
    private float f13439e = 1.0f;

    /* renamed from: f */
    private C3313c f13440f;

    /* renamed from: g */
    private AbstractC3305b f13441g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.bingoogolapple.qrcode.core.CameraPreview$a */
    /* loaded from: classes.dex */
    public class C3304a implements Camera.AutoFocusCallback {
        C3304a() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            if (z) {
                C3311a.m15607e("对焦测光成功");
            } else {
                C3311a.m15604h("对焦测光失败");
            }
            CameraPreview.this.m15657g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.bingoogolapple.qrcode.core.CameraPreview$b */
    /* loaded from: classes.dex */
    public interface AbstractC3305b {
        /* renamed from: a */
        void mo15628a();
    }

    public CameraPreview(Context context) {
        super(context);
        getHolder().addCallback(this);
    }

    /* renamed from: b */
    private void m15662b(float f, float f2, int i, int i2) {
        boolean z;
        try {
            Camera.Parameters parameters = this.f13435a.getParameters();
            Camera.Size previewSize = parameters.getPreviewSize();
            boolean z2 = true;
            if (parameters.getMaxNumFocusAreas() > 0) {
                C3311a.m15607e("支持设置对焦区域");
                Rect m15609c = C3311a.m15609c(1.0f, f, f2, i, i2, previewSize.width, previewSize.height);
                C3311a.m15597o("对焦区域", m15609c);
                parameters.setFocusAreas(Collections.singletonList(new Camera.Area(m15609c, IjkMediaCodecInfo.RANK_MAX)));
                parameters.setFocusMode("macro");
                z = true;
            } else {
                C3311a.m15607e("不支持设置对焦区域");
                z = false;
            }
            if (parameters.getMaxNumMeteringAreas() > 0) {
                C3311a.m15607e("支持设置测光区域");
                Rect m15609c2 = C3311a.m15609c(1.5f, f, f2, i, i2, previewSize.width, previewSize.height);
                C3311a.m15597o("测光区域", m15609c2);
                parameters.setMeteringAreas(Collections.singletonList(new Camera.Area(m15609c2, IjkMediaCodecInfo.RANK_MAX)));
            } else {
                C3311a.m15607e("不支持设置测光区域");
                z2 = z;
            }
            if (!z2) {
                this.f13438d = false;
                return;
            }
            this.f13435a.cancelAutoFocus();
            this.f13435a.setParameters(parameters);
            this.f13435a.autoFocus(new C3304a());
        } catch (Exception e) {
            e.printStackTrace();
            C3311a.m15604h("对焦测光失败：" + e.getMessage());
            m15657g();
        }
    }

    /* renamed from: c */
    private static void m15661c(boolean z, Camera camera) {
        try {
            Camera.Parameters parameters = camera.getParameters();
            if (!parameters.isZoomSupported()) {
                C3311a.m15607e("不支持缩放");
                return;
            }
            int zoom = parameters.getZoom();
            if (z && zoom < parameters.getMaxZoom()) {
                C3311a.m15607e("放大");
                zoom++;
            } else if (z || zoom <= 0) {
                C3311a.m15607e("既不放大也不缩小");
            } else {
                C3311a.m15607e("缩小");
                zoom--;
            }
            parameters.setZoom(zoom);
            camera.setParameters(parameters);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    private void m15658f() {
        if (this.f13435a != null) {
            try {
                this.f13436b = true;
                SurfaceHolder holder = getHolder();
                holder.setKeepScreenOn(true);
                this.f13435a.setPreviewDisplay(holder);
                this.f13440f.m15589g(this.f13435a);
                this.f13435a.startPreview();
                AbstractC3305b abstractC3305b = this.f13441g;
                if (abstractC3305b != null) {
                    abstractC3305b.mo15628a();
                }
                m15657g();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m15657g() {
        this.f13438d = false;
        Camera camera = this.f13435a;
        if (camera == null) {
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            parameters.setFocusMode("continuous-picture");
            this.f13435a.setParameters(parameters);
            this.f13435a.cancelAutoFocus();
        } catch (Exception unused) {
            C3311a.m15604h("连续对焦失败");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m15660d() {
        return this.f13435a != null && this.f13436b && this.f13437c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m15659e(Rect rect) {
        if (this.f13435a == null || rect == null || rect.left <= 0 || rect.top <= 0) {
            return;
        }
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        int width = rect.width() / 2;
        int height = rect.height() / 2;
        C3311a.m15597o("转换前", rect);
        if (C3311a.m15599m(getContext())) {
            centerY = centerX;
            centerX = centerY;
            height = width;
            width = height;
        }
        Rect rect2 = new Rect(centerX - width, centerY - height, centerX + width, centerY + height);
        C3311a.m15597o("转换后", rect2);
        C3311a.m15607e("扫码框发生变化触发对焦测光");
        m15662b(rect2.centerX(), rect2.centerY(), rect2.width(), rect2.height());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m15656h() {
        Camera camera = this.f13435a;
        if (camera != null) {
            try {
                this.f13436b = false;
                camera.cancelAutoFocus();
                this.f13435a.setOneShotPreviewCallback(null);
                this.f13435a.stopPreview();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        int defaultSize = SurfaceView.getDefaultSize(getSuggestedMinimumWidth(), i);
        int defaultSize2 = SurfaceView.getDefaultSize(getSuggestedMinimumHeight(), i2);
        C3313c c3313c = this.f13440f;
        if (c3313c != null && c3313c.m15594b() != null) {
            Point m15594b = this.f13440f.m15594b();
            float f = defaultSize;
            float f2 = defaultSize2;
            float f3 = m15594b.x;
            float f4 = m15594b.y;
            float f5 = (f3 * 1.0f) / f4;
            if ((f * 1.0f) / f2 < f5) {
                defaultSize = (int) ((f2 / ((f4 * 1.0f) / f3)) + 0.5f);
            } else {
                defaultSize2 = (int) ((f / f5) + 0.5f);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(defaultSize, 1073741824), View.MeasureSpec.makeMeasureSpec(defaultSize2, 1073741824));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m15660d()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getPointerCount() == 1 && (motionEvent.getAction() & 255) == 1) {
            if (this.f13438d) {
                return true;
            }
            this.f13438d = true;
            C3311a.m15607e("手指触摸触发对焦测光");
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (C3311a.m15599m(getContext())) {
                y = x;
                x = y;
            }
            int m15605g = C3311a.m15605g(getContext(), 120.0f);
            m15662b(x, y, m15605g, m15605g);
        }
        if (motionEvent.getPointerCount() == 2) {
            int action = motionEvent.getAction() & 255;
            if (action == 2) {
                float m15610b = C3311a.m15610b(motionEvent);
                float f = this.f13439e;
                if (m15610b > f) {
                    m15661c(true, this.f13435a);
                } else if (m15610b < f) {
                    m15661c(false, this.f13435a);
                }
            } else if (action == 5) {
                this.f13439e = C3311a.m15610b(motionEvent);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCamera(Camera camera) {
        this.f13435a = camera;
        if (camera != null) {
            C3313c c3313c = new C3313c(getContext());
            this.f13440f = c3313c;
            c3313c.m15591e(this.f13435a);
            if (this.f13436b) {
                requestLayout();
            } else {
                m15658f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDelegate(AbstractC3305b abstractC3305b) {
        this.f13441g = abstractC3305b;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder.getSurface() == null) {
            return;
        }
        m15656h();
        m15658f();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f13437c = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f13437c = false;
        m15656h();
    }
}
