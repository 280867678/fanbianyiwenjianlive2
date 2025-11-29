package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.MyClanEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IMyClanView */
public interface IMyClanView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<MyClanEntity> list, boolean z, boolean z2);
}
