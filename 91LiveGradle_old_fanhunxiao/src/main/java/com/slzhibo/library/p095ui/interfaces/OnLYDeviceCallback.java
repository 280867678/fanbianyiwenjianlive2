package com.slzhibo.library.p095ui.interfaces;

import com.slzhibo.library.model.LYModelDataEntity;

/* renamed from: com.slzhibo.library.ui.interfaces.OnLYDeviceCallback */
public interface OnLYDeviceCallback {
    void onClose();

    void onFreeCountdownCompleteCallback();

    void onModelSelectedCallback(int i, LYModelDataEntity.Data data);

    void onShowControlWindowView();

    void onShowModelDataDialog();
}
