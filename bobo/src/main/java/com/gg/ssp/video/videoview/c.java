package com.gg.ssp.video.videoview;

import android.os.Bundle;

/* compiled from: AVPlayer */
class c implements com.gg.ssp.video.videoview.c.c {
    final /* synthetic */ a a;

    c(a aVar) {
        this.a = aVar;
    }

    @Override // com.gg.ssp.video.videoview.c.c
    public void b(int i, Bundle bundle) {
        this.a.g.a(i, bundle);
        if (i == -99018) {
            if (this.a.i > 0.0f || this.a.j > 0.0f) {
                this.a.b.a(this.a.i, this.a.j);
            }
        } else if (i == -99016) {
            int e = this.a.e();
            int h = this.a.h();
            if (e > 0 || this.a.a()) {
                this.a.a((a) e, e, h);
            } else {
                return;
            }
        }
        this.a.a((a) i, (int) bundle);
    }
}
