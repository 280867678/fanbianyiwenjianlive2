package com.amap.api.p213a.p214a;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import com.amap.api.p213a.p214a.GLTextureView;
import com.autonavi.p231ae.gmap.GLMapRender;

/* renamed from: com.amap.api.a.a.de */
/* loaded from: classes.dex */
public class AMapGLTextureView extends GLTextureView implements IGLSurfaceView {

    /* renamed from: a */
    protected boolean f9269a;

    /* renamed from: b */
    private IAMapDelegate f9270b;

    /* renamed from: c */
    private GLMapRender f9271c;

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public SurfaceHolder getHolder() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p213a.p214a.GLTextureView, android.view.View
    public void onDetachedFromWindow() {
    }

    public AMapGLTextureView(Context context) {
        this(context, null);
    }

    public AMapGLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9270b = null;
        this.f9271c = null;
        this.f9269a = false;
        GlesUtility.m15548a(this, 5, 6, 5, 0, 16, 8);
        this.f9270b = new AMapDelegateImp(this, context, attributeSet);
    }

    /* renamed from: a */
    public IAMapDelegate m15634a() {
        return this.f9270b;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        try {
            return this.f9270b.onTouchEvent(motionEvent);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    /* renamed from: a */
    public void mo13878a(GLMapSurfaceConfigChooser dtVar) {
        super.m14078a((GLTextureView.AbstractC2193e) dtVar);
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    /* renamed from: a */
    public void mo13877a(GlMapSurfaceEglContextFactory duVar) {
        super.m14077a((GLTextureView.AbstractC2194f) duVar);
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    /* renamed from: b */
    public void mo13876b() {
        mo14073c();
        try {
            if (this.f9271c != null) {
                this.f9271c.onDetachedFromWindow();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onDetachedFromWindow();
    }

    @Override // com.amap.api.p213a.p214a.GLTextureView, com.amap.api.p213a.p214a.IGLSurfaceView
    public void setRenderer(GLSurfaceView.Renderer renderer) {
        this.f9271c = (GLMapRender) renderer;
        super.setRenderer(renderer);
    }

    @Override // com.amap.api.p213a.p214a.GLTextureView
    /* renamed from: c */
    public void mo14073c() {
        if (!this.f9271c.mSurfacedestoryed) {
            queueEvent(new Runnable() { // from class: com.amap.api.a.a.de.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (AMapGLTextureView.this.f9271c != null) {
                            AMapGLTextureView.this.f9271c.onSurfaceDestory();
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
            int i = 0;
            while (!this.f9271c.mSurfacedestoryed) {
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
        super.mo14073c();
    }

    @Override // com.amap.api.p213a.p214a.GLTextureView
    /* renamed from: d */
    public void mo14071d() {
        super.mo14071d();
    }

    @Override // com.amap.api.p213a.p214a.GLTextureView, android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        requestRender();
        try {
            Thread.sleep(100L);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return super.onSurfaceTextureDestroyed(surfaceTexture);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        try {
            if (i == 8 || i == 4) {
                if (this.f9271c != null) {
                    this.f9271c.renderPause();
                    this.f9269a = false;
                }
                requestRender();
            } else if (i == 0 && this.f9271c != null) {
                this.f9271c.renderResume();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.amap.api.p213a.p214a.GLTextureView, android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        try {
            if (this.f9271c != null) {
                this.f9271c.onAttachedToWindow();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        mo14071d();
    }
}
