package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.NobilityEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.INobilityOpenView */
/* loaded from: classes11.dex */
public interface INobilityOpenView extends BaseView {
    void onInitDataFail();

    void onInitDataSuccess(List<NobilityEntity> list);
}
