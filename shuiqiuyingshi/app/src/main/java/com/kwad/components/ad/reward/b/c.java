package com.kwad.components.ad.reward.b;

import com.kwad.sdk.api.KsInnerAd;

/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private Object f1879a;

    public c(Object obj) {
        this.f1879a = obj;
    }

    public final void a() {
        this.f1879a = null;
    }

    public void a(b bVar) {
        if (this.f1879a == null || bVar == null || bVar.a() == null) {
            return;
        }
        try {
            ((KsInnerAd.KsInnerAdInteractionListener) this.f1879a).onAdClicked((KsInnerAd) bVar.a());
        } catch (Exception unused) {
        }
    }

    public void b(b bVar) {
        if (this.f1879a == null || bVar == null || bVar.a() == null) {
            return;
        }
        try {
            ((KsInnerAd.KsInnerAdInteractionListener) this.f1879a).onAdShow((KsInnerAd) bVar.a());
        } catch (Exception unused) {
        }
    }
}
