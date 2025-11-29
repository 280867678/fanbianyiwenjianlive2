package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.os.Bundle;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.user.bean.CreationInfo;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.CreationCenterContract;
import com.seven.movie.user.mvp.model.entity.data.CreatorDataHelper;
import com.seven.movie.user.mvp.model.entity.rep.MakeMoneyp;
import io.reactivex.ObservableSource;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\fH\u0002J\b\u0010\u0014\u001a\u00020\fH\u0002J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/CreationCenterPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/CreationCenterContract$Model;", "Lcom/seven/movie/user/mvp/contract/CreationCenterContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/CreationCenterContract$Model;Lcom/seven/movie/user/mvp/contract/CreationCenterContract$View;)V", "creatorDataHelper", "Lcom/seven/movie/user/mvp/model/entity/data/CreatorDataHelper;", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "createCenter", "", "init", "dataBundle", "Landroid/os/Bundle;", "initCreateCenter", "data", "Lcom/seven/movie/commonservice/user/bean/CreationInfo;", "initCreatorData", "queryHowMakeMoney", "refreshData", "status", "", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class CreationCenterPresenter extends HLWBasePresenter<CreationCenterContract.Model, CreationCenterContract.View> {
    private CreatorDataHelper creatorDataHelper;
    private UserModelService userModelService;

    public static final /* synthetic */ CreationCenterContract.View access$getMRootView$p(CreationCenterPresenter creationCenterPresenter) {
        return (CreationCenterContract.View) creationCenterPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public CreationCenterPresenter(@NotNull CreationCenterContract.Model model, @NotNull CreationCenterContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…erHub.USER_MODEL_SERVICE)");
        this.userModelService = (UserModelService) convertServiceForUri;
        if (!SystemConfigMrg.INSTANCE.isUserDataInit()) {
            ((CreationCenterContract.View) this.mRootView).showErrorView();
            return;
        }
        createCenter();
        initCreatorData();
        queryHowMakeMoney();
    }

    private final void initCreatorData() {
        this.creatorDataHelper = new CreatorDataHelper();
        CreatorDataHelper creatorDataHelper = this.creatorDataHelper;
        if (creatorDataHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creatorDataHelper");
        }
        creatorDataHelper.initData();
        CreationCenterContract.View view = (CreationCenterContract.View) this.mRootView;
        CreatorDataHelper creatorDataHelper2 = this.creatorDataHelper;
        if (creatorDataHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creatorDataHelper");
        }
        view.setCreatorData(creatorDataHelper2.getData());
    }

    private final void createCenter() {
        UserModelService userModelService = this.userModelService;
        if (userModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userModelService");
        }
        userModelService.createCenter(composeNoLoading(), new NetModelCallback<CreationInfo>() { // from class: com.seven.movie.user.mvp.presenter.CreationCenterPresenter$createCenter$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@NotNull CreationInfo data) {
                Intrinsics.checkNotNullParameter(data, "data");
                CreationCenterPresenter.this.initCreateCenter(data);
            }
        });
    }

    private final void queryHowMakeMoney() {
        BasePageReq<?> basePageReq = new BasePageReq<>();
        basePageReq.setPageSize(40);
        ObservableSource compose = ((CreationCenterContract.Model) this.mModel).queryHowMakeMoney(basePageReq).compose(composeNoLoading());
        final Application application = this.mApplication;
        compose.subscribe(new ResultHandleSubscriber<List<? extends MakeMoneyp>>(application) { // from class: com.seven.movie.user.mvp.presenter.CreationCenterPresenter$queryHowMakeMoney$1
            public void onSuccessHandler(@NotNull List<? extends MakeMoneyp> datas) {
                Intrinsics.checkNotNullParameter(datas, "datas");
                CreationCenterPresenter.access$getMRootView$p(CreationCenterPresenter.this).setCreatorList(datas);
            }
        });
    }

    public final void initCreateCenter(@NotNull CreationInfo data) {
        Boolean showRank;
        Intrinsics.checkNotNullParameter(data, "data");
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        if ((sessionBrand == null || (showRank = sessionBrand.getShowRank()) == null) ? false : showRank.booleanValue()) {
            ((CreationCenterContract.View) this.mRootView).setCreatorInfo(data);
        } else {
            ((CreationCenterContract.View) this.mRootView).setNoRankCreationInfo(data);
        }
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public final void refreshData(int i) {
        createCenter();
    }
}
