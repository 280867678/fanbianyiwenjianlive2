package com.kwad.components.core.c.kwai;

import android.content.res.Configuration;
import com.kwad.components.core.c.kwai.b;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: classes6.dex */
public final class a extends KSFrameLayout {

    /* renamed from: a  reason: collision with root package name */
    private final b f2537a;

    /* renamed from: b  reason: collision with root package name */
    private final b.C0280b f2538b;
    private final AdTemplate c;
    private final AdBaseFrameLayout d = (AdBaseFrameLayout) findViewById(R.id.ksad_root_container);
    private d e;
    private Presenter f;
    private AbstractC0279a g;

    /* renamed from: com.kwad.components.core.c.kwai.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface AbstractC0279a {
        void a();
    }

    public a(b bVar, b.C0280b c0280b) {
        super(c0280b.f2544a);
        this.f2537a = bVar;
        this.f2538b = c0280b;
        this.c = c0280b.f2545b;
        inflate(c0280b.f2544a, R.layout.ksad_download_dialog_layout, this);
    }

    private d c() {
        d dVar = new d();
        dVar.f2547a = this.f2537a;
        dVar.f2548b = this.f2538b;
        dVar.c = this.c;
        dVar.d = this.d;
        if (com.kwad.sdk.core.response.a.a.I(com.kwad.sdk.core.response.a.d.i(this.c))) {
            dVar.e = new com.kwad.components.core.c.a.b(this.c);
        }
        return dVar;
    }

    private static Presenter d() {
        Presenter presenter = new Presenter();
        presenter.a((Presenter) new e());
        return presenter;
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void a_() {
        super.a_();
        d dVar = this.e;
        if (dVar != null) {
            dVar.a();
        }
        Presenter presenter = this.f;
        if (presenter != null) {
            presenter.p();
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void b_() {
        super.b_();
        this.e = c();
        Presenter d = d();
        this.f = d;
        d.c(this.d);
        this.f.a(this.e);
    }

    @Override // android.view.View
    protected final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        AbstractC0279a abstractC0279a = this.g;
        if (abstractC0279a != null) {
            abstractC0279a.a();
        }
    }

    public final void setChangeListener(AbstractC0279a abstractC0279a) {
        this.g = abstractC0279a;
    }
}
