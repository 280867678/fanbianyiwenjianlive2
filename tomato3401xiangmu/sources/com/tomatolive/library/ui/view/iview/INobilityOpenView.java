package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.NobilityEntity;
import java.util.List;

/* loaded from: classes4.dex */
public interface INobilityOpenView extends BaseView {
    void onInitDataFail();

    void onInitDataSuccess(List<NobilityEntity> list);
}
