package com.dlna.upnp.control;

import android.content.Context;
import com.dlna.upnp.entity.IDevice;

/* loaded from: classes7.dex */
public interface ISubscriptionControl<T> {
    void destroy();

    void registerAVTransport(IDevice<T> iDevice, Context context);

    void registerRenderingControl(IDevice<T> iDevice, Context context);
}
