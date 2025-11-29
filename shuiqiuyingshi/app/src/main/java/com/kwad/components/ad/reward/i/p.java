package com.kwad.components.ad.reward.i;

import android.animation.Animator;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.video.DetailVideoView;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.core.widget.KsStyledTextButton;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.report.u;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.widget.KSRatingBar;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class p extends d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.components.ad.reward.l f2009a;

    /* renamed from: b  reason: collision with root package name */
    private ViewStub f2010b;
    private ViewGroup c;
    private ViewGroup d;
    private KsLogoView e;
    private ImageView f;
    private TextView g;
    private KSRatingBar h;
    private TextView i;
    private TextView j;
    private KsStyledTextButton k;
    private TextView l;
    private AdTemplate m;
    private int n = Integer.MIN_VALUE;
    private DetailVideoView o;

    /* loaded from: classes6.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f2012a;

        /* renamed from: b  reason: collision with root package name */
        private String f2013b;
        private float c;
        private String d;
        private String e;

        private a() {
        }

        public static a a(AdInfo adInfo) {
            if (adInfo == null) {
                return null;
            }
            a aVar = new a();
            aVar.f2013b = com.kwad.sdk.core.response.a.a.aC(adInfo);
            aVar.e = com.kwad.sdk.core.response.a.a.z(adInfo);
            aVar.f2012a = com.kwad.sdk.core.response.a.a.aE(adInfo);
            aVar.c = com.kwad.sdk.core.response.a.a.F(adInfo);
            aVar.d = com.kwad.sdk.core.response.a.a.D(adInfo);
            return aVar;
        }

        public final String a() {
            return this.f2012a;
        }

        public final String b() {
            return this.f2013b;
        }

        public final float c() {
            return this.c;
        }

        public final String d() {
            return this.d;
        }

        public final String e() {
            return this.e;
        }
    }

    public p(AdTemplate adTemplate, com.kwad.components.ad.reward.l lVar, ViewGroup viewGroup, DetailVideoView detailVideoView) {
        this.m = adTemplate;
        this.c = viewGroup;
        this.f2009a = lVar;
        this.o = detailVideoView;
    }

    public p(AdTemplate adTemplate, com.kwad.components.ad.reward.l lVar, ViewStub viewStub, DetailVideoView detailVideoView) {
        this.m = adTemplate;
        this.f2010b = viewStub;
        this.f2009a = lVar;
        this.o = detailVideoView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        if (view == null || view.getWidth() == 0) {
            return;
        }
        if (ae.e(view.getContext())) {
            view.setVisibility(0);
            Animator a2 = t.a(this.m, this.d, this.o);
            if (a2 == null) {
                return;
            }
            a2.start();
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.rightMargin = -view.getWidth();
        this.d.setLayoutParams(marginLayoutParams);
        Animator a3 = t.a(this.m, this.o, view);
        view.setVisibility(0);
        if (a3 == null) {
            return;
        }
        a3.start();
    }

    private void f() {
        ViewGroup viewGroup = this.d;
        if (viewGroup == null) {
            return;
        }
        boolean e = ae.e(viewGroup.getContext());
        if (this.d.getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        if (e) {
            int dimensionPixelSize = this.d.getResources().getDimensionPixelSize(R.dimen.ksad_play_again_end_height_with_logo);
            layoutParams.width = -1;
            layoutParams.height = dimensionPixelSize;
        } else {
            layoutParams.width = com.kwad.sdk.b.kwai.a.c(this.d.getContext()) / 2;
            layoutParams.height = -1;
        }
        this.d.setLayoutParams(layoutParams);
    }

    private void g() {
        this.d = (ViewGroup) this.c.findViewById(R.id.ksad_play_again_end_card);
        this.e = (KsLogoView) this.c.findViewById(R.id.ksad_play_again_end_logo);
        this.f = (ImageView) this.c.findViewById(R.id.ksad_play_again_end_icon);
        this.g = (TextView) this.c.findViewById(R.id.ksad_play_again_end_title);
        this.h = (KSRatingBar) this.c.findViewById(R.id.ksad_play_again_end_score);
        this.i = (TextView) this.c.findViewById(R.id.ksad_play_again_end_count);
        this.j = (TextView) this.c.findViewById(R.id.ksad_play_again_end_desc);
        this.k = (KsStyledTextButton) this.c.findViewById(R.id.ksad_play_again_end_btn_download);
        this.l = (TextView) this.c.findViewById(R.id.ksad_play_again_end_btn_action);
        this.d.setOnClickListener(this);
        this.l.setOnClickListener(this);
        this.k.setOnClickListener(this);
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final ViewGroup a() {
        return this.c;
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final void a(w wVar) {
        super.a(wVar);
        AdTemplate a2 = wVar.a();
        this.e.a(a2);
        AdInfo i = com.kwad.sdk.core.response.a.d.i(a2);
        a a3 = a.a(i);
        this.g.setText(a3.b());
        this.i.setText(a3.d());
        this.j.setText(a3.e());
        this.k.setText(com.kwad.sdk.core.response.a.a.H(i));
        boolean I = com.kwad.sdk.core.response.a.a.I(i);
        boolean e = ae.e(this.d.getContext());
        Resources resources = this.d.getResources();
        ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        int i2 = 18;
        if (layoutParams != null) {
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ksad_play_again_end_icon_size);
            if (!e) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ksad_play_again_end_icon_size_horizontal);
                i2 = 14;
            } else if (I) {
                dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.ksad_play_again_end_icon_size_download);
                i2 = 24;
            }
            layoutParams.width = dimensionPixelSize;
            layoutParams.height = dimensionPixelSize;
            this.f.setLayoutParams(layoutParams);
        }
        KSImageLoader.loadAppIcon(this.f, a3.a(), a2, i2);
        if (e && I) {
            if (a3.c() < 0.0f) {
                this.h.setVisibility(8);
            } else {
                this.h.setVisibility(0);
                this.h.setStar(a3.c());
            }
            if (a3.d() == null) {
                this.i.setVisibility(8);
            } else {
                this.i.setVisibility(0);
                this.i.setText(a3.d());
            }
        }
        if (!I) {
            this.i.setVisibility(8);
            this.h.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kwad.components.ad.reward.i.d
    public final void a(boolean z) {
        Resources resources = this.d.getResources();
        ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (z) {
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = a().getResources().getDimensionPixelSize(R.dimen.ksad_play_again_end_animate_margin);
            }
            this.d.setBackgroundColor(-1);
            this.g.setTextColor(resources.getColor(R.color.ksad_play_again_title_text_color));
            this.j.setTextColor(resources.getColor(R.color.ksad_play_again_desc_text_color));
            this.n = com.kwad.sdk.b.kwai.a.c(this.o);
            com.kwad.sdk.b.kwai.a.c(this.o, 49);
        } else {
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = 0;
            }
            this.g.setTextColor(resources.getColor(R.color.ksad_play_again_title_text_color_horizontal));
            this.j.setTextColor(resources.getColor(R.color.ksad_play_again_desc_text_color_horizontal));
            this.d.setBackgroundColor(resources.getColor(R.color.ksad_play_again_horizontal_bg));
        }
        if (marginLayoutParams != null) {
            this.d.setLayoutParams(marginLayoutParams);
        }
    }

    public final void c() {
        ViewStub viewStub;
        if (this.c == null && (viewStub = this.f2010b) != null) {
            this.c = (ViewGroup) viewStub.inflate();
            g();
        }
        if (this.e == null) {
            g();
        }
        if (this.c != null) {
            f();
            this.c.setVisibility(0);
            this.c.post(new Runnable() { // from class: com.kwad.components.ad.reward.i.p.1
                @Override // java.lang.Runnable
                public final void run() {
                    p pVar = p.this;
                    pVar.a(pVar.d);
                }
            });
            u.b bVar = new u.b();
            bVar.I = 205;
            com.kwad.sdk.core.report.a.a(this.m, 164, bVar, (JSONObject) null);
        }
    }

    public final void d() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    public final void e() {
        int i;
        DetailVideoView detailVideoView = this.o;
        if (detailVideoView == null || (i = this.n) == Integer.MIN_VALUE) {
            return;
        }
        com.kwad.sdk.b.kwai.a.c(detailVideoView, i);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.l)) {
            this.f2009a.e();
            com.kwad.sdk.core.report.a.k(this.m, 164);
        } else if (view.equals(this.d)) {
            this.f2009a.a(view.getContext(), 2, 2);
        } else if (!view.equals(this.k)) {
        } else {
            this.f2009a.a(view.getContext(), 2, 1);
        }
    }
}
