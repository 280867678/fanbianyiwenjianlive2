package com.kwad.components.ad.reward.a;

import android.view.View;
import android.view.ViewGroup;
import com.kwad.components.ad.reward.a.b;
import com.kwad.sdk.R;
import com.kwad.sdk.core.response.a.d;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;

/* loaded from: classes6.dex */
public final class c extends com.kwad.components.ad.reward.presenter.a implements b.a {

    /* renamed from: b  reason: collision with root package name */
    private AdTemplate f1865b;
    private boolean c = false;

    private static boolean a(AdInfo adInfo) {
        AdProductInfo bd = com.kwad.sdk.core.response.a.a.bd(adInfo);
        return com.kwad.components.ad.reward.kwai.b.b(adInfo) && bd != null && !bd.isCouponListEmpty();
    }

    @Override // com.kwad.components.ad.reward.presenter.a, com.kwad.sdk.mvp.Presenter
    public final void a() {
        super.a();
        this.f1865b = this.f2092a.g;
    }

    @Override // com.kwad.components.ad.reward.a.b.a
    public final void b() {
        this.f2092a.a(u(), 29, 1);
    }

    public final void d() {
        com.kwad.sdk.core.d.b.a("RewardCouponDialogPresenter", "onBind hasShown : " + this.c);
        if (this.c) {
            return;
        }
        AdInfo i = d.i(this.f1865b);
        ViewGroup viewGroup = (ViewGroup) this.f2092a.h.findViewById(R.id.ksad_reward_order_coupon_list);
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        View view = viewGroup;
        if (childCount > 0) {
            view = viewGroup.getChildAt(0);
        }
        final int[] b2 = com.kwad.sdk.b.kwai.a.b(view);
        if (!a(i) || b2 == null) {
            return;
        }
        view.post(new Runnable() { // from class: com.kwad.components.ad.reward.a.c.1
            @Override // java.lang.Runnable
            public final void run() {
                com.kwad.sdk.core.d.b.a("RewardCouponDialogPresenter", "targetView x: " + b2[0] + ", y: " + b2[1]);
                b.a(c.this.s(), c.this.f1865b, c.this, b2);
                c.this.c = true;
            }
        });
    }
}
