package com.google.android.exoplayer2.util;

import android.app.Activity;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.fragment.app.FragmentActivity;
import com.cxw.comment.ext.lifecycle.KtxAppLifeObserver;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

/* loaded from: classes3.dex */
public final class oo00 {
    public static final oo00 OooO00o = new oo00();

    /* loaded from: classes3.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<C2122zs> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(0);
        }

        public final void OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ C2122zs invoke() {
            OooO0O0();
            return C2122zs.OooO00o;
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<AdError, C2122zs> {
        public static final OooO0O0 OooO0Oo = new OooO0O0();

        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(AdError adError) {
            C1907tw.OooO0o0(adError, "it");
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(AdError adError) {
            OooO0O0(adError);
            return C2122zs.OooO00o;
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<C2122zs> {
        public static final OooO0OO OooO0Oo = new OooO0OO();

        public OooO0OO() {
            super(0);
        }

        public final void OooO0O0() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ C2122zs invoke() {
            OooO0O0();
            return C2122zs.OooO00o;
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0o extends InterstitialAdLoadCallback {
        public final /* synthetic */ FragmentActivity OooO00o;
        public final /* synthetic */ AbstractC1618lv OooO0O0;
        public final /* synthetic */ AbstractC2015wv OooO0OO;
        public final /* synthetic */ AbstractC1618lv OooO0Oo;

        /* loaded from: classes3.dex */
        public static final class OooO00o extends FullScreenContentCallback {
            public OooO00o() {
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdDismissedFullScreenContent() {
                OooO0o.this.OooO0O0.invoke();
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdFailedToShowFullScreenContent(AdError adError) {
                C1907tw.OooO0o0(adError, "adError");
                OooO0o.this.OooO0OO.invoke(adError);
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdShowedFullScreenContent() {
                OooO0o.this.OooO0Oo.invoke();
            }
        }

        public OooO0o(FragmentActivity fragmentActivity, AbstractC1618lv lvVar, AbstractC2015wv wvVar, AbstractC1618lv lvVar2) {
            this.OooO00o = fragmentActivity;
            this.OooO0O0 = lvVar;
            this.OooO0OO = wvVar;
            this.OooO0Oo = lvVar2;
        }

        /* renamed from: OooO00o */
        public void onAdLoaded(InterstitialAd interstitialAd) {
            C1907tw.OooO0o0(interstitialAd, "interstitialAd");
            if (KtxAppLifeObserver.OooO0o0.OooO00o().getValue().booleanValue()) {
                Activity OooO0OO = C1378f.OooO0O0.OooO0OO();
                if (C1907tw.OooO00o(OooO0OO != null ? OooO0OO.getPackageName() : null, this.OooO00o.getPackageName())) {
                    interstitialAd.show(this.OooO00o);
                }
            }
            interstitialAd.setFullScreenContentCallback(new OooO00o());
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            C1907tw.OooO0o0(loadAdError, "adError");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void OooO0O0(oo00 oo00Var, FragmentActivity fragmentActivity, AbstractC1618lv lvVar, AbstractC2015wv wvVar, AbstractC1618lv lvVar2, int i, Object obj) {
        if ((i & 2) != 0) {
            lvVar = OooO00o.OooO0Oo;
        }
        if ((i & 4) != 0) {
            wvVar = OooO0O0.OooO0Oo;
        }
        if ((i & 8) != 0) {
            lvVar2 = OooO0OO.OooO0Oo;
        }
        oo00Var.OooO00o(fragmentActivity, lvVar, wvVar, lvVar2);
    }

    public final void OooO00o(FragmentActivity fragmentActivity, AbstractC1618lv<C2122zs> lvVar, AbstractC2015wv<? super AdError, C2122zs> wvVar, AbstractC1618lv<C2122zs> lvVar2) {
        C1907tw.OooO0o0(fragmentActivity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        C1907tw.OooO0o0(lvVar, "dismissed");
        C1907tw.OooO0o0(wvVar, "failed");
        C1907tw.OooO0o0(lvVar2, "showAd");
        InterstitialAd.load(fragmentActivity, "ca-app-pub-6643150985989435/4789853093", new AdRequest.Builder().build(), new OooO0o(fragmentActivity, lvVar, wvVar, lvVar2));
    }
}
