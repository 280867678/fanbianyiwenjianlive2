package com.kwad.components.ad.interstitial.widget;

import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.kwad.components.ad.interstitial.b.c;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public final class a extends PagerAdapter {

    /* renamed from: a  reason: collision with root package name */
    private final List<AdTemplate> f1790a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final Dialog f1791b;
    private final KsAdVideoPlayConfig c;
    private final KsInterstitialAd.AdInteractionListener d;
    private final boolean e;
    private b f;
    private AbstractC0244a g;

    /* renamed from: com.kwad.components.ad.interstitial.widget.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface AbstractC0244a {
        void a();
    }

    /* loaded from: classes6.dex */
    public interface b {
        void a(e eVar, int i);
    }

    public a(AdTemplate adTemplate, Dialog dialog, KsAdVideoPlayConfig ksAdVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.f1791b = dialog;
        this.c = ksAdVideoPlayConfig;
        this.d = adInteractionListener;
        this.e = com.kwad.sdk.core.response.a.a.aL(com.kwad.sdk.core.response.a.d.i(adTemplate)) != 1 ? false : true;
    }

    public final void a(AbstractC0244a abstractC0244a) {
        this.g = abstractC0244a;
    }

    public final void a(b bVar) {
        this.f = bVar;
    }

    public final void a(List<AdTemplate> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f1790a.clear();
        this.f1790a.addAll(list);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        if (obj instanceof View) {
            viewGroup.removeView((View) obj);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.f1790a.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup viewGroup, int i) {
        e eVar = new e(viewGroup.getContext());
        viewGroup.addView(eVar);
        eVar.setAggregateAdView(i > 0);
        if (i == 0) {
            eVar.setAdConvertListener(new c.a() { // from class: com.kwad.components.ad.interstitial.widget.a.1
                @Override // com.kwad.components.ad.interstitial.b.c.a
                public final void a() {
                    if (a.this.g != null) {
                        a.this.g.a();
                    }
                }
            });
        }
        if (i > 0) {
            int i2 = 7;
            if (i == 1 && this.e) {
                i2 = 8;
            }
            eVar.setAggregateShowTriggerType(i2);
        }
        eVar.a(this.f1790a.get(i), this.f1791b, this.c, this.d);
        b bVar = this.f;
        if (bVar != null) {
            bVar.a(eVar, i);
        }
        return eVar;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
