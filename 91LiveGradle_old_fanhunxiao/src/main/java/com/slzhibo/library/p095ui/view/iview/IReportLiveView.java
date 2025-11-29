package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.ReportTypeEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IReportLiveView */
public interface IReportLiveView extends BaseView {
    void onReportSuccess();

    void onReportTypeListSuccess(List<ReportTypeEntity> list);
}
