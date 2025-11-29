package com.kwad.components.ad.reward.widget.tailframe;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.reward.l;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.c;
import com.kwad.sdk.widget.f;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class a implements c {

    /* renamed from: a  reason: collision with root package name */
    protected AdTemplate f2322a;

    /* renamed from: b  reason: collision with root package name */
    protected AdInfo f2323b;
    protected View c;
    protected ImageView d;
    protected KsLogoView e;
    private l f;
    private com.kwad.components.ad.widget.tailframe.appbar.a g;
    private TailFrameBarH5View h;
    private b i;
    private JSONObject j;
    private com.kwad.components.core.c.a.b k;
    private TextProgressBar l;
    private TextView m;
    private View n;
    private int o;

    public a(int i) {
        this.o = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002d, code lost:
        r1 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(View view, final boolean z) {
        int i = 2;
        boolean z2 = true;
        if (d.q(this.f2322a)) {
            int i2 = z ? 1 : 153;
            l lVar = this.f;
            Context context = this.c.getContext();
            if (view == this.n) {
                i = 1;
            }
            lVar.a(context, i2, i);
        } else if (!com.kwad.sdk.core.response.a.a.I(this.f2323b)) {
            a.C0278a a2 = new a.C0278a(view.getContext()).a(this.f2322a).a(this.k);
            if (view != this.l) {
            }
            com.kwad.components.core.c.a.a.a(a2.a(z2).a(i).a(new a.b() { // from class: com.kwad.components.ad.reward.widget.tailframe.a.2
                @Override // com.kwad.components.core.c.a.a.b
                public final void a() {
                    if (a.this.i != null) {
                        a.this.i.a(z);
                    }
                }
            }));
        } else {
            a.C0278a a22 = new a.C0278a(view.getContext()).a(this.f2322a).a(this.k);
            if (view != this.l) {
                z2 = false;
            }
            com.kwad.components.core.c.a.a.a(a22.a(z2).a(i).a(new a.b() { // from class: com.kwad.components.ad.reward.widget.tailframe.a.2
                @Override // com.kwad.components.core.c.a.a.b
                public final void a() {
                    if (a.this.i != null) {
                        a.this.i.a(z);
                    }
                }
            }));
        }
    }

    private void d() {
        this.k = new com.kwad.components.core.c.a.b(this.f2322a, this.j, new com.kwad.sdk.core.download.kwai.a() { // from class: com.kwad.components.ad.reward.widget.tailframe.a.1
            @Override // com.kwad.sdk.core.download.kwai.a
            public final void a(int i) {
                a.this.g.a(a.this.f2323b);
                a.this.l.a(com.kwad.sdk.core.response.a.a.b(i), i);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFailed() {
                a.this.g.a(a.this.f2323b);
                a.this.l.a(com.kwad.sdk.core.response.a.a.H(a.this.f2323b), 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onDownloadFinished() {
                a.this.g.a(a.this.f2323b);
                a.this.l.a(com.kwad.sdk.core.response.a.a.a(a.this.f2322a), 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onIdle() {
                a.this.g.a(a.this.f2323b);
                a.this.l.a(com.kwad.sdk.core.response.a.a.H(a.this.f2323b), 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onInstalled() {
                a.this.g.a(a.this.f2323b);
                a.this.l.a(com.kwad.sdk.core.response.a.a.n(a.this.f2323b), 0);
            }

            @Override // com.kwad.sdk.api.KsAppDownloadListener
            public final void onProgressUpdate(int i) {
                a.this.g.a(a.this.f2323b);
                a.this.l.a(com.kwad.sdk.core.response.a.a.a(i), i);
            }
        });
    }

    private void e() {
        this.c.setOnClickListener(null);
        this.k = null;
    }

    private void f() {
        if (!com.kwad.sdk.core.response.a.a.I(this.f2323b) && !d.q(this.f2322a)) {
            this.h.a(this.f2322a);
            TextView h5OpenBtn = this.h.getH5OpenBtn();
            this.m = h5OpenBtn;
            h5OpenBtn.setClickable(true);
            this.h.setVisibility(0);
            new f(this.m, this);
            return;
        }
        this.g.a(this.f2322a);
        this.g.setVisibility(0);
        this.l = this.g.getTextProgressBar();
        if (!d.q(this.f2322a)) {
            this.l.setClickable(true);
            new f(this.l, this);
            d();
            return;
        }
        View btnInstallContainer = this.g.getBtnInstallContainer();
        this.n = btnInstallContainer;
        btnInstallContainer.setClickable(true);
        new f(this.n, this);
    }

    public final View a() {
        return this.c;
    }

    public void a(Context context) {
        View inflate = LayoutInflater.from(context).inflate(this.o, (ViewGroup) null, false);
        this.c = inflate;
        this.d = (ImageView) inflate.findViewById(R.id.ksad_video_thumb_img);
        this.e = (KsLogoView) this.c.findViewById(R.id.ksad_video_tf_logo);
        this.g = (com.kwad.components.ad.widget.tailframe.appbar.a) this.c.findViewById(R.id.ksad_video_app_tail_frame);
        this.h = (TailFrameBarH5View) this.c.findViewById(R.id.ksad_video_h5_tail_frame);
    }

    public final void a(l lVar) {
        this.f = lVar;
    }

    public void a(AdTemplate adTemplate, JSONObject jSONObject, b bVar) {
        this.f2322a = adTemplate;
        this.f2323b = d.i(adTemplate);
        this.j = jSONObject;
        this.i = bVar;
        this.e.a(this.f2322a);
        f();
        this.c.setClickable(true);
        new f(this.c, this);
    }

    public final void a(boolean z, boolean z2) {
        this.h.a(z, z2);
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        a(view, true);
    }

    public final void b() {
        com.kwad.components.ad.widget.tailframe.appbar.a aVar = this.g;
        if (aVar != null) {
            aVar.a();
            this.g.setVisibility(8);
        }
        TailFrameBarH5View tailFrameBarH5View = this.h;
        if (tailFrameBarH5View != null) {
            tailFrameBarH5View.a();
            this.h.setVisibility(8);
        }
        e();
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        if (com.kwad.sdk.core.response.a.c.d(this.f2322a)) {
            a(view, false);
        }
    }

    public final void c() {
        com.kwad.components.ad.widget.tailframe.appbar.a aVar = this.g;
        if (aVar != null) {
            aVar.a();
        }
        TailFrameBarH5View tailFrameBarH5View = this.h;
        if (tailFrameBarH5View != null) {
            tailFrameBarH5View.a();
        }
    }
}
