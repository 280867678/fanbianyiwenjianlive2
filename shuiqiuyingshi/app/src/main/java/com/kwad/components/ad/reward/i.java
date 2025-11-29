package com.kwad.components.ad.reward;

import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.kwad.components.core.webview.jshandler.c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class i extends com.kwad.components.ad.h.b {
    private List<AdTemplate> e;
    private boolean f = false;
    private List<com.kwad.components.core.c.a.b> g = new ArrayList();
    private c.b h;

    public i(List<AdTemplate> list, JSONObject jSONObject, c.b bVar) {
        super(jSONObject, null);
        this.e = list;
        this.h = bVar;
        if (list == null || list.size() <= 0) {
            return;
        }
        for (AdTemplate adTemplate : this.e) {
            this.g.add(new com.kwad.components.core.c.a.b(adTemplate));
        }
    }

    @Override // com.kwad.components.ad.h.b
    public final String a(AdTemplate adTemplate) {
        List<AdTemplate> list = this.e;
        return (list == null || list.size() < 2) ? super.a(adTemplate) : com.kwad.sdk.core.response.a.b.d(this.e.get(1));
    }

    @Override // com.kwad.components.ad.h.b
    public final void a() {
        super.a();
        this.f1664a.setOnTouchListener(new View.OnTouchListener() { // from class: com.kwad.components.ad.reward.i.1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return motionEvent.getAction() == 2;
            }
        });
    }

    @Override // com.kwad.components.ad.h.b
    public final void a(FrameLayout frameLayout, AdBaseFrameLayout adBaseFrameLayout, AdTemplate adTemplate, com.kwad.components.core.c.a.b bVar, int i) {
        super.a(frameLayout, adBaseFrameLayout, this.e, this.g, i);
    }

    @Override // com.kwad.components.ad.h.b
    public final void a(com.kwad.components.core.webview.a aVar) {
        super.a(aVar);
        List<AdTemplate> list = this.e;
        com.kwad.components.core.webview.jshandler.c cVar = new com.kwad.components.core.webview.jshandler.c(new ArrayList(list.subList(1, list.size() - 1)));
        cVar.a(this.h);
        aVar.a(cVar);
    }

    @Override // com.kwad.components.ad.h.b
    public final void a(com.kwad.sdk.core.webview.b bVar) {
        bVar.a(this.e);
    }

    public final void a(boolean z) {
        this.f = z;
    }

    @Override // com.kwad.components.ad.h.b
    public final String b() {
        return "MiddlePlayEndCard";
    }

    @Override // com.kwad.components.ad.h.b
    public final boolean c() {
        return this.f ? this.d : super.c();
    }
}
