package com.amap.api.p213a.p214a;

import android.opengl.GLSurfaceView;
import android.view.SurfaceHolder;

/* renamed from: com.amap.api.a.a.ln */
/* loaded from: classes.dex */
public interface IGLSurfaceView {
    /* renamed from: a */
    void mo13878a(GLMapSurfaceConfigChooser dtVar);

    /* renamed from: a */
    void mo13877a(GlMapSurfaceEglContextFactory duVar);

    /* renamed from: b */
    void mo13876b();

    int getHeight();

    SurfaceHolder getHolder();

    int getRenderMode();

    int getWidth();

    boolean isEnabled();

    boolean post(Runnable runnable);

    boolean postDelayed(Runnable runnable, long j);

    void queueEvent(Runnable runnable);

    void requestRender();

    void setRenderMode(int i);

    void setRenderer(GLSurfaceView.Renderer renderer);

    void setVisibility(int i);
}
