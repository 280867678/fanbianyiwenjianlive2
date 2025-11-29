package com.kwad.components.ad.splashscreen.b;

import android.util.DisplayMetrics;
import android.view.ViewGroup;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;

/* loaded from: classes6.dex */
public final class b extends e {

    /* renamed from: b  reason: collision with root package name */
    private KsLogoView f2350b;

    private static void a(ViewGroup viewGroup) {
        DisplayMetrics displayMetrics = viewGroup.getContext().getResources().getDisplayMetrics();
        if (displayMetrics.heightPixels / displayMetrics.widthPixels > 1.7777777910232544d) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = com.kwad.sdk.b.kwai.a.a(viewGroup.getContext(), 12.0f);
            marginLayoutParams.topMargin = com.kwad.sdk.b.kwai.a.a(viewGroup.getContext(), 12.0f);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.b.e, com.kwad.sdk.mvp.Presenter
    public final void a() {
        AdInfo.AdSplashInfo adSplashInfo;
        super.a();
        KsLogoView ksLogoView = (KsLogoView) this.f2358a.d.findViewById(R.id.ksad_splash_logo_container);
        this.f2350b = ksLogoView;
        a((ViewGroup) ksLogoView);
        if (this.f2358a.c.adInfoList.isEmpty() || (adSplashInfo = this.f2358a.c.adInfoList.get(0).adSplashInfo) == null) {
            return;
        }
        if (adSplashInfo.logoPosition == 0) {
            this.f2350b.setVisibility(8);
            return;
        }
        this.f2350b.setVisibility(0);
        this.f2350b.a(this.f2358a.c);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
    }
}
