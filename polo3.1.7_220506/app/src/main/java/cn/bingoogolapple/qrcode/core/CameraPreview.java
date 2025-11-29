package cn.bingoogolapple.qrcode.core;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.Camera;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import java.util.Collections;
import p062d.p063a.p064a.p065a.BGAQRCodeUtil;
import p062d.p063a.p064a.p065a.CameraConfigurationManager;

/* loaded from: classes.dex */
public class CameraPreview extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: b */
    public Camera f127b;

    /* renamed from: c */
    public boolean f128c = false;

    /* renamed from: d */
    public boolean f129d = false;

    /* renamed from: e */
    public boolean f130e = false;

    /* renamed from: f */
    public float f131f = 1.0f;

    /* renamed from: g */
    public CameraConfigurationManager f132g;

    /* renamed from: h */
    public AbstractC0549b f133h;

    /* renamed from: cn.bingoogolapple.qrcode.core.CameraPreview$a */
    /* loaded from: classes.dex */
    public class C0548a implements Camera.AutoFocusCallback {
        public C0548a() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            if (z) {
                BGAQRCodeUtil.m11046a("对焦测光成功");
            } else {
                BGAQRCodeUtil.m11040b("对焦测光失败");
            }
            CameraPreview.this.m21490c();
        }
    }

    /* renamed from: cn.bingoogolapple.qrcode.core.CameraPreview$b */
    /* loaded from: classes.dex */
    public interface AbstractC0549b {
        /* renamed from: a */
        void mo21474a();
    }

    public CameraPreview(Context context) {
        super(context);
        getHolder().addCallback(this);
    }

    /* renamed from: b */
    public final void m21491b() {
        if (this.f127b != null) {
            try {
                this.f128c = true;
                SurfaceHolder holder = getHolder();
                holder.setKeepScreenOn(true);
                this.f127b.setPreviewDisplay(holder);
                this.f132g.m11031b(this.f127b);
                this.f127b.startPreview();
                if (this.f133h != null) {
                    this.f133h.mo21474a();
                }
                m21490c();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public final void m21490c() {
        this.f130e = false;
        Camera camera = this.f127b;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                parameters.setFocusMode("continuous-picture");
                this.f127b.setParameters(parameters);
                this.f127b.cancelAutoFocus();
            } catch (Exception unused) {
                BGAQRCodeUtil.m11040b("连续对焦失败");
            }
        }
    }

    /* renamed from: d */
    public void m21489d() {
        Camera camera = this.f127b;
        if (camera != null) {
            try {
                this.f128c = false;
                camera.cancelAutoFocus();
                this.f127b.setOneShotPreviewCallback(null);
                this.f127b.stopPreview();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        int defaultSize = SurfaceView.getDefaultSize(getSuggestedMinimumWidth(), i);
        int defaultSize2 = SurfaceView.getDefaultSize(getSuggestedMinimumHeight(), i2);
        CameraConfigurationManager bVar = this.f132g;
        if (!(bVar == null || bVar.m11037a() == null)) {
            Point a = this.f132g.m11037a();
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(defaultSize, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(defaultSize2, AntiCollisionHashMap.MAXIMUM_CAPACITY));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m21496a()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getPointerCount() == 1 && (motionEvent.getAction() & 255) == 1) {
            if (this.f130e) {
                return true;
            }
            this.f130e = true;
            BGAQRCodeUtil.m11046a("手指触摸触发对焦测光");
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (BGAQRCodeUtil.m11039c(getContext())) {
                y = x;
                x = y;
            }
            int a = BGAQRCodeUtil.m11049a(getContext(), 120.0f);
            m21495a(x, y, a, a);
        }
        if (motionEvent.getPointerCount() == 2) {
            int action = motionEvent.getAction() & 255;
            if (action == 2) {
                float a2 = BGAQRCodeUtil.m11047a(motionEvent);
                float f = this.f131f;
                if (a2 > f) {
                    m21492a(true, this.f127b);
                } else if (a2 < f) {
                    m21492a(false, this.f127b);
                }
            } else if (action == 5) {
                this.f131f = BGAQRCodeUtil.m11047a(motionEvent);
            }
        }
        return true;
    }

    public void setCamera(Camera camera) {
        this.f127b = camera;
        if (this.f127b != null) {
            this.f132g = new CameraConfigurationManager(getContext());
            this.f132g.m11035a(this.f127b);
            if (this.f128c) {
                requestLayout();
            } else {
                m21491b();
            }
        }
    }

    public void setDelegate(AbstractC0549b bVar) {
        this.f133h = bVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder.getSurface() != null) {
            m21489d();
            m21491b();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f129d = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f129d = false;
        m21489d();
    }

    /* renamed from: a */
    public void m21494a(Rect rect) {
        if (this.f127b != null && rect != null && rect.left > 0 && rect.top > 0) {
            int centerX = rect.centerX();
            int centerY = rect.centerY();
            int width = rect.width() / 2;
            int height = rect.height() / 2;
            BGAQRCodeUtil.m11045a("转换前", rect);
            if (BGAQRCodeUtil.m11039c(getContext())) {
                centerY = centerX;
                centerX = centerY;
                height = width;
                width = height;
            }
            Rect rect2 = new Rect(centerX - width, centerY - height, centerX + width, centerY + height);
            BGAQRCodeUtil.m11045a("转换后", rect2);
            BGAQRCodeUtil.m11046a("扫码框发生变化触发对焦测光");
            m21495a(rect2.centerX(), rect2.centerY(), rect2.width(), rect2.height());
        }
    }

    /* renamed from: a */
    public static void m21492a(boolean z, Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        if (parameters.isZoomSupported()) {
            int zoom = parameters.getZoom();
            if (z && zoom < parameters.getMaxZoom()) {
                BGAQRCodeUtil.m11046a("放大");
                zoom++;
            } else if (z || zoom <= 0) {
                BGAQRCodeUtil.m11046a("既不放大也不缩小");
            } else {
                BGAQRCodeUtil.m11046a("缩小");
                zoom--;
            }
            parameters.setZoom(zoom);
            camera.setParameters(parameters);
            return;
        }
        BGAQRCodeUtil.m11046a("不支持缩放");
    }

    /* renamed from: a */
    public final void m21495a(float f, float f2, int i, int i2) {
        boolean z;
        try {
            Camera.Parameters parameters = this.f127b.getParameters();
            Camera.Size previewSize = parameters.getPreviewSize();
            if (parameters.getMaxNumFocusAreas() > 0) {
                BGAQRCodeUtil.m11046a("支持设置对焦区域");
                Rect a = BGAQRCodeUtil.m11052a(1.0f, f, f2, i, i2, previewSize.width, previewSize.height);
                BGAQRCodeUtil.m11045a("对焦区域", a);
                parameters.setFocusAreas(Collections.singletonList(new Camera.Area(a, 1000)));
                parameters.setFocusMode("macro");
                z = true;
            } else {
                BGAQRCodeUtil.m11046a("不支持设置对焦区域");
                z = false;
            }
            if (parameters.getMaxNumMeteringAreas() > 0) {
                BGAQRCodeUtil.m11046a("支持设置测光区域");
                Rect a2 = BGAQRCodeUtil.m11052a(1.5f, f, f2, i, i2, previewSize.width, previewSize.height);
                BGAQRCodeUtil.m11045a("测光区域", a2);
                parameters.setMeteringAreas(Collections.singletonList(new Camera.Area(a2, 1000)));
                z = true;
            } else {
                BGAQRCodeUtil.m11046a("不支持设置测光区域");
            }
            if (z) {
                this.f127b.cancelAutoFocus();
                this.f127b.setParameters(parameters);
                this.f127b.autoFocus(new C0548a());
                return;
            }
            this.f130e = false;
        } catch (Exception e) {
            e.printStackTrace();
            BGAQRCodeUtil.m11040b("对焦测光失败：" + e.getMessage());
            m21490c();
        }
    }

    /* renamed from: a */
    public boolean m21496a() {
        return this.f127b != null && this.f128c && this.f129d;
    }
}
