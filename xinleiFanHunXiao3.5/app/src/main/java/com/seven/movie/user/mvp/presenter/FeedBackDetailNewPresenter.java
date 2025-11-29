package com.seven.movie.user.mvp.presenter;

import android.app.Activity;
import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.FeedBackDetailNewContract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0006\u0010\r\u001a\u00020\nR\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/user/mvp/presenter/FeedBackDetailNewPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/user/mvp/contract/FeedBackDetailNewContract$Model;", "Lcom/seven/movie/user/mvp/contract/FeedBackDetailNewContract$View;", "model", "rootView", "(Lcom/seven/movie/user/mvp/contract/FeedBackDetailNewContract$Model;Lcom/seven/movie/user/mvp/contract/FeedBackDetailNewContract$View;)V", "mDedicatedServiceBizService", "Lcom/seven/movie/commonservice/user/service/DedicatedServiceBizService;", "init", "", "dataIntent", "Landroid/content/Intent;", "setDedicatedService", "module_user_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes6.dex */
public final class FeedBackDetailNewPresenter extends HLWBasePresenter<FeedBackDetailNewContract.Model, FeedBackDetailNewContract.View> {
    private DedicatedServiceBizService mDedicatedServiceBizService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public FeedBackDetailNewPresenter(@NotNull FeedBackDetailNewContract.Model model, @NotNull FeedBackDetailNewContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ERVICE_MODEL_SERVICEIMPL)");
        this.mDedicatedServiceBizService = (DedicatedServiceBizService) convertServiceForUri;
    }

    public final void setDedicatedService() {
        DedicatedServiceBizService dedicatedServiceBizService = this.mDedicatedServiceBizService;
        if (dedicatedServiceBizService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDedicatedServiceBizService");
        }
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        Activity hActivity = ((FeedBackDetailNewContract.View) mRootView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        dedicatedServiceBizService.openDedicatedService(hActivity, 6);
    }
}
