package com.gg.ssp.video.videoview.render;

import android.view.SurfaceHolder;
import com.gg.ssp.video.videoview.e.b;
import java.lang.ref.WeakReference;

/* compiled from: RenderSurfaceView */
final class h implements d {
    private WeakReference<SurfaceHolder> a;

    public h(SurfaceHolder surfaceHolder) {
        this.a = new WeakReference<>(surfaceHolder);
    }

    @Override // com.gg.ssp.video.videoview.render.d
    public void a(b bVar) {
        if (bVar != null && this.a.get() != null) {
            bVar.a(this.a.get());
        }
    }
}
