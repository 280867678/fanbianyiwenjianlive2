package com.nesp.android.cling.control;

import android.content.Context;
import com.nesp.android.cling.entity.IDevice;
import com.nesp.android.cling.service.callback.AVTransportSubscriptionCallback;
import com.nesp.android.cling.service.callback.RenderingControlSubscriptionCallback;
import com.nesp.android.cling.service.manager.ClingManager;
import com.nesp.android.cling.util.ClingUtils;
import com.nesp.android.cling.util.Utils;
import org.fourthline.cling.controlpoint.ControlPoint;
import org.fourthline.cling.model.meta.Device;

/* loaded from: classes6.dex */
public class SubscriptionControl implements ISubscriptionControl<Device> {
    private AVTransportSubscriptionCallback mAVTransportSubscriptionCallback;
    private RenderingControlSubscriptionCallback mRenderingControlSubscriptionCallback;

    @Override // com.nesp.android.cling.control.ISubscriptionControl
    public void registerAVTransport(IDevice<Device> iDevice, Context context) {
        if (Utils.isNotNull(this.mAVTransportSubscriptionCallback)) {
            this.mAVTransportSubscriptionCallback.end();
        }
        ControlPoint controlPoint = ClingUtils.getControlPoint();
        if (Utils.isNull(controlPoint)) {
            return;
        }
        AVTransportSubscriptionCallback aVTransportSubscriptionCallback = new AVTransportSubscriptionCallback(iDevice.getDevice().findService(ClingManager.AV_TRANSPORT_SERVICE), context);
        this.mAVTransportSubscriptionCallback = aVTransportSubscriptionCallback;
        controlPoint.execute(aVTransportSubscriptionCallback);
    }

    @Override // com.nesp.android.cling.control.ISubscriptionControl
    public void registerRenderingControl(IDevice<Device> iDevice, Context context) {
        if (Utils.isNotNull(this.mRenderingControlSubscriptionCallback)) {
            this.mRenderingControlSubscriptionCallback.end();
        }
        ControlPoint controlPoint = ClingUtils.getControlPoint();
        if (Utils.isNull(controlPoint)) {
            return;
        }
        RenderingControlSubscriptionCallback renderingControlSubscriptionCallback = new RenderingControlSubscriptionCallback(iDevice.getDevice().findService(ClingManager.RENDERING_CONTROL_SERVICE), context);
        this.mRenderingControlSubscriptionCallback = renderingControlSubscriptionCallback;
        controlPoint.execute(renderingControlSubscriptionCallback);
    }

    @Override // com.nesp.android.cling.control.ISubscriptionControl
    public void destroy() {
        if (Utils.isNotNull(this.mAVTransportSubscriptionCallback)) {
            this.mAVTransportSubscriptionCallback.end();
        }
        if (Utils.isNotNull(this.mRenderingControlSubscriptionCallback)) {
            this.mRenderingControlSubscriptionCallback.end();
        }
    }
}
