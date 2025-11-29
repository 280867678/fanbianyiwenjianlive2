package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.NobilityRecommendHistoryEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.INobilityRecommendHistoryView */
public interface INobilityRecommendHistoryView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<NobilityRecommendHistoryEntity> list, boolean z, boolean z2);
}
