package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.model.ExpenseMenuEntity;
import com.tomatolive.library.p400ui.view.iview.IConsumeView;
import com.tomatolive.library.p400ui.view.widget.StateView;

/* renamed from: com.tomatolive.library.ui.presenter.ConsumePresenter */
/* loaded from: classes5.dex */
public class ConsumePresenter extends C14432a<IConsumeView> {
    public ConsumePresenter(Context context, IConsumeView iConsumeView) {
        super(context, iConsumeView);
    }

    public void getDataList(StateView stateView, boolean z, String str) {
        addMapSubscription(this.mApiService.getExpenseStatisticsService(new RequestParams().getIncomeConsumeParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<ExpenseMenuEntity>() { // from class: com.tomatolive.library.ui.presenter.ConsumePresenter.1
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str2) {
            }

            public void onSuccess(ExpenseMenuEntity expenseMenuEntity) {
                if (expenseMenuEntity != null) {
                    ((IConsumeView) ConsumePresenter.this.getView()).onDataListSuccess(expenseMenuEntity);
                }
            }
        }, stateView, z));
    }
}
