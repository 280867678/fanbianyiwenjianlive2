package com.kwad.sdk.core.report;

import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public class g extends com.kwad.sdk.core.response.kwai.a {

    /* renamed from: a  reason: collision with root package name */
    public long f3384a;

    /* renamed from: b  reason: collision with root package name */
    public long f3385b;
    public int c;
    public int d;
    public String e = "union";

    public static g a(AdTemplate adTemplate) {
        g gVar = new g();
        gVar.f3385b = com.kwad.sdk.core.response.a.d.t(adTemplate);
        gVar.f3384a = com.kwad.sdk.core.response.a.d.f(adTemplate);
        int y = com.kwad.sdk.core.response.a.d.y(adTemplate);
        gVar.c = y;
        gVar.d = y > 0 ? 1 : 0;
        return gVar;
    }

    public final String a() {
        return toJson().toString();
    }
}
