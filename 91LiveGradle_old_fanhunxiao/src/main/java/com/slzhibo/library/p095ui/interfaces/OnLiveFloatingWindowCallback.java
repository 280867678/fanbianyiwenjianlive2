package com.slzhibo.library.p095ui.interfaces;

import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.YYLinkApplyEntity;

/* renamed from: com.slzhibo.library.ui.interfaces.OnLiveFloatingWindowCallback */
public interface OnLiveFloatingWindowCallback {
    void onAdBannerClickListener(BannerEntity bannerEntity);

    void onHJProductWindowClickListener(boolean z, HJProductEntity hJProductEntity);

    void onLYBluetoothWindowClickListener();

    void onYYLinkWindowClickListener(YYLinkApplyEntity yYLinkApplyEntity);
}
