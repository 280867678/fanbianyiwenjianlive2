package com;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import android.widget.MediaController;

/* compiled from: ۖۖۖۖۢۢۢۢۖۖۢۢۖۖۖۢۖۖۢۖۖۖۢۢۢۢۖۢۖۢ */
/* renamed from: com.qe */
/* loaded from: classes6.dex */
public class TextureView$SurfaceTextureListenerC11398qe implements TextureView.SurfaceTextureListener {

    /* renamed from: a */
    public final /* synthetic */ C11399qf f39002a;

    public TextureView$SurfaceTextureListenerC11398qe(C11399qf qfVar) {
        this.f39002a = qfVar;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.f39002a.f39008e = new Surface(surfaceTexture);
        this.f39002a.m33683c();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.f39002a.f39008e;
        if (surface != null) {
            surface.release();
            this.f39002a.f39008e = null;
        }
        MediaController mediaController = this.f39002a.f39013j;
        if (mediaController != null) {
            mediaController.hide();
        }
        this.f39002a.m33685a(true);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        boolean z = true;
        boolean z2 = this.f39002a.f39007d == 3;
        if (i <= 0 || i2 <= 0) {
            z = false;
        }
        C11399qf qfVar = this.f39002a;
        if (qfVar.f39009f != null && z2 && z) {
            int i3 = qfVar.f39019p;
            if (i3 != 0) {
                qfVar.seekTo(i3);
            }
            this.f39002a.start();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
