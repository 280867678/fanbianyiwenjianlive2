package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.LabelEntity;
import java.util.List;

/* loaded from: classes4.dex */
public interface IRankingTabView extends BaseView {
    void onRankConfigFail();

    void onRankConfigSuccess(List<LabelEntity> list);
}
