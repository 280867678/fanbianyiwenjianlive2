package com.slzhibo.library.p095ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p095ui.view.iview.IDedicateTopView;
import com.slzhibo.library.p095ui.view.widget.StateView;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.presenter.DedicateTopPresenter */
public class DedicateTopPresenter extends BasePresenter<IDedicateTopView> {
    public DedicateTopPresenter(Context context, IDedicateTopView iDedicateTopView) {
        super(context, iDedicateTopView);
    }

    public void getDataList(StateView stateView, String str, int i, boolean z, final boolean z2) {
        addMapSubscription(this.mApiService.getDedicateTopListService(new RequestParams().getContributionListParams(str)), new HttpRxObserver(getContext(), new ResultCallBack<List<AnchorEntity>>() {
            /* class com.slzhibo.library.p095ui.presenter.DedicateTopPresenter.C32471 */

            @Override // com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(List<AnchorEntity> list) {
                if (list != null) {
                    ((IDedicateTopView) DedicateTopPresenter.this.getView()).onDataListSuccess(list, false, z2);
                }
            }
        }, stateView, z));
    }
}
