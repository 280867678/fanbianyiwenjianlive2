package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.HttpResultPageModel;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.model.AwardHistoryEntity;
import com.tomatolive.library.p400ui.view.iview.IAwardListView;
import com.tomatolive.library.p400ui.view.widget.StateView;

/* renamed from: com.tomatolive.library.ui.presenter.AwardHistoryPresenter */
/* loaded from: classes5.dex */
public class AwardHistoryPresenter extends C14432a<IAwardListView> {
    public AwardHistoryPresenter(Context context, IAwardListView iAwardListView) {
        super(context, iAwardListView);
    }

    public void getDataList(boolean z, String str, String str2, StateView stateView, int i, boolean z2, final boolean z3) {
        if (z) {
            addMapSubscription(this.mApiService.getAwardListService(new RequestParams().getAwardListParams(i)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<AwardHistoryEntity>>() { // from class: com.tomatolive.library.ui.presenter.AwardHistoryPresenter.1
                public void onSuccess(HttpResultPageModel<AwardHistoryEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IAwardListView) AwardHistoryPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z3);
                    }
                }

                @Override // com.tomatolive.library.http.ResultCallBack
                public void onError(int i2, String str3) {
                    ((IAwardListView) AwardHistoryPresenter.this.getView()).onDataListFail(z3);
                }
            }, stateView, z2));
        } else {
            addMapSubscription(this.mApiService.getGivenAwardListService(new RequestParams().getGivenAwardHistoryInfoParams(str, str2, i)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<AwardHistoryEntity>>() { // from class: com.tomatolive.library.ui.presenter.AwardHistoryPresenter.2
                public void onSuccess(HttpResultPageModel<AwardHistoryEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IAwardListView) AwardHistoryPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z3);
                    }
                }

                @Override // com.tomatolive.library.http.ResultCallBack
                public void onError(int i2, String str3) {
                    ((IAwardListView) AwardHistoryPresenter.this.getView()).onDataListFail(z3);
                }
            }, stateView, z2));
        }
    }
}
