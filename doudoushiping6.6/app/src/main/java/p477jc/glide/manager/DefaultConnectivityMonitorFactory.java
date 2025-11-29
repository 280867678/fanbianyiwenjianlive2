package p477jc.glide.manager;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.content.ContextCompat;
import android.util.Log;
import p477jc.glide.manager.ConnectivityMonitor;

/* renamed from: jc.glide.manager.DefaultConnectivityMonitorFactory */
/* loaded from: classes.dex */
public class DefaultConnectivityMonitorFactory implements ConnectivityMonitorFactory {
    private static final String NETWORK_PERMISSION = "android.permission.ACCESS_NETWORK_STATE";
    private static final String TAG = "ConnectivityMonitor";

    @Override // p477jc.glide.manager.ConnectivityMonitorFactory
    @AbstractC0208af
    public ConnectivityMonitor build(@AbstractC0208af Context context, @AbstractC0208af ConnectivityMonitor.ConnectivityListener connectivityListener) {
        boolean z = ContextCompat.checkSelfPermission(context, NETWORK_PERMISSION) == 0;
        if (Log.isLoggable(TAG, 3)) {
            Log.d(TAG, z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        return z ? new DefaultConnectivityMonitor(context, connectivityListener) : new NullConnectivityMonitor();
    }
}
