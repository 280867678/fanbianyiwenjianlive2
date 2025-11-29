package com.dlna.upnp.control;

import com.dlna.upnp.control.callback.ControlReceiveCallback;
import com.dlna.upnp.entity.ClingVolumeResponse;
import com.dlna.upnp.util.Utils;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.support.renderingcontrol.callback.GetVolume;

class ClingPlayControl$12 extends GetVolume {
    final /* synthetic */ ClingPlayControl this$0;
    final /* synthetic */ ControlReceiveCallback val$callback;

    ClingPlayControl$12(ClingPlayControl clingPlayControl, Service service, ControlReceiveCallback controlReceiveCallback) {
        this.this$0 = clingPlayControl;
        this.val$callback = controlReceiveCallback;
        super(service);
    }

    public void received(ActionInvocation actionInvocation, int i) {
        if (Utils.isNotNull(this.val$callback)) {
            this.val$callback.receive(new ClingVolumeResponse(actionInvocation, Integer.valueOf(i)));
        }
    }

    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
        if (Utils.isNotNull(this.val$callback)) {
            this.val$callback.fail(new ClingVolumeResponse(actionInvocation, upnpResponse, str));
        }
    }
}
