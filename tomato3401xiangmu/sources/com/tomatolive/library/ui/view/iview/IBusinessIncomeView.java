package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.GameEntity;
import java.util.List;

/* loaded from: classes4.dex */
public interface IBusinessIncomeView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<GameEntity> list, boolean z, boolean z2);

    void onIncomeAmountFail();

    void onIncomeAmountSuccess(String str);
}
