package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.model.IncomeMenuEntity;
import com.tomatolive.library.p400ui.view.iview.IIncomeView;
import com.tomatolive.library.p400ui.view.widget.StateView;

/* renamed from: com.tomatolive.library.ui.presenter.IncomePresenter */
/* loaded from: classes5.dex */
public class IncomePresenter extends C14432a<IIncomeView> {
    public IncomePresenter(Context context, IIncomeView iIncomeView) {
        super(context, iIncomeView);
    }

    public void getDataList(StateView stateView, boolean z, String str) {
        addMapSubscription(this.mApiService.getIncomeStatisticsService(new RequestParams().getIncomeConsumeParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<IncomeMenuEntity>() { // from class: com.tomatolive.library.ui.presenter.IncomePresenter.1
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str2) {
            }

            public void onSuccess(IncomeMenuEntity incomeMenuEntity) {
                if (incomeMenuEntity != null) {
                    ((IIncomeView) IncomePresenter.this.getView()).onDataListSuccess(incomeMenuEntity);
                }
            }
        }, stateView, z));
    }
}
