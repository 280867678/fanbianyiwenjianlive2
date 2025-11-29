package com.kwad.components.ad.splashscreen.b;

import android.text.TextUtils;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.splashscreen.h;
import com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class k extends e {

    /* renamed from: b  reason: collision with root package name */
    private AdInfo f2380b;
    private AdMatrixInfo.SplashSlideInfo c;
    private TextView d;
    private TextView e;
    private ImageView f;
    private com.kwad.components.ad.splashscreen.widget.c g;
    private AdBaseFrameLayout h;
    private KsSplashSlidePathView i;
    private com.kwad.components.core.c.a.b j;
    private com.kwad.components.ad.splashscreen.d.a k;
    private double l;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void d() {
        TextView textView;
        String str;
        AdMatrixInfo.SplashSlideInfo splashSlideInfo = this.f2380b.adMatrixInfo.adDataV2.splashInfo.interactionInfo.slideInfo;
        this.c = splashSlideInfo;
        this.l = splashSlideInfo.convertDistance;
        int i = this.c.style;
        com.kwad.components.ad.splashscreen.widget.c cVar = new com.kwad.components.ad.splashscreen.widget.c(u(), i);
        this.g = cVar;
        this.f.setImageDrawable(cVar);
        this.f.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.b.k.2
            @Override // java.lang.Runnable
            public final void run() {
                k.this.g();
                if (k.this.g != null) {
                    k.this.g.start();
                }
            }
        });
        if (!TextUtils.isEmpty(this.c.title)) {
            textView = this.d;
            str = this.c.title;
        } else if (i == 0) {
            textView = this.d;
            str = "向上滑动";
        } else if (i != 1) {
            if (i == 2) {
                textView = this.d;
                str = "向右滑动";
            }
            if (TextUtils.isEmpty(this.c.subtitle)) {
                this.e.setText(this.c.subtitle);
                return;
            } else if (!com.kwad.sdk.core.response.a.a.I(this.f2380b)) {
                this.e.setText("跳转详情页或者第三方应用");
                return;
            } else {
                this.e.setText(com.kwad.components.ad.splashscreen.e.a(this.f2358a.c, this.f2380b, this.j.a()));
                return;
            }
        } else {
            textView = this.d;
            str = "向左滑动";
        }
        textView.setText(str);
        if (TextUtils.isEmpty(this.c.subtitle)) {
        }
    }

    private void e() {
        com.kwad.components.ad.splashscreen.d.a aVar = this.k;
        if (aVar != null) {
            aVar.a(this.f2358a.c);
            return;
        }
        com.kwad.components.ad.splashscreen.d.a aVar2 = new com.kwad.components.ad.splashscreen.d.a(u(), this.f2358a.c) { // from class: com.kwad.components.ad.splashscreen.b.k.3
            @Override // com.kwad.components.ad.splashscreen.d.a
            public final void a(String str) {
                k.this.e.setText(str);
            }
        };
        this.k = aVar2;
        this.j.a(aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.c != null) {
            u.b bVar = new u.b();
            bVar.a(this.c.style);
            com.kwad.sdk.core.report.a.a(this.f2358a.c, 190, bVar, (JSONObject) null);
            com.kwad.components.ad.splashscreen.local.b.f(u());
        }
    }

    @Override // com.kwad.components.ad.splashscreen.b.e, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        if (this.f2358a == null) {
            return;
        }
        this.f2380b = com.kwad.sdk.core.response.a.d.i(this.f2358a.c);
        this.j = this.f2358a.f;
        d();
        if (!com.kwad.sdk.core.response.a.a.I(this.f2380b)) {
            return;
        }
        e();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void i_() {
        super.i_();
        ((ViewStub) b(R.id.ksad_slide_layout)).inflate();
        this.d = (TextView) b(R.id.ksad_splash_slide_title);
        this.e = (TextView) b(R.id.ksad_splash_slide_actiontext);
        this.f = (ImageView) b(R.id.ksad_splash_slideView);
        this.h = (AdBaseFrameLayout) b(R.id.ksad_splash_root_container);
        KsSplashSlidePathView ksSplashSlidePathView = (KsSplashSlidePathView) ((ViewStub) b(R.id.ksad_splash_slideTouchView)).inflate();
        this.i = ksSplashSlidePathView;
        ksSplashSlidePathView.setOnSlideTouchListener(new KsSplashSlidePathView.a() { // from class: com.kwad.components.ad.splashscreen.b.k.1
            @Override // com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.a
            public final void a() {
                if (!m.a(k.this.f2380b) || k.this.f2358a == null) {
                    return;
                }
                k.this.f2358a.a(k.this.u(), 53, 2);
            }

            @Override // com.kwad.components.ad.splashscreen.widget.KsSplashSlidePathView.a
            public final void a(float f, float f2, float f3, float f4) {
                final float b2 = com.kwad.sdk.b.kwai.a.b(k.this.u(), (float) Math.sqrt(Math.pow(f3 - f, 2.0d) + Math.pow(f4 - f2, 2.0d)));
                if (b2 < k.this.l || k.this.f2358a == null) {
                    return;
                }
                k.this.f2358a.a(k.this.u(), 153, 2, new h.a() { // from class: com.kwad.components.ad.splashscreen.b.k.1.1
                    @Override // com.kwad.components.ad.splashscreen.h.a
                    public final void a(com.kwad.sdk.core.report.f fVar) {
                        fVar.i(k.this.c.style);
                        fVar.j((int) b2);
                    }
                });
            }
        });
    }
}
