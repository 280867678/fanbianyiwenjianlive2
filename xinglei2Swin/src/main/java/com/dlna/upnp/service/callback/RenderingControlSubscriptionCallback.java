package com.dlna.upnp.service.callback;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.dlna.upnp.Intents;
import com.dlna.upnp.util.Utils;
import org.fourthline.cling.model.gena.GENASubscription;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.state.StateVariableValue;
import org.fourthline.cling.support.lastchange.LastChange;
import org.fourthline.cling.support.renderingcontrol.lastchange.ChannelVolume;
import org.fourthline.cling.support.renderingcontrol.lastchange.RenderingControlLastChangeParser;
import org.fourthline.cling.support.renderingcontrol.lastchange.RenderingControlVariable.Volume;

public class RenderingControlSubscriptionCallback extends BaseSubscriptionCallback {
    private static final String TAG = RenderingControlSubscriptionCallback.class.getSimpleName();

    public RenderingControlSubscriptionCallback(Service service, Context context) {
        super(service, context);
    }

    protected void eventReceived(GENASubscription gENASubscription) {
        Class cls = Volume.class;
        gENASubscription = gENASubscription.getCurrentValues();
        if (!Utils.isNull(gENASubscription) && !Utils.isNull(this.mContext)) {
            String str = "LastChange";
            if (gENASubscription.containsKey(str)) {
                gENASubscription = ((StateVariableValue) gENASubscription.get(str)).toString();
                str = TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("LastChange:");
                stringBuilder.append(gENASubscription);
                Log.i(str, stringBuilder.toString());
                try {
                    LastChange lastChange = new LastChange(new RenderingControlLastChangeParser(), gENASubscription);
                    if (lastChange.getEventedValue(0, cls) != null) {
                        gENASubscription = ((ChannelVolume) ((Volume) lastChange.getEventedValue(0, cls)).getValue()).getVolume().intValue();
                        String str2 = TAG;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("onVolumeChange volume: ");
                        stringBuilder2.append(gENASubscription);
                        Log.e(str2, stringBuilder2.toString());
                        Intent intent = new Intent(Intents.ACTION_VOLUME_CALLBACK);
                        intent.putExtra(Intents.EXTRA_VOLUME, gENASubscription);
                        this.mContext.sendBroadcast(intent);
                    }
                } catch (GENASubscription gENASubscription2) {
                    gENASubscription2.printStackTrace();
                }
            }
        }
    }
}
