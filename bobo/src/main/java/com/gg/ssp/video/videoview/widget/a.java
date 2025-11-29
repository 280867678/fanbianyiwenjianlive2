package com.gg.ssp.video.videoview.widget;

import android.os.Bundle;
import com.gg.ssp.video.videoview.c.c;

/* access modifiers changed from: package-private */
/* compiled from: BaseVideoView */
public class a implements c {
    final /* synthetic */ BaseVideoView a;

    a(BaseVideoView baseVideoView) {
        this.a = baseVideoView;
    }

    @Override // com.gg.ssp.video.videoview.c.c
    public void b(int i, Bundle bundle) {
        switch (i) {
            case -99018:
                if (!(bundle == null || this.a.g == null)) {
                    this.a.i = bundle.getInt("int_arg1");
                    this.a.j = bundle.getInt("int_arg2");
                    this.a.g.b(this.a.i, this.a.j);
                }
                BaseVideoView baseVideoView = this.a;
                baseVideoView.a((BaseVideoView) baseVideoView.n);
                break;
            case -99017:
                if (bundle != null) {
                    this.a.i = bundle.getInt("int_arg1");
                    this.a.j = bundle.getInt("int_arg2");
                    this.a.k = bundle.getInt("int_arg3");
                    this.a.l = bundle.getInt("int_arg4");
                    com.gg.ssp.video.videoview.d.a.a("BaseVideoView", "onVideoSizeChange : videoWidth = " + this.a.i + ", videoHeight = " + this.a.j + ", videoSarNum = " + this.a.k + ", videoSarDen = " + this.a.l);
                    if (this.a.g != null) {
                        this.a.g.b(this.a.i, this.a.j);
                        this.a.g.a(this.a.k, this.a.l);
                        break;
                    }
                }
                break;
            case 99020:
                if (bundle != null) {
                    this.a.m = bundle.getInt("int_data");
                    com.gg.ssp.video.videoview.d.a.a("BaseVideoView", "onVideoRotationChange : videoRotation = " + this.a.m);
                    if (this.a.g != null) {
                        this.a.g.setVideoRotation(this.a.m);
                        break;
                    }
                }
                break;
        }
        if (this.a.e != null) {
            this.a.e.b(i, bundle);
        }
    }
}
