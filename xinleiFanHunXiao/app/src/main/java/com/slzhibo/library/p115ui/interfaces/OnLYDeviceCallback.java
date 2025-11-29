package com.slzhibo.library.p115ui.interfaces;

import com.slzhibo.library.model.LYModelDataEntity;

/* renamed from: com.slzhibo.library.ui.interfaces.OnLYDeviceCallback */
/* loaded from: classes10.dex */
public interface OnLYDeviceCallback {
    void onClose();

    void onFreeCountdownCompleteCallback();

    void onModelSelectedCallback(int i, LYModelDataEntity.Data data);

    void onShowControlWindowView();

    void onShowModelDataDialog();
}
