package com.kwad.components.ad.draw.a;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;

/* loaded from: classes6.dex */
public final class b extends com.kwad.components.ad.draw.kwai.a {

    /* renamed from: b  reason: collision with root package name */
    private ImageView f1406b;
    private com.kwad.sdk.core.response.model.b c;
    private g d = new h() { // from class: com.kwad.components.ad.draw.a.b.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void b() {
            super.b();
            if (b.this.f1406b.getVisibility() == 0) {
                b.this.f1406b.setVisibility(8);
            }
        }
    };
    private Runnable e = new Runnable() { // from class: com.kwad.components.ad.draw.a.b.2
        @Override // java.lang.Runnable
        public final void run() {
            int width = b.this.q().getWidth();
            ViewGroup.LayoutParams layoutParams = b.this.f1406b.getLayoutParams();
            int c = b.this.c.c();
            int b2 = b.this.c.b();
            if (c == 0 || b2 == 0 || b2 > c) {
                layoutParams.width = -1;
                layoutParams.height = -1;
                b.this.f1406b.setLayoutParams(layoutParams);
            } else {
                layoutParams.width = width;
                layoutParams.height = (int) ((b2 / (c * 1.0f)) * width);
                b.this.f1406b.setLayoutParams(layoutParams);
                b.this.f1406b.setScaleType(ImageView.ScaleType.FIT_CENTER);
            }
            b.this.f1406b.setImageDrawable(null);
            KSImageLoader.loadImage(b.this.f1406b, b.this.c.a(), b.this.f1439a.c);
        }
    };

    @Override // com.kwad.components.ad.draw.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        com.kwad.sdk.core.response.model.b ae = com.kwad.sdk.core.response.a.a.ae(com.kwad.sdk.core.response.a.d.i(this.f1439a.c));
        this.c = ae;
        if (TextUtils.isEmpty(ae.a())) {
            return;
        }
        q().post(this.e);
        this.f1406b.setVisibility(0);
        this.f1439a.e.a(this.d);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.f1406b = (ImageView) b(R.id.ksad_video_first_frame);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        q().removeCallbacks(this.e);
        this.f1439a.e.b(this.d);
    }
}
