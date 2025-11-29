package com.kwad.components.ad.splashscreen.b;

import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class d extends e {

    /* renamed from: b  reason: collision with root package name */
    private List<Integer> f2356b;
    private final com.kwad.components.core.video.g c = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.splashscreen.b.d.1
        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            d.this.a(j2);
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void c() {
            d.this.d();
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void d() {
            d.this.e();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        int ceil = (int) Math.ceil(((float) j) / 1000.0f);
        List<Integer> list = this.f2356b;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Integer> it = this.f2356b.iterator();
        while (it.hasNext()) {
            if (ceil >= it.next().intValue()) {
                com.kwad.sdk.core.report.a.b(this.f2358a.c, ceil, (JSONObject) null);
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.kwad.sdk.core.report.a.h(this.f2358a.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        com.kwad.sdk.core.report.a.i(this.f2358a.c);
    }

    @Override // com.kwad.components.ad.splashscreen.b.e, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f2356b = com.kwad.sdk.core.response.a.a.Z(com.kwad.sdk.core.response.a.d.i(this.f2358a.c));
        if (this.f2358a.e != null) {
            this.f2358a.e.a(this.c);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        if (this.f2358a.e != null) {
            this.f2358a.e.b(this.c);
        }
    }
}
