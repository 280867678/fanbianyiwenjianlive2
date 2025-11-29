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

    /* renamed from: a */
    private Camera f8970a;

    /* renamed from: b */
    private boolean f8971b = true;

    /* renamed from: c */
    private boolean f8972c = false;

    /* renamed from: d */
    private boolean f8973d = false;

    /* renamed from: e */
    private float f8974e = 1.0f;

    /* renamed from: f */
    private CameraConfigurationManager f8975f;

    /* renamed from: g */
    private AbstractC1296a f8976g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.bingoogolapple.qrcode.core.CameraPreview$a */
    /* loaded from: classes.dex */
    public interface AbstractC1296a {
        /* renamed from: a */
        void mo29691a();
    }

    public CameraPreview(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCamera(Camera camera) {
        this.f8970a = camera;
        if (this.f8970a != null) {
            this.f8975f = new CameraConfigurationManager(getContext());
            this.f8975f.m29650a(this.f8970a);
            getHolder().addCallback(this);
            if (this.f8971b) {
                requestLayout();
            } else {
                m29726f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDelegate(AbstractC1296a aVar) {
        this.f8976g = aVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f8972c = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder.getSurface() != null) {
            m29730b();
            m29726f();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f8972c = false;
        m29730b();
    }

    /* renamed from: a */
    public void m29735a() {
        if (getHolder() != null && getHolder().getSurface() != null) {
            m29730b();
            m29726f();
        }
    }

    /* renamed from: f */
    private void m29726f() {
        if (this.f8970a != null) {
            try {
                this.f8971b = true;
                SurfaceHolder holder = getHolder();
                holder.setKeepScreenOn(true);
                this.f8970a.setPreviewDisplay(holder);
                this.f8975f.m29644b(this.f8970a);
                this.f8970a.startPreview();
                if (this.f8976g != null) {
                    this.f8976g.mo29691a();
                }
                m29724h();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m29730b() {
        Camera camera = this.f8970a;
        if (camera != null) {
            try {
                this.f8971b = false;
                camera.cancelAutoFocus();
                this.f8970a.setOneShotPreviewCallback(null);
                this.f8970a.stopPreview();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m29729c() {
        if (m29725g()) {
            this.f8975f.m29643c(this.f8970a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m29728d() {
        if (m29725g()) {
            this.f8975f.m29642d(this.f8970a);
        }
    }

    /* renamed from: g */
    private boolean m29725g() {
        return m29727e() && getContext().getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m29733a(Rect rect) {
        if (this.f8970a != null && rect != null && rect.left > 0 && rect.top > 0) {
            int centerX = rect.centerX();
            int centerY = rect.centerY();
            int width = rect.width() / 2;
            int height = rect.height() / 2;
            BGAQRCodeUtil.m29661a("转换前", rect);
            if (BGAQRCodeUtil.m29666a(getContext())) {
                centerY = centerX;
                centerX = centerY;
                height = width;
                width = height;
            }
            Rect rect2 = new Rect(centerX - width, centerY - height, centerX + width, centerY + height);
            BGAQRCodeUtil.m29661a("转换后", rect2);
            BGAQRCodeUtil.m29662a("扫码框发生变化触发对焦测光");
            m29734a(rect2.centerX(), rect2.centerY(), rect2.width(), rect2.height());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m29727e()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getPointerCount() == 1 && (motionEvent.getAction() & 255) == 1) {
            if (this.f8973d) {
                return true;
            }
            this.f8973d = true;
            BGAQRCodeUtil.m29662a("手指触摸触发对焦测光");
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (BGAQRCodeUtil.m29666a(getContext())) {
                y = x;
                x = y;
            }
            int a = BGAQRCodeUtil.m29665a(getContext(), 120.0f);
            m29734a(x, y, a, a);
        }
        if (motionEvent.getPointerCount() == 2) {
            int action = motionEvent.getAction() & 255;
            if (action == 2) {
                float a2 = BGAQRCodeUtil.m29663a(motionEvent);
                float f = this.f8974e;
                if (a2 > f) {
                    m29731a(true, this.f8970a);
                } else if (a2 < f) {
                    m29731a(false, this.f8970a);
                }
            } else if (action == 5) {
                this.f8974e = BGAQRCodeUtil.m29663a(motionEvent);
            }
        }
        return true;
    }

    /* renamed from: a */
    private static void m29731a(boolean z, Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        if (parameters.isZoomSupported()) {
            int zoom = parameters.getZoom();
            if (z && zoom < parameters.getMaxZoom()) {
                BGAQRCodeUtil.m29662a("放大");
                zoom++;
            } else if (z || zoom <= 0) {
                BGAQRCodeUtil.m29662a("既不放大也不缩小");
            } else {
                BGAQRCodeUtil.m29662a("缩小");
                zoom--;
            }
            parameters.setZoom(zoom);
            camera.setParameters(parameters);
            return;
        }
        BGAQRCodeUtil.m29662a("不支持缩放");
    }

    /* renamed from: a */
    private void m29734a(float f, float f2, int i, int i2) {
        boolean z;
        try {
            Camera.Parameters parameters = this.f8970a.getParameters();
            Camera.Size previewSize = parameters.getPreviewSize();
            if (parameters.getMaxNumFocusAreas() > 0) {
                BGAQRCodeUtil.m29662a("支持设置对焦区域");
                Rect a = BGAQRCodeUtil.m29668a(1.0f, f, f2, i, i2, previewSize.width, previewSize.height);
                BGAQRCodeUtil.m29661a("对焦区域", a);
                parameters.setFocusAreas(Collections.singletonList(new Camera.Area(a, 1000)));
                parameters.setFocusMode("macro");
                z = true;
            } else {
                BGAQRCodeUtil.m29662a("不支持设置对焦区域");
                z = false;
            }
            if (parameters.getMaxNumMeteringAreas() > 0) {
                BGAQRCodeUtil.m29662a("支持设置测光区域");
                Rect a2 = BGAQRCodeUtil.m29668a(1.5f, f, f2, i, i2, previewSize.width, previewSize.height);
                BGAQRCodeUtil.m29661a("测光区域", a2);
                parameters.setMeteringAreas(Collections.singletonList(new Camera.Area(a2, 1000)));
                z = true;
            } else {
                BGAQRCodeUtil.m29662a("不支持设置测光区域");
            }
            if (z) {
                this.f8970a.cancelAutoFocus();
                this.f8970a.setParameters(parameters);
                this.f8970a.autoFocus(new Camera.AutoFocusCallback() { // from class: cn.bingoogolapple.qrcode.core.CameraPreview.1
                    @Override // android.hardware.Camera.AutoFocusCallback
                    public void onAutoFocus(boolean z2, Camera camera) {
                        if (z2) {
                            BGAQRCodeUtil.m29662a("对焦测光成功");
                        } else {
                            BGAQRCodeUtil.m29655b("对焦测光失败");
                        }
                        CameraPreview.this.m29724h();
                    }
                });
                return;
            }
            this.f8973d = false;
        } catch (Exception e) {
            e.printStackTrace();
            BGAQRCodeUtil.m29655b("对焦测光失败：" + e.getMessage());
            m29724h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m29724h() {
        this.f8973d = false;
        Camera camera = this.f8970a;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                parameters.setFocusMode("continuous-picture");
                this.f8970a.setParameters(parameters);
                this.f8970a.cancelAutoFocus();
            } catch (Exception unused) {
                BGAQRCodeUtil.m29655b("连续对焦失败");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m29727e() {
        return this.f8970a != null && this.f8971b && this.f8972c;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        int defaultSize = getDefaultSize(getSuggestedMinimumWidth(), i);
        int defaultSize2 = getDefaultSize(getSuggestedMinimumHeight(), i2);
        CameraConfigurationManager cVar = this.f8975f;
        if (!(cVar == null || cVar.m29652a() == null)) {
            Point a = this.f8975f.m29652a();
            float f = defaultSize;
            float f2 = defaultSize2;
            float f3 = a.x;
            float f4 = a.y;
            float f5 = (f3 * 1.0f) / f4;
            if ((f * 1.0f) / f2 < f5) {
                defaultSize = (int) ((f2 / ((f4 * 1.0f) / f3)) + 0.5f);
            } else {
                defaultSize2 = (int) ((f / f5) + 0.5f);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(defaultSize, 1073741824), View.MeasureSpec.makeMeasureSpec(defaultSize2, 1073741824));
    }
}
