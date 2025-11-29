package com.seven.movie.home.mvp.presenter;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.mvp.IView;
import com.jess.arms.utils.DeviceUtils;
import com.ms.banner.holder.BannerData;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.ad.service.MarqueeService;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.permission.PermissionAspect;
import com.seven.movie.commonservice.permission.PermissionCheck;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.home.mvp.contract.NewerHomeContract$Model;
import com.seven.movie.home.mvp.contract.NewerHomeContract$View;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.JoinPoint.StaticPart;
import org.aspectj.runtime.reflect.Factory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\u0012\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0006\u0010\u001b\u001a\u00020\u0014J\u0006\u0010\u001c\u001a\u00020\nJ\b\u0010\u001d\u001a\u00020\u0014H\u0007J\u0006\u0010\u001e\u001a\u00020\u0014J\u0006\u0010\u001f\u001a\u00020\u0014J\u0006\u0010 \u001a\u00020\u0014J\u0006\u0010!\u001a\u00020\u0014J\u000e\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\bJ\u0006\u0010$\u001a\u00020\u0014J\b\u0010%\u001a\u00020\u0014H\u0002J\u0012\u0010&\u001a\u00020\u00142\b\b\u0002\u0010'\u001a\u00020\nH\u0002J\b\u0010(\u001a\u00020\u0014H\u0002J\b\u0010)\u001a\u00020\u0014H\u0002J\u000e\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\bJ\u001a\u0010,\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/seven/movie/home/mvp/presenter/NewerHomePresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/home/mvp/contract/NewerHomeContract$Model;", "Lcom/seven/movie/home/mvp/contract/NewerHomeContract$View;", "model", "rootView", "(Lcom/seven/movie/home/mvp/contract/NewerHomeContract$Model;Lcom/seven/movie/home/mvp/contract/NewerHomeContract$View;)V", "gameSelectPosition", "", "isGameSelect", "", "lastRequestTime", "", "mADService", "Lcom/seven/movie/commonservice/ad/service/ADBizService;", "mMarqueeService", "Lcom/seven/movie/commonservice/ad/service/MarqueeService;", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "checkTimeForReRequest", "", "flag", "", "checkUserLogin", "init", "dataBundle", "Landroid/os/Bundle;", "initLoad", "isOpenTheSpecialSwitch", "onCashClick", "onChargeClick", "onCopyClick", "onExchangeClick", "onLoginOrRegisterClick", "onMarqueeItemClick", "position", "onShareClick", "queryBanner", "queryHomePageData", "showEmptyView", "queryMarqueeAds", "refreshUserInfoFromKd", "setGameSelectPosition", "selectPosition", "setMarqueeText", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "itemView", "Landroid/view/View;", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class NewerHomePresenter extends HLWBasePresenter<NewerHomeContract$Model, NewerHomeContract$View> {
    private static final /* synthetic */ StaticPart ajc$tjp_0 = null;
    private int gameSelectPosition = -1;
    private boolean isGameSelect;
    private long lastRequestTime;
    private ADBizService mADService = ((ADBizService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_AD_SERVICE));
    private MarqueeService mMarqueeService = ((MarqueeService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_MARQUEE_SERVICE));
    private WalletModelService mWalletModelService = ((WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE));

    static {
        ajc$preClinit();
    }

    private static /* synthetic */ void ajc$preClinit() {
        Factory factory = new Factory("NewerHomePresenter.kt", NewerHomePresenter.class);
        ajc$tjp_0 = factory.makeSJP(JoinPoint.METHOD_EXECUTION, factory.makeMethodSig(SessionUser.AUTH_AVATAR, "onCashClick", "com.seven.movie.home.mvp.presenter.NewerHomePresenter", "", "", "", "void"), 195);
    }

    @Inject
    public NewerHomePresenter(@NotNull NewerHomeContract$Model newerHomeContract$Model, @NotNull NewerHomeContract$View newerHomeContract$View) {
        Intrinsics.checkNotNullParameter(newerHomeContract$Model, "model");
        Intrinsics.checkNotNullParameter(newerHomeContract$View, "rootView");
        super(newerHomeContract$Model, newerHomeContract$View);
    }

    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        initLoad();
    }

    public final void initLoad() {
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        if (sessionBrand != null) {
            NewerHomeContract$View newerHomeContract$View = (NewerHomeContract$View) this.mRootView;
            if (newerHomeContract$View != null) {
                Uri parse = Uri.parse(sessionBrand.getH5Url());
                Intrinsics.checkNotNullExpressionValue(parse, "Uri.parse(h5Url)");
                newerHomeContract$View.setSubTitle(parse.getAuthority());
            }
        }
        checkUserLogin();
        queryBanner();
        queryMarqueeAds();
        queryHomePageData$default(this, false, 1, null);
    }

    private final void checkUserLogin() {
        String nickName;
        ISessionUser iSessionUser = SessionManager.getDefault();
        if (iSessionUser.isLogin()) {
            SessionUser sessionUser = iSessionUser.getSessionUser();
            nickName = sessionUser != null ? sessionUser.getNickName() : null;
        } else {
            nickName = "登录注册";
        }
        NewerHomeContract$View newerHomeContract$View = (NewerHomeContract$View) this.mRootView;
        if (newerHomeContract$View != null) {
            newerHomeContract$View.setUserInfo(nickName);
        }
    }

    private final void queryBanner() {
        int i;
        NewerHomeContract$View newerHomeContract$View;
        NewerHomeContract$View newerHomeContract$View2;
        List arrayList = new ArrayList();
        ADBizService aDBizService = this.mADService;
        List list = null;
        Iterable<PBootADs> fetchADByKey = aDBizService != null ? aDBizService.fetchADByKey("WELFARE") : null;
        if (fetchADByKey != null) {
            if (!fetchADByKey.isEmpty()) {
                i = 0;
                newerHomeContract$View = (NewerHomeContract$View) this.mRootView;
                if (newerHomeContract$View != null) {
                    newerHomeContract$View.setBannerShow(true ^ i);
                }
                if (fetchADByKey != null) {
                    list = new ArrayList(CollectionsKt.collectionSizeOrDefault(fetchADByKey, 10));
                    for (PBootADs pBootADs : fetchADByKey) {
                        BannerData bannerData = new BannerData();
                        Intrinsics.checkNotNullExpressionValue(pBootADs, "it");
                        bannerData.setTitle(pBootADs.getTitle());
                        bannerData.setBannerUrl(pBootADs.getThumbnailUrl());
                        bannerData.setData(pBootADs);
                        arrayList.add(pBootADs.getTitle());
                        list.add(bannerData);
                    }
                }
                newerHomeContract$View2 = (NewerHomeContract$View) this.mRootView;
                if (newerHomeContract$View2 != null) {
                    newerHomeContract$View2.setBannerData(list, arrayList);
                }
            }
        }
        i = 1;
        newerHomeContract$View = (NewerHomeContract$View) this.mRootView;
        if (newerHomeContract$View != null) {
            newerHomeContract$View.setBannerShow(true ^ i);
        }
        if (fetchADByKey != null) {
            list = new ArrayList(CollectionsKt.collectionSizeOrDefault(fetchADByKey, 10));
            for (PBootADs pBootADs2 : fetchADByKey) {
                BannerData bannerData2 = new BannerData();
                Intrinsics.checkNotNullExpressionValue(pBootADs2, "it");
                bannerData2.setTitle(pBootADs2.getTitle());
                bannerData2.setBannerUrl(pBootADs2.getThumbnailUrl());
                bannerData2.setData(pBootADs2);
                arrayList.add(pBootADs2.getTitle());
                list.add(bannerData2);
            }
        }
        newerHomeContract$View2 = (NewerHomeContract$View) this.mRootView;
        if (newerHomeContract$View2 != null) {
            newerHomeContract$View2.setBannerData(list, arrayList);
        }
    }

    private final void queryMarqueeAds() {
        MarqueeService marqueeService = this.mMarqueeService;
        if (marqueeService != null) {
            NewerHomeContract$View newerHomeContract$View = (NewerHomeContract$View) this.mRootView;
            if (newerHomeContract$View != null) {
                newerHomeContract$View.setMarqueeData(marqueeService.getMarqueeData());
            }
        }
    }

    static /* synthetic */ void queryHomePageData$default(NewerHomePresenter newerHomePresenter, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        newerHomePresenter.queryHomePageData(z);
    }

    private final void queryHomePageData(boolean z) {
        NewerHomeContract$Model newerHomeContract$Model = (NewerHomeContract$Model) this.mModel;
        if (newerHomeContract$Model != null) {
            Observable homepageTabList = newerHomeContract$Model.homepageTabList();
            if (homepageTabList != null) {
                homepageTabList = homepageTabList.compose(composeHasLoading(this.mRootView));
                if (homepageTabList != null) {
                    homepageTabList.subscribe(new NewerHomePresenter$queryHomePageData$1(this, z));
                }
            }
        }
    }

    public final void setGameSelectPosition(int i) {
        this.gameSelectPosition = i;
    }

    public final boolean isOpenTheSpecialSwitch() {
        ChannelInfoMgr instance = ChannelInfoMgr.getInstance();
        Intrinsics.checkNotNullExpressionValue(instance, "ChannelInfoMgr.getInstance()");
        return instance.isYellowState();
    }

    public final void setMarqueeText(@Nullable SessionNotice sessionNotice, @Nullable View view) {
        MarqueeService marqueeService = this.mMarqueeService;
        if (marqueeService != null) {
            marqueeService.setMarqueeText(sessionNotice, view);
        }
    }

    public final void onMarqueeItemClick(int i) {
        MarqueeService marqueeService = this.mMarqueeService;
        if (marqueeService != null) {
            marqueeService.topNoticeToAD(i);
        }
    }

    public final void onLoginOrRegisterClick() {
        if (!SessionManager.getDefault().isLogin()) {
            Bundle bundle = new Bundle();
            bundle.putInt("type", 1);
            IView iView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
            Utils.navigation(((NewerHomeContract$View) iView).getHActivity(), RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
        }
    }

    public final void onChargeClick() {
        StartActivityUtils.promotionWalletBuy();
    }

    public final void onCopyClick() {
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        HLWurlUtils.getUrl(sessionBrand != null ? sessionBrand.getH5DownUrl() : null);
        String webSiteUrl = HLWurlUtils.getWebSiteUrl();
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        DeviceUtils.copyTextToBoard(((NewerHomeContract$View) iView).getHActivity(), webSiteUrl);
        ToastUtils.showShort("复制成功");
    }

    @PermissionCheck({1})
    public final void onCashClick() {
        JoinPoint makeJP = Factory.makeJP(ajc$tjp_0, this, this);
        PermissionAspect.aspectOf().aroundJoinPointPermissionCheck(new NewerHomePresenter$AjcClosure1(new Object[]{this, makeJP}).linkClosureAndJoinPoint(69648));
    }

    public final void onExchangeClick() {
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        Utils.navigation(((NewerHomeContract$View) iView).getHActivity(), RouterHub.AGENT_QUOTA_CONVERSION);
    }

    public final void onShareClick() {
        StartActivityUtils.userPromotion();
    }

    private final void refreshUserInfoFromKd() {
        WalletModelService walletModelService = this.mWalletModelService;
        if (walletModelService != null) {
            walletModelService.reflushUserInfoFromKd(composeNoLoading(), null);
        }
    }

    @Subscriber(tag = "home_page_select")
    public final void checkTimeForReRequest(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "flag");
        if (this.gameSelectPosition != -1) {
            this.isGameSelect = SessionManager.getDefault().getCommonBoolCache(EventBusHub.HOME_GAME_SELECT);
            if (this.isGameSelect != null) {
                ((NewerHomeContract$View) this.mRootView).setPageSelect(this.gameSelectPosition);
            }
        }
        if (this.lastRequestTime != 0) {
            str = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(str, "MMKVSessionManager.getDefault()");
            if (str.getDiffServerTime() - this.lastRequestTime >= 3600) {
                queryHomePageData(null);
            }
        }
    }
}
