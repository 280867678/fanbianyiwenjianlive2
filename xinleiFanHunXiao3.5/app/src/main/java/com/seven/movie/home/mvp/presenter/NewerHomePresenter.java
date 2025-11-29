package com.seven.movie.home.mvp.presenter;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.common.use.util.ToastUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.jess.arms.utils.DeviceUtils;
import com.p051ms.banner.holder.BannerData;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.commonservice.p069ad.service.MarqueeService;
import com.seven.movie.commonservice.permission.PermissionAspect;
import com.seven.movie.commonservice.permission.PermissionCheck;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.home.mvp.contract.NewerHomeContract;
import com.seven.movie.home.mvp.model.entity.rep.HomePageTabRep;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.aspectj.lang.JoinPoint;
import org.aspectj.runtime.internal.AroundClosure;
import org.aspectj.runtime.reflect.Factory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\u0012\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0006\u0010\u001b\u001a\u00020\u0014J\u0006\u0010\u001c\u001a\u00020\nJ\b\u0010\u001d\u001a\u00020\u0014H\u0007J\u0006\u0010\u001e\u001a\u00020\u0014J\u0006\u0010\u001f\u001a\u00020\u0014J\u0006\u0010 \u001a\u00020\u0014J\u0006\u0010!\u001a\u00020\u0014J\u000e\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\bJ\u0006\u0010$\u001a\u00020\u0014J\b\u0010%\u001a\u00020\u0014H\u0002J\u0012\u0010&\u001a\u00020\u00142\b\b\u0002\u0010'\u001a\u00020\nH\u0002J\b\u0010(\u001a\u00020\u0014H\u0002J\b\u0010)\u001a\u00020\u0014H\u0002J\u000e\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\bJ\u001a\u0010,\u001a\u00020\u00142\b\u0010\u0004\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00060"}, m104d2 = {"Lcom/seven/movie/home/mvp/presenter/NewerHomePresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/home/mvp/contract/NewerHomeContract$Model;", "Lcom/seven/movie/home/mvp/contract/NewerHomeContract$View;", "model", "rootView", "(Lcom/seven/movie/home/mvp/contract/NewerHomeContract$Model;Lcom/seven/movie/home/mvp/contract/NewerHomeContract$View;)V", "gameSelectPosition", "", "isGameSelect", "", "lastRequestTime", "", "mADService", "Lcom/seven/movie/commonservice/ad/service/ADBizService;", "mMarqueeService", "Lcom/seven/movie/commonservice/ad/service/MarqueeService;", "mWalletModelService", "Lcom/seven/movie/commonservice/wallet/service/WalletModelService;", "checkTimeForReRequest", "", "flag", "", "checkUserLogin", "init", "dataBundle", "Landroid/os/Bundle;", "initLoad", "isOpenTheSpecialSwitch", "onCashClick", "onChargeClick", "onCopyClick", "onExchangeClick", "onLoginOrRegisterClick", "onMarqueeItemClick", "position", "onShareClick", "queryBanner", "queryHomePageData", "showEmptyView", "queryMarqueeAds", "refreshUserInfoFromKd", "setGameSelectPosition", "selectPosition", "setMarqueeText", "Lcom/seven/movie/commonservice/cache/entity/SessionNotice;", "itemView", "Landroid/view/View;", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class NewerHomePresenter extends HLWBasePresenter<NewerHomeContract.Model, NewerHomeContract.View> {
    private static final /* synthetic */ JoinPoint.StaticPart ajc$tjp_0 = null;
    private boolean isGameSelect;
    private long lastRequestTime;
    private int gameSelectPosition = -1;
    private WalletModelService mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
    private MarqueeService mMarqueeService = (MarqueeService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_MARQUEE_SERVICE);
    private ADBizService mADService = (ADBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_AD_SERVICE);

    /* loaded from: classes12.dex */
    public class AjcClosure1 extends AroundClosure {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.aspectj.runtime.internal.AroundClosure
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            NewerHomePresenter newerHomePresenter = (NewerHomePresenter) objArr2[0];
            JoinPoint joinPoint = (JoinPoint) objArr2[1];
            StartActivityUtils.withDrawByType(2);
            return null;
        }
    }

    static {
        ajc$preClinit();
    }

    private static /* synthetic */ void ajc$preClinit() {
        Factory factory = new Factory("NewerHomePresenter.kt", NewerHomePresenter.class);
        ajc$tjp_0 = factory.makeSJP(JoinPoint.METHOD_EXECUTION, factory.makeMethodSig(SessionUser.AUTH_AVATAR, "onCashClick", "com.seven.movie.home.mvp.presenter.NewerHomePresenter", "", "", "", "void"), 195);
    }

    public static final /* synthetic */ NewerHomeContract.View access$getMRootView$p(NewerHomePresenter newerHomePresenter) {
        return (NewerHomeContract.View) newerHomePresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public NewerHomePresenter(@NotNull NewerHomeContract.Model model, @NotNull NewerHomeContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        initLoad();
    }

    public final void initLoad() {
        NewerHomeContract.View view;
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        if (!(sessionBrand == null || (view = (NewerHomeContract.View) this.mRootView) == null)) {
            Uri parse = Uri.parse(sessionBrand.getH5Url());
            Intrinsics.checkNotNullExpressionValue(parse, "Uri.parse(h5Url)");
            view.setSubTitle(parse.getAuthority());
        }
        checkUserLogin();
        queryBanner();
        queryMarqueeAds();
        queryHomePageData$default(this, false, 1, null);
    }

    private final void checkUserLogin() {
        String str;
        SessionManager sessionManager = SessionManager.getDefault();
        if (sessionManager.isLogin()) {
            SessionUser sessionUser = sessionManager.getSessionUser();
            str = sessionUser != null ? sessionUser.getNickName() : null;
        } else {
            str = "登录注册";
        }
        NewerHomeContract.View view = (NewerHomeContract.View) this.mRootView;
        if (view != null) {
            view.setUserInfo(str);
        }
    }

    private final void queryBanner() {
        int collectionSizeOrDefault;
        ArrayList arrayList = new ArrayList();
        ADBizService aDBizService = this.mADService;
        ArrayList arrayList2 = null;
        List<PBootADs> fetchADByKey = aDBizService != null ? aDBizService.fetchADByKey("WELFARE") : null;
        boolean z = fetchADByKey == null || fetchADByKey.isEmpty();
        NewerHomeContract.View view = (NewerHomeContract.View) this.mRootView;
        if (view != null) {
            view.setBannerShow(true ^ z);
        }
        if (fetchADByKey != null) {
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(fetchADByKey, 10);
            arrayList2 = new ArrayList(collectionSizeOrDefault);
            for (PBootADs it2 : fetchADByKey) {
                BannerData bannerData = new BannerData();
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                bannerData.setTitle(it2.getTitle());
                bannerData.setBannerUrl(it2.getThumbnailUrl());
                bannerData.setData(it2);
                arrayList.add(it2.getTitle());
                arrayList2.add(bannerData);
            }
        }
        NewerHomeContract.View view2 = (NewerHomeContract.View) this.mRootView;
        if (view2 != null) {
            view2.setBannerData(arrayList2, arrayList);
        }
    }

    private final void queryMarqueeAds() {
        NewerHomeContract.View view;
        MarqueeService marqueeService = this.mMarqueeService;
        if (marqueeService != null && (view = (NewerHomeContract.View) this.mRootView) != null) {
            view.setMarqueeData(marqueeService.getMarqueeData());
        }
    }

    static /* synthetic */ void queryHomePageData$default(NewerHomePresenter newerHomePresenter, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        newerHomePresenter.queryHomePageData(z);
    }

    private final void queryHomePageData(final boolean z) {
        Observable<BaseRep<List<HomePageTabRep>>> homepageTabList;
        ObservableSource compose;
        NewerHomeContract.Model model = (NewerHomeContract.Model) this.mModel;
        if (model != null && (homepageTabList = model.homepageTabList()) != null && (compose = homepageTabList.compose(composeHasLoading(this.mRootView))) != null) {
            compose.subscribe(new ResultHandleSubscriber<List<? extends HomePageTabRep>>() { // from class: com.seven.movie.home.mvp.presenter.NewerHomePresenter$queryHomePageData$1
                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public /* bridge */ /* synthetic */ void onSuccessHandler(List<? extends HomePageTabRep> list) {
                    onSuccessHandler2((List<HomePageTabRep>) list);
                }

                /* renamed from: onSuccessHandler  reason: avoid collision after fix types in other method */
                public void onSuccessHandler2(@Nullable List<HomePageTabRep> list) {
                    boolean z2;
                    int i;
                    NewerHomePresenter newerHomePresenter = NewerHomePresenter.this;
                    SessionManager sessionManager = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
                    newerHomePresenter.lastRequestTime = sessionManager.getDiffServerTime();
                    if (list != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            boolean z3 = true;
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            HomePageTabRep homePageTabRep = (HomePageTabRep) next;
                            if (!NewerHomePresenter.this.isOpenTheSpecialSwitch()) {
                                z3 = homePageTabRep.isSupportYellowState();
                            }
                            if (z3) {
                                arrayList.add(next);
                            }
                        }
                        Iterator it3 = arrayList.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it3.hasNext()) {
                                i2 = -1;
                                break;
                            } else if (((HomePageTabRep) it3.next()).isGamePage()) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                        NewerHomePresenter.this.setGameSelectPosition(i2);
                        int currentItem = NewerHomePresenter.access$getMRootView$p(NewerHomePresenter.this).getCurrentItem();
                        NewerHomePresenter.this.isGameSelect = SessionManager.getDefault().getCommonBoolCache(EventBusHub.HOME_GAME_SELECT);
                        z2 = NewerHomePresenter.this.isGameSelect;
                        if (z2) {
                            SessionManager.getDefault().putCommonCache(EventBusHub.HOME_GAME_SELECT, false);
                            NewerHomePresenter.this.isGameSelect = false;
                            i = NewerHomePresenter.this.gameSelectPosition;
                        } else {
                            i = Math.min(currentItem, arrayList.size() - 1);
                        }
                        NewerHomePresenter.access$getMRootView$p(NewerHomePresenter.this).setPageData(arrayList, i);
                    }
                }

                @Override // com.seven.movie.common.net.ResultHandleSubscriber
                public void onErrorHandlerCode(@Nullable String str) {
                    super.onErrorHandlerCode(str);
                    if (z) {
                        NewerHomePresenter.access$getMRootView$p(NewerHomePresenter.this).showErrorView();
                    }
                }
            });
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
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            Utils.navigation(((NewerHomeContract.View) mRootView).getHActivity(), RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
        }
    }

    public final void onChargeClick() {
        StartActivityUtils.promotionWalletBuy();
    }

    public final void onCopyClick() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        HLWurlUtils.getUrl(sessionBrand != null ? sessionBrand.getH5DownUrl() : null);
        String webSiteUrl = HLWurlUtils.getWebSiteUrl();
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        DeviceUtils.copyTextToBoard(((NewerHomeContract.View) mRootView).getHActivity(), webSiteUrl);
        ToastUtils.showShort("复制成功");
    }

    @PermissionCheck({1})
    public final void onCashClick() {
        PermissionAspect.aspectOf().aroundJoinPointPermissionCheck(new AjcClosure1(new Object[]{this, Factory.makeJP(ajc$tjp_0, this, this)}).linkClosureAndJoinPoint(69648));
    }

    public final void onExchangeClick() {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        Utils.navigation(((NewerHomeContract.View) mRootView).getHActivity(), RouterHub.AGENT_QUOTA_CONVERSION);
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

    @Subscriber(tag = EventBusHub.HOME.PAGE_SELECT)
    public final void checkTimeForReRequest(@NotNull String flag) {
        Intrinsics.checkNotNullParameter(flag, "flag");
        if (this.gameSelectPosition != -1) {
            this.isGameSelect = SessionManager.getDefault().getCommonBoolCache(EventBusHub.HOME_GAME_SELECT);
            if (this.isGameSelect) {
                ((NewerHomeContract.View) this.mRootView).setPageSelect(this.gameSelectPosition);
            }
        }
        if (this.lastRequestTime != 0) {
            SessionManager sessionManager = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
            if (sessionManager.getDiffServerTime() - this.lastRequestTime >= 3600) {
                queryHomePageData(false);
            }
        }
    }
}
