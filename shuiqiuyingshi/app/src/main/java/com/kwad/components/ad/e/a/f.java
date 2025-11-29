package com.kwad.components.ad.e.a;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.c.a.a;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class f extends com.kwad.components.ad.e.kwai.a implements View.OnClickListener {
    private ViewGroup c;
    private ImageView d;
    private TextView e;
    private TextView f;
    private AdTemplate g;
    private AdInfo h;
    private com.kwad.components.core.c.a.b i;
    private KsAppDownloadListener j = new com.kwad.sdk.core.download.kwai.a() { // from class: com.kwad.components.ad.e.a.f.2
        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFailed() {
            f.this.f.setText(com.kwad.sdk.core.response.a.a.H(f.this.h));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onDownloadFinished() {
            f.this.f.setText(com.kwad.sdk.core.response.a.a.a(f.this.g));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onIdle() {
            f.this.f.setText(com.kwad.sdk.core.response.a.a.H(f.this.h));
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onInstalled() {
            f.this.f.setText("立即打开");
        }

        @Override // com.kwad.sdk.api.KsAppDownloadListener
        public final void onProgressUpdate(int i) {
        }
    };

    private void a(int i) {
        com.kwad.components.core.c.a.a.a(new a.C0278a(this.c.getContext()).a(this.g).a(i).a(this.i).a(new a.b() { // from class: com.kwad.components.ad.e.a.f.3
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                com.kwad.sdk.core.report.a.a(f.this.g, 2, f.this.f1506a.c.getTouchCoords());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        KSImageLoader.loadAppIcon(this.d, com.kwad.sdk.core.response.a.a.aE(this.h), this.g, 12);
        this.e.setText(com.kwad.sdk.core.response.a.a.A(this.h));
        this.f.setText(com.kwad.sdk.core.response.a.a.H(this.h));
        com.kwad.components.core.c.a.b bVar = this.i;
        if (bVar != null) {
            bVar.a(this.j);
        }
        this.c.setOnClickListener(this);
        this.c.setVisibility(0);
    }

    private void e() {
        this.f1506a.f1508a.a(this.c);
    }

    @Override // com.kwad.components.ad.e.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        AdTemplate adTemplate = this.f1506a.d;
        this.g = adTemplate;
        this.h = com.kwad.sdk.core.response.a.d.i(adTemplate);
        this.i = this.f1506a.e;
        this.f1507b = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.e.a.f.1
            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void d() {
                try {
                    f.this.d();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.b.b(th);
                    com.kwad.components.core.b.a.a(th);
                }
            }
        };
        this.f1506a.f.a(this.f1507b);
        this.c.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.c = (ViewGroup) b(R.id.ksad_video_complete_app_container);
        this.d = (ImageView) b(R.id.ksad_app_icon);
        this.e = (TextView) b(R.id.ksad_app_name);
        this.f = (TextView) b(R.id.ksad_app_download);
    }

    @Override // com.kwad.components.ad.e.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        com.kwad.components.core.c.a.b bVar = this.i;
        if (bVar != null) {
            bVar.b(this.j);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.c) {
            a(2);
            e();
        } else if (view != this.f) {
        } else {
            a(1);
            e();
        }
    }
}
