package com.tencent.liteav.beauty.p367a.p368a;

import javax.microedition.khronos.egl.EGL11;
import javax.microedition.khronos.egl.EGLSurface;

/* renamed from: com.tencent.liteav.beauty.a.a.b */
/* loaded from: classes5.dex */
public class C12469b {

    /* renamed from: a */
    protected C12468a f42769a;

    /* renamed from: b */
    private EGLSurface f42770b = EGL11.EGL_NO_SURFACE;

    /* renamed from: c */
    private int f42771c = -1;

    /* renamed from: d */
    private int f42772d = -1;

    /* JADX INFO: Access modifiers changed from: protected */
    public C12469b(C12468a aVar) {
        this.f42769a = aVar;
    }

    /* renamed from: a */
    public void m29851a(int i, int i2) {
        if (this.f42770b == EGL11.EGL_NO_SURFACE) {
            this.f42770b = this.f42769a.m29857a(i, i2);
            this.f42771c = i;
            this.f42772d = i2;
            return;
        }
        throw new IllegalStateException("surface already created");
    }

    /* renamed from: a */
    public void m29852a() {
        this.f42769a.m29855a(this.f42770b);
        this.f42770b = EGL11.EGL_NO_SURFACE;
        this.f42772d = -1;
        this.f42771c = -1;
    }

    /* renamed from: b */
    public void m29850b() {
        this.f42769a.m29853b(this.f42770b);
    }
}
