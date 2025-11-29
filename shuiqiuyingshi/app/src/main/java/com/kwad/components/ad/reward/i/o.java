package com.kwad.components.ad.reward.i;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.ad.reward.widget.KSCouponLabelTextView;
import com.kwad.components.ad.widget.KsPriceView;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.CouponInfo;
import com.kwad.sdk.utils.ae;
import com.kwad.sdk.utils.at;

/* loaded from: classes6.dex */
public final class o extends d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private ViewGroup f2004a;

    /* renamed from: b  reason: collision with root package name */
    private ViewGroup f2005b;
    private KSCornerImageView c;
    private TextView d;
    private LinearLayout e;
    private KsPriceView f;
    private TextView g;
    private View h;
    private KSCornerImageView i;
    private b j;
    private a k;

    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    public o(ViewGroup viewGroup, b bVar) {
        this.f2004a = viewGroup;
        this.j = bVar;
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static View a(Context context, CouponInfo couponInfo, ViewGroup viewGroup) {
        KSCouponLabelTextView kSCouponLabelTextView = (KSCouponLabelTextView) LayoutInflater.from(context).inflate(R.layout.ksad_reward_order_card_coupon, viewGroup, false);
        kSCouponLabelTextView.setText(couponInfo.getDisplayName());
        return kSCouponLabelTextView;
    }

    private void a(final AdProductInfo adProductInfo, AdTemplate adTemplate) {
        KSImageLoader.loadImage(this.c, adProductInfo.getIcon(), adTemplate);
        this.d.setText(adProductInfo.getName());
        if (adProductInfo.isCouponListEmpty()) {
            this.e.setVisibility(8);
            this.k.a();
        } else {
            this.e.setVisibility(0);
            this.e.post(new Runnable() { // from class: com.kwad.components.ad.reward.i.o.1
                @Override // java.lang.Runnable
                public final void run() {
                    for (CouponInfo couponInfo : adProductInfo.getCouponList()) {
                        View a2 = o.a(o.this.e.getContext(), couponInfo, o.this.e);
                        ViewGroup.LayoutParams layoutParams = a2.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-2, -1);
                        } else {
                            layoutParams.width = -2;
                            layoutParams.height = -1;
                        }
                        o.this.e.addView(a2, layoutParams);
                        com.kwad.components.core.l.j.a(new com.kwad.components.core.widget.f(), o.this.e);
                    }
                    if (o.this.k != null) {
                        if (o.this.e.getChildCount() > 0) {
                            o.this.e.getChildAt(0).post(new Runnable() { // from class: com.kwad.components.ad.reward.i.o.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    o.this.k.a();
                                }
                            });
                        } else {
                            o.this.k.a();
                        }
                    }
                }
            });
        }
        this.f.a(adProductInfo.getPrice(), adProductInfo.getOriginPrice());
        String c = com.kwad.components.ad.c.b.c();
        if (!at.a(c)) {
            KSImageLoader.loadImage(this.i, c, adTemplate);
        }
    }

    private void c() {
        this.f2005b = (ViewGroup) this.f2004a.findViewById(R.id.ksad_reward_order_root);
        this.c = (KSCornerImageView) this.f2004a.findViewById(R.id.ksad_reward_order_icon);
        this.d = (TextView) this.f2004a.findViewById(R.id.ksad_reward_order_title);
        this.e = (LinearLayout) this.f2004a.findViewById(R.id.ksad_reward_order_coupon_list);
        this.f = (KsPriceView) this.f2004a.findViewById(R.id.ksad_reward_order_price);
        this.g = (TextView) this.f2004a.findViewById(R.id.ksad_reward_order_btn_buy);
        this.h = this.f2004a.findViewById(R.id.ksad_reward_order_text_area);
        this.i = (KSCornerImageView) this.f2004a.findViewById(R.id.ksad_reward_order_kwai_logo);
        this.g.setText(com.kwad.components.ad.c.b.b());
        this.g.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.h.setOnClickListener(this);
        Context context = this.f2004a.getContext();
        if (!ae.e(context)) {
            ViewGroup.LayoutParams layoutParams = this.f2004a.getLayoutParams();
            if (!(layoutParams instanceof FrameLayout.LayoutParams)) {
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = context.getResources().getDimensionPixelSize(R.dimen.ksad_reward_follow_card_width_horizontal);
            this.f2004a.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final ViewGroup a() {
        return this.f2005b;
    }

    public final void a(a aVar) {
        this.k = aVar;
    }

    @Override // com.kwad.components.ad.reward.i.d
    public final void a(w wVar) {
        super.a(wVar);
        a(com.kwad.sdk.core.response.a.a.bd(com.kwad.sdk.core.response.a.d.i(wVar.a())), wVar.a());
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.j == null) {
            return;
        }
        if (view.equals(this.g)) {
            this.j.d();
        } else if (view.equals(this.c)) {
            this.j.e();
        } else if (!view.equals(this.h)) {
        } else {
            this.j.g();
        }
    }
}
