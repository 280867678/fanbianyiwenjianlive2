package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.model.MyAccountEntity;
import com.tomatolive.library.model.NobilityEntity;
import com.tomatolive.library.p400ui.view.iview.INobilityOpenOrderView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import java.util.Collections;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.presenter.NobilityOpenOrderPresenter */
/* loaded from: classes5.dex */
public class NobilityOpenOrderPresenter extends C14432a<INobilityOpenOrderView> {
    public NobilityOpenOrderPresenter(Context context, INobilityOpenOrderView iNobilityOpenOrderView) {
        super(context, iNobilityOpenOrderView);
    }

    public void getInitData(StateView stateView, boolean z) {
        addMapSubscription(this.mApiService.getNobilityListService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<List<NobilityEntity>>() { // from class: com.tomatolive.library.ui.presenter.NobilityOpenOrderPresenter.1
            public void onSuccess(List<NobilityEntity> list) {
                if (list != null) {
                    Collections.reverse(list);
                    ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onNobilityListSuccess(list);
                }
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onNobilityListFail();
            }
        }, stateView, z));
    }

    public void getUserOver() {
        addMapSubscription(this.mApiService.getQueryBalanceService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), new ResultCallBack<MyAccountEntity>() { // from class: com.tomatolive.library.ui.presenter.NobilityOpenOrderPresenter.2
            public void onSuccess(MyAccountEntity myAccountEntity) {
                if (myAccountEntity == null) {
                    ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onUserOverFail();
                } else {
                    ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onUserOverSuccess(myAccountEntity);
                }
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onUserOverFail();
            }
        }));
    }

    public void getNobilityBuy(String str, String str2, String str3, String str4) {
        addMapSubscription(this.mApiService.getNobilityBuyService(new RequestParams().getNobilityBuyParams(str, str2, str3, str4)), new HttpRxObserver(getContext(), new ResultCallBack<MyAccountEntity>() { // from class: com.tomatolive.library.ui.presenter.NobilityOpenOrderPresenter.3
            public void onSuccess(MyAccountEntity myAccountEntity) {
                if (myAccountEntity != null) {
                    ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onBuySuccess(myAccountEntity.getAccountBalance());
                }
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str5) {
                ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.getView()).onBuyFail(i);
            }
        }, true));
    }
}
