package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.user.bean.CreationInfo;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.CreationCenterContract$Model;
import com.seven.movie.user.mvp.contract.CreationCenterContract$View;
import com.seven.movie.user.mvp.model.entity.data.CreatorDataHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0002J\u0012\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u000e\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010\u0013\u001a\u00020\fH\u0002J\b\u0010\u0014\u001a\u00020\fH\u0002J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007R\u000e\u0010\u0007\u001a\u00020\bX.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/seven/movie/user/mvp/presenter/CreationCenterPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/CreationCenterContract$Model;", "Lcom/seven/movie/user/mvp/contract/CreationCenterContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/CreationCenterContract$Model;Lcom/seven/movie/user/mvp/contract/CreationCenterContract$View;)V", "creatorDataHelper", "Lcom/seven/movie/user/mvp/model/entity/data/CreatorDataHelper;", "userModelService", "Lcom/seven/movie/commonservice/user/service/UserModelService;", "createCenter", "", "init", "dataBundle", "Landroid/os/Bundle;", "initCreateCenter", "data", "Lcom/seven/movie/commonservice/user/bean/CreationInfo;", "initCreatorData", "queryHowMakeMoney", "refreshData", "status", "", "module_user_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class CreationCenterPresenter extends HLWBasePresenter<CreationCenterContract$Model, CreationCenterContract$View> {
    private CreatorDataHelper creatorDataHelper;
    private UserModelService userModelService;

    @Inject
    public CreationCenterPresenter(@NotNull CreationCenterContract$Model creationCenterContract$Model, @NotNull CreationCenterContract$View creationCenterContract$View) {
        Intrinsics.checkNotNullParameter(creationCenterContract$Model, "model");
        Intrinsics.checkNotNullParameter(creationCenterContract$View, "rootView");
        super(creationCenterContract$Model, creationCenterContract$View);
    }

    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        bundle = ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(bundle, "ARouterUtils.convertServ…erHub.USER_MODEL_SERVICE)");
        this.userModelService = (UserModelService) bundle;
        if (SystemConfigMrg.INSTANCE.isUserDataInit() == null) {
            ((CreationCenterContract$View) this.mRootView).showErrorView();
            return;
        }
        createCenter();
        initCreatorData();
        queryHowMakeMoney();
    }

    private final void initCreatorData() {
        this.creatorDataHelper = new CreatorDataHelper();
        CreatorDataHelper creatorDataHelper = this.creatorDataHelper;
        String str = "creatorDataHelper";
        if (creatorDataHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        creatorDataHelper.initData();
        CreationCenterContract$View creationCenterContract$View = (CreationCenterContract$View) this.mRootView;
        CreatorDataHelper creatorDataHelper2 = this.creatorDataHelper;
        if (creatorDataHelper2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        creationCenterContract$View.setCreatorData(creatorDataHelper2.getData());
    }

    private final void createCenter() {
        UserModelService userModelService = this.userModelService;
        if (userModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userModelService");
        }
        userModelService.createCenter(composeNoLoading(), new CreationCenterPresenter$createCenter$1(this));
    }

    private final void queryHowMakeMoney() {
        BasePageReq basePageReq = new BasePageReq();
        basePageReq.setPageSize(40);
        ((CreationCenterContract$Model) this.mModel).queryHowMakeMoney(basePageReq).compose(composeNoLoading()).subscribe(new CreationCenterPresenter$queryHowMakeMoney$1(this, this.mApplication));
    }

    public final void initCreateCenter(@NotNull CreationInfo creationInfo) {
        boolean booleanValue;
        Intrinsics.checkNotNullParameter(creationInfo, "data");
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        if (sessionBrand != null) {
            Boolean showRank = sessionBrand.getShowRank();
            if (showRank != null) {
                booleanValue = showRank.booleanValue();
                if (booleanValue) {
                    ((CreationCenterContract$View) this.mRootView).setNoRankCreationInfo(creationInfo);
                } else {
                    ((CreationCenterContract$View) this.mRootView).setCreatorInfo(creationInfo);
                }
            }
        }
        booleanValue = false;
        if (booleanValue) {
            ((CreationCenterContract$View) this.mRootView).setNoRankCreationInfo(creationInfo);
        } else {
            ((CreationCenterContract$View) this.mRootView).setCreatorInfo(creationInfo);
        }
    }

    @Subscriber(tag = "refresh_userInfo")
    public final void refreshData(int i) {
        createCenter();
    }
}
