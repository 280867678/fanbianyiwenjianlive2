package com.dlna.upnp.control;

import com.dlna.upnp.control.callback.ControlCallback;
import com.dlna.upnp.entity.ClingResponse;
import com.dlna.upnp.util.Utils;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.support.renderingcontrol.callback.SetVolume;

class ClingPlayControl$7 extends SetVolume {
    final /* synthetic */ ClingPlayControl this$0;
    final /* synthetic */ ControlCallback val$callback;

    ClingPlayControl$7(ClingPlayControl clingPlayControl, Service service, long j, ControlCallback controlCallback) {
        this.this$0 = clingPlayControl;
        this.val$callback = controlCallback;
        super(service, j);
    }

    public void success(ActionInvocation actionInvocation) {
        if (Utils.isNotNull(this.val$callback)) {
            this.val$callback.success(new ClingResponse(actionInvocation));
        }
    }

    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
        if (Utils.isNotNull(this.val$callback)) {
            this.val$callback.fail(new ClingResponse(actionInvocation, upnpResponse, str));
        }
    }
}
