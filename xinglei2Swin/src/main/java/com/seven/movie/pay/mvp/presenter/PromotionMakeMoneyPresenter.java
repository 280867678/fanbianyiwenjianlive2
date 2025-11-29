package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub.PayComponent;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.mvp.contract.PromotionMakeMoneyContract.Model;
import com.seven.movie.pay.mvp.contract.PromotionMakeMoneyContract.View;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0007\u001a\u00020\bX.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/pay/mvp/presenter/PromotionMakeMoneyPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract$Model;", "Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract$View;", "model", "rootView", "(Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract$Model;Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract$View;)V", "mPayModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getAppAgent", "", "init", "dataIntent", "Landroid/content/Intent;", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PromotionMakeMoneyPresenter extends HLWBasePresenter<Model, View> {
    private PayModelService mPayModelService;

    @Inject
    public PromotionMakeMoneyPresenter(@NotNull Model model, @NotNull View view) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "rootView");
        super(model, view);
    }

    public void init(@Nullable Intent intent) {
        super.init(intent);
        intent = ARouterUtils.convertServiceForUri(PayComponent.PAY_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(intent, "ARouterUtils.convertServ…ponent.PAY_MODEL_SERVICE)");
        this.mPayModelService = (PayModelService) intent;
        getAppAgent();
    }

    private final void getAppAgent() {
        PayModelService payModelService = this.mPayModelService;
        if (payModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPayModelService");
        }
        payModelService.getAppAgentImage(composeHasLoading(this.mRootView), new PromotionMakeMoneyPresenter$getAppAgent$1(this));
    }
}
