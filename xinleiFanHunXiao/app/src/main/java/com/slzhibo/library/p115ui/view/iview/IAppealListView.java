package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.AppealHistoryEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IAppealListView */
/* loaded from: classes11.dex */
public interface IAppealListView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<AppealHistoryEntity> list, boolean z, boolean z2);
}
