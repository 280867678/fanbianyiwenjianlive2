package com.seven.movie.agent.mvp.presenter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.agent.mvp.adapter.IncomeAdapter;
import com.seven.movie.agent.mvp.contract.IncomeRecordContract;
import com.seven.movie.agent.mvp.model.rep.PromotionRecordp;
import com.seven.movie.common.base.HLWBasePagePresenter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes9.dex */
public class IncomeRecordPresenter extends HLWBasePagePresenter<IncomeRecordContract.Model, IncomeRecordContract.View, List<PromotionRecordp>> {
    private IncomeAdapter mIncomeAdapter;

    @Inject
    public IncomeRecordPresenter(IncomeRecordContract.Model model, IncomeRecordContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected BaseQuickAdapter providerAdapter() {
        this.mIncomeAdapter = new IncomeAdapter();
        return this.mIncomeAdapter;
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected Observable exePageRequest() {
        return ((IncomeRecordContract.Model) this.mModel).getRecordInfo(this.mPageEngine.getmPage());
    }
}
