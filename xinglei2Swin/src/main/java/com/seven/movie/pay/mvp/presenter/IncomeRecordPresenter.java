package com.seven.movie.pay.mvp.presenter;

import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePagePresenter;
import com.seven.movie.pay.mvp.contract.IncomeRecordContract.Model;
import com.seven.movie.pay.mvp.contract.IncomeRecordContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.PromotionRecordp;
import com.seven.movie.pay.mvp.ui.adapter.IncomeAdapter;
import io.reactivex.Observable;
import java.util.List;
import javax.inject.Inject;

@FragmentScope
public class IncomeRecordPresenter extends HLWBasePagePresenter<Model, View, List<PromotionRecordp>> {
    private IncomeAdapter mIncomeAdapter;

    @Inject
    public IncomeRecordPresenter(Model model, View view) {
        super(model, view);
    }

    protected BaseQuickAdapter providerAdapter() {
        this.mIncomeAdapter = new IncomeAdapter();
        return this.mIncomeAdapter;
    }

    protected Observable exePageRequest() {
        return ((Model) this.mModel).getRecordInfo(this.mPageEngine.getmPage());
    }

    protected void loadPageEnd() {
        super.loadPageEnd();
        boolean z = true;
        if (this.requestDataType == 1) {
            View view = (View) this.mRootView;
            if (this.mIncomeAdapter.getData().size() <= 0) {
                z = false;
            }
            view.showHeader(z);
        }
    }
}
