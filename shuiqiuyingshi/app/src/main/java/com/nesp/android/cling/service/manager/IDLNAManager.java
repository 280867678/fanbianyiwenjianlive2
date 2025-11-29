package com.nesp.android.cling.service.manager;

import android.content.Context;
import com.nesp.android.cling.entity.IControlPoint;
import com.nesp.android.cling.entity.IDevice;
import java.util.Collection;

/* loaded from: classes6.dex */
public interface IDLNAManager {
    void cleanSelectedDevice();

    void destroy();

    IControlPoint getControlPoint();

    Collection<? extends IDevice> getDmrDevices();

    IDevice getSelectedDevice();

    void registerAVTransport(Context context);

    void registerRenderingControl(Context context);

    void searchDevices();

    void setSelectedDevice(IDevice iDevice);
}
