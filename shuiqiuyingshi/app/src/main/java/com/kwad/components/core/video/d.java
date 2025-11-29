package com.kwad.components.core.video;

import android.content.Context;
import android.os.Message;
import android.view.View;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.bc;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes6.dex */
public final class d extends a implements bc.a {
    private final bc j = new bc(this);
    private final AtomicBoolean k = new AtomicBoolean(true);
    private boolean l = false;
    private boolean m = false;
    private View i = this;

    public d(Context context, AdTemplate adTemplate, com.kwad.sdk.core.video.videoview.c cVar) {
        super(context, adTemplate, cVar);
    }

    private void m() {
        this.l = false;
    }

    private void n() {
        if (this.k.getAndSet(false)) {
            com.kwad.sdk.core.d.b.c("InterstitialVideoPlayerController", "onViewAttached");
            this.j.sendEmptyMessage(1);
        }
    }

    private void o() {
        if (!this.k.getAndSet(true)) {
            com.kwad.sdk.core.d.b.c("InterstitialVideoPlayerController", "onViewDetached");
            this.j.removeCallbacksAndMessages(null);
            j();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kwad.components.core.video.a
    public final void a() {
        super.a();
        if (this.f != null) {
            this.f.setImageResource(R.drawable.ksad_interstitial_video_play);
        }
        if (this.g != null) {
            this.g.setVisibility(8);
        }
    }

    @Override // com.kwad.sdk.utils.bc.a
    public final void a(Message message) {
        if (!this.l && message.what == 1) {
            if (com.kwad.sdk.b.kwai.a.a(this.i, 70)) {
                g();
            } else {
                i();
            }
            this.j.sendEmptyMessageDelayed(1, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kwad.components.core.video.a
    public final void b() {
        if (this.m) {
            super.b();
        }
    }

    @Override // com.kwad.components.core.video.a
    public final void j() {
        super.j();
        this.l = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.kwad.sdk.core.d.b.c("InterstitialVideoPlayerController", "onAttachedToWindow");
        m();
        n();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.kwad.sdk.core.d.b.c("InterstitialVideoPlayerController", "onDetachedFromWindow");
        o();
    }

    @Override // android.view.View
    public final void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        com.kwad.sdk.core.d.b.c("InterstitialVideoPlayerController", "onFinishTemporaryDetach");
        n();
    }

    @Override // android.view.View
    public final void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        com.kwad.sdk.core.d.b.c("InterstitialVideoPlayerController", "onStartTemporaryDetach");
        o();
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.View
    protected final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }
}
