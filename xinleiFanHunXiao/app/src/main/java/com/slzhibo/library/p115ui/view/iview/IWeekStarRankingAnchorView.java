package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.WeekStarAnchorEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IWeekStarRankingAnchorView */
/* loaded from: classes11.dex */
public interface IWeekStarRankingAnchorView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<WeekStarAnchorEntity> list, boolean z);

    void onUserRankingFail();

    void onUserRankingSuccess(WeekStarAnchorEntity weekStarAnchorEntity);
}
