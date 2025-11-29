package com.kwad.components.core.l;

import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.response.model.AdTemplate;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static volatile c f2604a;

    private c() {
    }

    public static c a() {
        if (f2604a == null) {
            synchronized (c.class) {
                if (f2604a == null) {
                    f2604a = new c();
                }
            }
        }
        return f2604a;
    }

    public final void a(final AdTemplate adTemplate, JSONObject jSONObject, com.kwad.sdk.core.report.f fVar) {
        if (((DevelopMangerComponents) com.kwad.sdk.components.c.a(DevelopMangerComponents.class)) != null) {
            com.kwad.sdk.core.d.b.a("AdEventHelper", "processAdImpress notImpression: false");
        }
        com.kwad.sdk.core.report.a.a(adTemplate, (JSONObject) null, fVar);
        com.kwad.sdk.utils.g.a(new Runnable() { // from class: com.kwad.components.core.l.c.1
            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.components.core.a.a a2 = com.kwad.components.core.a.a.a();
                if (a2 != null) {
                    a2.a(com.kwad.sdk.core.response.a.d.t(adTemplate));
                }
            }
        });
    }
}
