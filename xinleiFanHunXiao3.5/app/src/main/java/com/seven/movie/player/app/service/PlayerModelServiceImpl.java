package com.seven.movie.player.app.service;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BaseRep;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.common.HModelService;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.p069ad.service.PlayerModelService;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.wallet.bean.Sharep;
import com.seven.movie.player.mvp.model.api.Api;
import io.reactivex.Observable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "播放数据接口", path = RouterHub.PlayerComponent.PLAYER_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\"\u0010\u0010\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\f\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\"\u0010\u0014\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\f\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/player/app/service/PlayerModelServiceImpl;", "Lcom/seven/movie/commonservice/common/HModelService;", "Lcom/seven/movie/commonservice/ad/service/PlayerModelService;", "()V", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "getAppComponent", "()Lcom/jess/arms/di/component/AppComponent;", "setAppComponent", "(Lcom/jess/arms/di/component/AppComponent;)V", "getPlayAddress", "Lio/reactivex/Observable;", "Lcom/seven/movie/commonservice/api/BaseRep;", "Lcom/seven/movie/commonservice/ad/bean/PVideoAddr;", "addressInfoq", "Lcom/seven/movie/commonservice/player/bean/AddressInfoq;", "getVideoDetail", "Lcom/seven/movie/commonservice/ad/bean/PVideoDetail;", "id", "", "queryShareAddr", "Lcom/seven/movie/commonservice/wallet/bean/Sharep;", "url", "", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class PlayerModelServiceImpl extends HModelService implements PlayerModelService {
    @NotNull
    private AppComponent appComponent;

    public PlayerModelServiceImpl() {
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        AppComponent obtainAppComponentFromContext = ArmsUtils.obtainAppComponentFromContext(appManager.getApp());
        Intrinsics.checkNotNullExpressionValue(obtainAppComponentFromContext, "ArmsUtils.obtainAppCompo…ager.getAppManager().app)");
        this.appComponent = obtainAppComponentFromContext;
    }

    @NotNull
    public final AppComponent getAppComponent() {
        return this.appComponent;
    }

    public final void setAppComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "<set-?>");
        this.appComponent = appComponent;
    }

    @Override // com.seven.movie.commonservice.p069ad.service.PlayerModelService
    @Nullable
    public Observable<BaseRep<PVideoDetail>> getVideoDetail(int i) {
        BaseReq<Integer> baseReq = new BaseReq<>();
        baseReq.setData(Integer.valueOf(i));
        return ((Api) this.appComponent.repositoryManager().obtainRetrofitService(Api.class)).searchDetail(baseReq);
    }

    @Override // com.seven.movie.commonservice.p069ad.service.PlayerModelService
    @NotNull
    public Observable<BaseRep<PVideoAddr>> getPlayAddress(@NotNull AddressInfoq addressInfoq) {
        Intrinsics.checkNotNullParameter(addressInfoq, "addressInfoq");
        BaseReq<AddressInfoq> baseReq = new BaseReq<>();
        baseReq.setData(addressInfoq);
        Observable<BaseRep<PVideoAddr>> playAddr = ((Api) this.appComponent.repositoryManager().obtainRetrofitService(Api.class)).getPlayAddr(baseReq);
        Intrinsics.checkNotNullExpressionValue(playAddr, "appComponent.repositoryM…ava).getPlayAddr(baseReq)");
        return playAddr;
    }

    @Override // com.seven.movie.commonservice.p069ad.service.PlayerModelService
    @Nullable
    public Observable<BaseRep<Sharep>> queryShareAddr(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return ((com.seven.movie.common.mvp.model.api.Api) this.appComponent.repositoryManager().obtainRetrofitService(com.seven.movie.common.mvp.model.api.Api.class)).queryShareAddr(convertBaseReq(url));
    }
}
