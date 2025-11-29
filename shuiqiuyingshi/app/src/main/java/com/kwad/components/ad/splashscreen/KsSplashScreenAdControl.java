package com.kwad.components.ad.splashscreen;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.kwad.components.ad.splashscreen.preload.SplashPreloadManager;
import com.kwad.components.core.response.model.AdResultData;
import com.kwad.sdk.api.KsScene;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.core.AbstrackKsSplashScreenAd;
import com.kwad.sdk.api.core.KsAdSdkDynamicApi;
import com.kwad.sdk.api.core.fragment.KsFragment;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public class KsSplashScreenAdControl extends AbstrackKsSplashScreenAd {

    /* renamed from: a  reason: collision with root package name */
    private AdResultData f2327a;

    /* renamed from: b  reason: collision with root package name */
    private KsScene f2328b;
    private final AdTemplate c;

    public KsSplashScreenAdControl(KsScene ksScene, AdResultData adResultData) {
        this.f2327a = adResultData;
        this.f2328b = ksScene;
        this.c = adResultData.getAdTemplateList().get(0);
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public int getECPM() {
        return com.kwad.sdk.core.response.a.a.M(com.kwad.sdk.core.response.a.d.i(this.c));
    }

    @KsAdSdkDynamicApi
    protected KsFragment getFragment2(KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        com.kwad.components.ad.splashscreen.kwai.a aVar = (com.kwad.components.ad.splashscreen.kwai.a) com.kwad.sdk.components.c.a(com.kwad.components.ad.splashscreen.kwai.a.class);
        if (aVar != null) {
            return aVar.a();
        }
        return null;
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public int getInteractionType() {
        return com.kwad.sdk.core.response.a.a.L(com.kwad.sdk.core.response.a.d.i(this.c));
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public int getMaterialType() {
        return com.kwad.sdk.core.response.a.a.Y(com.kwad.sdk.core.response.a.d.i(this.c));
    }

    @Override // com.kwad.sdk.api.core.AbstrackKsSplashScreenAd
    public View getView2(Context context, KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener) {
        d a2 = d.a(context, this.f2328b, this.f2327a);
        a2.setSplashScreenAdListener(splashScreenAdInteractionListener);
        return a2;
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public boolean isAdEnable() {
        if (!SplashPreloadManager.a().a(this.f2327a)) {
            SplashPreloadManager.a();
            return SplashPreloadManager.b(this.f2327a);
        }
        return true;
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public boolean isVideo() {
        return com.kwad.sdk.core.response.a.a.W(com.kwad.sdk.core.response.a.d.i(this.f2327a.getAdTemplateList().get(0)));
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        com.kwad.sdk.core.report.a.a(this.c, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public void setBidEcpm(int i) {
        this.c.mBidEcpm = i;
        com.kwad.sdk.core.report.a.l(this.c);
    }

    @Override // com.kwad.sdk.api.KsSplashScreenAd
    public boolean showSplashMiniWindowIfNeeded(Context context, KsSplashScreenAd.SplashScreenAdInteractionListener splashScreenAdInteractionListener, Rect rect) {
        String b2 = com.kwad.sdk.core.response.a.a.b(com.kwad.sdk.core.response.a.d.i(this.c));
        if (b2 == null || "null".equals(b2) || b2.equals("")) {
            return false;
        }
        return new c(context, String.valueOf(b2.hashCode()), true, splashScreenAdInteractionListener).a(rect);
    }
}
