package com.kwad.components.ad.feed.a;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.widget.DownloadProgressView;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.RatioFrameLayout;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class b extends a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    protected TextView f1520a;

    /* renamed from: b  reason: collision with root package name */
    protected ImageView f1521b;
    protected ImageView c;
    protected com.kwad.components.core.c.a.b d;
    protected KsLogoView e;
    protected ImageView f;
    protected TextView g;
    protected TextView h;
    protected DownloadProgressView i;
    private TextView n;
    private TextView o;
    private View p;

    public b(Context context) {
        super(context);
    }

    private void f() {
        findViewById(R.id.ksad_ad_h5_container).setVisibility(0);
        findViewById(R.id.ksad_ad_download_container).setVisibility(8);
        this.n = (TextView) findViewById(R.id.ksad_h5_desc);
        this.o = (TextView) findViewById(R.id.ksad_h5_open_btn);
        this.p = findViewById(R.id.ksad_h5_open_cover);
        this.n.setText(com.kwad.sdk.core.response.a.a.z(this.k));
        this.o.setText(com.kwad.sdk.core.response.a.a.H(this.k));
        this.p.setOnClickListener(this);
        this.n.setOnClickListener(this);
        this.o.setOnClickListener(this);
    }

    private void i() {
        findViewById(R.id.ksad_ad_download_container).setVisibility(0);
        findViewById(R.id.ksad_ad_h5_container).setVisibility(8);
        this.f = (ImageView) findViewById(R.id.ksad_app_icon);
        this.g = (TextView) findViewById(R.id.ksad_app_title);
        TextView textView = (TextView) findViewById(R.id.ksad_app_desc);
        this.h = textView;
        com.kwad.sdk.b.kwai.a.a(this, this.f, this.g, textView);
        this.g.setText(com.kwad.sdk.core.response.a.a.A(this.k));
        this.f.setImageResource(R.drawable.ksad_default_app_icon);
        KSImageLoader.loadAppIcon(this.f, com.kwad.sdk.core.response.a.a.aE(this.k), this.j, 8);
        this.h.setText(com.kwad.sdk.core.response.a.a.z(this.k));
        a((View.OnClickListener) this);
        this.i.a(this.j);
        this.i.setOnClickListener(this);
        com.kwad.components.core.c.a.b bVar = new com.kwad.components.core.c.a.b(this.j, null, this.i.getAppDownloadListener());
        this.d = bVar;
        bVar.c(this.i.getAppDownloadListener());
        this.d.a((DialogInterface.OnShowListener) this);
        this.d.a((DialogInterface.OnDismissListener) this);
        a(true);
    }

    @Override // com.kwad.components.core.widget.b
    public final void a(AdTemplate adTemplate) {
        super.a((b) adTemplate);
        this.f1520a.setText(com.kwad.sdk.core.response.a.a.z(this.k));
        this.e.a(adTemplate);
        List<String> V = com.kwad.sdk.core.response.a.a.V(this.k);
        if (V.size() > 0) {
            KSImageLoader.loadFeeImage(this.f1521b, V.get(0), this.j);
        } else {
            com.kwad.sdk.core.d.b.e("BaseFeedTextImageView", "getImageUrlList size less than one");
        }
        if (com.kwad.sdk.core.response.a.a.I(this.k)) {
            i();
        } else {
            f();
        }
        com.kwad.sdk.b.kwai.a.a(this, this.f1520a, this.f1521b, this.c);
        setOnClickListener(this);
    }

    @Override // com.kwad.components.core.widget.b
    public final void c() {
        this.f1520a = (TextView) findViewById(R.id.ksad_ad_desc);
        ((RatioFrameLayout) findViewById(R.id.ksad_image_container)).setRatio(0.56f);
        this.f1521b = (ImageView) findViewById(R.id.ksad_ad_image);
        this.c = (ImageView) findViewById(R.id.ksad_ad_dislike);
        this.e = (KsLogoView) findViewById(R.id.ksad_ad_dislike_logo);
        this.i = (DownloadProgressView) findViewById(R.id.ksad_app_download_btn);
    }

    @Override // com.kwad.components.core.widget.b
    public final void d() {
        super.d();
        com.kwad.components.core.c.a.b bVar = this.d;
        if (bVar != null) {
            bVar.b(this.i.getAppDownloadListener());
        }
        a(false);
    }

    @Override // com.kwad.components.ad.feed.a.a
    protected com.kwad.components.core.c.a.b getApkDownloadHelper() {
        return this.d;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.c) {
            h();
            return;
        }
        final int i = 35;
        boolean z = true;
        if (view == this.f1520a) {
            i = 25;
        } else if (view == this.f1521b) {
            i = 100;
        } else if (view == this.i || view == this.o || view == this.p) {
            i = 1;
        } else if (view == this.f) {
            i = 13;
        } else if (view == this.g) {
            i = 14;
        } else if (view == this.h || view == this.n) {
            i = 101;
        }
        a(false);
        a.C0278a a2 = new a.C0278a(com.kwad.sdk.b.kwai.a.a(this)).a(this.j).a(this.d).a(view == this.i ? 1 : 2);
        if (view != this.i) {
            z = false;
        }
        com.kwad.components.core.c.a.a.a(a2.a(z).a(new a.b() { // from class: com.kwad.components.ad.feed.a.b.1
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                b.this.a(i);
            }
        }));
    }
}
