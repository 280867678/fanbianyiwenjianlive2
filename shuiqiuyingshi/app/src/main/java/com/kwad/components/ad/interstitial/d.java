package com.kwad.components.ad.interstitial;

import android.app.Activity;
import android.app.AlertDialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.kwad.components.ad.interstitial.widget.g;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.api.loader.Wrapper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class d extends AlertDialog {

    /* renamed from: a  reason: collision with root package name */
    private FrameLayout f1770a;

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.ad.interstitial.widget.b f1771b;
    private AdTemplate c;
    private KsAdVideoPlayConfig d;
    private Activity e;
    private KsInterstitialAd.AdInteractionListener f;
    private g g = new g() { // from class: com.kwad.components.ad.interstitial.d.1
        @Override // com.kwad.components.ad.interstitial.widget.g
        public final void a() {
            d.this.d();
        }
    };

    public d(Activity activity, AdTemplate adTemplate, KsVideoPlayConfig ksVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener) {
        super(activity);
        this.e = activity;
        this.f = adInteractionListener;
        this.d = new KsAdVideoPlayConfig.Builder().videoSoundEnable(ksVideoPlayConfig != null && ksVideoPlayConfig.isVideoSoundEnable()).dataFlowAutoStart(com.kwad.components.ad.interstitial.kwai.b.a()).build();
        setOwnerActivity(activity);
        this.c = adTemplate;
        b();
    }

    private void b() {
        com.kwad.components.ad.interstitial.widget.b cVar = c() ? new com.kwad.components.ad.interstitial.widget.c(Wrapper.wrapContextIfNeed(this.e)) : new com.kwad.components.ad.interstitial.widget.e(Wrapper.wrapContextIfNeed(this.e));
        this.f1771b = cVar;
        cVar.setOrientationChangeListener(this.g);
        this.f1771b.a(this.c, this, this.d, this.f);
        FrameLayout frameLayout = new FrameLayout(Wrapper.wrapContextIfNeed(this.e));
        this.f1770a = frameLayout;
        frameLayout.removeAllViews();
        this.f1770a.addView(this.f1771b);
    }

    private boolean c() {
        AdInfo i = com.kwad.sdk.core.response.a.d.i(this.c);
        return com.kwad.sdk.core.response.a.a.aK(i) && com.kwad.components.ad.interstitial.a.a.a() < com.kwad.sdk.core.response.a.a.aN(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.f1770a.removeAllViews();
        com.kwad.components.ad.interstitial.widget.b cVar = c() ? new com.kwad.components.ad.interstitial.widget.c(Wrapper.wrapContextIfNeed(this.e)) : new com.kwad.components.ad.interstitial.widget.e(Wrapper.wrapContextIfNeed(this.e));
        this.f1771b = cVar;
        cVar.setOrientationChangeListener(this.g);
        this.f1771b.a(this.c, this, this.d, this.f);
        this.f1770a.addView(this.f1771b);
    }

    public final void a(KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.f = adInteractionListener;
        com.kwad.components.ad.interstitial.widget.b bVar = this.f1771b;
        if (bVar != null) {
            bVar.setAdInteractionListener(adInteractionListener);
        }
    }

    public final boolean a() {
        Activity activity;
        try {
            if (isShowing() || (activity = this.e) == null || activity.isFinishing()) {
                return true;
            }
            show();
            com.kwad.components.ad.interstitial.a.b.a(this.e);
            return true;
        } catch (Throwable th) {
            com.kwad.sdk.core.d.b.a(th);
            return false;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        KsInterstitialAd.AdInteractionListener adInteractionListener = this.f;
        if (adInteractionListener != null) {
            adInteractionListener.onPageDismiss();
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (com.kwad.components.ad.interstitial.kwai.b.e()) {
            super.onBackPressed();
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.f1770a);
        setCanceledOnTouchOutside(false);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getWindow().setLayout(-1, -1);
    }

    @Override // android.app.Dialog
    protected final void onStart() {
        super.onStart();
        com.kwad.sdk.core.d.b.a("InterstitialDialog", "onStart");
        setTitle((CharSequence) null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        com.kwad.sdk.core.d.b.a("InterstitialDialog", "onWindowFocusChanged , hasFocus: " + z);
        if (z) {
            this.f1771b.a();
        } else {
            this.f1771b.b();
        }
    }
}
