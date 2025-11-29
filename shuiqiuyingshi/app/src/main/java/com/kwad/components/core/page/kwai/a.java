package com.kwad.components.core.page.kwai;

import android.view.View;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.widget.d;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.mvp.Presenter;

/* loaded from: classes6.dex */
public final class a extends Presenter {

    /* renamed from: a  reason: collision with root package name */
    private int f2697a;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        final com.kwad.components.core.page.recycle.e eVar = (com.kwad.components.core.page.recycle.e) t();
        KsAdVideoPlayConfig build = new KsAdVideoPlayConfig.Builder().videoSoundEnable(true).build();
        com.kwad.components.core.widget.d dVar = (com.kwad.components.core.widget.d) q();
        dVar.a(eVar.c);
        dVar.a(build, eVar.f2724a);
        dVar.setVisibility(0);
        dVar.setOnEndBtnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.kwai.a.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (com.kwad.sdk.core.response.a.a.I(com.kwad.sdk.core.response.a.d.i(eVar.c))) {
                    if (eVar.f2724a == null) {
                        return;
                    }
                    eVar.f2724a.a(new a.C0278a(a.this.s()).a(false).b(false).a(eVar.c).d(false));
                } else if (eVar.f2725b == null || eVar.f2725b.getAdapter() == null || eVar.f2725b.getAdapter().getItemCount() <= 1) {
                } else {
                    eVar.f2725b.scrollToPosition(1);
                }
            }
        });
        dVar.setWindowFullScreenListener(new d.a() { // from class: com.kwad.components.core.page.kwai.a.2
            @Override // com.kwad.components.core.widget.d.a
            public final void a() {
                a.this.f2697a = eVar.f2725b.computeVerticalScrollOffset();
            }

            @Override // com.kwad.components.core.widget.d.a
            public final void b() {
                eVar.f2725b.scrollToPosition(a.this.f2697a);
            }
        });
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
    }
}
