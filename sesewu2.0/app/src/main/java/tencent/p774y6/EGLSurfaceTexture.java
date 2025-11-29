package tencent.p774y6;

import android.graphics.SurfaceTexture;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Handler;

/* renamed from: tencent.y6.n */
/* loaded from: classes.dex */
public final class EGLSurfaceTexture implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* renamed from: g */
    public static final int[] f26360g = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* renamed from: a */
    public final Handler f26361a;

    /* renamed from: b */
    public final int[] f26362b = new int[1];

    /* renamed from: c */
    public EGLDisplay f26363c;

    /* renamed from: d */
    public EGLContext f26364d;

    /* renamed from: e */
    public EGLSurface f26365e;

    /* renamed from: f */
    public SurfaceTexture f26366f;

    /* compiled from: EGLSurfaceTexture.java */
    /* renamed from: tencent.y6.n$b */
    /* loaded from: classes.dex */
    public static final class C6960b extends RuntimeException {
        public C6960b(String str, C6959a aVar) {
            super(str);
        }
    }

    public EGLSurfaceTexture(Handler handler) {
        this.f26361a = handler;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f26361a.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        SurfaceTexture surfaceTexture = this.f26366f;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }
}
