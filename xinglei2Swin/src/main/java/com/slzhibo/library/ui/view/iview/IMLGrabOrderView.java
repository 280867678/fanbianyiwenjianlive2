package com.slzhibo.library.ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.MLGrabOrderEntity;

public interface IMLGrabOrderView extends BaseView {
    void onDataListFail();

    void onDataListSuccess(MLGrabOrderEntity mLGrabOrderEntity);
}
