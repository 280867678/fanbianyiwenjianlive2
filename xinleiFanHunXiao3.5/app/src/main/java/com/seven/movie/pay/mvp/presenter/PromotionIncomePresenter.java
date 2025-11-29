package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.bean.rep.AppAgentIncomep;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.PromotionIncomeContract;
import com.seven.movie.pay.mvp.model.data.AgentPermissionDataHelper;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\bJ\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tJ\u0012\u0010\u0015\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m104d2 = {"Lcom/seven/movie/pay/mvp/presenter/PromotionIncomePresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/pay/mvp/contract/PromotionIncomeContract$Model;", "Lcom/seven/movie/pay/mvp/contract/PromotionIncomeContract$View;", "model", "rootView", "(Lcom/seven/movie/pay/mvp/contract/PromotionIncomeContract$Model;Lcom/seven/movie/pay/mvp/contract/PromotionIncomeContract$View;)V", "icons", "", "", "getIcons", "()Ljava/util/List;", "setIcons", "(Ljava/util/List;)V", "mPayModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getAppAgentIncome", "", "getData", "Lcom/seven/movie/commonres/entity/MyListBean;", "position", "init", "dataIntent", "Landroid/content/Intent;", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes2.dex */
public final class PromotionIncomePresenter extends HLWBasePresenter<PromotionIncomeContract.Model, PromotionIncomeContract.View> {
    @NotNull
    private List<Integer> icons;
    private PayModelService mPayModelService;

    public static final /* synthetic */ PromotionIncomeContract.View access$getMRootView$p(PromotionIncomePresenter promotionIncomePresenter) {
        return (PromotionIncomeContract.View) promotionIncomePresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PromotionIncomePresenter(@NotNull PromotionIncomeContract.Model model, @NotNull PromotionIncomeContract.View rootView) {
        super(model, rootView);
        List<Integer> listOf;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        listOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(C5080R.mipmap.agent_prefor_level_1), Integer.valueOf(C5080R.mipmap.agent_prefor_level_2), Integer.valueOf(C5080R.mipmap.agent_prefor_level_3), Integer.valueOf(C5080R.mipmap.agent_prefor_level_4), Integer.valueOf(C5080R.mipmap.agent_prefor_level_5), Integer.valueOf(C5080R.mipmap.agent_prefor_level_6)});
        this.icons = listOf;
    }

    @NotNull
    public final List<Integer> getIcons() {
        return this.icons;
    }

    public final void setIcons(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.icons = list;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        this.mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);
        super.init(intent);
        getAppAgentIncome();
    }

    private final void getAppAgentIncome() {
        PayModelService payModelService = this.mPayModelService;
        if (payModelService != null) {
            payModelService.getAppAgentIncome(composeHasLoading(this.mRootView), new NetModelCallback<AppAgentIncomep>() { // from class: com.seven.movie.pay.mvp.presenter.PromotionIncomePresenter$getAppAgentIncome$1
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

                public void onSuccess(@Nullable AppAgentIncomep appAgentIncomep) {
                    PromotionIncomePresenter.access$getMRootView$p(PromotionIncomePresenter.this).setAppAgentIncome(appAgentIncomep);
                }
            });
        }
    }

    public final int getIcons(int i) {
        return this.icons.get(i - 1).intValue();
    }

    @NotNull
    public final List<MyListBean> getData() {
        AgentPermissionDataHelper agentPermissionDataHelper = new AgentPermissionDataHelper();
        agentPermissionDataHelper.initData();
        return agentPermissionDataHelper.getData();
    }
}
