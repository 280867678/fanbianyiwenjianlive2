package com.kwad.components.ad.feed;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.components.ad.feed.a.l;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.widget.b;
import com.kwad.components.model.FeedType;
import com.kwad.sdk.KsAdSDKImpl;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.core.AbstractKsFeedAd;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.core.report.f;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class d extends AbstractKsFeedAd {

    /* renamed from: a  reason: collision with root package name */
    private KsFeedAd.AdInteractionListener f1573a;

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.core.widget.b f1574b;
    private com.kwad.components.core.widget.b c;
    private boolean d;
    private int e;
    private AdTemplate f;
    private AdInfo g;
    private KsAdVideoPlayConfig h = new KsAdVideoPlayConfig.Builder().build();

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f1579a;

        /* renamed from: b  reason: collision with root package name */
        int f1580b;

        public a(int i) {
            this.f1579a = i;
        }

        public final int a() {
            return this.f1580b;
        }

        public final boolean b() {
            int i = this.f1580b + 1;
            this.f1580b = i;
            return i == this.f1579a;
        }
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a();
    }

    public d(AdTemplate adTemplate, int i, boolean z) {
        this.f = adTemplate;
        adTemplate.mInitVoiceStatus = 1;
        this.g = com.kwad.sdk.core.response.a.d.i(adTemplate);
        this.d = z;
        this.e = i;
    }

    private com.kwad.components.core.widget.b a(Context context) {
        if (!this.d || !com.kwad.sdk.core.response.a.b.r(this.f)) {
            return c.a(context, FeedType.fromInt(this.f.type), com.kwad.sdk.core.response.a.a.Y(this.g));
        }
        l lVar = null;
        try {
            l lVar2 = new l(context);
            try {
                lVar2.setVideoPlayConfig(this.h);
                return lVar2;
            } catch (Throwable th) {
                th = th;
                lVar = lVar2;
                com.kwad.sdk.crash.a.a(th);
                return lVar;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.kwad.components.core.widget.b bVar, final boolean z) {
        if (bVar == null) {
            return;
        }
        bVar.setInnerAdInteractionListener(new b.AbstractC0299b() { // from class: com.kwad.components.ad.feed.d.2
            @Override // com.kwad.components.core.widget.b.AbstractC0299b
            public final void a() {
                if (d.this.f1573a != null) {
                    d.this.f1573a.onAdClicked();
                }
            }

            @Override // com.kwad.components.core.widget.b.AbstractC0299b
            public final void b() {
                if (d.this.f1573a != null) {
                    d.this.f1573a.onAdShow();
                }
                if (z) {
                    f fVar = new f();
                    u.a aVar = new u.a();
                    FeedType fromInt = FeedType.fromInt(d.this.f.type);
                    if (fromInt == FeedType.FEED_TYPE_TEXT_NEW) {
                        fromInt = FeedType.FEED_TYPE_TEXT_BELOW;
                    }
                    aVar.f3404a = String.valueOf(fromInt.getType());
                    fVar.a(aVar);
                    com.kwad.components.core.l.c.a().a(d.this.f, null, fVar);
                }
            }

            @Override // com.kwad.components.core.widget.b.AbstractC0299b
            public final void c() {
                if (d.this.f1573a != null) {
                    d.this.f1573a.onDislikeClicked();
                    try {
                        if (!(bVar.getParent() instanceof ViewGroup)) {
                            return;
                        }
                        ((ViewGroup) bVar.getParent()).removeView(bVar);
                    } catch (Exception e) {
                        com.kwad.sdk.core.d.b.a(e);
                    }
                }
            }

            @Override // com.kwad.components.core.widget.b.AbstractC0299b
            public final void d() {
                if (d.this.f1573a != null) {
                    try {
                        d.this.f1573a.onDownloadTipsDialogShow();
                    } catch (Throwable unused) {
                    }
                }
            }

            @Override // com.kwad.components.core.widget.b.AbstractC0299b
            public final void e() {
                if (d.this.f1573a != null) {
                    try {
                        d.this.f1573a.onDownloadTipsDialogDismiss();
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }

    private boolean a() {
        KsAdVideoPlayConfig ksAdVideoPlayConfig = this.h;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoSoundValue() != 0) {
                return kSAdVideoPlayConfigImpl.isVideoSoundEnable();
            }
        }
        return com.kwad.sdk.core.response.a.a.ay(this.g);
    }

    private void b() {
        if (this.f != null) {
            com.kwad.sdk.core.diskcache.a.a a2 = com.kwad.sdk.core.diskcache.a.a.a();
            a2.c("feed_ad_cache_" + this.f.posId);
        }
    }

    public final com.kwad.components.core.widget.b a(final b bVar) {
        Context context = KsAdSDKImpl.get().getContext();
        if (context == null) {
            bVar.a();
            return null;
        }
        com.kwad.components.core.widget.b a2 = a(context);
        this.c = a2;
        if (a2 != null) {
            this.c.setMargin(com.kwad.sdk.b.kwai.a.a(context, 16.0f));
            com.kwad.components.core.widget.b bVar2 = this.c;
            if (bVar2 instanceof l) {
                l lVar = (l) bVar2;
                int i = this.e;
                if (i > 0) {
                    lVar.setWidth(i);
                }
                lVar.a(this.f, new l.a() { // from class: com.kwad.components.ad.feed.d.1
                    @Override // com.kwad.components.ad.feed.a.l.a
                    public final void a() {
                        d dVar = d.this;
                        dVar.a(dVar.c, false);
                        b bVar3 = bVar;
                        if (bVar3 != null) {
                            bVar3.a();
                        }
                    }
                });
                return this.c;
            }
            bVar2.a((com.kwad.components.core.widget.b) this.f);
            com.kwad.components.core.widget.b bVar3 = this.c;
            if (bVar3 instanceof com.kwad.components.ad.feed.a.c) {
                ((com.kwad.components.ad.feed.a.c) bVar3).a(this.h);
            }
            a(this.c, true);
        }
        bVar.a();
        return this.c;
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final int getECPM() {
        return com.kwad.sdk.core.response.a.a.M(this.g);
    }

    @Override // com.kwad.sdk.api.core.AbstractKsFeedAd
    public final View getFeedView2(Context context) {
        com.kwad.components.core.widget.b bVar = this.f1574b;
        if (bVar == null) {
            b();
            com.kwad.components.core.widget.b bVar2 = this.c;
            if (bVar2 != null) {
                this.f1574b = bVar2;
                return bVar2;
            } else if (context == null) {
                return null;
            } else {
                this.f1574b = a(context);
            }
        } else if (bVar.getParent() instanceof ViewGroup) {
            ((ViewGroup) this.f1574b.getParent()).removeView(this.f1574b);
        }
        com.kwad.components.core.widget.b bVar3 = this.f1574b;
        if (bVar3 != null) {
            bVar3.a((com.kwad.components.core.widget.b) this.f);
            com.kwad.components.core.widget.b bVar4 = this.f1574b;
            if (bVar4 instanceof com.kwad.components.ad.feed.a.c) {
                ((com.kwad.components.ad.feed.a.c) bVar4).a(this.h);
            }
            com.kwad.components.core.widget.b bVar5 = this.f1574b;
            a(bVar5, !(bVar5 instanceof l));
        }
        return this.f1574b;
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final int getInteractionType() {
        return com.kwad.sdk.core.response.a.a.L(this.g);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final int getMaterialType() {
        return com.kwad.sdk.core.response.a.a.Y(this.g);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        try {
            com.kwad.sdk.core.report.a.a(this.f, i, adExposureFailedReason);
        } catch (Exception e) {
            com.kwad.sdk.core.d.b.a(e);
        }
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void setAdInteractionListener(KsFeedAd.AdInteractionListener adInteractionListener) {
        this.f1573a = adInteractionListener;
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void setBidEcpm(int i) {
        this.f.mBidEcpm = i;
        com.kwad.sdk.core.report.a.l(this.f);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void setVideoPlayConfig(KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        AdTemplate adTemplate;
        int i;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoSoundValue() != 0) {
                this.h.setVideoSoundEnable(kSAdVideoPlayConfigImpl.isVideoSoundEnable());
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() != 0) {
                this.h.setVideoAutoPlayType(kSAdVideoPlayConfigImpl.getVideoAutoPlayType());
            }
            if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() != 0) {
                this.h.setDataFlowAutoStart(kSAdVideoPlayConfigImpl.isDataFlowAutoStart());
            }
            com.kwad.components.core.widget.b bVar = this.c;
            if (bVar instanceof l) {
                ((l) bVar).setVideoPlayConfig(this.h);
            }
        }
        if (a()) {
            adTemplate = this.f;
            i = 2;
        } else {
            adTemplate = this.f;
            i = 1;
        }
        adTemplate.mInitVoiceStatus = i;
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void setVideoSoundEnable(boolean z) {
        AdTemplate adTemplate;
        int i;
        this.h.setVideoSoundEnable(z);
        if (this.h.isVideoSoundEnable()) {
            adTemplate = this.f;
            i = 2;
        } else {
            adTemplate = this.f;
            i = 1;
        }
        adTemplate.mInitVoiceStatus = i;
    }
}
