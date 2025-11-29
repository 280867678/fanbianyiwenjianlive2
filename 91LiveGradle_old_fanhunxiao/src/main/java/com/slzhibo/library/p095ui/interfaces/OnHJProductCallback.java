package com.slzhibo.library.p095ui.interfaces;

import com.slzhibo.library.model.MyAccountEntity;

/* renamed from: com.slzhibo.library.ui.interfaces.OnHJProductCallback */
public interface OnHJProductCallback {
    void onBuyProductClickListener();

    void onBuyProductSuccessCallback(MyAccountEntity myAccountEntity);

    void onProductOperationListener(int i);
}
