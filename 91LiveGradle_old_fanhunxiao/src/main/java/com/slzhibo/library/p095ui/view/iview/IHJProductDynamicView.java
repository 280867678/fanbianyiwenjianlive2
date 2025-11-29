package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.HJProductSectionEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.iview.IHJProductDynamicView */
public interface IHJProductDynamicView extends BaseView {
    void onDataListFail(boolean z);

    void onDataListSuccess(List<HJProductSectionEntity> list, boolean z, boolean z2);
}
