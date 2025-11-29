package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.IncomeEntity;
import com.tomatolive.library.model.IncomeMenuEntity;
import java.util.List;

/* loaded from: classes2.dex */
public interface IIncomeView extends BaseView {
    void onDataListSuccess(List<IncomeEntity> list, IncomeMenuEntity incomeMenuEntity);
}
