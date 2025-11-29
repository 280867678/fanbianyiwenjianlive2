package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.WeekStarRankingEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IWeekStarRankingView */
public interface IWeekStarRankingView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<WeekStarRankingEntity> list, boolean z);
}
