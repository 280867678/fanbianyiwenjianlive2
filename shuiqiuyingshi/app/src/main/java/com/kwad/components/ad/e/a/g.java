package com.kwad.components.ad.e.a;

import android.widget.ImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;

/* loaded from: classes6.dex */
public final class g extends com.kwad.components.ad.e.kwai.a {
    private ImageView c;

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        KSImageLoader.loadImage(this.c, com.kwad.sdk.core.response.a.a.k(com.kwad.sdk.core.response.a.d.i(this.f1506a.d)), this.f1506a.d);
        this.c.setVisibility(0);
    }

    @Override // com.kwad.components.ad.e.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f1507b = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.e.a.g.1
            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void d() {
                g.this.d();
            }
        };
        this.f1506a.f.a(this.f1507b);
        this.c.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.c = (ImageView) b(R.id.ksad_video_cover_image);
    }
}
