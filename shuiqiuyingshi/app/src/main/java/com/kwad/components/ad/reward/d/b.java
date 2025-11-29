package com.kwad.components.ad.reward.d;

import android.content.Context;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.jshandler.ae;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class b extends ae implements ae.a {

    /* renamed from: b  reason: collision with root package name */
    private PlayableSource f1890b;

    public b(Context context, AdTemplate adTemplate, PlayableSource playableSource) {
        super(context, adTemplate);
        this.f1890b = playableSource;
        a(this);
    }

    @Override // com.kwad.components.core.webview.jshandler.ae.a
    public final boolean j_() {
        com.kwad.components.ad.reward.b.a().a(this.f1890b, new a(this.f2853a));
        return false;
    }
}
