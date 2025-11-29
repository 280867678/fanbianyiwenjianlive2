package com.kwad.components.ad.feed.a;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.feed.FeedDownloadActivityProxy;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.RatioFrameLayout;
import java.util.List;

/* loaded from: classes6.dex */
public final class i extends a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private TextView f1540a;

    /* renamed from: b  reason: collision with root package name */
    private ImageView f1541b;
    private ImageView c;
    private KsLogoView d;

    public i(Context context) {
        super(context);
    }

    @Override // com.kwad.components.core.widget.b
    public final void a(AdTemplate adTemplate) {
        super.a((i) adTemplate);
        this.f1540a.setText(com.kwad.sdk.core.response.a.a.z(this.k));
        List<String> V = com.kwad.sdk.core.response.a.a.V(this.k);
        this.d.a(adTemplate);
        if (V.size() > 0) {
            KSImageLoader.loadFeeImage(this.f1541b, V.get(0), this.j);
        } else {
            com.kwad.sdk.core.d.b.e("FeedTextImmerseImageView", "getImageUrlList size less than one");
        }
        com.kwad.sdk.b.kwai.a.a(this, this.f1540a, this.f1541b, this.c);
        setOnClickListener(this);
        if (com.kwad.sdk.core.response.a.a.I(this.k)) {
            a((View.OnClickListener) this);
        }
    }

    @Override // com.kwad.components.core.widget.b
    public final void c() {
        ((RatioFrameLayout) findViewById(R.id.ksad_container)).setRatio(0.56f);
        this.f1540a = (TextView) findViewById(R.id.ksad_ad_desc);
        this.f1541b = (ImageView) findViewById(R.id.ksad_ad_image);
        this.c = (ImageView) findViewById(R.id.ksad_ad_dislike);
        this.d = (KsLogoView) findViewById(R.id.ksad_feed_logo);
    }

    @Override // com.kwad.components.core.widget.b
    public final int getLayoutId() {
        return R.layout.ksad_feed_text_immerse_image;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.c) {
            h();
            return;
        }
        int i = 35;
        if (view == this.f1540a) {
            i = 25;
        } else if (view == this.f1541b) {
            i = 100;
        }
        if (com.kwad.components.core.c.a.c.a(new a.C0278a(getContext()).a(this.j), 1) == 1) {
            a(i);
            return;
        }
        boolean I = com.kwad.sdk.core.response.a.a.I(this.k);
        a(i);
        if (I) {
            FeedDownloadActivityProxy.launch(this.m, this.j, this.l);
        } else {
            AdWebViewActivityProxy.launch(getContext(), this.j);
        }
    }
}
