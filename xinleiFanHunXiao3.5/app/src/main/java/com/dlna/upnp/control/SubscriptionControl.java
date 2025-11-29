package com.dlna.upnp.control;

import android.content.Context;
import androidx.annotation.NonNull;
import com.dlna.upnp.entity.IDevice;
import com.dlna.upnp.service.callback.AVTransportSubscriptionCallback;
import com.dlna.upnp.service.callback.RenderingControlSubscriptionCallback;
import com.dlna.upnp.service.manager.ClingManager;
import com.dlna.upnp.util.ClingUtils;
import com.dlna.upnp.util.Utils;
import org.fourthline.cling.controlpoint.ControlPoint;
import org.fourthline.cling.model.meta.Device;

/* loaded from: classes7.dex */
public class SubscriptionControl implements ISubscriptionControl<Device> {
    private AVTransportSubscriptionCallback mAVTransportSubscriptionCallback;
    private RenderingControlSubscriptionCallback mRenderingControlSubscriptionCallback;

    @Override // com.dlna.upnp.control.ISubscriptionControl
    public void registerAVTransport(@NonNull IDevice<Device> iDevice, @NonNull Context context) {
        if (Utils.isNotNull(this.mAVTransportSubscriptionCallback)) {
            this.mAVTransportSubscriptionCallback.end();
        }
        ControlPoint controlPoint = ClingUtils.getControlPoint();
        if (!Utils.isNull(controlPoint)) {
            this.mAVTransportSubscriptionCallback = new AVTransportSubscriptionCallback(iDevice.getDevice().findService(ClingManager.AV_TRANSPORT_SERVICE), context);
            controlPoint.execute(this.mAVTransportSubscriptionCallback);
        }
    }

    @Override // com.dlna.upnp.control.ISubscriptionControl
    public void registerRenderingControl(@NonNull IDevice<Device> iDevice, @NonNull Context context) {
        if (Utils.isNotNull(this.mRenderingControlSubscriptionCallback)) {
            this.mRenderingControlSubscriptionCallback.end();
        }
        ControlPoint controlPoint = ClingUtils.getControlPoint();
        if (!Utils.isNull(controlPoint)) {
            this.mRenderingControlSubscriptionCallback = new RenderingControlSubscriptionCallback(iDevice.getDevice().findService(ClingManager.RENDERING_CONTROL_SERVICE), context);
            controlPoint.execute(this.mRenderingControlSubscriptionCallback);
        }
    }

    @Override // com.dlna.upnp.control.ISubscriptionControl
    public void destroy() {
        if (Utils.isNotNull(this.mAVTransportSubscriptionCallback)) {
            this.mAVTransportSubscriptionCallback.end();
        }
        if (Utils.isNotNull(this.mRenderingControlSubscriptionCallback)) {
            this.mRenderingControlSubscriptionCallback.end();
        }
    }
}
