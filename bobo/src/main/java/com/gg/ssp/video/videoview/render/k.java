package com.gg.ssp.video.videoview.render;

import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import com.gg.ssp.video.videoview.d.a;
import com.gg.ssp.video.videoview.e.b;
import java.lang.ref.WeakReference;

/* compiled from: RenderTextureView */
final class k implements d {
    private WeakReference<Surface> a;
    private WeakReference<RenderTextureView> b;

    public k(RenderTextureView renderTextureView, SurfaceTexture surfaceTexture) {
        this.b = new WeakReference<>(renderTextureView);
        this.a = new WeakReference<>(new Surface(surfaceTexture));
    }

    /* access modifiers changed from: package-private */
    public RenderTextureView a() {
        WeakReference<RenderTextureView> weakReference = this.b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.gg.ssp.video.videoview.render.d
    public void a(b bVar) {
        RenderTextureView a2 = a();
        if (bVar != null && this.a != null && a2 != null) {
            SurfaceTexture ownSurfaceTexture = a2.getOwnSurfaceTexture();
            SurfaceTexture surfaceTexture = a2.getSurfaceTexture();
            boolean z = false;
            boolean isReleased = (ownSurfaceTexture == null || Build.VERSION.SDK_INT < 26) ? false : ownSurfaceTexture.isReleased();
            if (ownSurfaceTexture != null && !isReleased) {
                z = true;
            }
            if (!a2.c() || !z || Build.VERSION.SDK_INT < 16) {
                Surface surface = this.a.get();
                if (surface != null) {
                    bVar.a(surface);
                    a2.setSurface(surface);
                    a.a("RenderTextureView", "****bindSurface****");
                }
            } else if (!ownSurfaceTexture.equals(surfaceTexture)) {
                a2.setSurfaceTexture(ownSurfaceTexture);
                a.a("RenderTextureView", "****setSurfaceTexture****");
            } else {
                Surface surface2 = a2.getSurface();
                if (surface2 != null) {
                    surface2.release();
                }
                Surface surface3 = new Surface(ownSurfaceTexture);
                bVar.a(surface3);
                a2.setSurface(surface3);
                a.a("RenderTextureView", "****bindSurface****");
            }
        }
    }
}
