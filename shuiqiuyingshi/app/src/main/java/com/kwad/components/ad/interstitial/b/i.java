package com.kwad.components.ad.interstitial.b;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.ad.widget.KsPriceView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class i extends com.kwad.components.ad.interstitial.b.b {
    private static int f = 4;

    /* renamed from: a */
    private c f1748a;

    /* renamed from: b */
    private AdInfo f1749b;
    private AdTemplate c;
    private a d = new a();
    private b e = new b();

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        private ImageView f1750a;

        /* renamed from: b */
        private TextView f1751b;
        private TextView c;
        private KsPriceView d;

        a() {
        }
    }

    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a */
        private String f1752a;

        /* renamed from: b */
        private String f1753b;
        private CharSequence c;
        private String d;
        private String e;
        private String f;

        b() {
        }

        public final String a() {
            return this.f1752a;
        }

        public final void a(CharSequence charSequence) {
            this.c = charSequence;
        }

        public final void a(String str) {
            this.f1752a = str;
        }

        public final String b() {
            return this.f1753b;
        }

        public final void b(String str) {
            this.f1753b = str;
        }

        public final CharSequence c() {
            return this.c;
        }

        public final void c(String str) {
            this.d = str;
        }

        public final String d() {
            return this.d;
        }

        public final void d(String str) {
            this.e = str;
        }

        public final String e() {
            return this.e;
        }

        public final void e(String str) {
            this.f = str;
        }

        public final String f() {
            return this.f;
        }
    }

    private void a(a aVar, b bVar, AdInfo adInfo, AdTemplate adTemplate) {
        ImageView imageView = aVar.f1750a;
        if (!TextUtils.isEmpty(bVar.a())) {
            imageView.setVisibility(0);
            if (com.kwad.sdk.core.response.a.a.aT(adInfo)) {
                KSImageLoader.loadCircleIcon(imageView, bVar.a(), u().getResources().getDrawable(R.drawable.ksad_default_app_icon));
            } else {
                imageView.setImageResource(R.drawable.ksad_default_app_icon);
                KSImageLoader.loadWithRadius(imageView, bVar.a(), adTemplate, f);
            }
        } else {
            imageView.setVisibility(8);
        }
        aVar.f1751b.setText(bVar.b());
        if (com.kwad.components.ad.interstitial.kwai.b.b(adInfo)) {
            aVar.d.a(bVar.e(), bVar.d(), true);
            aVar.d.setVisibility(0);
            aVar.c.setVisibility(8);
            g();
        } else {
            aVar.c.setText(bVar.c());
        }
        this.f1748a.e.a(bVar.f(), 0);
    }

    private void a(AdInfo adInfo) {
        b bVar;
        String string;
        b bVar2;
        String string2;
        if (com.kwad.sdk.core.response.a.a.aT(adInfo)) {
            this.e.a(com.kwad.sdk.core.response.a.a.aZ(adInfo));
            this.e.b(com.kwad.sdk.core.response.a.a.aD(adInfo));
            CharSequence a2 = com.kwad.sdk.core.response.a.a.a(adInfo, com.kwad.components.core.widget.f.f3012a);
            if (TextUtils.isEmpty(a2)) {
                a2 = com.kwad.sdk.core.response.a.a.aX(adInfo);
            }
            this.e.a(a2);
            if (com.kwad.sdk.core.response.a.a.aU(adInfo)) {
                this.e.e(com.kwad.components.ad.c.b.a());
            } else {
                this.e.e(com.kwad.components.ad.c.b.d());
            }
        } else if (com.kwad.components.ad.interstitial.kwai.b.b(adInfo)) {
            AdProductInfo bd = com.kwad.sdk.core.response.a.a.bd(adInfo);
            this.e.a(bd.icon);
            this.e.b(bd.name);
            this.e.c(bd.originPrice);
            this.e.d(bd.price);
            this.e.e(com.kwad.components.ad.c.b.b());
        } else if (com.kwad.sdk.core.response.a.a.I(adInfo)) {
            this.e.a(com.kwad.sdk.core.response.a.a.aE(adInfo));
            if (!TextUtils.isEmpty(com.kwad.sdk.core.response.a.a.A(adInfo))) {
                bVar2 = this.e;
                string2 = com.kwad.sdk.core.response.a.a.A(adInfo);
            } else if (!TextUtils.isEmpty(adInfo.advertiserInfo.adAuthorText)) {
                bVar2 = this.e;
                string2 = adInfo.advertiserInfo.adAuthorText;
            } else {
                bVar2 = this.e;
                string2 = u().getString(R.string.ksad_ad_default_username_normal);
            }
            bVar2.b(string2);
            this.e.a((CharSequence) com.kwad.sdk.core.response.a.a.z(adInfo));
            this.e.e(com.kwad.sdk.core.response.a.a.H(adInfo));
        } else {
            this.e.a(com.kwad.sdk.core.response.a.a.aE(adInfo));
            if (!TextUtils.isEmpty(com.kwad.sdk.core.response.a.a.B(adInfo))) {
                bVar = this.e;
                string = com.kwad.sdk.core.response.a.a.B(adInfo);
            } else if (!TextUtils.isEmpty(adInfo.advertiserInfo.adAuthorText)) {
                bVar = this.e;
                string = adInfo.advertiserInfo.adAuthorText;
            } else {
                bVar = this.e;
                string = u().getString(R.string.ksad_ad_default_username_normal);
            }
            bVar.b(string);
            this.e.a((CharSequence) com.kwad.sdk.core.response.a.a.z(adInfo));
            this.e.e(com.kwad.sdk.core.response.a.a.H(adInfo));
        }
    }

    private void g() {
        View findViewById = this.f1748a.e.findViewById(R.id.ksad_ad_desc_layout);
        View findViewById2 = this.f1748a.e.findViewById(R.id.ksad_space);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) findViewById.getLayoutParams();
        layoutParams.weight = 2.68f;
        findViewById.setLayoutParams(layoutParams);
        findViewById2.setVisibility(8);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        c cVar = (c) t();
        this.f1748a = cVar;
        this.c = cVar.f1682a;
        this.f1749b = com.kwad.sdk.core.response.a.d.i(this.f1748a.f1682a);
        this.d.f1750a = (ImageView) this.f1748a.e.findViewById(R.id.ksad_app_icon);
        this.d.f1751b = (TextView) this.f1748a.e.findViewById(R.id.ksad_app_title);
        this.d.c = (TextView) this.f1748a.e.findViewById(R.id.ksad_app_desc);
        this.d.d = (KsPriceView) this.f1748a.e.findViewById(R.id.ksad_product_price);
        a(this.f1749b);
        a(this.d, this.e, this.f1749b, this.c);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
    }
}
