package com.slzhibo.library.p095ui.view.iview;

import com.slzhibo.library.base.BaseView;
import com.slzhibo.library.model.HJShopEntity;

/* renamed from: com.slzhibo.library.ui.view.iview.IHJApplyOpenView */
public interface IHJApplyOpenView extends BaseView {
    void onApplyOpenFail();

    void onApplyOpenSuccess();

    void onShopAuthInfoFail();

    void onShopAuthInfoSuccess(HJShopEntity hJShopEntity);
}
