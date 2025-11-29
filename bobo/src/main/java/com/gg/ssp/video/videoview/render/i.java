package com.gg.ssp.video.videoview.render;

import android.view.SurfaceHolder;
import com.gg.ssp.video.videoview.d.a;

/* compiled from: RenderSurfaceView */
class i implements SurfaceHolder.Callback {
    final /* synthetic */ RenderSurfaceView a;

    private i(RenderSurfaceView renderSurfaceView) {
        this.a = renderSurfaceView;
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        a.a("RenderSurfaceView", "<---surfaceCreated---->");
        if (this.a.b != null) {
            this.a.b.a(new h(surfaceHolder), 0, 0);
        }
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        a.a("RenderSurfaceView", "surfaceChanged : width = " + i2 + " height = " + i3);
        if (this.a.b != null) {
            this.a.b.a(new h(surfaceHolder), i, i2, i3);
        }
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        a.a("RenderSurfaceView", "***surfaceDestroyed***");
        if (this.a.b != null) {
            this.a.b.a(new h(surfaceHolder));
        }
    }
}
