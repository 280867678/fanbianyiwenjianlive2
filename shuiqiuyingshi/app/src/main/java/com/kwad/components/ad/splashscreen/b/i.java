package com.kwad.components.ad.splashscreen.b;

import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.ad.splashscreen.widget.KsRotateView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.utils.az;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class i extends h implements com.kwad.components.ad.splashscreen.g, com.kwad.sdk.core.f.a {

    /* renamed from: b  reason: collision with root package name */
    private View f2367b;
    private KsRotateView c;
    private TextView d;
    private TextView e;
    private com.kwad.sdk.core.f.c f;
    private com.kwad.components.ad.splashscreen.e g;
    private Runnable h = new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.i.3
        @Override // java.lang.Runnable
        public final void run() {
            i.this.f.a();
        }
    };

    @Override // com.kwad.components.ad.splashscreen.b.h, com.kwad.components.ad.splashscreen.b.e, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (this.f2358a != null) {
            this.f2358a.a(this);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.b.h
    protected final void a(String str) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // com.kwad.sdk.core.f.a
    public final void b(final String str) {
        Runnable runnable;
        long j;
        boolean e = this.f2358a.h.e();
        boolean a2 = com.kwad.components.core.c.kwai.b.a();
        if (!e || a2) {
            runnable = this.h;
            j = 1800;
        } else {
            this.c.g();
            if (this.f2358a != null) {
                this.f2358a.a(u(), 161, 2, new h.a() { // from class: com.kwad.components.ad.splashscreen.b.i.2
                    @Override // com.kwad.components.ad.splashscreen.h.a
                    public final void a(com.kwad.sdk.core.report.f fVar) {
                        fVar.b(str);
                    }
                });
            }
            m();
            runnable = this.h;
            j = 2000;
        }
        az.a(runnable, null, j);
    }

    @Override // com.kwad.components.ad.splashscreen.b.h
    protected final void d() {
        this.f2367b = ((ViewStub) b(R.id.ksad_rotate_layout)).inflate();
        this.d = (TextView) b(R.id.ksad_rotate_text);
        this.e = (TextView) b(R.id.ksad_rotate_action);
        this.c = (KsRotateView) b(R.id.ksad_rotate_view);
    }

    @Override // com.kwad.components.ad.splashscreen.g
    public final void e() {
        com.kwad.sdk.core.f.c cVar = this.f;
        if (cVar != null) {
            cVar.b(u());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.b.h
    protected final void g() {
        AdInfo i = com.kwad.sdk.core.response.a.d.i(this.f2358a.c);
        u();
        com.kwad.components.ad.splashscreen.e a2 = com.kwad.components.ad.splashscreen.e.a(this.f2358a.c, i, this.f2358a.f, 1);
        this.g = a2;
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(a2.b());
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setText(this.g.a());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.b.h
    protected final void h() {
        if (this.f2367b == null || this.f2358a == null) {
            return;
        }
        this.f2367b.setVisibility(0);
        com.kwad.sdk.core.report.a.c(this.f2358a.c, 184, (JSONObject) null);
    }

    @Override // com.kwad.components.ad.splashscreen.b.h
    protected final void i() {
        com.kwad.components.ad.splashscreen.local.b.c(u());
    }

    @Override // com.kwad.components.ad.splashscreen.b.h
    protected final void j() {
        AdMatrixInfo.RotateInfo v = com.kwad.sdk.core.response.a.b.v(this.f2358a.c);
        com.kwad.sdk.core.f.c cVar = this.f;
        if (cVar != null) {
            cVar.a(v);
            return;
        }
        com.kwad.sdk.core.f.c cVar2 = new com.kwad.sdk.core.f.c(v);
        this.f = cVar2;
        cVar2.a(this);
    }

    @Override // com.kwad.components.ad.splashscreen.b.h
    protected final void k() {
        this.f.a(u());
    }

    @Override // com.kwad.components.ad.splashscreen.b.h, com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        com.kwad.sdk.core.d.b.a("SplashRotatePresenter", "onUnbind");
        com.kwad.sdk.core.f.c cVar = this.f;
        if (cVar != null) {
            cVar.b(u());
        }
        if (this.f2358a != null) {
            this.f2358a.b(this);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.b.h
    protected final void l() {
        this.c.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.i.1
            @Override // java.lang.Runnable
            public final void run() {
                i.this.c.c();
            }
        });
    }

    @Override // com.kwad.sdk.core.f.a
    public final void n() {
        com.kwad.sdk.core.report.a.k(this.f2358a.c);
    }
}
