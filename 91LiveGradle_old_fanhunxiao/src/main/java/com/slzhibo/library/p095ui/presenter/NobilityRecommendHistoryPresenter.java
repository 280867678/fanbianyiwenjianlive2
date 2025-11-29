package com.slzhibo.library.p095ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.NobilityRecommendHistoryEntity;
import com.slzhibo.library.p095ui.view.iview.INobilityRecommendHistoryView;
import com.slzhibo.library.p095ui.view.widget.StateView;

/* renamed from: com.slzhibo.library.ui.presenter.NobilityRecommendHistoryPresenter */
public class NobilityRecommendHistoryPresenter extends BasePresenter<INobilityRecommendHistoryView> {
    public NobilityRecommendHistoryPresenter(Context context, INobilityRecommendHistoryView iNobilityRecommendHistoryView) {
        super(context, iNobilityRecommendHistoryView);
    }

    public void getDataList(StateView stateView, int i, boolean z, final boolean z2) {
        addMapSubscription(this.mApiService.getNobilityRecommendListtService(new RequestParams().getPageListParams(i)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<NobilityRecommendHistoryEntity>>() {
            /* class com.slzhibo.library.p095ui.presenter.NobilityRecommendHistoryPresenter.C33241 */

            public void onSuccess(HttpResultPageModel<NobilityRecommendHistoryEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((INobilityRecommendHistoryView) NobilityRecommendHistoryPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((INobilityRecommendHistoryView) NobilityRecommendHistoryPresenter.this.getView()).onDataListFail(z2);
            }
        }, stateView, z));
    }
}
