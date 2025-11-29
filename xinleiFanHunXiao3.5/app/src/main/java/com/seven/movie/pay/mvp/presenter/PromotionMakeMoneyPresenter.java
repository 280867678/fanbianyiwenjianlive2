package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.bean.rep.AgentImagep;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.mvp.contract.PromotionMakeMoneyContract;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0002J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/pay/mvp/presenter/PromotionMakeMoneyPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract$Model;", "Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract$View;", "model", "rootView", "(Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract$Model;Lcom/seven/movie/pay/mvp/contract/PromotionMakeMoneyContract$View;)V", "mPayModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getAppAgent", "", "init", "dataIntent", "Landroid/content/Intent;", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes2.dex */
public final class PromotionMakeMoneyPresenter extends HLWBasePresenter<PromotionMakeMoneyContract.Model, PromotionMakeMoneyContract.View> {
    private PayModelService mPayModelService;

    public static final /* synthetic */ PromotionMakeMoneyContract.View access$getMRootView$p(PromotionMakeMoneyPresenter promotionMakeMoneyPresenter) {
        return (PromotionMakeMoneyContract.View) promotionMakeMoneyPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PromotionMakeMoneyPresenter(@NotNull PromotionMakeMoneyContract.Model model, @NotNull PromotionMakeMoneyContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        super.init(intent);
        Object convertServiceForUri = ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);
        Intrinsics.checkNotNullExpressionValue(convertServiceForUri, "ARouterUtils.convertServ…ponent.PAY_MODEL_SERVICE)");
        this.mPayModelService = (PayModelService) convertServiceForUri;
        getAppAgent();
    }

    private final void getAppAgent() {
        PayModelService payModelService = this.mPayModelService;
        if (payModelService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPayModelService");
        }
        payModelService.getAppAgentImage(composeHasLoading(this.mRootView), new NetModelCallback<AgentImagep>() { // from class: com.seven.movie.pay.mvp.presenter.PromotionMakeMoneyPresenter$getAppAgent$1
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

            public void onSuccess(@Nullable AgentImagep agentImagep) {
                PromotionMakeMoneyPresenter.access$getMRootView$p(PromotionMakeMoneyPresenter.this).getAgentImage(agentImagep);
            }
        });
    }
}
