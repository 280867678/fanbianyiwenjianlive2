package com.tencent.liteav.renderer;

import android.graphics.SurfaceTexture;
import android.view.TextureView;

/* compiled from: TXCTextureViewRender.java */
/* loaded from: classes2.dex */
public class d extends f {
    @Override // com.tencent.liteav.renderer.f
    protected void a(SurfaceTexture surfaceTexture) {
        try {
            if (this.l != null) {
                this.l.a(surfaceTexture);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.renderer.f
    protected void b(SurfaceTexture surfaceTexture) {
        try {
            if (this.l != null) {
                this.l.b(surfaceTexture);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.tencent.liteav.renderer.f
    public SurfaceTexture a() {
        TextureView textureView = this.c;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.c.getSurfaceTexture();
    }
}
