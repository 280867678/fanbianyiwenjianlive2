package com.slzhibo.library.p115ui.interfaces;

import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.MyAccountEntity;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.interfaces.OnHJProductCallback */
/* loaded from: classes10.dex */
public interface OnHJProductCallback {
    void onBuyProductClickListener();

    void onBuyProductSuccessCallback(MyAccountEntity myAccountEntity);

    void onCompleteEditProductCallback(boolean z, List<HJProductEntity> list);

    void onCompleteManageProductCallback();

    void onProductOperationListener(int i);
}
