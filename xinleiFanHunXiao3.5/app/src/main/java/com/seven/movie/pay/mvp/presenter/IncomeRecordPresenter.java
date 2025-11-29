package com.seven.movie.pay.mvp.presenter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.pay.mvp.contract.IncomeRecordContract;
import com.seven.movie.pay.mvp.model.entity.rep.PromotionRecordp;
import com.seven.movie.pay.mvp.p097ui.adapter.IncomeAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
/* loaded from: classes2.dex */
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

    @Override // com.seven.movie.common.base.HLWBasePagePresenter
    protected void loadPageEnd() {
        super.loadPageEnd();
        boolean z = true;
        if (this.requestDataType == 1) {
            IncomeRecordContract.View view = (IncomeRecordContract.View) this.mRootView;
            if (this.mIncomeAdapter.getData().size() <= 0) {
                z = false;
            }
            view.showHeader(z);
        }
    }
}
