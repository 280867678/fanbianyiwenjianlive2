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

/* loaded from: classes.dex */
public class CameraPreview extends SurfaceView implements SurfaceHolder.Callback {
    private Camera o0;
    private boolean p0 = true;
    private boolean q0 = false;
    private boolean r0 = false;
    private float s0 = 1.0f;
    private c t0;
    private b u0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Camera.AutoFocusCallback {
        a() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            if (z) {
                cn.bingoogolapple.qrcode.core.a.a("对焦测光成功");
            } else {
                cn.bingoogolapple.qrcode.core.a.b("对焦测光失败");
            }
            CameraPreview.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    public CameraPreview(Context context) {
        super(context);
    }

    private boolean f() {
        return b() && getContext().getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    private void g() {
        if (this.o0 != null) {
            try {
                this.p0 = true;
                SurfaceHolder holder = getHolder();
                holder.setKeepScreenOn(true);
                this.o0.setPreviewDisplay(holder);
                this.t0.d(this.o0);
                this.o0.startPreview();
                if (this.u0 != null) {
                    this.u0.a();
                }
                h();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.r0 = false;
        Camera camera = this.o0;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                parameters.setFocusMode("continuous-picture");
                this.o0.setParameters(parameters);
                this.o0.cancelAutoFocus();
            } catch (Exception unused) {
                cn.bingoogolapple.qrcode.core.a.b("连续对焦失败");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b() {
        return this.o0 != null && this.p0 && this.q0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        if (f()) {
            this.t0.c(this.o0);
        }
    }

    public void d() {
        if (getHolder() != null && getHolder().getSurface() != null) {
            e();
            g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e() {
        Camera camera = this.o0;
        if (camera != null) {
            try {
                this.p0 = false;
                camera.cancelAutoFocus();
                this.o0.setOneShotPreviewCallback(null);
                this.o0.stopPreview();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        int defaultSize = SurfaceView.getDefaultSize(getSuggestedMinimumWidth(), i);
        int defaultSize2 = SurfaceView.getDefaultSize(getSuggestedMinimumHeight(), i2);
        c cVar = this.t0;
        if (!(cVar == null || cVar.a() == null)) {
            Point a2 = this.t0.a();
            float f = defaultSize;
            float f2 = defaultSize2;
            float f3 = a2.x;
            float f4 = a2.y;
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
        if (!b()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getPointerCount() == 1 && (motionEvent.getAction() & 255) == 1) {
            if (this.r0) {
                return true;
            }
            this.r0 = true;
            cn.bingoogolapple.qrcode.core.a.a("手指触摸触发对焦测光");
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (cn.bingoogolapple.qrcode.core.a.c(getContext())) {
                y = x;
                x = y;
            }
            int a2 = cn.bingoogolapple.qrcode.core.a.a(getContext(), 120.0f);
            a(x, y, a2, a2);
        }
        if (motionEvent.getPointerCount() == 2) {
            int action = motionEvent.getAction() & 255;
            if (action == 2) {
                float a3 = cn.bingoogolapple.qrcode.core.a.a(motionEvent);
                float f = this.s0;
                if (a3 > f) {
                    a(true, this.o0);
                } else if (a3 < f) {
                    a(false, this.o0);
                }
            } else if (action == 5) {
                this.s0 = cn.bingoogolapple.qrcode.core.a.a(motionEvent);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCamera(Camera camera) {
        this.o0 = camera;
        if (this.o0 != null) {
            this.t0 = new c(getContext());
            this.t0.b(this.o0);
            getHolder().addCallback(this);
            if (this.p0) {
                requestLayout();
            } else {
                g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDelegate(b bVar) {
        this.u0 = bVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder.getSurface() != null) {
            e();
            g();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.q0 = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.q0 = false;
        e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        if (f()) {
            this.t0.a(this.o0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Rect rect) {
        if (this.o0 != null && rect != null && rect.left > 0 && rect.top > 0) {
            int centerX = rect.centerX();
            int centerY = rect.centerY();
            int width = rect.width() / 2;
            int height = rect.height() / 2;
            cn.bingoogolapple.qrcode.core.a.a("转换前", rect);
            if (cn.bingoogolapple.qrcode.core.a.c(getContext())) {
                centerY = centerX;
                centerX = centerY;
                height = width;
                width = height;
            }
            Rect rect2 = new Rect(centerX - width, centerY - height, centerX + width, centerY + height);
            cn.bingoogolapple.qrcode.core.a.a("转换后", rect2);
            cn.bingoogolapple.qrcode.core.a.a("扫码框发生变化触发对焦测光");
            a(rect2.centerX(), rect2.centerY(), rect2.width(), rect2.height());
        }
    }

    private static void a(boolean z, Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        if (parameters.isZoomSupported()) {
            int zoom = parameters.getZoom();
            if (z && zoom < parameters.getMaxZoom()) {
                cn.bingoogolapple.qrcode.core.a.a("放大");
                zoom++;
            } else if (z || zoom <= 0) {
                cn.bingoogolapple.qrcode.core.a.a("既不放大也不缩小");
            } else {
                cn.bingoogolapple.qrcode.core.a.a("缩小");
                zoom--;
            }
            parameters.setZoom(zoom);
            camera.setParameters(parameters);
            return;
        }
        cn.bingoogolapple.qrcode.core.a.a("不支持缩放");
    }

    private void a(float f, float f2, int i, int i2) {
        boolean z;
        try {
            Camera.Parameters parameters = this.o0.getParameters();
            Camera.Size previewSize = parameters.getPreviewSize();
            if (parameters.getMaxNumFocusAreas() > 0) {
                cn.bingoogolapple.qrcode.core.a.a("支持设置对焦区域");
                Rect a2 = cn.bingoogolapple.qrcode.core.a.a(1.0f, f, f2, i, i2, previewSize.width, previewSize.height);
                cn.bingoogolapple.qrcode.core.a.a("对焦区域", a2);
                parameters.setFocusAreas(Collections.singletonList(new Camera.Area(a2, 1000)));
                parameters.setFocusMode("macro");
                z = true;
            } else {
                cn.bingoogolapple.qrcode.core.a.a("不支持设置对焦区域");
                z = false;
            }
            if (parameters.getMaxNumMeteringAreas() > 0) {
                cn.bingoogolapple.qrcode.core.a.a("支持设置测光区域");
                Rect a3 = cn.bingoogolapple.qrcode.core.a.a(1.5f, f, f2, i, i2, previewSize.width, previewSize.height);
                cn.bingoogolapple.qrcode.core.a.a("测光区域", a3);
                parameters.setMeteringAreas(Collections.singletonList(new Camera.Area(a3, 1000)));
                z = true;
            } else {
                cn.bingoogolapple.qrcode.core.a.a("不支持设置测光区域");
            }
            if (z) {
                this.o0.cancelAutoFocus();
                this.o0.setParameters(parameters);
                this.o0.autoFocus(new a());
                return;
            }
            this.r0 = false;
        } catch (Exception e) {
            e.printStackTrace();
            cn.bingoogolapple.qrcode.core.a.b("对焦测光失败：" + e.getMessage());
            h();
        }
    }
}
