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

/* loaded from: classes.dex */
public class CameraPreview extends SurfaceView implements SurfaceHolder.Callback {

    /* renamed from: b  reason: collision with root package name */
    public Camera f67b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f68c = false;

    /* renamed from: d  reason: collision with root package name */
    public boolean f69d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f70e = false;

    /* renamed from: f  reason: collision with root package name */
    public float f71f = 1.0f;

    /* renamed from: g  reason: collision with root package name */
    public d.a.a.a.b f72g;

    /* renamed from: h  reason: collision with root package name */
    public b f73h;

    /* loaded from: classes.dex */
    public class a implements Camera.AutoFocusCallback {
        public a() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z, Camera camera) {
            if (z) {
                d.a.a.a.a.a("对焦测光成功");
            } else {
                d.a.a.a.a.b("对焦测光失败");
            }
            CameraPreview.this.c();
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a();
    }

    public CameraPreview(Context context) {
        super(context);
        getHolder().addCallback(this);
    }

    public final void b() {
        if (this.f67b != null) {
            try {
                this.f68c = true;
                SurfaceHolder holder = getHolder();
                holder.setKeepScreenOn(true);
                this.f67b.setPreviewDisplay(holder);
                this.f72g.b(this.f67b);
                this.f67b.startPreview();
                if (this.f73h != null) {
                    this.f73h.a();
                }
                c();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void c() {
        this.f70e = false;
        Camera camera = this.f67b;
        if (camera != null) {
            try {
                Camera.Parameters parameters = camera.getParameters();
                parameters.setFocusMode("continuous-picture");
                this.f67b.setParameters(parameters);
                this.f67b.cancelAutoFocus();
            } catch (Exception unused) {
                d.a.a.a.a.b("连续对焦失败");
            }
        }
    }

    public void d() {
        Camera camera = this.f67b;
        if (camera != null) {
            try {
                this.f68c = false;
                camera.cancelAutoFocus();
                this.f67b.setOneShotPreviewCallback(null);
                this.f67b.stopPreview();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i2, int i3) {
        int defaultSize = SurfaceView.getDefaultSize(getSuggestedMinimumWidth(), i2);
        int defaultSize2 = SurfaceView.getDefaultSize(getSuggestedMinimumHeight(), i3);
        d.a.a.a.b bVar = this.f72g;
        if (!(bVar == null || bVar.a() == null)) {
            Point a2 = this.f72g.a();
            float f2 = defaultSize;
            float f3 = defaultSize2;
            float f4 = a2.x;
            float f5 = a2.y;
            float f6 = (f4 * 1.0f) / f5;
            if ((f2 * 1.0f) / f3 < f6) {
                defaultSize = (int) ((f3 / ((f5 * 1.0f) / f4)) + 0.5f);
            } else {
                defaultSize2 = (int) ((f2 / f6) + 0.5f);
            }
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(defaultSize, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(defaultSize2, AntiCollisionHashMap.MAXIMUM_CAPACITY));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!a()) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent.getPointerCount() == 1 && (motionEvent.getAction() & 255) == 1) {
            if (this.f70e) {
                return true;
            }
            this.f70e = true;
            d.a.a.a.a.a("手指触摸触发对焦测光");
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (d.a.a.a.a.c(getContext())) {
                y = x;
                x = y;
            }
            int a2 = d.a.a.a.a.a(getContext(), 120.0f);
            a(x, y, a2, a2);
        }
        if (motionEvent.getPointerCount() == 2) {
            int action = motionEvent.getAction() & 255;
            if (action == 2) {
                float a3 = d.a.a.a.a.a(motionEvent);
                float f2 = this.f71f;
                if (a3 > f2) {
                    a(true, this.f67b);
                } else if (a3 < f2) {
                    a(false, this.f67b);
                }
            } else if (action == 5) {
                this.f71f = d.a.a.a.a.a(motionEvent);
            }
        }
        return true;
    }

    public void setCamera(Camera camera) {
        this.f67b = camera;
        if (this.f67b != null) {
            this.f72g = new d.a.a.a.b(getContext());
            this.f72g.a(this.f67b);
            if (this.f68c) {
                requestLayout();
            } else {
                b();
            }
        }
    }

    public void setDelegate(b bVar) {
        this.f73h = bVar;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        if (surfaceHolder.getSurface() != null) {
            d();
            b();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f69d = true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f69d = false;
        d();
    }

    public void a(Rect rect) {
        if (this.f67b != null && rect != null && rect.left > 0 && rect.top > 0) {
            int centerX = rect.centerX();
            int centerY = rect.centerY();
            int width = rect.width() / 2;
            int height = rect.height() / 2;
            d.a.a.a.a.a("转换前", rect);
            if (d.a.a.a.a.c(getContext())) {
                centerY = centerX;
                centerX = centerY;
                height = width;
                width = height;
            }
            Rect rect2 = new Rect(centerX - width, centerY - height, centerX + width, centerY + height);
            d.a.a.a.a.a("转换后", rect2);
            d.a.a.a.a.a("扫码框发生变化触发对焦测光");
            a(rect2.centerX(), rect2.centerY(), rect2.width(), rect2.height());
        }
    }

    public static void a(boolean z, Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        if (parameters.isZoomSupported()) {
            int zoom = parameters.getZoom();
            if (z && zoom < parameters.getMaxZoom()) {
                d.a.a.a.a.a("放大");
                zoom++;
            } else if (z || zoom <= 0) {
                d.a.a.a.a.a("既不放大也不缩小");
            } else {
                d.a.a.a.a.a("缩小");
                zoom--;
            }
            parameters.setZoom(zoom);
            camera.setParameters(parameters);
            return;
        }
        d.a.a.a.a.a("不支持缩放");
    }

    public final void a(float f2, float f3, int i2, int i3) {
        boolean z;
        try {
            Camera.Parameters parameters = this.f67b.getParameters();
            Camera.Size previewSize = parameters.getPreviewSize();
            if (parameters.getMaxNumFocusAreas() > 0) {
                d.a.a.a.a.a("支持设置对焦区域");
                Rect a2 = d.a.a.a.a.a(1.0f, f2, f3, i2, i3, previewSize.width, previewSize.height);
                d.a.a.a.a.a("对焦区域", a2);
                parameters.setFocusAreas(Collections.singletonList(new Camera.Area(a2, 1000)));
                parameters.setFocusMode("macro");
                z = true;
            } else {
                d.a.a.a.a.a("不支持设置对焦区域");
                z = false;
            }
            if (parameters.getMaxNumMeteringAreas() > 0) {
                d.a.a.a.a.a("支持设置测光区域");
                Rect a3 = d.a.a.a.a.a(1.5f, f2, f3, i2, i3, previewSize.width, previewSize.height);
                d.a.a.a.a.a("测光区域", a3);
                parameters.setMeteringAreas(Collections.singletonList(new Camera.Area(a3, 1000)));
                z = true;
            } else {
                d.a.a.a.a.a("不支持设置测光区域");
            }
            if (z) {
                this.f67b.cancelAutoFocus();
                this.f67b.setParameters(parameters);
                this.f67b.autoFocus(new a());
                return;
            }
            this.f70e = false;
        } catch (Exception e2) {
            e2.printStackTrace();
            d.a.a.a.a.b("对焦测光失败：" + e2.getMessage());
            c();
        }
    }

    public boolean a() {
        return this.f67b != null && this.f68c && this.f69d;
    }
}
