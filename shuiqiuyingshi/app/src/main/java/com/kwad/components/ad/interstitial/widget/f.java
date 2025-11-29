package com.kwad.components.ad.interstitial.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.at;
import com.kwad.sdk.widget.KSFrameLayout;

/* loaded from: classes6.dex */
public final class f extends KSFrameLayout implements com.kwad.sdk.widget.c {

    /* renamed from: b */
    private View f1809b;
    private ImageView c;
    private KSFrameLayout d;
    private KSFrameLayout e;
    private KsLogoView f;
    private ImageView g;
    private TextProgressBar h;
    private ViewGroup i;
    private ViewGroup j;
    private ImageView k;
    private View l;
    private View m;
    private TextView n;
    private ImageView o;
    private ImageView p;
    private TextView q;
    private TextView r;
    private TextView s;
    private TextView t;
    private TextProgressBar u;
    private TextView v;
    private h w;
    private final a x;
    private AdTemplate z;

    /* renamed from: a */
    private String f1808a = "%s秒后进入试玩页";
    private boolean y = false;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        private boolean f1811a = false;

        /* renamed from: b */
        private boolean f1812b = false;
        private int c = 0;
        private boolean d = true;

        public final int a() {
            return this.c;
        }

        public final void a(int i) {
            this.c = i;
        }

        public final void a(boolean z) {
            this.f1811a = z;
        }

        public final void b(boolean z) {
            this.f1812b = z;
        }

        public final boolean b() {
            return this.d;
        }

