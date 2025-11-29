package com.kwad.components.ad.draw.a.kwai;

import android.view.View;
import com.kwad.components.core.l.c;
import com.kwad.components.core.video.g;
import com.kwad.components.core.video.h;
import com.kwad.sdk.core.d.b;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBasePvFrameLayout;
import com.kwad.sdk.utils.k;
import com.kwad.sdk.widget.j;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a extends com.kwad.components.ad.draw.kwai.a {

    /* renamed from: b */
    private AdTemplate f1419b;
    private AdInfo c;
    private List<Integer> d;
    private boolean e = false;
    private volatile boolean f = false;
    private j g = new j() { // from class: com.kwad.components.ad.draw.a.kwai.a.1
        {
            a.this = this;
        }

        @Override // com.kwad.sdk.widget.j
        public final void a() {
            k.c(a.this.f1419b);
        }
    };
    private g h = new h() { // from class: com.kwad.components.ad.draw.a.kwai.a.2
        {
            a.this = this;
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a() {
            super.a();
            if (a.this.f1439a.f1440a != null) {
                try {
                    a.this.f1439a.f1440a.onVideoPlayPause();
                } catch (Throwable th) {
                    b.b(th);
                }
            }
            a.this.e = true;
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(int i, int i2) {
            super.a(i, i2);
            if (a.this.f1439a.f1440a != null) {
                try {
                    a.this.f1439a.f1440a.onVideoPlayError();
                } catch (Throwable th) {
                    b.b(th);
                }
            }
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void a(long j, long j2) {
            a.this.a(j2);
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void b() {
            super.b();
            if (!a.this.e) {
                if (a.this.f) {
                    return;
                }
                a.this.f = true;
                com.kwad.components.core.i.a.a().a(a.this.f1419b, System.currentTimeMillis(), 1);
                return;
            }
            a.this.e = false;
            if (a.this.f1439a.f1440a == null) {
                return;
            }
            try {
                a.this.f1439a.f1440a.onVideoPlayResume();
            } catch (Throwable th) {
                b.b(th);
            }
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void c() {
            a.this.f = false;
            if (!a.this.f1419b.mPvReported && a.this.f1439a.f1440a != null) {
                a.this.f1439a.f1440a.onAdShow();
            }
            if (a.this.f1439a.f1440a != null) {
                try {
                    a.this.f1439a.f1440a.onVideoPlayStart();
                } catch (Throwable th) {
                    b.b(th);
                }
                a.this.e = false;
            }
            c.a().a(a.this.f1419b, null, null);
            com.kwad.sdk.core.report.a.h(a.this.f1419b);
        }

        @Override // com.kwad.components.core.video.h, com.kwad.components.core.video.g
        public final void d() {
            com.kwad.sdk.core.report.a.i(a.this.f1419b);
            if (a.this.f1439a.f1440a != null) {
                try {
                    a.this.f1439a.f1440a.onVideoPlayEnd();
                } catch (Throwable th) {
                    b.b(th);
                }
            }
        }
    };

    public void a(long j) {
        int ceil = (int) Math.ceil(((float) j) / 1000.0f);
        List<Integer> list = this.d;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Integer num : this.d) {
            if (ceil >= num.intValue()) {
                com.kwad.sdk.core.report.a.b(this.f1419b, ceil, (JSONObject) null);
                this.d.remove(num);
                return;
            }
        }
    }

    private void a(j jVar) {
        View q = q();
        if (q instanceof AdBasePvFrameLayout) {
            ((AdBasePvFrameLayout) q).setVisibleListener(jVar);
        }
    }

    @Override // com.kwad.components.ad.draw.kwai.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        AdTemplate adTemplate = this.f1439a.c;
        this.f1419b = adTemplate;
        AdInfo i = d.i(adTemplate);
        this.c = i;
        this.d = com.kwad.sdk.core.response.a.a.Z(i);
        this.f1439a.e.a(this.h);
        a(this.g);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void k_() {
        super.k_();
        this.f1439a.e.b(this.h);
        a((j) null);
    }
}
