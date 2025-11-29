package com.kwad.components.ad.fullscreen.b.kwai;

import android.view.View;
import android.widget.ImageView;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.video.g;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.utils.h;

/* loaded from: classes6.dex */
public final class c extends com.kwad.components.ad.reward.presenter.a implements View.OnClickListener, com.kwad.components.ad.reward.c.d {

    /* renamed from: b  reason: collision with root package name */
    private ImageView f1610b;
    private com.kwad.components.ad.reward.h.a c;
    private h.a d = new h.a() { // from class: com.kwad.components.ad.fullscreen.b.kwai.c.1
        @Override // com.kwad.sdk.utils.h.a
        public final void a() {
            if (c.this.f1610b == null || com.kwad.components.ad.reward.kwai.b.e()) {
                return;
            }
            c.this.f1610b.post(new Runnable() { // from class: com.kwad.components.ad.fullscreen.b.kwai.c.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.f1610b.setSelected(false);
                    c.this.c.a(false, false);
                }
            });
        }

        @Override // com.kwad.sdk.utils.h.a
        public final void b() {
        }
    };
    private g e = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.fullscreen.b.kwai.c.2
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void c() {
            c.this.e();
        }
    };

    private void d() {
        ImageView imageView;
        this.c = this.f2092a.j;
        boolean z = false;
        this.f1610b.setVisibility(0);
        KsVideoPlayConfig ksVideoPlayConfig = this.f2092a.d;
        if (!this.c.a() && com.kwad.components.core.l.b.a(u()).a()) {
            imageView = this.f1610b;
        } else if (ksVideoPlayConfig != null) {
            this.f1610b.setSelected(ksVideoPlayConfig.isVideoSoundEnable());
            this.c.a(this.e);
            this.c.a(this.d);
        } else {
            imageView = this.f1610b;
            z = true;
        }
        imageView.setSelected(z);
        this.c.a(this.e);
        this.c.a(this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f1610b.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (l.b(this.f2092a)) {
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
        this.f1610b = (ImageView) b(R.id.ksad_video_sound_switch);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2092a.b(this);
        this.f2092a.j.b(this.e);
        this.f2092a.j.b(this.d);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ImageView imageView = this.f1610b;
        if (view == imageView) {
            this.c.a(!imageView.isSelected(), true);
            ImageView imageView2 = this.f1610b;
            imageView2.setSelected(!imageView2.isSelected());
        }
    }
}
