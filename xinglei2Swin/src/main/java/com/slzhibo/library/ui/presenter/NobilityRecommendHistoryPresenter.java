package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.NobilityRecommendHistoryEntity;
import com.slzhibo.library.ui.view.iview.INobilityRecommendHistoryView;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.ArrayList;
import java.util.List;

public class NobilityRecommendHistoryPresenter extends BasePresenter<INobilityRecommendHistoryView> {
    public NobilityRecommendHistoryPresenter(Context context, INobilityRecommendHistoryView iNobilityRecommendHistoryView) {
        super(context, iNobilityRecommendHistoryView);
    }

    public void getDataList(StateView stateView, int i, boolean z, final boolean z2) {
        addMapSubscription(this.mApiService.getNobilityRecommendListtService(new RequestParams().getPageListParams(i)), new HttpRxObserver(getContext(), new ResultCallBack<HttpResultPageModel<NobilityRecommendHistoryEntity>>() {
            public void onSuccess(HttpResultPageModel<NobilityRecommendHistoryEntity> httpResultPageModel) {
                if (httpResultPageModel != null) {
                    ((INobilityRecommendHistoryView) NobilityRecommendHistoryPresenter.this.getView()).onDataListSuccess(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), z2);
                }
            }

            public void onError(int i, String str) {
                ((INobilityRecommendHistoryView) NobilityRecommendHistoryPresenter.this.getView()).onDataListFail(z2);
            }
        }, stateView, z));
    }

    private List<NobilityRecommendHistoryEntity> getList() {
        List<NobilityRecommendHistoryEntity> arrayList = new ArrayList();
        for (int i = 0; i < 10; i++) {
            NobilityRecommendHistoryEntity nobilityRecommendHistoryEntity = new NobilityRecommendHistoryEntity();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("安卓用户0001");
            stringBuilder.append(i);
            nobilityRecommendHistoryEntity.anchorName = stringBuilder.toString();
            nobilityRecommendHistoryEntity.createTime = "1568801780";
            nobilityRecommendHistoryEntity.startTime = "10:00";
            nobilityRecommendHistoryEntity.endTime = "16:00";
            stringBuilder = new StringBuilder();
            String str = "";
            stringBuilder.append(str);
            stringBuilder.append(i);
            nobilityRecommendHistoryEntity.anonymous = stringBuilder.toString();
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(i);
            nobilityRecommendHistoryEntity.status = stringBuilder.toString();
            arrayList.add(nobilityRecommendHistoryEntity);
        }
        return arrayList;
    }
}
