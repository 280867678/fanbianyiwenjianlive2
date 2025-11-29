package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.MyAccountEntity;

/* renamed from: com.slzhibo.library.ui.view.iview.IMyAccountView */
public interface IMyAccountView extends BaseView {
    void onUserOverFail();

    void onUserOverSuccess(MyAccountEntity myAccountEntity);
}
