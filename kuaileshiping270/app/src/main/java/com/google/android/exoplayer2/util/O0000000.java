package com.google.android.exoplayer2.util;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.widget.ActivityChooserModel;
import androidx.fragment.app.FragmentActivity;
import com.cxw.comment.ext.lifecycle.KtxAppLifeObserver;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class O0000000 {
    public static final O0000000 OooO0O0 = new O0000000();
    public static final List<AppOpenAd> OooO00o = new ArrayList();

    /* loaded from: classes3.dex */
    public static final class OooO00o extends AppOpenAd.AppOpenAdLoadCallback {
        /* renamed from: OooO00o */
        public void onAdLoaded(AppOpenAd appOpenAd) {
            C1907tw.OooO0o0(appOpenAd, "appOpenAd");
            O0000000 o0000000 = O0000000.OooO0O0;
            O0000000.OooO00o.add(appOpenAd);
        }

        @Override // com.google.android.gms.ads.AdLoadCallback
        public void onAdFailedToLoad(LoadAdError loadAdError) {
            C1907tw.OooO0o0(loadAdError, "adError");
        }
    }

    /* loaded from: classes3.dex */
    public static final class OooO0O0 extends FullScreenContentCallback {
        public final /* synthetic */ AbstractC1618lv OooO00o;
        public final /* synthetic */ AbstractC1618lv OooO0O0;

        public OooO0O0(AbstractC1618lv lvVar, AbstractC1618lv lvVar2) {
            this.OooO00o = lvVar;
            this.OooO0O0 = lvVar2;
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdDismissedFullScreenContent() {
            this.OooO00o.invoke();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdFailedToShowFullScreenContent(AdError adError) {
            C1907tw.OooO0o0(adError, "adError");
            this.OooO0O0.invoke();
        }

        @Override // com.google.android.gms.ads.FullScreenContentCallback
        public void onAdShowedFullScreenContent() {
        }
    }

    public final void OooO0O0(Context context) {
        C1907tw.OooO0o0(context, "context");
        AppOpenAd.load(context, "ca-app-pub-6643150985989435/3822378050", new AdRequest.Builder().build(), 1, new OooO00o());
    }

    public final void OooO0OO(FragmentActivity fragmentActivity, AbstractC1618lv<C2122zs> lvVar, AbstractC1618lv<C2122zs> lvVar2) {
        C1907tw.OooO0o0(fragmentActivity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        C1907tw.OooO0o0(lvVar, "dismissed");
        C1907tw.OooO0o0(lvVar2, "failed");
        if (!OooO00o.isEmpty()) {
            OooO00o.get(0).setFullScreenContentCallback(new OooO0O0(lvVar, lvVar2));
            if (KtxAppLifeObserver.OooO0o0.OooO00o().getValue().booleanValue()) {
                Activity OooO0OO = C1378f.OooO0O0.OooO0OO();
                if (C1907tw.OooO00o(OooO0OO != null ? OooO0OO.getPackageName() : null, fragmentActivity.getPackageName())) {
                    OooO00o.get(0).show(fragmentActivity);
                    return;
                }
                return;
            }
            return;
        }
        lvVar2.invoke();
    }
}
