package com.slzhibo.library.p095ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MyNobilityEntity;
import com.slzhibo.library.p095ui.view.iview.INobilityPrivilegeView;
import com.slzhibo.library.p095ui.view.widget.StateView;

/* renamed from: com.slzhibo.library.ui.presenter.NobilityPrivilegePresenter */
public class NobilityPrivilegePresenter extends BasePresenter<INobilityPrivilegeView> {
    public NobilityPrivilegePresenter(Context context, INobilityPrivilegeView iNobilityPrivilegeView) {
        super(context, iNobilityPrivilegeView);
    }

    public void getInitData(StateView stateView) {
        addMapSubscription(this.mApiService.getMyNobilityService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), (ResultCallBack) new ResultCallBack<MyNobilityEntity>() {
            /* class com.slzhibo.library.p095ui.presenter.NobilityPrivilegePresenter.C33221 */

            public void onSuccess(MyNobilityEntity myNobilityEntity) {
                if (myNobilityEntity != null) {
                    ((INobilityPrivilegeView) NobilityPrivilegePresenter.this.getView()).onDataSuccess(myNobilityEntity);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((INobilityPrivilegeView) NobilityPrivilegePresenter.this.getView()).onDataFail();
            }
        }, stateView, true));
    }

    public void setEnterHide(final boolean z) {
        addMapSubscription(this.mApiService.getEnterHideService(new RequestParams().getNobilityEnterHideParams(z)), new HttpRxObserver(getContext(), new ResultCallBack<Object>() {
            /* class com.slzhibo.library.p095ui.presenter.NobilityPrivilegePresenter.C33232 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                if (obj != null) {
                    ((INobilityPrivilegeView) NobilityPrivilegePresenter.this.getView()).onEnterHideSuccess(z);
                }
            }

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((INobilityPrivilegeView) NobilityPrivilegePresenter.this.getView()).onEnterHideFail(str);
            }
        }));
    }
}
