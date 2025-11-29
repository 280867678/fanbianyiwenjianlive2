package com.kwad.components.ad.reward.presenter.a.a;

import android.view.View;
import com.kwad.components.ad.reward.l;
import com.kwad.components.ad.reward.presenter.e;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public final class b extends com.kwad.components.ad.reward.presenter.a implements View.OnClickListener, com.kwad.components.ad.reward.c.d, c {

    /* renamed from: b  reason: collision with root package name */
    private View f2095b;
    private final Runnable c = new Runnable() { // from class: com.kwad.components.ad.reward.presenter.a.a.b.1
        @Override // java.lang.Runnable
        public final void run() {
            if (b.this.s() == null || b.this.s().isFinishing()) {
                return;
            }
            b.this.e();
            b.this.f2095b.setAlpha(0.0f);
            b.this.f2095b.animate().alpha(1.0f).setDuration(500L).start();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.f2095b.setVisibility(0);
        this.f2095b.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (l.a(this.f2092a)) {
            this.f2092a.a(this);
        }
    }

    @Override // com.kwad.components.ad.reward.c.d
    public final void a(String str) {
        "ksad-video-top-bar".equals(str);
    }

    @Override // com.kwad.components.ad.reward.presenter.a.a.c
    public final void d() {
        if (this.f2092a.z) {
            return;
        }
        long j = this.f2092a.E;
        if (j == 0) {
            this.c.run();
        } else {
            az.a(this.c, j);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f2095b = b(R.id.ksad_end_close_btn);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2095b.setVisibility(8);
        az.b(this.c);
        this.f2092a.b(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f2095b) {
            PlayableSource j = this.f2092a.j();
            if (j == null || (!j.equals(PlayableSource.PENDANT_CLICK_NOT_AUTO) && !j.equals(PlayableSource.PENDANT_CLICK_AUTO) && !j.equals(PlayableSource.PENDANT_AUTO) && !j.equals(PlayableSource.ACTIONBAR_CLICK))) {
                e.b(this.f2092a, this.f2092a.m());
            } else {
                com.kwad.components.ad.reward.b.a().b();
            }
        }
    }
}
