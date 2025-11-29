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
    private Camera f13293a;

    /* renamed from: b */
    private boolean f13294b = false;

    /* renamed from: c */
    private boolean f13295c = false;

    /* renamed from: d */
    private boolean f13296d = false;

    /* renamed from: e */
    private float f13297e = 1.0f;

    /* renamed from: f */
    private C3252c f13298f;

    /* renamed from: g */
    private AbstractC3244b f13299g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.bingoogolapple.qrcode.core.CameraPreview$a */
    /* loaded from: classes.dex */
    public class C3243a implements Camera.AutoFocusCallback {
        C3243a() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            if (z) {
                C3250a.m14670e("对焦测光成功");
            } else {
                C3250a.m14667h("对焦测光失败");
            }
            CameraPreview.this.m14720g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.bingoogolapple.qrcode.core.CameraPreview$b */
    /* loaded from: classes.dex */
    public interface AbstractC3244b {
        /* renamed from: a */
        void mo14691a();
    }

    public CameraPreview(Context context) {
        super(context);
        getHolder().addCallback(this);
    }

    /* renamed from: b */
    private void m14725b(float f, float f2, int i, int i2) {
        boolean z;
        try {
            Camera.Parameters parameters = this.f13293a.getParameters();
            Camera.Size previewSize = parameters.getPreviewSize();
            boolean z2 = true;
            if (parameters.getMaxNumFocusAreas() > 0) {
                C3250a.m14670e("支持设置对焦区域");
                Rect m14672c = C3250a.m14672c(1.0f, f, f2, i, i2, previewSize.width, previewSize.height);
                C3250a.m14660o("对焦区域", m14672c);
                parameters.setFocusAreas(Collections.singletonList(new Camera.Area(m14672c, IjkMediaCodecInfo.RANK_MAX)));
                parameters.setFocusMode("macro");
                z = true;
            } else {
                C3250a.m14670e("不支持设置对焦区域");
                z = false;
            }
            if (parameters.getMaxNumMeteringAreas() > 0) {
                C3250a.m14670e("支持设置测光区域");
                Rect m14672c2 = C3250a.m14672c(1.5f, f, f2, i, i2, previewSize.width, previewSize.height);
                C3250a.m14660o("测光区域", m14672c2);
                parameters.setMeteringAreas(Collections.singletonList(new Camera.Area(m14672c2, IjkMediaCodecInfo.RANK_MAX)));
            } else {
                C3250a.m14670e("不支持设置测光区域");
                z2 = z;
            }
            if (!z2) {
                this.f13296d = false;
                return;
            }
            this.f13293a.cancelAutoFocus();
            this.f13293a.setParameters(parameters);
            this.f13293a.autoFocus(new C3243a());
        } catch (Exception e) {
            e.printStackTrace();
            C3250a.m14667h("对焦测光失败：" + e.getMessage());
            m14720g();
        }
    }

    /* renamed from: c */
    private static void m14724c(boolean z, Camera camera) {
        try {
            Camera.Parameters parameters = camera.getParameters();
            if (!parameters.isZoomSupported()) {
                C3250a.m14670e("不支持缩放");
                return;
            }
            int zoom = parameters.getZoom();
            if (z && zoom < parameters.getMaxZoom()) {
                C3250a.m14670e("放大");
                zoom++;
            } else if (z || zoom <= 0) {
                C3250a.m14670e("既不放大也不缩小");
            } else {
                C3250a.m14670e("缩小");
                zoom--;
            }
            parameters.setZoom(zoom);
            camera.setParameters(parameters);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    private void m14721f() {
        if (this.f13293a != null) {
            try {
                this.f13294b = true;
                SurfaceHolder holder = getHolder();
                holder.setKeepScreenOn(true);
                this.f13293a.setPreviewDisplay(holder);
                this.f13298f.m14652g(this.f13293a);
                this.f13293a.startPreview();
                AbstractC3244b abstractC3244b = this.f13299g;
                if (abstractC3244b != null) {
                    abstractC3244b.mo14691a();
                }
                m14720g();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m14720g() {
        this.f13296d = false;
        Camera camera = this.f13293a;
        if (camera == null) {
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            parameters.setFocusMode("continuous-picture");
            this.f13293a.setParameters(parameters);
            this.f13293a.cancelAutoFocus();
        } catch (Exception unused) {
            C3250a.m14667h("连续对焦失败");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m14723d() {
        return this.f13293a != null && this.f13294b && this.f13295c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void m14722e(Rect rect) {
        if (this.f13293a == null || rect == null || rect.left <= 0 || rect.top <= 0) {
            return;
        }
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        int width = rect.width() / 2;
        int height = rect.height() / 2;
        C3250a.m14660o("转换前", rect);
        if (C3250a.m14662m(getContext())) {
            centerY = centerX;
            centerX = centerY;
            height = width;
            width = height;
        }
        Rect rect2 = new Rect(centerX - width, centerY - height, centerX + width, centerY + height);
        C3250a.m14660o("转换后", rect2);
        C3250a.m14670e("扫码框发生变化触发对焦测光");
        m14725b(rect2.centerX(), rect2.centerY(), rect2.width(), rect2.height());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void m14719h() {
        Camera camera = this.f13293a;
        if (camera != null) {
            try {
                this.f13294b = false;
                camera.cancelAutoFocus();
                this.f13293a.setOneShotPreviewCallback(null);
                this.f13293a.stopPreview();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        int defaultSize = SurfaceView.getDefaultSize(getSuggestedMinimumWidth(), i);
        int defaultSize2 = SurfaceView.getDefaultSize(getSuggestedMinimumHeight(), i2);
        C3252c c3252c = this.f13298f;
        if (c3252c != null && c3252c.m14657b() != null) {
            Point m14657b = this.f13298f.m14657b();
            float f = defaultSize;
            float f2 = defaultSize2;
            float f3 = m14657b.x;
            float f4 = m14657b.y;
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
        if (!m14723d()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getPointerCount() == 1 && (motionEvent.getAction() & 255) == 1) {
            if (this.f13296d) {
                return true;
            }
            this.f13296d = true;
            C3250a.m14670e("手指触摸触发对焦测光");
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (C3250a.m14662m(getContext())) {
                y = x;
                x = y;
            }
            int m14668g = C3250a.m14668g(getContext(), 120.0f);
            m14725b(x, y, m14668g, m14668g);
        }
        if (motionEvent.getPointerCount() == 2) {
            int action = motionEvent.getAction() & 255;
            if (action == 2) {
                float m14673b = C3250a.m14673b(motionEvent);
                float f = this.f13297e;
                if (m14673b > f) {
                    m14724c(true, this.f13293a);
                } else if (m14673b < f) {
                    m14724c(false, this.f13293a);
                }
            } else if (action == 5) {
                this.f13297e = C3250a.m14673b(motionEvent);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCamera(Camera camera) {
        this.f13293a = camera;
        if (camera != null) {
            C3252c c3252c = new C3252c(getContext());
            this.f13298f = c3252c;
            c3252c.m14654e(this.f13293a);
            if (this.f13294b) {
                requestLayout();
            } else {
                m14721f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDelegate(AbstractC3244b abstractC3244b) {
        this.f13299g = abstractC3244b;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder.getSurface() == null) {
            return;
        }
        m14719h();
        m14721f();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f13295c = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f13295c = false;
        m14719h();
    }
}
