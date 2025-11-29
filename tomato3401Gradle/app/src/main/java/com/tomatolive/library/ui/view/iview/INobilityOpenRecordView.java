package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.NobilityOpenRecordEntity;
import java.util.List;

/* loaded from: classes4.dex */
public interface INobilityOpenRecordView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<NobilityOpenRecordEntity> list, boolean z, boolean z2);
}
