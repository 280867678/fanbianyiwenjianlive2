package com.tomatolive.library.ui.view.iview;

import com.tomatolive.library.base.BaseView;
import com.tomatolive.library.model.MyAccountEntity;

/* loaded from: classes4.dex */
public interface IMyAccountView extends BaseView {
    void onUserOverFail();

    void onUserOverSuccess(MyAccountEntity myAccountEntity);
}
