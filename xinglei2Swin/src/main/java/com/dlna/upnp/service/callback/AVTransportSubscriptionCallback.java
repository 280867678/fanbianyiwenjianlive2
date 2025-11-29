package com.dlna.upnp.service.callback;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.dlna.upnp.Intents;
import com.dlna.upnp.util.Utils;
import java.io.PrintStream;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.fourthline.cling.model.gena.GENASubscription;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.support.avtransport.lastchange.AVTransportLastChangeParser;
import org.fourthline.cling.support.avtransport.lastchange.AVTransportVariable.RelativeTimePosition;
import org.fourthline.cling.support.avtransport.lastchange.AVTransportVariable.TransportState;
import org.fourthline.cling.support.lastchange.LastChange;

public class AVTransportSubscriptionCallback extends BaseSubscriptionCallback {
    private static final String TAG = AVTransportSubscriptionCallback.class.getSimpleName();

    public AVTransportSubscriptionCallback(Service service, Context context) {
        super(service, context);
    }

    protected void eventReceived(GENASubscription gENASubscription) {
        if (!Utils.isNull(this.mContext)) {
            gENASubscription = gENASubscription.getCurrentValues();
            if (gENASubscription != null) {
                String str = "LastChange";
                if (gENASubscription.containsKey(str)) {
                    gENASubscription = gENASubscription.get(str).toString();
                    str = TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("LastChange:");
                    stringBuilder.append(gENASubscription);
                    Log.i(str, stringBuilder.toString());
                    doAVTransportChange(gENASubscription);
                }
            }
        }
    }

    private void doAVTransportChange(String str) {
        Class cls = RelativeTimePosition.class;
        try {
            LastChange lastChange = new LastChange(new AVTransportLastChangeParser(), str);
            TransportState transportState = (TransportState) lastChange.getEventedValue(0, TransportState.class);
            if (transportState != null) {
                org.fourthline.cling.support.model.TransportState transportState2 = (org.fourthline.cling.support.model.TransportState) transportState.getValue();
                if (transportState2 == org.fourthline.cling.support.model.TransportState.PLAYING) {
                    Log.e(TAG, "PLAYING");
                    this.mContext.sendBroadcast(new Intent(Intents.ACTION_PLAYING));
                    return;
                } else if (transportState2 == org.fourthline.cling.support.model.TransportState.PAUSED_PLAYBACK) {
                    Log.e(TAG, "PAUSED_PLAYBACK");
                    this.mContext.sendBroadcast(new Intent(Intents.ACTION_PAUSED_PLAYBACK));
                    return;
                } else if (transportState2 == org.fourthline.cling.support.model.TransportState.STOPPED) {
                    Log.e(TAG, AbstractLifeCycle.STOPPED);
                    this.mContext.sendBroadcast(new Intent(Intents.ACTION_STOPPED));
                    return;
                } else if (transportState2 == org.fourthline.cling.support.model.TransportState.TRANSITIONING) {
                    Log.e(TAG, "BUFFER");
                    this.mContext.sendBroadcast(new Intent(Intents.ACTION_TRANSITIONING));
                    return;
                }
            }
            if (Utils.isNotNull((RelativeTimePosition) lastChange.getEventedValue(0, cls)) != null) {
                str = (String) ((RelativeTimePosition) lastChange.getEventedValue(0, cls)).getValue();
                int intTime = Utils.getIntTime(str);
                PrintStream printStream = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("position: ");
                stringBuilder.append(str);
                stringBuilder.append("intTime: ");
                stringBuilder.append(intTime);
                printStream.println(stringBuilder.toString());
                str = new Intent(Intents.ACTION_POSITION_CALLBACK);
                str.putExtra(Intents.EXTRA_POSITION, intTime);
                this.mContext.sendBroadcast(str);
            }
        } catch (String str2) {
            str2.printStackTrace();
        }
    }
}
