package com.kwad.components.ad.reward.presenter.platdetail.kwai;

import android.view.View;
import android.widget.ImageView;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.video.g;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.h;

/* loaded from: classes6.dex */
public final class d extends com.kwad.components.ad.reward.presenter.a implements View.OnClickListener, com.kwad.components.ad.reward.c.d {

    /* renamed from: b  reason: collision with root package name */
    private ImageView f2266b;
    private ImageView c;
    private AdTemplate d;
    private com.kwad.components.ad.reward.h.a e;
    private h.a f = new h.a() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.d.1
        @Override // com.kwad.sdk.utils.h.a
        public final void a() {
            if (d.this.f2266b == null || com.kwad.components.ad.reward.kwai.b.e()) {
                return;
            }
            d.this.f2266b.post(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.d.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    d.this.f2266b.setSelected(false);
                    d.this.e.a(false, false);
                }
            });
        }

        @Override // com.kwad.sdk.utils.h.a
        public final void b() {
        }
    };
    private g g = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.reward.presenter.platdetail.kwai.d.2
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void c() {
            d.this.e();
        }
    };

    private void d() {
        this.d = this.f2092a.g;
        this.e = this.f2092a.j;
        int i = 8;
        this.f2266b.setVisibility(l.c(this.d) ? 8 : 0);
        ImageView imageView = this.c;
        if (l.c(this.d)) {
            i = 0;
        }
        imageView.setVisibility(i);
        KsVideoPlayConfig ksVideoPlayConfig = this.f2092a.d;
        if (!this.e.a() && com.kwad.components.core.l.b.a(u()).a()) {
            this.f2266b.setSelected(false);
        } else if (ksVideoPlayConfig != null) {
            this.f2266b.setSelected(ksVideoPlayConfig.isVideoSoundEnable());
            this.c.setSelected(ksVideoPlayConfig.isVideoSoundEnable());
            this.e.a(this.g);
            this.e.a(this.f);
        } else {
            this.f2266b.setSelected(true);
        }
        this.c.setSelected(true);
        this.e.a(this.g);
        this.e.a(this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f2266b.setOnClickListener(this);
        this.c.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (l.a(this.f2092a)) {
            this.f2092a.a(this);
        } else {
            d();
        }
    }

    @Override // com.kwad.components.ad.reward.c.d
    public final void a(String str) {
        if ("ksad-video-top-bar".equals(str)) {
            d();
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2266b = (ImageView) b(R.id.ksad_video_sound_switch);
        this.c = (ImageView) b(R.id.ksad_reward_deep_task_sound_switch);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this);
        this.f2092a.j.b(this.g);
        this.f2092a.j.b(this.f);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ImageView imageView = this.f2266b;
        if (view == imageView) {
            this.e.a(!imageView.isSelected(), true);
            ImageView imageView2 = this.f2266b;
            imageView2.setSelected(!imageView2.isSelected());
            return;
        }
        ImageView imageView3 = this.c;
        if (view != imageView3) {
            return;
        }
        this.e.a(!imageView3.isSelected(), true);
        ImageView imageView4 = this.c;
        imageView4.setSelected(!imageView4.isSelected());
    }
}
