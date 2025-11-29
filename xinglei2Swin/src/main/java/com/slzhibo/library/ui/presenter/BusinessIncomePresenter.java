package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.GameEntity;
import com.slzhibo.library.ui.view.iview.IBusinessIncomeView;
import com.slzhibo.library.ui.view.widget.StateView;

public class BusinessIncomePresenter extends BasePresenter<IBusinessIncomeView> {
    public BusinessIncomePresenter(Context context, IBusinessIncomeView iBusinessIncomeView) {
        super(context, iBusinessIncomeView);
    }

    public void sendDataListRequest(StateView stateView, boolean z, String str, String str2, int i, final boolean z2, boolean z3) {
        str = new RequestParams().getDatePageParams(str, str2, i, 100);
        if (z3) {
            addMapSubscription(this.mApiService.gameClanAdminIncomeListService(str), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<GameEntity>>() {
                public void onSuccess(HttpResultPageModel<GameEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IBusinessIncomeView) BusinessIncomePresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                    }
                }

                public void onError(int i, String str) {
                    ((IBusinessIncomeView) BusinessIncomePresenter.this.getView()).onDataListFail(z2);
                }
            }, stateView, z));
        } else {
            addMapSubscription(this.mApiService.gameAnchorIncomeListService(str), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<GameEntity>>() {
                public void onSuccess(HttpResultPageModel<GameEntity> httpResultPageModel) {
                    if (httpResultPageModel != null) {
                        ((IBusinessIncomeView) BusinessIncomePresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                    }
                }

                public void onError(int i, String str) {
                    ((IBusinessIncomeView) BusinessIncomePresenter.this.getView()).onDataListFail(z2);
                }
            }, stateView, z));
        }
    }

    public void sendIncomeAmountRequest(String str, String str2, boolean z) {
        str = new RequestParams().getDateParams(str, str2);
        if (z) {
            addMapSubscription(this.mApiService.gameClanAdminIncomeService(str), new HttpRxObserver(getContext(), new ResultCallBack<GameEntity>() {
                public void onSuccess(GameEntity gameEntity) {
                    if (gameEntity != null) {
                        ((IBusinessIncomeView) BusinessIncomePresenter.this.getView()).onIncomeAmountSuccess(gameEntity.incomeAmount);
                    }
                }

                public void onError(int i, String str) {
                    ((IBusinessIncomeView) BusinessIncomePresenter.this.getView()).onIncomeAmountFail();
                }
            }));
        } else {
            addMapSubscription(this.mApiService.gameAnchorIncomeService(str), new HttpRxObserver(getContext(), new ResultCallBack<GameEntity>() {
                public void onSuccess(GameEntity gameEntity) {
                    if (gameEntity != null) {
                        ((IBusinessIncomeView) BusinessIncomePresenter.this.getView()).onIncomeAmountSuccess(gameEntity.incomeAmount);
                    }
                }

                public void onError(int i, String str) {
                    ((IBusinessIncomeView) BusinessIncomePresenter.this.getView()).onIncomeAmountFail();
                }
            }));
        }
    }
}
