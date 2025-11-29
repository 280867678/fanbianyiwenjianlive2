package com.kwad.components.ad.draw.view.playcard;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.ad.draw.view.DrawDownloadProgressBar;
import com.kwad.components.ad.widget.AppScoreView;
import com.kwad.components.core.c.a.a;
import com.kwad.components.core.c.a.b;
import com.kwad.components.core.l.n;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public class DrawCardApp extends FrameLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private AdTemplate f1445a;

    /* renamed from: b  reason: collision with root package name */
    private AdInfo f1446b;
    private b c;
    private KsAppDownloadListener d;
    private a e;
    private int f;
    private ImageView g;
    private ImageView h;
    private TextView i;
    private ViewGroup j;
    private AppScoreView k;
    private TextView l;
    private TextView m;
    private KsLogoView n;
    private DrawDownloadProgressBar o;
    private ValueAnimator p;

    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void b();
    }

    public DrawCardApp(Context context) {
        super(context);
        a(context);
    }

    public DrawCardApp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public DrawCardApp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    private void a(int i, int i2) {
        d();
        ValueAnimator a2 = n.a(this, i, i2);
        this.p = a2;
        a2.setInterpolator(new DecelerateInterpolator(2.0f));
        this.p.setDuration(300L);
        this.p.start();
    }

    private void a(Context context) {
        inflate(context, R.layout.ksad_draw_card_app, this);
        this.g = (ImageView) findViewById(R.id.ksad_card_app_close);
        this.h = (ImageView) findViewById(R.id.ksad_card_app_icon);
        this.i = (TextView) findViewById(R.id.ksad_card_app_name);
        this.j = (ViewGroup) findViewById(R.id.ksad_card_app_score_container);
        this.k = (AppScoreView) findViewById(R.id.ksad_card_app_score);
        this.l = (TextView) findViewById(R.id.ksad_card_app_download_count);
        this.m = (TextView) findViewById(R.id.ksad_card_app_desc);
        this.n = (KsLogoView) findViewById(R.id.ksad_card_logo);
        DrawDownloadProgressBar drawDownloadProgressBar = (DrawDownloadProgressBar) findViewById(R.id.ksad_card_app_download_btn);
        this.o = drawDownloadProgressBar;
        drawDownloadProgressBar.setTextSize(16);
        this.f = com.kwad.sdk.b.kwai.a.a(context, 156.0f);
    }

    private void c() {
        a(this.f, 0);
    }

    private void d() {
        ValueAnimator valueAnimator = this.p;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.p.cancel();
        }
    }

    private KsAppDownloadListener getAppDownloadListener() {
        if (this.d == null) {
            this.d = new com.kwad.sdk.core.download.kwai.a() { // from class: com.kwad.components.ad.draw.view.playcard.DrawCardApp.1
                @Override // com.kwad.sdk.core.download.kwai.a
                public final void a(int i) {
                    super.a(i);
                    DrawCardApp.this.o.a(com.kwad.sdk.core.response.a.a.a(), i);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFailed() {
                    DrawCardApp.this.o.a(com.kwad.sdk.core.response.a.a.H(DrawCardApp.this.f1446b), DrawCardApp.this.o.getMax());
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFinished() {
                    DrawCardApp.this.o.a(com.kwad.sdk.core.response.a.a.a(DrawCardApp.this.f1445a), DrawCardApp.this.o.getMax());
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onIdle() {
                    DrawCardApp.this.o.a(com.kwad.sdk.core.response.a.a.H(DrawCardApp.this.f1446b), DrawCardApp.this.o.getMax());
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onInstalled() {
                    DrawCardApp.this.o.a(com.kwad.sdk.core.response.a.a.n(DrawCardApp.this.f1446b), DrawCardApp.this.o.getMax());
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onProgressUpdate(int i) {
                    DrawDownloadProgressBar drawDownloadProgressBar = DrawCardApp.this.o;
                    drawDownloadProgressBar.a(i + "%", i);
                }
            };
        }
        return this.d;
    }

    public final void a() {
        d();
        this.c = null;
    }

    public final void a(AdTemplate adTemplate, a aVar) {
        this.f1445a = adTemplate;
        this.f1446b = d.i(adTemplate);
        this.e = aVar;
        this.c = new b(this.f1445a, getAppDownloadListener());
        KSImageLoader.loadAppIcon(this.h, com.kwad.sdk.core.response.a.a.aE(this.f1446b), adTemplate, 11);
        this.i.setText(com.kwad.sdk.core.response.a.a.A(this.f1446b));
        String D = com.kwad.sdk.core.response.a.a.D(this.f1446b);
        float E = com.kwad.sdk.core.response.a.a.E(this.f1446b);
        boolean z = E >= 3.0f;
        if (z) {
            this.k.setScore(E);
            this.k.setVisibility(0);
        }
        boolean z2 = !TextUtils.isEmpty(D);
        if (z2) {
            this.l.setText(D);
            this.l.setVisibility(0);
        }
        if (z || z2) {
            this.j.setVisibility(0);
        } else {
            this.j.setVisibility(8);
        }
        this.n.a(this.f1445a);
        this.m.setText(com.kwad.sdk.core.response.a.a.z(this.f1446b));
        this.g.setOnClickListener(this);
        this.o.setOnClickListener(this);
        setOnClickListener(this);
    }

    public final void b() {
        a(0, this.f);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.g) {
            c();
            a aVar = this.e;
            if (aVar == null) {
                return;
            }
            aVar.a();
            return;
        }
        boolean z = true;
        int i = view == this.o ? 1 : 2;
        a.C0278a a2 = new a.C0278a(getContext()).a(this.f1445a).a(this.c);
        if (view != this.o) {
            z = false;
        }
        com.kwad.components.core.c.a.a.a(a2.a(z).a(i).a(new a.b() { // from class: com.kwad.components.ad.draw.view.playcard.DrawCardApp.2
            @Override // com.kwad.components.core.c.a.a.b
            public final void a() {
                if (DrawCardApp.this.e != null) {
                    DrawCardApp.this.e.b();
                }
            }
        }));
    }
}
