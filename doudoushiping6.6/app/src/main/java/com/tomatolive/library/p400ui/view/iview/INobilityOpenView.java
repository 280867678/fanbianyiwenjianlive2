package com.tomatolive.library.p400ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.NobilityEntity;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.view.iview.INobilityOpenView */
/* loaded from: classes5.dex */
public interface INobilityOpenView extends BaseView {
    void onInitDataFail();

    void onInitDataSuccess(List<NobilityEntity> list);
}
