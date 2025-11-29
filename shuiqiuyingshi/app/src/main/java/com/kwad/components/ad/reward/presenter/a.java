package com.kwad.components.ad.reward.presenter;

import android.app.Activity;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: classes6.dex */
public class a extends Presenter {

    /* renamed from: a */
    public com.kwad.components.ad.reward.l f2092a;

    @Override // com.kwad.sdk.mvp.Presenter
    public void a() {
        super.a();
        this.f2092a = (com.kwad.components.ad.reward.l) t();
    }

    public final void a(boolean z) {
        com.kwad.sdk.core.report.a.a(this.f2092a.g, z ? 1 : 153, this.f2092a.h.getTouchCoords(), this.f2092a.e);
        this.f2092a.f2032b.a();
    }

    public final void j() {
        Activity activity = this.f2092a.L;
        if (activity != null) {
            activity.finish();
        }
    }
}
