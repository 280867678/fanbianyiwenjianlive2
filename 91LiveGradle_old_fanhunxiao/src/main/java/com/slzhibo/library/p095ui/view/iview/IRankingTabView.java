package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.LabelEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IRankingTabView */
public interface IRankingTabView extends BaseView {
    void onRankConfigFail();

    void onRankConfigSuccess(List<LabelEntity> list);
}
