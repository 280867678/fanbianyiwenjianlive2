package p272cn.bingoogolapple.qrcode.core;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import java.util.Collections;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: cn.bingoogolapple.qrcode.core.CameraPreview */
/* loaded from: classes.dex */
public class CameraPreview extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: a */
    private Camera f13287a;

    /* renamed from: b */
    private boolean f13288b = false;

    /* renamed from: c */
    private boolean f13289c = false;

    /* renamed from: d */
    private boolean f13290d = false;

    /* renamed from: e */
    private float f13291e = 1.0f;

    /* renamed from: f */
    private C3234c f13292f;

    /* renamed from: g */
    private AbstractC3226b f13293g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.bingoogolapple.qrcode.core.CameraPreview$a */
    /* loaded from: classes.dex */
    public class C3225a implements Camera.AutoFocusCallback {
        C3225a() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            if (z) {
                C3232a.m15124e("对焦测光成功");
            } else {
                C3232a.m15127h("对焦测光失败");
            }
            CameraPreview.this.m15066g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.bingoogolapple.qrcode.core.CameraPreview$b */
    /* loaded from: classes.dex */
    public interface AbstractC3226b {
        /* renamed from: a */
        void mo10740a();
    }

    public CameraPreview(Context context) {
        super(context);
        getHolder().addCallback(this);
    }

    /* renamed from: b */
    private void m15063b(float f, float f2, int i, int i2) {
        boolean z;
        try {
            Camera.Parameters parameters = this.f13287a.getParameters();
            Camera.Size previewSize = parameters.getPreviewSize();
            boolean z2 = true;
            if (parameters.getMaxNumFocusAreas() > 0) {
                C3232a.m15124e("支持设置对焦区域");
                Rect m15122c = C3232a.m15122c(1.0f, f, f2, i, i2, previewSize.width, previewSize.height);
                C3232a.m15134o("对焦区域", m15122c);
                parameters.setFocusAreas(Collections.singletonList(new Camera.Area(m15122c, IjkMediaCodecInfo.RANK_MAX)));
                parameters.setFocusMode("macro");
                z = true;
            } else {
                C3232a.m15124e("不支持设置对焦区域");
                z = false;
            }
            if (parameters.getMaxNumMeteringAreas() > 0) {
                C3232a.m15124e("支持设置测光区域");
                Rect m15122c2 = C3232a.m15122c(1.5f, f, f2, i, i2, previewSize.width, previewSize.height);
                C3232a.m15134o("测光区域", m15122c2);
                parameters.setMeteringAreas(Collections.singletonList(new Camera.Area(m15122c2, IjkMediaCodecInfo.RANK_MAX)));
            } else {
                C3232a.m15124e("不支持设置测光区域");
                z2 = z;
            }
            if (!z2) {
                this.f13290d = false;
                return;
            }
            this.f13287a.cancelAutoFocus();
            this.f13287a.setParameters(parameters);
            this.f13287a.autoFocus(new C3225a());
        } catch (Exception e) {
            e.printStackTrace();
            C3232a.m15127h("对焦测光失败：" + e.getMessage());
            m15066g();
        }
    }

    /* renamed from: c */
    private static void m15064c(boolean z, Camera camera) {
        try {
            Camera.Parameters parameters = camera.getParameters();
            if (!parameters.isZoomSupported()) {
                C3232a.m15124e("不支持缩放");
                return;
            }
            int zoom = parameters.getZoom();
            if (z && zoom < parameters.getMaxZoom()) {
                C3232a.m15124e("放大");
                zoom++;
            } else if (z || zoom <= 0) {
                C3232a.m15124e("既不放大也不缩小");
            } else {
                C3232a.m15124e("缩小");
                zoom--;
            }
            parameters.setZoom(zoom);
            camera.setParameters(parameters);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: f */
    private void m15065f() {
        if (this.f13287a != null) {
            try {
                this.f13288b = true;
                SurfaceHolder holder = getHolder();
                holder.setKeepScreenOn(true);
                this.f13287a.setPreviewDisplay(holder);
                this.f13292f.mo10850g(this.f13287a);
                this.f13287a.startPreview();
                AbstractC3226b abstractC3226b = this.f13293g;
                if (abstractC3226b != null) {
                    abstractC3226b.mo10740a();
                }
                m15066g();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m15066g() {
        this.f13290d = false;
        Camera camera = this.f13287a;
        if (camera == null) {
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            parameters.setFocusMode("continuous-picture");
            this.f13287a.setParameters(parameters);
            this.f13287a.cancelAutoFocus();
        } catch (Exception unused) {
            C3232a.m15127h("连续对焦失败");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean mo10729d() {
        return this.f13287a != null && this.f13288b && this.f13289c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public void mo10730e(Rect rect) {
        if (this.f13287a == null || rect == null || rect.left <= 0 || rect.top <= 0) {
            return;
        }
        int centerX = rect.centerX();
        int centerY = rect.centerY();
        int width = rect.width() / 2;
        int height = rect.height() / 2;
        C3232a.m15134o("转换前", rect);
        if (C3232a.m15132m(getContext())) {
            centerY = centerX;
            centerX = centerY;
            height = width;
            width = height;
        }
        Rect rect2 = new Rect(centerX - width, centerY - height, centerX + width, centerY + height);
        C3232a.m15134o("转换后", rect2);
        C3232a.m15124e("扫码框发生变化触发对焦测光");
        m15063b(rect2.centerX(), rect2.centerY(), rect2.width(), rect2.height());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public void mo10731h() {
        Camera camera = this.f13287a;
        if (camera != null) {
            try {
                this.f13288b = false;
                camera.cancelAutoFocus();
                this.f13287a.setOneShotPreviewCallback(null);
                this.f13287a.stopPreview();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        int defaultSize = SurfaceView.getDefaultSize(getSuggestedMinimumWidth(), i);
        int defaultSize2 = SurfaceView.getDefaultSize(getSuggestedMinimumHeight(), i2);
        C3234c c3234c = this.f13292f;
        if (c3234c != null && c3234c.mo10848b() != null) {
            Point mo10848b = this.f13292f.mo10848b();
            float f = defaultSize;
            float f2 = defaultSize2;
            float f3 = mo10848b.x;
            float f4 = mo10848b.y;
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
        if (!mo10729d()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getPointerCount() == 1 && (motionEvent.getAction() & 255) == 1) {
            if (this.f13290d) {
                return true;
            }
            this.f13290d = true;
            C3232a.m15124e("手指触摸触发对焦测光");
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (C3232a.m15132m(getContext())) {
                y = x;
                x = y;
            }
            int m15126g = C3232a.m15126g(getContext(), 120.0f);
            m15063b(x, y, m15126g, m15126g);
        }
        if (motionEvent.getPointerCount() == 2) {
            int action = motionEvent.getAction() & 255;
            if (action == 2) {
                float m15121b = C3232a.m15121b(motionEvent);
                float f = this.f13291e;
                if (m15121b > f) {
                    m15064c(true, this.f13287a);
                } else if (m15121b < f) {
                    m15064c(false, this.f13287a);
                }
            } else if (action == 5) {
                this.f13291e = C3232a.m15121b(motionEvent);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCamera(Camera camera) {
        this.f13287a = camera;
        if (camera != null) {
            C3234c c3234c = new C3234c(getContext());
            this.f13292f = c3234c;
            c3234c.mo10849e(this.f13287a);
            if (this.f13288b) {
                requestLayout();
            } else {
                m15065f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDelegate(AbstractC3226b abstractC3226b) {
        this.f13293g = abstractC3226b;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder.getSurface() == null) {
            return;
        }
        mo10731h();
        m15065f();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f13289c = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f13289c = false;
        mo10731h();
    }
}
