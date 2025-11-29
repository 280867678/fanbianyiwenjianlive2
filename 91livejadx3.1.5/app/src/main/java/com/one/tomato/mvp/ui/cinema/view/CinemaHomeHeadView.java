package com.one.tomato.mvp.ui.cinema.view;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.one.tomato.R$id;
import com.one.tomato.entity.Ad;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.entity.HtmlConfig;
import com.one.tomato.entity.db.AdPage;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.cinema.view.LfHtmlActivity;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ad.AdUtil;
import com.one.tomato.widget.mzbanner.MZBannerView;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CinemaHomeHeadView.kt */
/* loaded from: classes3.dex */
public final class CinemaHomeHeadView extends RelativeLayout {
    private HashMap _$_findViewCache;
    private AdUtil adUtil;
    private MZBannerView<AdPage> banner;
    private Function0<Unit> callNoData;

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

    public final Function0<Unit> getCallNoData() {
        return this.callNoData;
    }

    public final void setCallNoData(Function0<Unit> function0) {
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
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaHomeHeadView$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function0<Unit> callNoData = CinemaHomeHeadView.this.getCallNoData();
                    if (callNoData != null) {
                        callNoData.invoke();
                    }
                }
            });
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R$id.image_lf);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaHomeHeadView$initView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(DBUtil.getSystemParam().lfDomain);
                    sb.append("?u=");
                    sb.append(DBUtil.getMemberId());
                    sb.append("&type=1");
                    sb.append("&appid=fq");
                    sb.append("&token=");
                    sb.append(DBUtil.getToken());
                    sb.append("&nickname=");
                    UserInfo userInfo = DBUtil.getUserInfo();
                    Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
                    sb.append(userInfo.getName());
                    sb.append("&avatar=");
                    DomainServer domainServer = DomainServer.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(domainServer, "DomainServer.getInstance()");
                    sb.append(domainServer.getTtViewPicture());
                    UserInfo userInfo2 = DBUtil.getUserInfo();
                    Intrinsics.checkExpressionValueIsNotNull(userInfo2, "DBUtil.getUserInfo()");
                    sb.append(userInfo2.getAvatar());
                    String sb2 = sb.toString();
                    HtmlConfig htmlConfig = new HtmlConfig();
                    htmlConfig.setUrl(sb2);
                    htmlConfig.setDynamicTitle(true);
                    LfHtmlActivity.Companion companion = LfHtmlActivity.Companion;
                    Context context = CinemaHomeHeadView.this.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    companion.startActivity(context, htmlConfig);
                }
            });
        }
        requestData();
    }

    public final void initBanner(View view) {
        this.banner = view != null ? (MZBannerView) view.findViewById(R.id.mzbanner) : null;
        this.adUtil = new AdUtil((Activity) getContext());
        final ArrayList<AdPage> adPage = DBUtil.getAdPage(Ad.TYPE_MOVIE_BANNER);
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
                mZBannerView2.setBannerPageClickListener(new MZBannerView.BannerPageClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaHomeHeadView$initBanner$1
                    @Override // com.one.tomato.widget.mzbanner.MZBannerView.BannerPageClickListener
                    public final void onPageClick(View view2, int i) {
                        AdUtil adUtil;
                        Object obj = adPage.get(i);
                        Intrinsics.checkExpressionValueIsNotNull(obj, "adPage[position]");
                        AdPage adPage2 = (AdPage) obj;
                        adUtil = CinemaHomeHeadView.this.adUtil;
                        if (adUtil != null) {
                            adUtil.clickAd(adPage2);
                        }
                    }
                });
            }
            MZBannerView<AdPage> mZBannerView3 = this.banner;
            if (mZBannerView3 != null) {
                mZBannerView3.setPages(adPage, CinemaHomeHeadView$initBanner$2.INSTANCE);
            }
        }
    }

    private final void requestData() {
        ApiImplService.Companion.getApiImplService().requestMovieAlbum(1, 10).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<ArrayList<CinemaBean>>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaHomeHeadView$requestData$1
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
            }

            public void onResult(ArrayList<CinemaBean> arrayList) {
                if (!(arrayList == null || arrayList.isEmpty())) {
                    CinemaHotCompilationItem cinemaHotCompilationItem = (CinemaHotCompilationItem) CinemaHomeHeadView.this._$_findCachedViewById(R$id.cinema_item_hot);
                    if (cinemaHotCompilationItem != null) {
                        cinemaHotCompilationItem.setVisibility(0);
                    }
                    if (arrayList.size() > 6) {
                        ArrayList<CinemaBean> arrayList2 = new ArrayList<>();
                        List<CinemaBean> subList = arrayList.subList(0, 6);
                        Intrinsics.checkExpressionValueIsNotNull(subList, "t.subList(0, 6)");
                        arrayList2.addAll(subList);
                        CinemaHotCompilationItem cinemaHotCompilationItem2 = (CinemaHotCompilationItem) CinemaHomeHeadView.this._$_findCachedViewById(R$id.cinema_item_hot);
                        if (cinemaHotCompilationItem2 != null) {
                            cinemaHotCompilationItem2.setListData(arrayList2);
                            return;
                        }
                        return;
                    }
                    CinemaHotCompilationItem cinemaHotCompilationItem3 = (CinemaHotCompilationItem) CinemaHomeHeadView.this._$_findCachedViewById(R$id.cinema_item_hot);
                    if (cinemaHotCompilationItem3 != null) {
                        cinemaHotCompilationItem3.setListData(arrayList);
                    }
                }
            }
        });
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
