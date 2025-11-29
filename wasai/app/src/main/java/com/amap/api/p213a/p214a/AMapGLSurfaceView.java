package com.amap.api.p213a.p214a;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.autonavi.p231ae.gmap.GLMapRender;

/* renamed from: com.amap.api.a.a.cd */
/* loaded from: classes.dex */
public class AMapGLSurfaceView extends GLSurfaceView implements IGLSurfaceView {

    /* renamed from: a */
    protected boolean f8876a;

    /* renamed from: b */
    private IAMapDelegate f8877b;

    /* renamed from: c */
    private GLMapRender f8878c;

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onDetachedFromWindow() {
    }

    public AMapGLSurfaceView(Context context) {
        this(context, null);
    }

    public AMapGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8877b = null;
        this.f8878c = null;
        this.f8876a = false;
        GlesUtility.m15548a(this, 5, 6, 5, 0, 16, 8);
        this.f8877b = new AMapDelegateImp(this, context, attributeSet);
    }

    /* renamed from: a */
    public IAMapDelegate m15885a() {
        return this.f8877b;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        try {
            return this.f8877b.onTouchEvent(motionEvent);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // android.opengl.GLSurfaceView, com.amap.api.p213a.p214a.IGLSurfaceView
    public void setRenderer(GLSurfaceView.Renderer renderer) {
        this.f8878c = (GLMapRender) renderer;
        super.setRenderer(renderer);
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    /* renamed from: a */
    public void mo13878a(GLMapSurfaceConfigChooser dtVar) {
        super.setEGLConfigChooser(dtVar);
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    /* renamed from: a */
    public void mo13877a(GlMapSurfaceEglContextFactory duVar) {
        super.setEGLContextFactory(duVar);
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    /* renamed from: b */
    public void mo13876b() {
        onPause();
        try {
            if (this.f8878c != null) {
                this.f8878c.onDetachedFromWindow();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        if (!this.f8878c.mSurfacedestoryed) {
            queueEvent(new Runnable() { // from class: com.amap.api.a.a.cd.1
                @Override // java.lang.Runnable
                public void run() {
                    if (AMapGLSurfaceView.this.f8878c != null) {
                        try {
                            AMapGLSurfaceView.this.f8878c.onSurfaceDestory();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                }
            });
            int i = 0;
            while (!this.f8878c.mSurfacedestoryed) {
                i++;
                if (i >= 20) {
                    break;
                }
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException unused) {
                }
            }
        }
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        try {
            if (i == 8 || i == 4) {
                if (this.f8878c != null) {
                    this.f8878c.renderPause();
                    this.f8876a = false;
                }
            } else if (i != 0) {
            } else {
                if (this.f8878c != null) {
                    this.f8878c.renderResume();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            if (this.f8878c != null) {
                this.f8878c.onAttachedToWindow();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        onResume();
    }
}
