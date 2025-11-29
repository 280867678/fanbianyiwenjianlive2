package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.AppealHistoryEntity;
import java.util.List;

/* loaded from: classes4.dex */
public interface IAppealListView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<AppealHistoryEntity> list, boolean z, boolean z2);
}
