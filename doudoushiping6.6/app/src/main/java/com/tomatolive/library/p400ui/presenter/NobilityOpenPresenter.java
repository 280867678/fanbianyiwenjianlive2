package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.model.NobilityEntity;
import com.tomatolive.library.p400ui.view.iview.INobilityOpenView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.presenter.NobilityOpenPresenter */
/* loaded from: classes5.dex */
public class NobilityOpenPresenter extends C14432a<INobilityOpenView> {
    public NobilityOpenPresenter(Context context, INobilityOpenView iNobilityOpenView) {
        super(context, iNobilityOpenView);
    }

    public void getInitData(StateView stateView) {
        addMapSubscription(this.mApiService.getNobilityListService(new RequestParams().getDefaultParams()), new HttpRxObserver(getContext(), (ResultCallBack) new ResultCallBack<List<NobilityEntity>>() { // from class: com.tomatolive.library.ui.presenter.NobilityOpenPresenter.1
            public void onSuccess(List<NobilityEntity> list) {
                if (list != null) {
                    ((INobilityOpenView) NobilityOpenPresenter.this.getView()).onInitDataSuccess(list);
                }
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
                ((INobilityOpenView) NobilityOpenPresenter.this.getView()).onInitDataFail();
            }
        }, stateView, true));
    }
}
