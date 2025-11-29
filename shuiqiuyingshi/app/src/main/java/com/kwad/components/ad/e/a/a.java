package com.kwad.components.ad.e.a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.ac;
import com.kwad.sdk.utils.ay;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.e.kwai.a implements View.OnClickListener {
    private ViewGroup c;
    private ImageView d;
    private TextView e;
    private KsAdVideoPlayConfig f;

    public a(KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        this.f = ksAdVideoPlayConfig;
    }

    private boolean a(AdInfo adInfo) {
        if (!ac.b(u())) {
            return false;
        }
        KsAdVideoPlayConfig ksAdVideoPlayConfig = this.f;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 1) {
                return true;
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 2) {
                return ac.c(u());
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() == 3) {
                return false;
            }
            if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() != 0) {
                return ac.c(u()) || (kSAdVideoPlayConfigImpl.isDataFlowAutoStart() && ac.d(u()));
            }
        }
        if (com.kwad.sdk.core.response.a.a.az(adInfo)) {
            return true;
        }
        return com.kwad.sdk.core.response.a.a.aA(adInfo) && ac.c(u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (this.c.getVisibility() != 0) {
            return;
        }
        this.c.setVisibility(8);
    }

    @Override // com.kwad.components.ad.e.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        ViewGroup viewGroup;
        int i;
        super.a();
        AdInfo i2 = com.kwad.sdk.core.response.a.d.i(this.f1506a.d);
        if (!a(i2)) {
            this.e.setText(ay.a(com.kwad.sdk.core.response.a.a.c(i2) * 1000));
            this.d.setOnClickListener(this);
            this.f1506a.d.mVideoPlayerStatus.mVideoPlayerBehavior = 2;
            viewGroup = this.c;
            i = 0;
        } else {
            viewGroup = this.c;
            i = 8;
        }
        viewGroup.setVisibility(i);
        this.f1507b = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.e.a.a.1
            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void b() {
                super.b();
                a.this.d();
            }

            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void c() {
                super.c();
                a.this.d();
            }
        };
        this.f1506a.f.a(this.f1507b);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.c = (ViewGroup) b(R.id.ksad_data_flow_container);
        this.d = (ImageView) b(R.id.ksad_data_flow_play_btn);
        this.e = (TextView) b(R.id.ksad_data_flow_play_tip);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.d) {
            this.f1506a.f.f();
        }
    }
}
