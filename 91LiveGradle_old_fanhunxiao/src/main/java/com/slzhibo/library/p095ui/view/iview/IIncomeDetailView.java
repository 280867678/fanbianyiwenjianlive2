package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.IncomeEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IIncomeDetailView */
public interface IIncomeDetailView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<? extends IncomeEntity> list, boolean z, boolean z2, String str);
}
