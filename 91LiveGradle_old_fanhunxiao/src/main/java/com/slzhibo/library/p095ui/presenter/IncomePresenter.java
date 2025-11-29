package com.slzhibo.library.p095ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.IncomeMenuEntity;
import com.slzhibo.library.p095ui.view.iview.IIncomeView;
import com.slzhibo.library.p095ui.view.widget.StateView;

/* renamed from: com.slzhibo.library.ui.presenter.IncomePresenter */
public class IncomePresenter extends BasePresenter<IIncomeView> {
    public IncomePresenter(Context context, IIncomeView iIncomeView) {
        super(context, iIncomeView);
    }

    public void getDataList(StateView stateView, boolean z, String str) {
        addMapSubscription(this.mApiService.getIncomeStatisticsService(new RequestParams().getIncomeConsumeParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<IncomeMenuEntity>() {
            /* class com.slzhibo.library.p095ui.presenter.IncomePresenter.C33041 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(IncomeMenuEntity incomeMenuEntity) {
                if (incomeMenuEntity != null) {
                    ((IIncomeView) IncomePresenter.this.getView()).onDataListSuccess(incomeMenuEntity);
                }
            }
        }, stateView, z));
    }
}
