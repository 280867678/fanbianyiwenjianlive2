package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.ExpenseMenuEntity;
import com.tomatolive.library.model.IncomeEntity;
import java.util.List;

/* loaded from: classes2.dex */
public interface IConsumeView extends BaseView {
    void onDataListSuccess(List<IncomeEntity> list, ExpenseMenuEntity expenseMenuEntity);
}
