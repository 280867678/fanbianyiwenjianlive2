package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.INobilityOpenRecordView */
public interface INobilityOpenRecordView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<NobilityOpenRecordEntity> list, boolean z, boolean z2);
}
