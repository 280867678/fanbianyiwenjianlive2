package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.IncomeEntity;
import java.util.List;

/* loaded from: classes2.dex */
public interface IIncomeDetailView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<IncomeEntity> list, boolean z, boolean z2, String str);
}
