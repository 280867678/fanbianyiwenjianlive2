package com.one.tomato.mvp.p080ui.cinema.view;

import android.view.View;
import com.one.tomato.entity.p079db.AdPage;
import com.one.tomato.utils.p085ad.AdUtil;
import com.one.tomato.widget.mzbanner.MZBannerView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHomeHeadView$initBanner$1 */
/* compiled from: CinemaHomeHeadView.kt */
final class CinemaHomeHeadView$initBanner$1 implements MZBannerView.BannerPageClickListener {
    final /* synthetic */ ArrayList $adPage;
    final /* synthetic */ CinemaHomeHeadView this$0;

    CinemaHomeHeadView$initBanner$1(CinemaHomeHeadView cinemaHomeHeadView, ArrayList arrayList) {
        this.this$0 = cinemaHomeHeadView;
        this.$adPage = arrayList;
    }

    @Override // com.one.tomato.widget.mzbanner.MZBannerView.BannerPageClickListener
    public final void onPageClick(View view, int i) {
        Object obj = this.$adPage.get(i);
        Intrinsics.checkExpressionValueIsNotNull(obj, "adPage[position]");
        AdPage adPage = (AdPage) obj;
        AdUtil adUtil = this.this$0.adUtil;
        if (adUtil != null) {
            adUtil.clickAd(adPage);
        }
    }
}
