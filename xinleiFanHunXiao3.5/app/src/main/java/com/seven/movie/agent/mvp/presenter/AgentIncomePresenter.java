package com.seven.movie.agent.mvp.presenter;

import android.content.Intent;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.adapter.AgentIncomeAdapter;
import com.seven.movie.agent.mvp.contract.AgentIncomeContract;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.pay.bean.rep.AgentIncomeDetailp;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u000e\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\fH\u0014J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\u0010\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0013H\u0014R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m104d2 = {"Lcom/seven/movie/agent/mvp/presenter/AgentIncomePresenter;", "Lcom/seven/movie/common/base/HLWBasePagePresenter;", "Lcom/seven/movie/agent/mvp/contract/AgentIncomeContract$Model;", "Lcom/seven/movie/agent/mvp/contract/AgentIncomeContract$View;", "", "Lcom/seven/movie/commonservice/pay/bean/rep/AgentIncomeDetailp;", "model", "rootView", "(Lcom/seven/movie/agent/mvp/contract/AgentIncomeContract$Model;Lcom/seven/movie/agent/mvp/contract/AgentIncomeContract$View;)V", "mPayModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "exePageRequest", "Lio/reactivex/Observable;", "init", "", "dataIntent", "Landroid/content/Intent;", "loadPageEnd", "providerAdapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
@ActivityScope
/* loaded from: classes9.dex */
public final class AgentIncomePresenter extends HLWBasePagePresenter<AgentIncomeContract.Model, AgentIncomeContract.View, List<? extends AgentIncomeDetailp>> {
    private PayModelService mPayModelService;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public AgentIncomePresenter(@NotNull AgentIncomeContract.Model model, @NotNull AgentIncomeContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        this.mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);
        super.init(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @NotNull
    protected BaseQuickAdapter<?, ?> providerAdapter() {
        return new AgentIncomeAdapter();
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    @Nullable
    protected Observable<?> exePageRequest() {
        PayModelService payModelService = this.mPayModelService;
        if (payModelService != null) {
            return payModelService.getAppAgentIncomeDetail(this.mPageEngine.getmPage());
        }
        return null;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected void loadPageEnd() {
        super.loadPageEnd();
        this.mStatusViewUse.showNoNextPage(6);
    }
}
