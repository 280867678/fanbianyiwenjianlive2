package com.kwad.components.ad.reward.f.kwai;

import com.kwad.components.core.webview.b.kwai.h;
import com.kwad.components.core.webview.b.kwai.p;
import com.kwad.components.core.webview.b.s;
import com.kwad.components.core.webview.b.t;
import com.kwad.sdk.components.g;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.e;

/* loaded from: classes6.dex */
public abstract class a extends Presenter implements com.kwad.components.ad.reward.f.c {

    /* renamed from: a  reason: collision with root package name */
    protected b f1930a;

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.ad.reward.f.b f1931b;

    @Override // com.kwad.sdk.mvp.Presenter
    public void a() {
        super.a();
        b bVar = (b) t();
        this.f1930a = bVar;
        this.f1931b.a(bVar.e, this.f1930a.c, this);
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void a(h hVar) {
    }

    @Override // com.kwad.components.ad.reward.f.c
    public void a(p pVar) {
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void a(s sVar) {
    }

    @Override // com.kwad.components.ad.reward.f.c
    public void a(t tVar) {
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void a(g gVar, com.kwad.sdk.core.webview.b bVar) {
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void i_() {
        super.i_();
        this.f1931b = new com.kwad.components.ad.reward.f.b(u());
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final e k() {
        return this.f1930a.f1933b;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f1931b.a();
    }

    @Override // com.kwad.components.ad.reward.f.c
    public void l() {
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final com.kwad.sdk.core.webview.a.kwai.a m() {
        return null;
    }

    @Override // com.kwad.components.ad.reward.f.c
    public final void n() {
        if (this.f1930a.f1932a != null) {
            this.f1930a.f1932a.dismiss();
        }
    }
}
