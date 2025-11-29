package com.dlna.upnp;

import android.util.Log;
import com.dlna.upnp.control.callback.ControlReceiveCallback;
import com.dlna.upnp.entity.IResponse;
import org.fourthline.cling.support.model.PositionInfo;

class UpnpControl$2 implements ControlReceiveCallback {
    final /* synthetic */ UpnpControl this$0;

    public void success(IResponse iResponse) {
    }

    UpnpControl$2(UpnpControl upnpControl) {
        this.this$0 = upnpControl;
    }

    public void receive(IResponse iResponse) {
        PositionInfo positionInfo = (PositionInfo) iResponse.getResponse();
        if (UpnpControl.access$100(this.this$0) != null) {
            UpnpControl.access$100(this.this$0).videoInfo(positionInfo);
        }
    }

    public void fail(IResponse iResponse) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("response:");
        stringBuilder.append(iResponse);
        Log.i("TTT", stringBuilder.toString());
    }
}
