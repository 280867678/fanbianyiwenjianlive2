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
    private Camera f10494a;

    /* renamed from: b */
    private boolean f10495b = true;

    /* renamed from: c */
    private boolean f10496c = false;

    /* renamed from: d */
    private boolean f10497d = false;

    /* renamed from: e */
    private float f10498e = 1.0f;

    /* renamed from: f */
    private CameraConfigurationManager f10499f;

    /* renamed from: g */
    private AbstractC1502a f10500g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cn.bingoogolapple.qrcode.core.CameraPreview$a */
    /* loaded from: classes.dex */
    public interface AbstractC1502a {
        /* renamed from: a */
        void mo33548a();
    }

    public CameraPreview(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setCamera(Camera camera) {
        this.f10494a = camera;
        if (this.f10494a != null) {
            this.f10499f = new CameraConfigurationManager(getContext());
            this.f10499f.m33507a(this.f10494a);
            getHolder().addCallback(this);
            if (this.f10495b) {
                requestLayout();
            } else {
                m33583f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setDelegate(AbstractC1502a aVar) {
        this.f10500g = aVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f10496c = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder.getSurface() != null) {
            m33587b();
            m33583f();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f10496c = false;
        m33587b();
    }

    /* renamed from: a */
    public void m33592a() {
        if (getHolder() != null && getHolder().getSurface() != null) {
            m33587b();
            m33583f();
        }
    }

    /* renamed from: f */
    private void m33583f() {
        if (this.f10494a != null) {
            try {
                this.f10495b = true;
                SurfaceHolder holder = getHolder();
                holder.setKeepScreenOn(true);
                this.f10494a.setPreviewDisplay(holder);
                this.f10499f.m33501b(this.f10494a);
                this.f10494a.startPreview();
                if (this.f10500g != null) {
                    this.f10500g.mo33548a();
                }
                m33581h();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m33587b() {
        Camera camera = this.f10494a;
        if (camera != null) {
            try {
                this.f10495b = false;
                camera.cancelAutoFocus();
                this.f10494a.setOneShotPreviewCallback(null);
                this.f10494a.stopPreview();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m33586c() {
        if (m33582g()) {
            this.f10499f.m33500c(this.f10494a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m33585d() {
        if (m33582g()) {
            this.f10499f.m33499d(this.f10494a);
        }
    }

    /* renamed from: g */
    private boolean m33582g() {
        return m33584e() && getContext().getPackageManager().hasSystemFeature("android.hardware.camera.flash");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m33590a(Rect rect) {
        if (this.f10494a != null && rect != null && rect.left > 0 && rect.top > 0) {
            int centerX = rect.centerX();
            int centerY = rect.centerY();
            int width = rect.width() / 2;
            int height = rect.height() / 2;
            BGAQRCodeUtil.m33518a("转换前", rect);
            if (BGAQRCodeUtil.m33523a(getContext())) {
                centerY = centerX;
                centerX = centerY;
                height = width;
                width = height;
            }
            Rect rect2 = new Rect(centerX - width, centerY - height, centerX + width, centerY + height);
            BGAQRCodeUtil.m33518a("转换后", rect2);
            BGAQRCodeUtil.m33519a("扫码框发生变化触发对焦测光");
            m33591a(rect2.centerX(), rect2.centerY(), rect2.width(), rect2.height());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m33584e()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getPointerCount() == 1 && (motionEvent.getAction() & 255) == 1) {
            if (this.f10497d) {
                return true;
            }
            this.f10497d = true;
            BGAQRCodeUtil.m33519a("手指触摸触发对焦测光");
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (BGAQRCodeUtil.m33523a(getContext())) {
                y = x;
                x = y;
            }
            int a = BGAQRCodeUtil.m33522a(getContext(), 120.0f);
            m33591a(x, y, a, a);
        }
        if (motionEvent.getPointerCount() == 2) {
            int action = motionEvent.getAction() & 255;
            if (action == 2) {
                float a2 = BGAQRCodeUtil.m33520a(motionEvent);
                float f = this.f10498e;
                if (a2 > f) {
                    m33588a(true, this.f10494a);
                } else if (a2 < f) {
                    m33588a(false, this.f10494a);
                }
            } else if (action == 5) {
                this.f10498e = BGAQRCodeUtil.m33520a(motionEvent);
            }
        }
        return true;
    }

    /* renamed from: a */
    private static void m33588a(boolean z, Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        if (parameters.isZoomSupported()) {
            int zoom = parameters.getZoom();
            if (z && zoom < parameters.getMaxZoom()) {
                BGAQRCodeUtil.m33519a("放大");
                zoom++;
            } else if (z || zoom <= 0) {
                BGAQRCodeUtil.m33519a("既不放大也不缩小");
            } else {
                BGAQRCodeUtil.m33519a("缩小");
                zoom--;
            }
            parameters.setZoom(zoom);
            camera.setParameters(parameters);
            return;
        }
        BGAQRCodeUtil.m33519a("不支持缩放");
    }

    /* renamed from: a */
    private void m33591a(float f, float f2, int i, int i2) {
        boolean z;
        try {
            Camera.Parameters parameters = this.f10494a.getParameters();
            Camera.Size previewSize = parameters.getPreviewSize();
            if (parameters.getMaxNumFocusAreas() > 0) {
                BGAQRCodeUtil.m33519a("支持设置对焦区域");
                Rect a = BGAQRCodeUtil.m33525a(1.0f, f, f2, i, i2, previewSize.width, previewSize.height);
                BGAQRCodeUtil.m33518a("对焦区域", a);
                parameters.setFocusAreas(Collections.singletonList(new Camera.Area(a, 1000)));
                parameters.setFocusMode("macro");
                z = true;
            } else {
                BGAQRCodeUtil.m33519a("不支持设置对焦区域");
                z = false;
            }
            if (parameters.getMaxNumMeteringAreas() > 0) {
                BGAQRCodeUtil.m33519a("支持设置测光区域");
                Rect a2 = BGAQRCodeUtil.m33525a(1.5f, f, f2, i, i2, previewSize.width, previewSize.height);
                BGAQRCodeUtil.m33518a("测光区域", a2);
                parameters.setMeteringAreas(Collections.singletonList(new Camera.Area(a2, 1000)));
                z = true;
            } else {
                BGAQRCodeUtil.m33519a("不支持设置测光区域");
            }
            if (z) {
                this.f10494a.cancelAutoFocus();
                this.f10494a.setParameters(parameters);
                this.f10494a.autoFocus(new Camera.AutoFocusCallback() { // from class: cn.bingoogolapple.qrcode.core.CameraPreview.1
                    @Override // android.hardware.Camera.AutoFocusCallback
                    public void onAutoFocus(boolean z2, Camera camera) {
                        if (z2) {
                            BGAQRCodeUtil.m33519a("对焦测光成功");
                        } else {
                            BGAQRCodeUtil.m33512b("对焦测光失败");
                        }
                        CameraPreview.this.m33581h();
                    }
                });
                return;
            }
            this.f10497d = false;
        } catch (Exception e) {
            e.printStackTrace();
            BGAQRCodeUtil.m33512b("对焦测光失败：" + e.getMessage());
            m33581h();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m33581h() {
        this.f10497d = false;
        Camera camera = this.f10494a;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                parameters.setFocusMode("continuous-picture");
                this.f10494a.setParameters(parameters);
                this.f10494a.cancelAutoFocus();
            } catch (Exception unused) {
                BGAQRCodeUtil.m33512b("连续对焦失败");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public boolean m33584e() {
        return this.f10494a != null && this.f10495b && this.f10496c;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        int defaultSize = getDefaultSize(getSuggestedMinimumWidth(), i);
        int defaultSize2 = getDefaultSize(getSuggestedMinimumHeight(), i2);
        CameraConfigurationManager cVar = this.f10499f;
        if (!(cVar == null || cVar.m33509a() == null)) {
            Point a = this.f10499f.m33509a();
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
