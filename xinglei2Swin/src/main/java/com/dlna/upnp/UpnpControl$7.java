package com.dlna.upnp;

import android.util.Log;
import com.dlna.upnp.control.callback.ControlReceiveCallback;
import com.dlna.upnp.entity.IResponse;

class UpnpControl$7 implements ControlReceiveCallback {
    final /* synthetic */ UpnpControl this$0;
    final /* synthetic */ boolean val$isAddVolume;

    public void fail(IResponse iResponse) {
    }

    public void success(IResponse iResponse) {
    }

    UpnpControl$7(UpnpControl upnpControl, boolean z) {
        this.this$0 = upnpControl;
        this.val$isAddVolume = z;
    }

    public void receive(IResponse iResponse) {
        iResponse = ((Integer) iResponse.getResponse()).intValue();
        iResponse = this.val$isAddVolume ? iResponse + 1 : iResponse - 1;
        if (iResponse > 100) {
            return;
        }
        if (iResponse >= null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("setVolume currentVolume:");
            stringBuilder.append(iResponse);
            Log.i("TTT", stringBuilder.toString());
            UpnpControl.access$200(this.this$0).setVolume(iResponse, new ControlReceiveCallback() {
                public void success(IResponse iResponse) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("setVolume success response:");
                    stringBuilder.append(iResponse);
                    Log.i("TTT", stringBuilder.toString());
                }

                public void fail(IResponse iResponse) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("setVolume fail response:");
                    stringBuilder.append(iResponse);
                    Log.i("TTT", stringBuilder.toString());
                }

                public void receive(IResponse iResponse) {
                    iResponse = new StringBuilder();
                    iResponse.append("setVolume receive response:");
                    iResponse.append(UpnpControl$7.this.val$isAddVolume);
                    Log.i("TTT", iResponse.toString());
                }
            });
        }
    }
}
