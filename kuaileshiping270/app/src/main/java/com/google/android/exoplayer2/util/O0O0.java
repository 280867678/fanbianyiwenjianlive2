package com.google.android.exoplayer2.util;

import android.app.Activity;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.fragment.app.FragmentActivity;
import com.cxw.comment.ext.lifecycle.KtxAppLifeObserver;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;

/* loaded from: classes3.dex */
public final class O0O0 {
    public static final O0O0 OooO00o = new O0O0();

    /* loaded from: classes3.dex */
    public static final class OooO00o extends RewardedAdLoadCallback {
        public final /* synthetic */ AbstractC2015wv OooO00o;
        public final /* synthetic */ AbstractC1618lv OooO0O0;
        public final /* synthetic */ AbstractC1618lv OooO0OO;
        public final /* synthetic */ FragmentActivity OooO0Oo;

        /* renamed from: com.google.android.exoplayer2.util.O0O0$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C3004OooO00o extends FullScreenContentCallback {
            public C3004OooO00o() {
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdDismissedFullScreenContent() {
                OooO00o.this.OooO0O0.invoke();
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdFailedToShowFullScreenContent(AdError adError) {
                C1907tw.OooO0o0(adError, "adError");
                OooO00o.this.OooO00o.invoke(adError);
            }

            @Override // com.google.android.gms.ads.FullScreenContentCallback
            public void onAdShowedFullScreenContent() {
                OooO00o.this.OooO0OO.invoke();
            }
        }

        /* loaded from: classes3.dex */
        public static final class OooO0O0 implements OnUserEarnedRewardListener {
            public static final OooO0O0 OooO00o = new OooO0O0();

            @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
            public final void onUserEarnedReward(RewardItem rewardItem) {
            }
        }

        public OooO00o(AbstractC2015wv wvVar, AbstractC1618lv lvVar, AbstractC1618lv lvVar2, FragmentActivity fragmentActivity) {
            this.OooO00o = wvVar;
            this.OooO0O0 = lvVar;
            this.OooO0OO = lvVar2;
            this.OooO0Oo = fragmentActivity;
        }

        /* renamed from: OooO00o */
        public void onAdLoaded(RewardedAd rewardedAd) {
            C1907tw.OooO0o0(rewardedAd, "rewardedAd");
            rewardedAd.setFullScreenContentCallback(new C3004OooO00o());
            if (KtxAppLifeObserver.OooO0o0.OooO00o().getValue().booleanValue()) {
                Activity OooO0OO = C1378f.OooO0O0.OooO0OO();
                if (C1907tw.OooO00o(OooO0OO != null ? OooO0OO.getPackageName() : null, this.OooO0Oo.getPackageName())) {
                    rewardedAd.show(this.OooO0Oo, OooO0O0.OooO00o);
                }
            }
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            C1907tw.OooO0o0(loadAdError, "adError");
            this.OooO00o.invoke(loadAdError);
        }
    }

    public final void OooO00o(FragmentActivity fragmentActivity, AbstractC1618lv<C2122zs> lvVar, AbstractC1618lv<C2122zs> lvVar2, AbstractC2015wv<? super AdError, C2122zs> wvVar) {
        C1907tw.OooO0o0(fragmentActivity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        C1907tw.OooO0o0(lvVar, "showAd");
        C1907tw.OooO0o0(lvVar2, "dismissed");
        C1907tw.OooO0o0(wvVar, "failed");
        RewardedAd.load(fragmentActivity, "ca-app-pub-6643150985989435/6528432446", new AdRequest.Builder().build(), new OooO00o(wvVar, lvVar2, lvVar, fragmentActivity));
    }
}
