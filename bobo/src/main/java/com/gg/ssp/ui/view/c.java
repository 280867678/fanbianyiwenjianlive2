package com.gg.ssp.ui.view;

import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.gg.ssp.R;
import com.gg.ssp.ggs.listener.SspSimpleCallback;

/* access modifiers changed from: package-private */
/* compiled from: SspRectVideoView */
public class c extends SspSimpleCallback {
    final /* synthetic */ SspRectVideoView a;

    c(SspRectVideoView sspRectVideoView) {
        this.a = sspRectVideoView;
    }

    @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
    public void onVideoClickStart() {
        super.onVideoClickStart();
        if (this.a.f != null) {
            this.a.f.onVideoClickStart();
        }
    }

    @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
    public void onVideoStart() {
        super.onVideoStart();
        if (this.a.f != null) {
            this.a.f.onVideoStart();
        }
    }

    @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
    public void onVideoComplete() {
        super.onVideoComplete();
        if (this.a.f != null) {
            this.a.f.onVideoComplete();
        }
    }

    @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
    public void onVideoPause() {
        super.onVideoPause();
    }

    @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
    public void onVideoError(int i, String str) {
        super.onVideoError(i, str);
        if (this.a.f != null) {
            this.a.f.onVideoError(i, str);
        }
    }

    @Override // com.gg.ssp.ggs.listener.OnSspVideoListener, com.gg.ssp.ggs.listener.SspSimpleCallback
    public void onVideoSize(int i, int i2) {
        super.onVideoSize(i, i2);
        ((FrameLayout) this.a.findViewById(R.id.ssp_ad_rect_video_layout)).setLayoutParams(new LinearLayout.LayoutParams(i, i2));
    }
}
