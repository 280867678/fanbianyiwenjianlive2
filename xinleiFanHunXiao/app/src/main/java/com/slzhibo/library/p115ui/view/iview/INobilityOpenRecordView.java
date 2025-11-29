package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.INobilityOpenRecordView */
/* loaded from: classes11.dex */
public interface INobilityOpenRecordView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<NobilityOpenRecordEntity> list, boolean z, boolean z2);
}
