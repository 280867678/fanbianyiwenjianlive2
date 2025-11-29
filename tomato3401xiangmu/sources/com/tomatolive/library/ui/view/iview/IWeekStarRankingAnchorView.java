package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.WeekStarAnchorEntity;
import java.util.List;

/* loaded from: classes4.dex */
public interface IWeekStarRankingAnchorView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<WeekStarAnchorEntity> list, boolean z);

    void onUserRankingFail();

    void onUserRankingSuccess(WeekStarAnchorEntity weekStarAnchorEntity);
}
