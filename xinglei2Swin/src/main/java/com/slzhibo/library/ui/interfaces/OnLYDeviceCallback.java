package com.slzhibo.library.ui.interfaces;

import com.slzhibo.library.model.LYModelDataEntity.Data;

public interface OnLYDeviceCallback {
    void onClose();

    void onFreeCountdownCompleteCallback();

    void onModelSelectedCallback(int i, Data data);

    void onShowControlWindowView();

    void onShowModelDataDialog();
}
