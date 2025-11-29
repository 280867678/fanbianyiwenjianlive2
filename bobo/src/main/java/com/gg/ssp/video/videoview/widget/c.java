package com.gg.ssp.video.videoview.widget;

import com.gg.ssp.video.videoview.d.a;
import com.gg.ssp.video.videoview.render.d;

/* access modifiers changed from: package-private */
/* compiled from: BaseVideoView */
public class c implements com.gg.ssp.video.videoview.render.c {
    final /* synthetic */ BaseVideoView a;

    @Override // com.gg.ssp.video.videoview.render.c
    public void a(d dVar, int i, int i2, int i3) {
    }

    c(BaseVideoView baseVideoView) {
        this.a = baseVideoView;
    }

    @Override // com.gg.ssp.video.videoview.render.c
    public void a(d dVar, int i, int i2) {
        a.a("BaseVideoView", "onSurfaceCreated : width = " + i + ", height = " + i2);
        this.a.n = dVar;
        BaseVideoView baseVideoView = this.a;
        baseVideoView.a((BaseVideoView) baseVideoView.n);
    }

    @Override // com.gg.ssp.video.videoview.render.c
    public void a(d dVar) {
        a.a("BaseVideoView", "onSurfaceDestroy...");
        this.a.n = null;
    }
}
