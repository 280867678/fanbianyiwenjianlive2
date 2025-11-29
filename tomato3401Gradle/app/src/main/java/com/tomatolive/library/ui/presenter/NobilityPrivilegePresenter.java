package com.tomatolive.library.ui.presenter;

import android.content.Context;
import com.tomatolive.library.base.BasePresenter;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.model.MyNobilityEntity;
import com.tomatolive.library.ui.view.iview.INobilityPrivilegeView;
import com.tomatolive.library.ui.view.widget.StateView;

/* loaded from: classes4.dex */
public class NobilityPrivilegePresenter extends BasePresenter<INobilityPrivilegeView> {
    public NobilityPrivilegePresenter(Context context, INobilityPrivilegeView iNobilityPrivilegeView) {
        super(context, iNobilityPrivilegeView);
    }

    public void getInitData(StateView stateView) {
        addMapSubscription(this.mApiService.getMyNobilityService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), (ResultCallBack) new ResultCallBack<MyNobilityEntity>() { // from class: com.tomatolive.library.ui.presenter.NobilityPrivilegePresenter.1
            public void onSuccess(MyNobilityEntity myNobilityEntity) {
                if (myNobilityEntity != null) {
                    ((INobilityPrivilegeView) NobilityPrivilegePresenter.this.getView()).onDataSuccess(myNobilityEntity);
                }
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((INobilityPrivilegeView) NobilityPrivilegePresenter.this.getView()).onDataFail();
            }
        }, stateView, true));
    }

    public void setEnterHide(final boolean z) {
        addMapSubscription(this.mApiService.getEnterHideService(new RequestParams().getNobilityEnterHideParams(z)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.presenter.NobilityPrivilegePresenter.2
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                if (obj != null) {
                    ((INobilityPrivilegeView) NobilityPrivilegePresenter.this.getView()).onEnterHideSuccess(z);
                }
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((INobilityPrivilegeView) NobilityPrivilegePresenter.this.getView()).onEnterHideFail(str);
            }
        }));
    }
}
