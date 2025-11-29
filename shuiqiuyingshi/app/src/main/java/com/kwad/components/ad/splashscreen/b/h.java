package com.kwad.components.ad.splashscreen.b;

import android.content.Context;
import android.os.Vibrator;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.utils.az;

/* loaded from: classes6.dex */
public abstract class h extends e {

    /* renamed from: b  reason: collision with root package name */
    private static long f2365b = 400;
    private Vibrator c;
    private com.kwad.components.ad.splashscreen.d.a d;

    private void e() {
        if (this.f2358a != null) {
            com.kwad.components.ad.splashscreen.d.a aVar = this.d;
            if (aVar == null) {
                this.d = new com.kwad.components.ad.splashscreen.d.a(u(), this.f2358a.c) { // from class: com.kwad.components.ad.splashscreen.b.h.1
                    @Override // com.kwad.components.ad.splashscreen.d.a
                    public final void a(String str) {
                        h.this.a(str);
                    }
                };
            } else {
                aVar.a(this.f2358a.c);
            }
            com.kwad.components.core.c.a.b bVar = this.f2358a.f;
            if (bVar == null) {
                return;
            }
            bVar.a(this.d);
        }
    }

    @Override // com.kwad.components.ad.splashscreen.b.e, com.kwad.sdk.mvp.Presenter
    public void a() {
        super.a();
        if (this.f2358a == null) {
            return;
        }
        AdInfo i = com.kwad.sdk.core.response.a.d.i(this.f2358a.c);
        j();
        g();
        if (com.kwad.sdk.core.response.a.a.I(i)) {
            e();
        }
        h();
        k();
        l();
        i();
    }

    protected abstract void a(String str);

    protected abstract void d();

    protected abstract void g();

    protected abstract void h();

    protected abstract void i();

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        d();
    }

    protected abstract void j();

    protected abstract void k();

    @Override // com.kwad.sdk.mvp.Presenter
    public void k_() {
        super.k_();
        az.b(u(), this.c);
    }

    protected abstract void l();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void m() {
        Context u = u();
        if (u != null) {
            this.c = (Vibrator) u.getSystemService("vibrator");
        }
        az.a(u(), this.c);
    }
}
