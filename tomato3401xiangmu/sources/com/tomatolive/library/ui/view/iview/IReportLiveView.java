package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.ReportTypeEntity;
import java.util.List;

/* loaded from: classes4.dex */
public interface IReportLiveView extends BaseView {
    void onReportSuccess();

    void onReportTypeListSuccess(List<ReportTypeEntity> list);
}
