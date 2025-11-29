package com.one.tomato.mvp.p080ui.cinema.view;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.one.tomato.R$id;
import com.one.tomato.entity.C2388Ad;
import com.one.tomato.entity.p079db.AdPage;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.p085ad.AdUtil;
import com.one.tomato.widget.mzbanner.MZBannerView;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Functions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHomeHeadView */
/* compiled from: CinemaHomeHeadView.kt */
public final class CinemaHomeHeadView extends RelativeLayout {
    private HashMap _$_findViewCache;
    private AdUtil adUtil;
    private MZBannerView<AdPage> banner;
    private Functions<Unit> callNoData;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public CinemaHomeHeadView(Context context) {
        super(context);
        View inflate = LayoutInflater.from(context).inflate(R.layout.cinema_home_head_view, this);
        initView();
        initBanner(inflate);
    }

    public final Functions<Unit> getCallNoData() {
        return this.callNoData;
    }

    public final void setCallNoData(Functions<Unit> function0) {
        this.callNoData = function0;
    }

    private final void initView() {
        CinemaHotCompilationItem cinemaHotCompilationItem = (CinemaHotCompilationItem) _$_findCachedViewById(R$id.cinema_item_hot);
        if (cinemaHotCompilationItem != null) {
            String string = AppUtil.getString(R.string.cinema_heji_hot);
            Intrinsics.checkExpressionValueIsNotNull(string, "AppUtil.getString(R.string.cinema_heji_hot)");
            cinemaHotCompilationItem.setTextTitle(string);
        }
        CinemaHotCompilationItem cinemaHotCompilationItem2 = (CinemaHotCompilationItem) _$_findCachedViewById(R$id.cinema_item_hot);
        if (cinemaHotCompilationItem2 != null) {
            cinemaHotCompilationItem2.setCurrentType("hot_compilation");
        }
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_no_data);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new CinemaHomeHeadView$initView$1(this));
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.image_lf);
        if (imageView != null) {
            imageView.setOnClickListener(new CinemaHomeHeadView$initView$2(this));
        }
        requestData();
    }

    public final void initBanner(View view) {
        this.banner = view != null ? (MZBannerView) view.findViewById(R.id.mzbanner) : null;
        this.adUtil = new AdUtil((Activity) getContext());
        ArrayList<AdPage> adPage = DBUtil.getAdPage(C2388Ad.TYPE_MOVIE_BANNER);
        if (adPage == null || adPage.isEmpty()) {
            adPage.add(new AdPage());
        }
        if ((adPage instanceof ArrayList) && !adPage.isEmpty()) {
            MZBannerView<AdPage> mZBannerView = this.banner;
            if (mZBannerView != null) {
                mZBannerView.setIndicatorRes(R.drawable.chess_indicator_normal, R.drawable.chess_indicator_selected);
            }
            MZBannerView<AdPage> mZBannerView2 = this.banner;
            if (mZBannerView2 != null) {
                mZBannerView2.setBannerPageClickListener(new CinemaHomeHeadView$initBanner$1(this, adPage));
            }
            MZBannerView<AdPage> mZBannerView3 = this.banner;
            if (mZBannerView3 != null) {
                mZBannerView3.setPages(adPage, CinemaHomeHeadView$initBanner$2.INSTANCE);
            }
        }
    }

    private final void requestData() {
        ApiImplService.Companion.getApiImplService().requestMovieAlbum(1, 10).compose(RxUtils.schedulersTransformer()).subscribe(new CinemaHomeHeadView$requestData$1(this));
    }

    public final void showNoData(boolean z) {
        if (z) {
            RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_no_data);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
                return;
            }
            return;
        }
        RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_no_data);
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
    }
}
