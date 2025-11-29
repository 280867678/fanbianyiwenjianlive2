package com.kwad.components.ad.reward;

import com.kwad.components.core.playable.PlayableSource;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class n extends com.kwad.components.ad.h.b {
    public n(JSONObject jSONObject, String str) {
        super(jSONObject, null);
    }

    @Override // com.kwad.components.ad.h.b
    public final void a(com.kwad.components.core.webview.a aVar) {
        super.a(aVar);
        aVar.a(new com.kwad.components.ad.reward.d.b(this.f1664a.getContext(), this.f1665b, PlayableSource.ENDCARD_CLICK));
    }
}
