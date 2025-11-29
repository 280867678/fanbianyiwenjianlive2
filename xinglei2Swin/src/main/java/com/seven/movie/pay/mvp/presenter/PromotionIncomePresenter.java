package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.entity.MyListBean;
import com.seven.movie.commonsdk.core.RouterHub.PayComponent;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.contract.PromotionIncomeContract.Model;
import com.seven.movie.pay.mvp.contract.PromotionIncomeContract.View;
import com.seven.movie.pay.mvp.model.data.AgentPermissionDataHelper;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ActivityScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\bJ\u000e\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tJ\u0012\u0010\u0015\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/seven/movie/pay/mvp/presenter/PromotionIncomePresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/pay/mvp/contract/PromotionIncomeContract$Model;", "Lcom/seven/movie/pay/mvp/contract/PromotionIncomeContract$View;", "model", "rootView", "(Lcom/seven/movie/pay/mvp/contract/PromotionIncomeContract$Model;Lcom/seven/movie/pay/mvp/contract/PromotionIncomeContract$View;)V", "icons", "", "", "getIcons", "()Ljava/util/List;", "setIcons", "(Ljava/util/List;)V", "mPayModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getAppAgentIncome", "", "getData", "Lcom/seven/movie/commonres/entity/MyListBean;", "position", "init", "dataIntent", "Landroid/content/Intent;", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PromotionIncomePresenter extends HLWBasePresenter<Model, View> {
    @NotNull
    private List<Integer> icons = CollectionsKt__CollectionsKt.listOf(new Integer[]{Integer.valueOf(R.mipmap.agent_prefor_level_1), Integer.valueOf(R.mipmap.agent_prefor_level_2), Integer.valueOf(R.mipmap.agent_prefor_level_3), Integer.valueOf(R.mipmap.agent_prefor_level_4), Integer.valueOf(R.mipmap.agent_prefor_level_5), Integer.valueOf(R.mipmap.agent_prefor_level_6)});
    private PayModelService mPayModelService;

    @Inject
    public PromotionIncomePresenter(@NotNull Model model, @NotNull View view) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "rootView");
        super(model, view);
    }

    @NotNull
    public final List<Integer> getIcons() {
        return this.icons;
    }

    public final void setIcons(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.icons = list;
    }

    public void init(@Nullable Intent intent) {
        this.mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(PayComponent.PAY_MODEL_SERVICE);
        super.init(intent);
        getAppAgentIncome();
    }

    private final void getAppAgentIncome() {
        PayModelService payModelService = this.mPayModelService;
        if (payModelService != null) {
            payModelService.getAppAgentIncome(composeHasLoading(this.mRootView), new PromotionIncomePresenter$getAppAgentIncome$1(this));
        }
    }

    public final int getIcons(int i) {
        return ((Number) this.icons.get(i - 1)).intValue();
    }

    @NotNull
    public final List<MyListBean> getData() {
        AgentPermissionDataHelper agentPermissionDataHelper = new AgentPermissionDataHelper();
        agentPermissionDataHelper.initData();
        return agentPermissionDataHelper.getData();
    }
}
