package com.nesp.android.cling.control;

import android.content.Context;
import com.nesp.android.cling.entity.IDevice;

/* loaded from: classes6.dex */
public interface ISubscriptionControl<T> {
    void destroy();

    void registerAVTransport(IDevice<T> iDevice, Context context);

    void registerRenderingControl(IDevice<T> iDevice, Context context);
}
