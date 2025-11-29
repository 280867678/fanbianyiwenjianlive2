package com.kwad.components.ad.reward.i;

import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class w {

    /* renamed from: a */
    private AdTemplate f2020a;

    /* renamed from: b */
    private com.kwad.components.core.c.a.b f2021b;

    private w() {
    }

    public static w a(AdTemplate adTemplate) {
        w wVar = new w();
        wVar.b(adTemplate);
        return wVar;
    }

    public static w a(AdTemplate adTemplate, com.kwad.components.core.c.a.b bVar) {
        w wVar = new w();
        wVar.b(adTemplate);
        wVar.a(bVar);
        return wVar;
    }

    private void a(com.kwad.components.core.c.a.b bVar) {
        this.f2021b = bVar;
    }

    private void b(AdTemplate adTemplate) {
        this.f2020a = adTemplate;
    }

    public final AdTemplate a() {
        return this.f2020a;
    }

    public final com.kwad.components.core.c.a.b b() {
        return this.f2021b;
    }
}
