package com.gg.ssp.video.videoview.render;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.TextureView;
import com.gg.ssp.video.videoview.d.a;

/* access modifiers changed from: package-private */
/* compiled from: RenderTextureView */
public class l implements TextureView.SurfaceTextureListener {
    final /* synthetic */ RenderTextureView a;

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    private l(RenderTextureView renderTextureView) {
        this.a = renderTextureView;
    }

    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        a.a("RenderTextureView", "<---onSurfaceTextureAvailable---> : width = " + i + " height = " + i2);
        if (this.a.b != null) {
            this.a.b.a(new k(this.a, surfaceTexture), i, i2);
        }
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        a.a("RenderTextureView", "onSurfaceTextureSizeChanged : width = " + i + " height = " + i2);
        if (this.a.b != null) {
            this.a.b.a(new k(this.a, surfaceTexture), 0, i, i2);
        }
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        a.a("RenderTextureView", "***onSurfaceTextureDestroyed***");
        if (this.a.b != null) {
            this.a.b.a(new k(this.a, surfaceTexture));
        }
        if (this.a.e) {
            this.a.d = surfaceTexture;
        }
        if (Build.VERSION.SDK_INT <= 19) {
            return false;
        }
        return !this.a.e;
    }
}
