package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.amap.api.maps.model.CameraPosition;

/* renamed from: com.amap.api.a.a.ex */
/* loaded from: classes.dex */
public class CompassView extends LinearLayout {

    /* renamed from: a */
    Bitmap f9499a;

    /* renamed from: b */
    Bitmap f9500b;

    /* renamed from: c */
    Bitmap f9501c;

    /* renamed from: d */
    ImageView f9502d;

    /* renamed from: e */
    IAMapDelegate f9503e;

    /* renamed from: f */
    Matrix f9504f = new Matrix();

    /* renamed from: a */
    public void m15290a() {
        try {
            removeAllViews();
            if (this.f9499a != null) {
                this.f9499a.recycle();
            }
            if (this.f9500b != null) {
                this.f9500b.recycle();
            }
            if (this.f9501c != null) {
                this.f9501c.recycle();
            }
            if (this.f9504f != null) {
                this.f9504f.reset();
                this.f9504f = null;
            }
            this.f9501c = null;
            this.f9499a = null;
            this.f9500b = null;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "CompassView", "destroy");
            th.printStackTrace();
        }
    }

    public CompassView(Context context, IAMapDelegate lmVar) {
        super(context);
        this.f9503e = lmVar;
        try {
            this.f9501c = C2044en.m15433a(context, "maps_dav_compass_needle_large.png");
            this.f9500b = C2044en.m15431a(this.f9501c, ConfigableConst.f10685a * 0.8f);
            this.f9501c = C2044en.m15431a(this.f9501c, ConfigableConst.f10685a * 0.7f);
            if (!(this.f9500b == null || this.f9501c == null)) {
                this.f9499a = Bitmap.createBitmap(this.f9500b.getWidth(), this.f9500b.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(this.f9499a);
                Paint paint = new Paint();
                paint.setAntiAlias(true);
                paint.setFilterBitmap(true);
                canvas.drawBitmap(this.f9501c, (this.f9500b.getWidth() - this.f9501c.getWidth()) / 2.0f, (this.f9500b.getHeight() - this.f9501c.getHeight()) / 2.0f, paint);
                this.f9502d = new ImageView(context);
                this.f9502d.setScaleType(ImageView.ScaleType.MATRIX);
                this.f9502d.setImageBitmap(this.f9499a);
                this.f9502d.setClickable(true);
                m15288b();
                this.f9502d.setOnTouchListener(new View.OnTouchListener() { // from class: com.amap.api.a.a.ex.1
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        try {
                        } catch (Throwable th) {
                            SDKLogHandler.m14807c(th, "CompassView", "onTouch");
                            th.printStackTrace();
                        }
                        if (!CompassView.this.f9503e.isMaploaded()) {
                            return false;
                        }
                        if (motionEvent.getAction() == 0) {
                            CompassView.this.f9502d.setImageBitmap(CompassView.this.f9500b);
                        } else if (motionEvent.getAction() == 1) {
                            CompassView.this.f9502d.setImageBitmap(CompassView.this.f9499a);
                            CameraPosition cameraPosition = CompassView.this.f9503e.getCameraPosition();
                            CompassView.this.f9503e.mo13922b(CameraUpdateFactoryDelegate.m13827a(new CameraPosition(cameraPosition.target, cameraPosition.zoom, 0.0f, 0.0f)));
                        }
                        return false;
                    }
                });
                addView(this.f9502d);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "CompassView", "create");
            th.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m15288b() {
        try {
            if (this.f9503e != null && this.f9502d != null) {
                float o = this.f9503e.mo13887o(1);
                float n = this.f9503e.mo13889n(1);
                if (this.f9504f == null) {
                    this.f9504f = new Matrix();
                }
                this.f9504f.reset();
                this.f9504f.postRotate(-n, this.f9502d.getDrawable().getBounds().width() / 2.0f, this.f9502d.getDrawable().getBounds().height() / 2.0f);
                this.f9504f.postScale(1.0f, (float) Math.cos((o * 3.141592653589793d) / 180.0d), this.f9502d.getDrawable().getBounds().width() / 2.0f, this.f9502d.getDrawable().getBounds().height() / 2.0f);
                this.f9502d.setImageMatrix(this.f9504f);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "CompassView", "invalidateAngle");
            th.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m15289a(boolean z) {
        if (z) {
            setVisibility(0);
            m15288b();
            return;
        }
        setVisibility(8);
    }
}
