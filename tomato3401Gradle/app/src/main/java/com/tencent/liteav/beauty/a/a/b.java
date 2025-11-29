package com.tencent.liteav.beauty.a.a;

import javax.microedition.khronos.egl.EGL11;
import javax.microedition.khronos.egl.EGLSurface;

/* compiled from: EglSurfaceBase.java */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    protected a f871a;

    /* renamed from: b  reason: collision with root package name */
    private EGLSurface f872b = EGL11.EGL_NO_SURFACE;
    private int c = -1;
    private int d = -1;

    /* JADX INFO: Access modifiers changed from: protected */
    public b(a aVar) {
        this.f871a = aVar;
    }

    public void a(int i, int i2) {
        if (this.f872b == EGL11.EGL_NO_SURFACE) {
            this.f872b = this.f871a.a(i, i2);
            this.c = i;
            this.d = i2;
            return;
        }
        throw new IllegalStateException("surface already created");
    }

    public void a() {
        this.f871a.a(this.f872b);
        this.f872b = EGL11.EGL_NO_SURFACE;
        this.d = -1;
        this.c = -1;
    }

    public void b() {
        this.f871a.b(this.f872b);
    }
}
