package com.kwad.components.core.page.kwai;

import android.app.Activity;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;

/* loaded from: classes6.dex */
public final class e extends c {

    /* renamed from: b  reason: collision with root package name */
    private com.kwad.components.core.page.a.a f2707b;
    private g c = new h() { // from class: com.kwad.components.core.page.kwai.e.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(int i, int i2) {
            Activity activity = e.this.f2705a.L;
            if (activity != null) {
                activity.finish();
            }
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void c() {
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void d() {
        }
    };

    @Override // com.kwad.components.core.page.kwai.c, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        com.kwad.components.core.page.a.a aVar = this.f2705a.f2706a;
        this.f2707b = aVar;
        aVar.a(this.c);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f2707b.b(this.c);
    }
}
