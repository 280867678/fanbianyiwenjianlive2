package com.slzhibo.library.p115ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.WeekStarRankingEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IWeekStarRankingView */
/* loaded from: classes11.dex */
public interface IWeekStarRankingView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<WeekStarRankingEntity> list, boolean z);
}
