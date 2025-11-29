package com.kwad.components.ad.draw.a.a;

import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    private AdTemplate f1391a;

    /* renamed from: b */
    private AbstractC0228a f1392b;
    private b c;
    private boolean d = false;

    /* renamed from: com.kwad.components.ad.draw.a.a.a$a */
    /* loaded from: classes6.dex */
    public interface AbstractC0228a {
        void a();
    }

    /* loaded from: classes6.dex */
    public interface b {
        boolean a();
    }

    public a(AdTemplate adTemplate) {
        this.f1391a = adTemplate;
    }

    public final void a() {
        AbstractC0228a abstractC0228a;
        if (this.d) {
            return;
        }
        this.d = true;
        if (d.i(this.f1391a).status == 1 || d.i(this.f1391a).status == 2 || d.i(this.f1391a).status == 3) {
            return;
        }
        b bVar = this.c;
        if ((bVar != null && bVar.a()) || (abstractC0228a = this.f1392b) == null) {
            return;
        }
        abstractC0228a.a();
    }

    public final void a(AbstractC0228a abstractC0228a) {
        this.f1392b = abstractC0228a;
    }

    public final void a(b bVar) {
        this.c = bVar;
    }
}
