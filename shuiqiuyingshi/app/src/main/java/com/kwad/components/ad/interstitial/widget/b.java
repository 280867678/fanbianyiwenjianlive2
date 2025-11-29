package com.kwad.components.ad.interstitial.widget;

import android.app.Dialog;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public abstract class b extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    protected g f1793a;

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public abstract void a();

    public abstract void a(AdTemplate adTemplate, Dialog dialog, KsAdVideoPlayConfig ksAdVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener);

    public abstract void b();

    public abstract void setAdInteractionListener(KsInterstitialAd.AdInteractionListener adInteractionListener);

    public void setOrientationChangeListener(g gVar) {
        this.f1793a = gVar;
    }
}
