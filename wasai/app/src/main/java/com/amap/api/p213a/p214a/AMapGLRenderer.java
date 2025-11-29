package com.amap.api.p213a.p214a;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.SurfaceHolder;

/* renamed from: com.amap.api.a.a.bc */
/* loaded from: classes.dex */
public class AMapGLRenderer implements IGLSurfaceView {

    /* renamed from: a */
    protected boolean f8729a;

    /* renamed from: b */
    private IAMapDelegate f8730b;

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    /* renamed from: a */
    public void mo13878a(GLMapSurfaceConfigChooser dtVar) {
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    /* renamed from: a */
    public void mo13877a(GlMapSurfaceEglContextFactory duVar) {
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    /* renamed from: b */
    public void mo13876b() {
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public int getHeight() {
        return 0;
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public SurfaceHolder getHolder() {
        return null;
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public int getRenderMode() {
        return 0;
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public int getWidth() {
        return 0;
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public boolean post(Runnable runnable) {
        return false;
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public boolean postDelayed(Runnable runnable, long j) {
        return false;
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public void requestRender() {
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public void setRenderMode(int i) {
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public void setRenderer(GLSurfaceView.Renderer renderer) {
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public void setVisibility(int i) {
    }

    public AMapGLRenderer(Context context) {
        this(context, null);
    }

    public AMapGLRenderer(Context context, AttributeSet attributeSet) {
        this.f8730b = null;
        this.f8729a = false;
        this.f8730b = new AMapDelegateImp(this, context, attributeSet);
    }

    /* renamed from: a */
    public IAMapDelegate m16001a() {
        return this.f8730b;
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public void queueEvent(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.amap.api.p213a.p214a.IGLSurfaceView
    public boolean isEnabled() {
        return this.f8730b != null;
    }
}