        public final void c(boolean z) {
            this.d = z;
        }
    }

    public f(Context context, a aVar) {
        super(context);
        this.x = aVar;
        inflate(context, aVar.b() ? R.layout.ksad_interstitial_native_above : R.layout.ksad_interstitial_native, this);
        c(aVar.f1811a);
    }

    private void a(View view, int i) {
        com.kwad.sdk.b.kwai.a.a(view, 0, com.kwad.sdk.b.kwai.a.a(getContext(), i), 0, 0);
    }

    private void a(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = com.kwad.sdk.b.kwai.a.a(getContext(), i);
        layoutParams.height = com.kwad.sdk.b.kwai.a.a(getContext(), i2);
        view.setLayoutParams(layoutParams);
    }

    private void a(View view, boolean z) {
        h hVar;
        h hVar2;
        h hVar3 = this.w;
        if (hVar3 != null) {
            hVar3.b(z);
            this.w.a(this.e);
        }
        if (view.equals(this)) {
            h hVar4 = this.w;
            if (hVar4 == null) {
                return;
            }
            hVar4.a();
        } else if (view.equals(this.l)) {
            boolean z2 = true;
            if (1 != this.x.a()) {
                z2 = false;
            }
            if (!z2 || (hVar2 = this.w) == null) {
                return;
            }
            hVar2.b();
        } else if (view.equals(this.u)) {
            h hVar5 = this.w;
            if (hVar5 == null) {
                return;
            }
            hVar5.c();
        } else if (view.equals(this.j)) {
            h hVar6 = this.w;
            if (hVar6 == null) {
                return;
            }
            hVar6.n();
        } else if (view.equals(this.h)) {
            h hVar7 = this.w;
            if (hVar7 == null) {
                return;
            }
            hVar7.d();
        } else if (view.equals(this.m)) {
            h hVar8 = this.w;
            if (hVar8 == null) {
                return;
            }
            hVar8.g();
        } else if (view.equals(this.d)) {
            h hVar9 = this.w;
            if (hVar9 == null) {
                return;
            }
            hVar9.e();
        } else if (view.equals(this.g)) {
            h hVar10 = this.w;
            if (hVar10 == null) {
                return;
            }
            hVar10.f();
        } else if (view.equals(this.p)) {
            h hVar11 = this.w;
            if (hVar11 == null) {
                return;
            }
            hVar11.h();
        } else if (view.equals(this.q)) {
            h hVar12 = this.w;
            if (hVar12 == null) {
                return;
            }
            hVar12.i();
        } else if (view.equals(this.r)) {
            h hVar13 = this.w;
            if (hVar13 == null) {
                return;
            }
            hVar13.j();
        } else if (view.equals(this.o)) {
            h hVar14 = this.w;
            if (hVar14 == null) {
                return;
            }
            hVar14.k();
        } else if (view.equals(this.s)) {
            h hVar15 = this.w;
            if (hVar15 == null) {
                return;
            }
            hVar15.l();
        } else if (!view.equals(this.t) || (hVar = this.w) == null) {
        } else {
            hVar.m();
        }
    }

    private void a(KSFrameLayout kSFrameLayout, boolean z) {
        kSFrameLayout.setClickable(true);
        new com.kwad.sdk.widget.f(kSFrameLayout, this);
        this.d.setWidthBasedRatio(!z);
    }

    private void c(boolean z) {
        setClickable(true);
        this.e = (KSFrameLayout) findViewById(R.id.ksad_interstitial_native_container);
        this.d = (KSFrameLayout) findViewById(R.id.ksad_interstitial_native_video_container);
        this.f1809b = findViewById(R.id.ksad_interstitial_full_bg);
        this.c = (ImageView) findViewById(R.id.ksad_interstitial_tail_frame);
        this.g = (ImageView) findViewById(R.id.ksad_video_first_frame_container);
        this.f = (KsLogoView) findViewById(R.id.ksad_ad_interstitial_logo);
        this.i = (ViewGroup) findViewById(R.id.ksad_interstitial_playing);
        this.j = (ViewGroup) findViewById(R.id.ksad_interstitial_play_end);
        this.h = (TextProgressBar) findViewById(R.id.ksad_interstitial_download_btn);
        this.l = findViewById(R.id.ksad_interstitial_close_outer);
        this.h.setTextDimen(com.kwad.sdk.b.kwai.a.a(getContext(), 10.0f));
        this.h.setTextColor(-1);
        this.k = (ImageView) findViewById(R.id.ksad_interstitial_mute);
        this.n = (TextView) findViewById(R.id.ksad_interstitial_count_down);
        this.o = (ImageView) findViewById(R.id.ksad_interstitial_logo);
        this.s = (TextView) findViewById(R.id.ksad_interstitial_name);
        this.t = (TextView) findViewById(R.id.ksad_interstitial_desc);
        this.u = (TextProgressBar) findViewById(R.id.ksad_app_download_btn);
        this.m = findViewById(R.id.ksad_ad_download_container);
        this.p = (ImageView) findViewById(R.id.ksad_app_icon);
        this.q = (TextView) findViewById(R.id.ksad_app_title);
        this.r = (TextView) findViewById(R.id.ksad_app_desc);
        new com.kwad.sdk.widget.f(this, this);
        new com.kwad.sdk.widget.f(this.g, this);
        new com.kwad.sdk.widget.f(this.h, this);
        new com.kwad.sdk.widget.f(this.u, this);
        new com.kwad.sdk.widget.f(this.l, this);
        new com.kwad.sdk.widget.f(this.j, this);
        new com.kwad.sdk.widget.f(this.n, this);
        new com.kwad.sdk.widget.f(this.m, this);
        new com.kwad.sdk.widget.f(this.p, this);
        new com.kwad.sdk.widget.f(this.q, this);
        new com.kwad.sdk.widget.f(this.r, this);
        new com.kwad.sdk.widget.f(this.o, this);
        new com.kwad.sdk.widget.f(this.s, this);
        new com.kwad.sdk.widget.f(this.t, this);
        this.k.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.ad.interstitial.widget.f.1
            {
                f.this = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f.this.k.setSelected(!f.this.k.isSelected());
                if (f.this.w != null) {
                    f.this.w.a(f.this.k.isSelected());
                }
            }
        });
        this.v = (TextView) findViewById(R.id.ksad_interstitial_playable_timer);
        a(this.d, z);
        if (!ae.a()) {
            g();
        }
    }

    private void g() {
        a(this.o, 40, 40);
        a(this.u, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 30);
        this.s.setTextSize(14.0f);
        a(this.u, 11);
        a(this.s, 7);
        a(this.t, 7);
    }

    public final void a(float f, com.kwad.sdk.core.video.videoview.a aVar) {
        this.d.setRatio(f);
        this.d.addView(aVar);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar.getLayoutParams();
        layoutParams.topMargin = 0;
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.gravity = 17;
        aVar.setLayoutParams(layoutParams);
    }

    public final void a(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.width = i;
        marginLayoutParams.height = i2;
        setLayoutParams(marginLayoutParams);
        requestLayout();
    }

    public final void a(AdTemplate adTemplate) {
        this.f.a(adTemplate);
    }

    public final void a(AdTemplate adTemplate, AdInfo adInfo) {
        TextView textView;
        String aC;
        TextProgressBar textProgressBar;
        String H;
        this.o.setImageResource(R.drawable.ksad_default_app_icon);
        if (com.kwad.sdk.core.response.a.a.aT(adInfo)) {
            KSImageLoader.loadCircleIcon(this.o, com.kwad.sdk.core.response.a.a.aZ(adInfo), getContext().getResources().getDrawable(R.drawable.ksad_default_app_icon));
            this.s.setText(com.kwad.sdk.core.response.a.a.aD(adInfo));
            this.t.setText(com.kwad.sdk.core.response.a.a.z(adInfo));
            if (com.kwad.sdk.core.response.a.a.aU(adInfo)) {
                textProgressBar = this.u;
                H = com.kwad.components.ad.c.b.a();
            } else {
                textProgressBar = this.u;
                H = com.kwad.components.ad.c.b.d();
            }
        } else if (com.kwad.components.ad.interstitial.kwai.b.b(adInfo)) {
            AdProductInfo bd = com.kwad.sdk.core.response.a.a.bd(adInfo);
            KSImageLoader.loadWithRadius(this.o, bd.icon, adTemplate, 4);
            this.s.setText(bd.name);
            this.t.setVisibility(8);
            textProgressBar = this.u;
            H = com.kwad.components.ad.c.b.b();
        } else {
            if (com.kwad.sdk.core.response.a.a.I(adInfo)) {
                KSImageLoader.loadWithRadius(this.o, com.kwad.sdk.core.response.a.a.aE(adInfo), adTemplate, 4);
                textView = this.s;
                aC = com.kwad.sdk.core.response.a.a.A(adInfo);
            } else {
                KSImageLoader.loadWithRadius(this.o, com.kwad.sdk.core.response.a.d.m(adTemplate), adTemplate, 4);
                textView = this.s;
                aC = com.kwad.sdk.core.response.a.a.aC(adInfo);
            }
            textView.setText(aC);
            this.t.setText(com.kwad.sdk.core.response.a.a.z(adInfo));
            textProgressBar = this.u;
            H = com.kwad.sdk.core.response.a.a.H(adInfo);
        }
        textProgressBar.a(H, 0);
    }

    public final void a(String str) {
        TextView textView = this.n;
        if (textView == null) {
            return;
        }
        if (str != null) {
            textView.setText(str);
        }
        if (!this.x.f1812b || this.y || this.n.getVisibility() == 0) {
            return;
        }
        this.n.setVisibility(0);
    }

    public final void a(String str, int i) {
        TextProgressBar textProgressBar = this.h;
        if (textProgressBar != null) {
            textProgressBar.a(str, 0);
        }
        TextProgressBar textProgressBar2 = this.u;
        if (textProgressBar2 != null) {
            textProgressBar2.a(str, 0);
        }
    }

    public final void a(String str, AdTemplate adTemplate) {
        if (!at.a(str)) {
            this.g.setImageDrawable(null);
            KSImageLoader.loadImage(this.g, str, adTemplate);
        }
    }

    public final void a(boolean z) {
        ViewGroup viewGroup = this.i;
        if (viewGroup != null) {
            viewGroup.setVisibility(z ? 0 : 8);
        }
    }

    public final void a(boolean z, int i) {
        TextView textView = this.v;
        if (textView == null) {
            return;
        }
        textView.setVisibility(0);
        if (i < 0) {
            return;
        }
        this.v.setText(String.format(this.f1808a, String.valueOf(i)));
    }

    public final void a(boolean z, boolean z2) {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
            this.g.setClickable(z2);
        }
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        a(view, true);
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        if (com.kwad.sdk.core.response.a.c.d(this.z)) {
            a(view, false);
        }
    }

    public final void b(boolean z) {
        ImageView imageView = this.k;
        if (imageView != null) {
            imageView.setSelected(z);
        }
    }

    public final void c() {
        TextView textView = this.n;
        if (textView != null) {
            textView.setVisibility(8);
            this.y = true;
        }
    }

    public final void d() {
        View view = this.l;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void e() {
        a(false);
        this.j.setVisibility(0);
        this.c.setVisibility(0);
    }

    public final boolean f() {
        ViewGroup viewGroup = this.j;
        return viewGroup != null && viewGroup.getVisibility() == 0;
    }

    public final View getBlurBgView() {
        return this.f1809b;
    }

    public final ImageView getTailFrameView() {
        return this.c;
    }

    public final void setAdTemplate(AdTemplate adTemplate) {
        this.z = adTemplate;
    }

    public final void setViewListener(h hVar) {
        this.w = hVar;
    }
}
