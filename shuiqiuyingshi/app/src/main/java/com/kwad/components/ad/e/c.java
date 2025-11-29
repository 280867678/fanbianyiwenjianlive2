package com.kwad.components.ad.e;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.c.a.b;
import com.kwad.components.core.widget.a;
import com.kwad.components.core.widget.c;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.api.KsImage;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.api.core.AbstractKsNativeAd;
import com.kwad.sdk.api.loader.Wrapper;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.report.f;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c extends AbstractKsNativeAd implements DialogInterface.OnDismissListener, DialogInterface.OnShowListener {

    /* renamed from: a */
    private AdTemplate f1490a;

    /* renamed from: b */
    private AdInfo f1491b;
    private com.kwad.components.core.c.a.b c;
    private KsNativeAd.AdInteractionListener d;
    private d e;
    private KsNativeAd.VideoPlayListener f;
    private KsNativeAd.VideoPlayListener g = new KsNativeAd.VideoPlayListener() { // from class: com.kwad.components.ad.e.c.7
        {
            c.this = this;
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayComplete() {
            if (c.this.f != null) {
                c.this.f.onVideoPlayComplete();
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayError(int i, int i2) {
            if (c.this.f != null) {
                c.this.f.onVideoPlayError(i, i2);
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayPause() {
            if (c.this.f != null) {
                try {
                    c.this.f.onVideoPlayPause();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.b.b(th);
                }
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayReady() {
            if (c.this.f != null) {
                try {
                    c.this.f.onVideoPlayReady();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.b.b(th);
                }
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayResume() {
            if (c.this.f != null) {
                try {
                    c.this.f.onVideoPlayResume();
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.b.b(th);
                }
            }
        }

        @Override // com.kwad.sdk.api.KsNativeAd.VideoPlayListener
        public final void onVideoPlayStart() {
            if (c.this.f != null) {
                c.this.f.onVideoPlayStart();
            }
        }
    };
    private a h = new a() { // from class: com.kwad.components.ad.e.c.8
        {
            c.this = this;
        }

        @Override // com.kwad.components.ad.e.c.a
        public final void a() {
            if (c.this.d != null) {
                c.this.d.onAdShow(c.this);
            }
        }

        @Override // com.kwad.components.ad.e.c.a
        public final void a(View view) {
            if (c.this.d != null) {
                c.this.d.onAdClicked(view, c.this);
            }
        }

        @Override // com.kwad.components.ad.e.c.a
        public final boolean a(DialogInterface.OnClickListener onClickListener) {
            if (c.this.d != null) {
                try {
                    return c.this.d.handleDownloadDialog(onClickListener);
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.b.b(th);
                    return false;
                }
            }
            return false;
        }

        @Override // com.kwad.components.ad.e.c.a
        public final void b() {
            if (c.this.d != null) {
                try {
                    c.this.d.onDownloadTipsDialogShow();
                } catch (Throwable unused) {
                }
            }
        }

        @Override // com.kwad.components.ad.e.c.a
        public final void c() {
            if (c.this.d != null) {
                try {
                    c.this.d.onDownloadTipsDialogDismiss();
                } catch (Throwable unused) {
                }
            }
        }
    };

    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void a(View view);

        boolean a(DialogInterface.OnClickListener onClickListener);

        void b();

        void c();
    }

    public c(AdTemplate adTemplate) {
        this.f1490a = adTemplate;
        AdInfo i = com.kwad.sdk.core.response.a.d.i(adTemplate);
        this.f1491b = i;
        if (com.kwad.sdk.core.response.a.a.I(i)) {
            com.kwad.components.core.c.a.b bVar = new com.kwad.components.core.c.a.b(this.f1490a);
            this.c = bVar;
            bVar.a((DialogInterface.OnShowListener) this);
            this.c.a((DialogInterface.OnDismissListener) this);
            this.c.a(new b.a() { // from class: com.kwad.components.ad.e.c.1
                {
                    c.this = this;
                }

                @Override // com.kwad.components.core.c.a.b.a
                public final boolean a(DialogInterface.OnClickListener onClickListener) {
                    return c.this.h.a(onClickListener);
                }
            });
        }
        KSImageLoader.preloadImage(com.kwad.sdk.core.response.a.a.e(this.f1491b), this.f1490a);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    /* renamed from: a */
    public com.kwad.components.core.internal.api.a getVideoCoverImage() {
        AdInfo.AdMaterialInfo.MaterialFeature Q = com.kwad.sdk.core.response.a.a.Q(this.f1491b);
        if (!TextUtils.isEmpty(Q.coverUrl)) {
            return new com.kwad.components.core.internal.api.a(Q.width, Q.height, Q.coverUrl);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
        r2 = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(Activity activity, final View view, final y.a aVar, int i, boolean z) {
        Context context;
        if (activity == null) {
            context = view.getContext();
        }
        com.kwad.components.core.c.a.a.a(new a.C0278a(Wrapper.wrapContextIfNeed(context)).a(this.f1490a).a(this.c).b(i).g(z).a(new a.b() { // from class: com.kwad.components.ad.e.c.4
            {
                c.this = this;
            }

            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                com.kwad.sdk.core.report.a.a(c.this.f1490a, new f().a(aVar), (JSONObject) null);
                c.this.h.a(view);
            }
        }));
    }

    private void a(final Activity activity, final ViewGroup viewGroup, final int i, View view, final boolean z) {
        final y.a aVar = new y.a();
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.ad.e.c.2
            private int[] d = new int[2];

            {
                c.this = this;
            }

            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    aVar.a(viewGroup.getWidth(), viewGroup.getHeight());
                    viewGroup.getLocationOnScreen(this.d);
                    aVar.a(Math.abs(motionEvent.getRawX() - this.d[0]), Math.abs(motionEvent.getRawY() - this.d[1]));
                } else if (action == 1) {
                    aVar.b(Math.abs(motionEvent.getRawX() - this.d[0]), Math.abs(motionEvent.getRawY() - this.d[1]));
                }
                return false;
            }
        });
        view.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.e.c.3
            {
                c.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                c.this.a(activity, view2, aVar, i, z);
            }
        });
    }

    private void a(Activity activity, ViewGroup viewGroup, List<View> list) {
        for (View view : list) {
            a(activity, viewGroup, 0, view, false);
        }
    }

    private void a(Activity activity, ViewGroup viewGroup, Map<View, Integer> map) {
        for (View view : map.keySet()) {
            a(activity, viewGroup, map.get(view).intValue(), view, true);
        }
    }

    private void a(ViewGroup viewGroup) {
        if (!com.kwad.sdk.core.config.d.Y() && com.kwad.sdk.core.config.d.X() >= 0.0f) {
            c(viewGroup);
            com.kwad.components.core.widget.a aVar = new com.kwad.components.core.widget.a(viewGroup.getContext(), viewGroup);
            viewGroup.addView(aVar);
            aVar.setViewCallback(new a.AbstractC0298a() { // from class: com.kwad.components.ad.e.c.5
                {
                    c.this = this;
                }

                @Override // com.kwad.components.core.widget.a.AbstractC0298a
                public final void a() {
                    if (!c.this.f1490a.mPvReported) {
                        c.this.h.a();
                    }
                    com.kwad.components.core.l.c.a().a(c.this.f1490a, null, null);
                }
            });
            aVar.c();
            return;
        }
        com.kwad.components.core.widget.c b2 = b(viewGroup);
        if (b2 == null) {
            b2 = new com.kwad.components.core.widget.c(viewGroup.getContext(), viewGroup);
            viewGroup.addView(b2);
        }
        b2.setViewCallback(new c.a() { // from class: com.kwad.components.ad.e.c.6
            {
                c.this = this;
            }

            @Override // com.kwad.components.core.widget.c.a
            public final void a() {
                if (!c.this.f1490a.mPvReported) {
                    c.this.h.a();
                }
                com.kwad.components.core.l.c.a().a(c.this.f1490a, null, null);
            }
        });
        b2.setNeedCheckingShow(true);
    }

    private static com.kwad.components.core.widget.c b(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof com.kwad.components.core.widget.c) {
                return (com.kwad.components.core.widget.c) childAt;
            }
        }
        return null;
    }

    private AdTemplate b() {
        return this.f1490a;
    }

    private static void c(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof com.kwad.components.core.widget.a) {
                viewGroup.removeView(childAt);
            }
        }
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getActionDescription() {
        return com.kwad.sdk.core.response.a.a.H(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getAdDescription() {
        return com.kwad.sdk.core.response.a.a.z(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getAdSource() {
        return com.kwad.sdk.core.response.a.a.G(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getAdSourceLogoUrl(int i) {
        AdInfo adInfo = this.f1491b;
        if (adInfo == null) {
            return null;
        }
        return i != 1 ? adInfo.adBaseInfo.adMarkIcon : adInfo.adBaseInfo.adGrayMarkIcon;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getAppDownloadCountDes() {
        return com.kwad.sdk.core.response.a.a.D(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getAppIconUrl() {
        return com.kwad.sdk.core.response.a.a.aE(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getAppName() {
        return com.kwad.sdk.core.response.a.a.A(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getAppPackageName() {
        return com.kwad.sdk.core.response.a.a.C(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final long getAppPackageSize() {
        return com.kwad.sdk.core.response.a.a.aq(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getAppPrivacyUrl() {
        return com.kwad.sdk.core.response.a.a.ao(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final float getAppScore() {
        return com.kwad.sdk.core.response.a.a.E(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getAppVersion() {
        return com.kwad.sdk.core.response.a.a.ap(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getCorporationName() {
        return com.kwad.sdk.core.response.a.a.al(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getECPM() {
        return com.kwad.sdk.core.response.a.a.M(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final List<KsImage> getImageList() {
        ArrayList arrayList = new ArrayList();
        AdInfo i = com.kwad.sdk.core.response.a.d.i(this.f1490a);
        int Y = com.kwad.sdk.core.response.a.a.Y(this.f1491b);
        if (Y == 2 || Y == 3) {
            for (AdInfo.AdMaterialInfo.MaterialFeature materialFeature : i.adMaterialInfo.materialFeatureList) {
                if (materialFeature.featureType == 2 && !TextUtils.isEmpty(materialFeature.materialUrl)) {
                    arrayList.add(new com.kwad.components.core.internal.api.a(materialFeature.width, materialFeature.height, materialFeature.materialUrl));
                }
            }
        }
        return arrayList;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getInteractionType() {
        return com.kwad.sdk.core.response.a.a.L(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getMaterialType() {
        return com.kwad.sdk.core.response.a.a.Y(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getPermissionInfo() {
        return com.kwad.sdk.core.response.a.a.am(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getPermissionInfoUrl() {
        return com.kwad.sdk.core.response.a.a.an(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getProductName() {
        return com.kwad.sdk.core.response.a.a.B(this.f1491b);
    }

    @Override // com.kwad.sdk.api.core.AbstractKsNativeAd
    public final Bitmap getSdkLogo() {
        Context context = KsAdSDKImpl.get().getContext();
        if (context == null) {
            return null;
        }
        return BitmapFactory.decodeResource(context.getResources(), R.drawable.ksad_sdk_logo);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getVideoDuration() {
        return com.kwad.sdk.core.response.a.a.c(this.f1491b);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getVideoHeight() {
        return com.kwad.sdk.core.response.a.a.Q(this.f1491b).videoHeight;
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final String getVideoUrl() {
        return com.kwad.sdk.core.response.a.a.b(this.f1491b);
    }

    @Override // com.kwad.sdk.api.core.AbstractKsNativeAd
    public final View getVideoView2(Context context, KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        if (TextUtils.isEmpty(getVideoUrl())) {
            com.kwad.sdk.core.d.b.d("KsNativeAdControl", "videoUrl is empty");
            return null;
        }
        if (this.e == null) {
            d dVar = new d(context);
            this.e = dVar;
            dVar.setInnerAdInteractionListener(this.h);
            this.e.setVideoPlayListener(this.g);
            this.e.a(this.f1490a, this.c, ksAdVideoPlayConfig);
        }
        return this.e;
    }

    @Override // com.kwad.sdk.api.core.AbstractKsNativeAd
    public final View getVideoView2(Context context, boolean z) {
        return getVideoView(context, new KsAdVideoPlayConfig.Builder().videoSoundEnable(z).build());
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final int getVideoWidth() {
        return com.kwad.sdk.core.response.a.a.Q(this.f1491b).videoWidth;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.h.c();
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        a aVar = this.h;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void registerViewForInteraction(Activity activity, ViewGroup viewGroup, List<View> list, KsNativeAd.AdInteractionListener adInteractionListener) {
        this.d = adInteractionListener;
        a(viewGroup);
        a(activity, viewGroup, list);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void registerViewForInteraction(Activity activity, ViewGroup viewGroup, Map<View, Integer> map, KsNativeAd.AdInteractionListener adInteractionListener) {
        this.d = adInteractionListener;
        a(viewGroup);
        a(activity, viewGroup, map);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void registerViewForInteraction(ViewGroup viewGroup, List<View> list, KsNativeAd.AdInteractionListener adInteractionListener) {
        registerViewForInteraction((Activity) null, viewGroup, list, adInteractionListener);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        com.kwad.sdk.core.report.a.a(this.f1490a, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void reportAdVideoPlayEnd() {
        com.kwad.sdk.core.report.a.i(b());
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void reportAdVideoPlayStart() {
        com.kwad.sdk.core.report.a.h(b());
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void setBidEcpm(int i) {
        this.f1490a.mBidEcpm = i;
        com.kwad.sdk.core.report.a.l(this.f1490a);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void setDownloadListener(KsAppDownloadListener ksAppDownloadListener) {
        com.kwad.components.core.c.a.b bVar = this.c;
        if (bVar == null || ksAppDownloadListener == null) {
            return;
        }
        bVar.a(ksAppDownloadListener);
    }

    @Override // com.kwad.sdk.api.KsNativeAd
    public final void setVideoPlayListener(KsNativeAd.VideoPlayListener videoPlayListener) {
        this.f = videoPlayListener;
    }
}
