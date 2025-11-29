package co.tinode.tinodesdk.basic.network;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes3.dex */
public class NetBroadcastReceiver extends BroadcastReceiver {
    public static NetChangeListener listener;
    private Application sContext;

    /* loaded from: classes3.dex */
    public interface NetChangeListener {
        void onChangeListener(int i);
    }

    public static NetChangeListener getListener() {
        return listener;
    }

    public void setsContext(Application application) {
        this.sContext = application;
    }

    public static void setListener(NetChangeListener netChangeListener) {
        listener = netChangeListener;
        NetChangeListener netChangeListener2 = listener;
        if (netChangeListener2 != null) {
            netChangeListener2.onChangeListener(NetUtil.getNetType());
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            int netWorkState = NetUtil.getNetWorkState(context);
            NetUtil.updateNetWorkState(netWorkState);
            NetChangeListener netChangeListener = listener;
            if (netChangeListener != null) {
                netChangeListener.onChangeListener(netWorkState);
            }
        }
    }
}
