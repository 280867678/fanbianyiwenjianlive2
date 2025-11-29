package com.dlna.upnp.control;

import com.dlna.upnp.control.callback.ControlCallback;
import com.dlna.upnp.entity.ClingResponse;
import com.dlna.upnp.util.Utils;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.support.avtransport.callback.SetAVTransportURI;

class ClingPlayControl$10 extends SetAVTransportURI {
    final /* synthetic */ ClingPlayControl this$0;
    final /* synthetic */ ControlCallback val$callback;

    ClingPlayControl$10(ClingPlayControl clingPlayControl, Service service, String str, String str2, ControlCallback controlCallback) {
        this.this$0 = clingPlayControl;
        this.val$callback = controlCallback;
        super(service, str, str2);
    }

    public void success(ActionInvocation actionInvocation) {
        super.success(actionInvocation);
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
