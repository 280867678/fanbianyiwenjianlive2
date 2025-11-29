package com.gg.ssp.ui.view;

import android.view.View;

/* access modifiers changed from: package-private */
/* compiled from: SspVideoView */
public class d implements View.OnClickListener {
    final /* synthetic */ String a;
    final /* synthetic */ SspVideoView b;

    d(SspVideoView sspVideoView, String str) {
        this.b = sspVideoView;
        this.a = str;
    }

    public void onClick(View view) {
        this.b.o = true;
        this.b.c(this.a);
        if (this.b.p != null) {
            this.b.p.onVideoClickStart();
        }
        if (!(this.b.B)) {
            this.b.a("video_start");
        }
    }
}
