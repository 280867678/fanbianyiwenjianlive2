package com.kwad.components.ad.e.a;

import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c extends com.kwad.components.ad.e.kwai.a {
    private List<Integer> c;
    private volatile boolean d = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        int ceil = (int) Math.ceil(((float) j) / 1000.0f);
        List<Integer> list = this.c;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Integer num : this.c) {
            if (ceil >= num.intValue()) {
                com.kwad.sdk.core.report.a.b(this.f1506a.d, ceil, (JSONObject) null);
                this.c.remove(num);
                return;
            }
        }
    }

    @Override // com.kwad.components.ad.e.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.c = com.kwad.sdk.core.response.a.a.Z(com.kwad.sdk.core.response.a.d.i(this.f1506a.d));
        this.f1507b = new com.kwad.components.core.video.h() { // from class: com.kwad.components.ad.e.a.c.1
            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void a(long j, long j2) {
                c.this.a(j2);
            }

            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void b() {
                if (!c.this.d) {
                    c.this.d = true;
                    com.kwad.components.core.i.a.a().a(c.this.f1506a.d, System.currentTimeMillis(), 1);
                }
            }

            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void c() {
                c.this.d = false;
                if (!c.this.f1506a.d.mPvReported) {
                    c.this.f1506a.f1508a.a();
                }
                com.kwad.components.core.l.c.a().a(c.this.f1506a.d, null, null);
                com.kwad.sdk.core.report.a.h(c.this.f1506a.d);
            }

            @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
            public final void d() {
                com.kwad.sdk.core.report.a.i(c.this.f1506a.d);
            }
        };
        this.f1506a.f.a(this.f1507b);
    }
}
