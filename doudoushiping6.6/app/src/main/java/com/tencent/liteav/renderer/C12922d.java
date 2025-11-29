package com.tencent.liteav.renderer;

import android.graphics.SurfaceTexture;

/* renamed from: com.tencent.liteav.renderer.d */
/* loaded from: classes5.dex */
public class C12922d extends TextureView$SurfaceTextureListenerC12927f {
    @Override // com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f
    /* renamed from: a */
    protected void mo27893a(SurfaceTexture surfaceTexture) {
        try {
            if (this.f45136l != null) {
                this.f45136l.mo27863a(surfaceTexture);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f
    /* renamed from: b */
    protected void mo27881b(SurfaceTexture surfaceTexture) {
        try {
            if (this.f45136l != null) {
                this.f45136l.mo27862b(surfaceTexture);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.renderer.TextureView$SurfaceTextureListenerC12927f
    /* renamed from: a */
    public SurfaceTexture mo27900a() {
        if (this.f45127c == null || !this.f45127c.isAvailable()) {
            return null;
        }
        return this.f45127c.getSurfaceTexture();
    }
}
