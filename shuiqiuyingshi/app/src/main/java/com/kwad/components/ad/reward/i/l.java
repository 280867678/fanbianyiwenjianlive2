package com.kwad.components.ad.reward.i;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.kwad.components.ad.widget.KsPriceView;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.components.core.widget.KsStyledTextButton;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class l extends d implements com.kwad.sdk.widget.c {

    /* renamed from: a  reason: collision with root package name */
    private com.kwad.components.ad.reward.l f1995a;

    /* renamed from: b  reason: collision with root package name */
    private ViewStub f1996b;
    private ViewGroup c;
    private KSCornerImageView d;
    private TextView e;
    private TextView f;
    private KsPriceView g;
    private KsStyledTextButton h;
    private KsStyledTextButton i;
    private TextView j;
    private View k;
    private TextView l;

    public l(com.kwad.components.ad.reward.l lVar, ViewGroup viewGroup) {
        this.c = viewGroup;
        this.f1995a = lVar;
    }

    public l(com.kwad.components.ad.reward.l lVar, ViewStub viewStub) {
        this.f1996b = viewStub;
        this.f1995a = lVar;
    }

    private void a(View view, boolean z) {
        int i = 153;
        if (view.equals(this.i)) {
            com.kwad.components.ad.reward.l lVar = this.f1995a;
            Context context = view.getContext();
            if (z) {
                i = 38;
            }
            lVar.a(context, i, 1);
        } else if (view.equals(this.h)) {
            com.kwad.components.ad.reward.l lVar2 = this.f1995a;
            Context context2 = view.getContext();
            if (z) {
                i = 37;
            }
            lVar2.a(context2, i, 1);
        } else if (!view.equals(this.c)) {
        } else {
            com.kwad.components.ad.reward.l lVar3 = this.f1995a;
            Context context3 = view.getContext();
            if (z) {
                i = 2;
            }
            lVar3.a(context3, i, 2);
        }
    }

    private void a(AdTemplate adTemplate, com.kwad.components.ad.reward.model.a aVar) {
        int i = 8;
        KSImageLoader.loadAppIcon(this.d, aVar.a(), adTemplate, 8);
        this.e.setText(aVar.b());
        this.f.setText(aVar.c());
        int dimensionPixelSize = this.c.getResources().getDimensionPixelSize(R.dimen.ksad_reward_jinniu_end_origin_text_size);
        this.g.getConfig().a(dimensionPixelSize).c(dimensionPixelSize).b(this.c.getResources().getColor(R.color.ksad_jinniu_end_origin_color));
        this.g.a(aVar.e(), aVar.f(), true);
        String h = aVar.h();
        View view = this.k;
        if (!TextUtils.isEmpty(h)) {
            i = 0;
        }
        view.setVisibility(i);
        if (h != null) {
            this.j.setText(h);
        }
        this.l.setText(aVar.i());
    }

    private void e() {
        ViewGroup viewGroup = this.c;
        if (viewGroup == null) {
            return;
        }
        this.d = (KSCornerImageView) viewGroup.findViewById(R.id.ksad_reward_jinniu_end_icon);
        this.e = (TextView) this.c.findViewById(R.id.ksad_reward_jinniu_end_title);
        this.f = (TextView) this.c.findViewById(R.id.ksad_reward_jinniu_end_desc);
        this.g = (KsPriceView) this.c.findViewById(R.id.ksad_reward_jinniu_end_price);
        this.h = (KsStyledTextButton) this.c.findViewById(R.id.ksad_reward_jinniu_end_btn_vide_detail);
        this.i = (KsStyledTextButton) this.c.findViewById(R.id.ksad_reward_jinniu_end_btn_buy);
        this.j = (TextView) this.c.findViewById(R.id.ksad_reward_jinniu_coupon);
        this.k = this.c.findViewById(R.id.ksad_reward_jinniu_coupon_layout);
        this.l = (TextView) this.c.findViewById(R.id.ksad_reward_jinniu_coupon_prefix);
        new com.kwad.sdk.widget.f(this.h, this);
        new com.kwad.sdk.widget.f(this.i, this);
        new com.kwad.sdk.widget.f(this.c, this);
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final ViewGroup a() {
        return this.c;
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final void a(w wVar) {
        super.a(wVar);
        a(wVar.a(), com.kwad.components.ad.reward.model.a.c(wVar.a()));
    }

    @Override // com.kwad.sdk.widget.c
    public final void a_(View view) {
        a(view, true);
    }

    @Override // com.kwad.sdk.widget.c
    public final void b(View view) {
        if (com.kwad.sdk.core.response.a.c.d(this.f1995a.g)) {
            a(view, false);
        }
    }

    public final void c() {
        ViewStub viewStub;
        if (this.c == null && (viewStub = this.f1996b) != null) {
            this.c = (ViewGroup) viewStub.inflate();
            e();
        }
        if (this.e == null) {
            e();
        }
        this.c.setVisibility(0);
    }

    public final void d() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }
}
