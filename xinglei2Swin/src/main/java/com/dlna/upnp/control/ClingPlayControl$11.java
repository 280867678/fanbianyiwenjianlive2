package com.dlna.upnp.control;

import com.dlna.upnp.control.callback.ControlReceiveCallback;
import com.dlna.upnp.entity.ClingPositionResponse;
import com.dlna.upnp.util.Utils;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.support.avtransport.callback.GetPositionInfo;
import org.fourthline.cling.support.model.PositionInfo;

class ClingPlayControl$11 extends GetPositionInfo {
    final /* synthetic */ ClingPlayControl this$0;
    final /* synthetic */ ControlReceiveCallback val$callback;

    ClingPlayControl$11(ClingPlayControl clingPlayControl, Service service, ControlReceiveCallback controlReceiveCallback) {
        this.this$0 = clingPlayControl;
        this.val$callback = controlReceiveCallback;
        super(service);
    }

    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
        if (Utils.isNotNull(this.val$callback)) {
            this.val$callback.fail(new ClingPositionResponse(actionInvocation, upnpResponse, str));
        }
    }

    public void success(ActionInvocation actionInvocation) {
        super.success(actionInvocation);
        if (Utils.isNotNull(this.val$callback)) {
            this.val$callback.success(new ClingPositionResponse(actionInvocation));
        }
    }

    public void received(ActionInvocation actionInvocation, PositionInfo positionInfo) {
        if (Utils.isNotNull(this.val$callback)) {
            this.val$callback.receive(new ClingPositionResponse(actionInvocation, positionInfo));
        }
    }
}
