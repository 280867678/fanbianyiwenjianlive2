package com.kwad.components.ad.reward.f.kwai;

import android.widget.FrameLayout;
import com.kwad.components.core.webview.b.kwai.p;
import com.kwad.components.core.webview.b.kwai.q;
import com.kwad.components.core.webview.b.t;
import com.kwad.components.core.webview.jshandler.h;
import com.kwad.sdk.R;
import com.kwad.sdk.utils.av;

/* loaded from: classes6.dex */
public final class c extends a {

    /* renamed from: b */
    private d f1934b;
    private String c;
    private FrameLayout d;
    private t e;

    @Override // com.kwad.components.ad.reward.f.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.c = this.f1930a.d;
        this.f1934b = this.f1930a.f1932a;
    }

    @Override // com.kwad.components.ad.reward.f.kwai.a, com.kwad.components.ad.reward.f.c
    public final void a(p pVar) {
        super.a(pVar);
        d dVar = this.f1934b;
        if (dVar != null) {
            dVar.dismiss();
        }
        if (this.f1930a.h != null) {
            this.f1930a.h.a(true);
        }
    }

    @Override // com.kwad.components.ad.reward.f.kwai.a, com.kwad.components.ad.reward.f.c
    public final void a(t tVar) {
        this.e = tVar;
        long j = this.f1930a.f;
        if (this.e == null || j <= 0) {
            return;
        }
        q qVar = new q();
        qVar.f2818a = (int) (j / 1000);
        this.e.a(qVar);
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void a(h.a aVar) {
        float d = com.kwad.sdk.b.kwai.a.d(u());
        aVar.f2883a = (int) ((av.k(u()) / d) + 0.5f);
        aVar.f2884b = (int) ((av.l(u()) / d) + 0.5f);
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final String f() {
        return this.c;
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final FrameLayout g() {
        return this.d;
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void h() {
        if (this.f1930a.i != null) {
            this.f1930a.i.a();
        }
        d dVar = this.f1934b;
        if (dVar != null) {
            dVar.dismiss();
        }
    }

    @Override // com.kwad.components.ad.reward.f.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        this.d = (FrameLayout) b(R.id.ksad_tk_dialog_container);
    }

    @Override // com.kwad.components.ad.reward.f.kwai.a, com.kwad.components.ad.reward.f.c
    public final void l() {
        super.l();
        if (this.f1930a.h != null) {
            if (this.f1930a.g) {
                this.f1930a.h.a(true);
                return;
            }
            d dVar = this.f1934b;
            if (dVar != null) {
                dVar.dismiss();
            }
            this.f1930a.h.b();
        }
    }
}
