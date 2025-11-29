package org.fourthline.cling.android;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.logging.Logger;
import org.fourthline.cling.model.ModelUtil;

public class NetworkUtils {
    private static final Logger log = Logger.getLogger(NetworkUtils.class.getName());

    public static NetworkInfo getConnectedNetworkInfo(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
            return activeNetworkInfo;
        }
        activeNetworkInfo = connectivityManager.getNetworkInfo(1);
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
            return activeNetworkInfo;
        }
        activeNetworkInfo = connectivityManager.getNetworkInfo(0);
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
            return activeNetworkInfo;
        }
        activeNetworkInfo = connectivityManager.getNetworkInfo(6);
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
            return activeNetworkInfo;
        }
        context = connectivityManager.getNetworkInfo(9);
        if (context != null && context.isAvailable() && context.isConnected()) {
            return context;
        }
        log.info("Could not find any connected network...");
        return null;
    }

    public static boolean isEthernet(NetworkInfo networkInfo) {
        return isNetworkType(networkInfo, 9);
    }

    public static boolean isWifi(NetworkInfo networkInfo) {
        if (isNetworkType(networkInfo, 1) == null) {
            return ModelUtil.ANDROID_EMULATOR != null;
        } else {
            return true;
        }
    }

    public static boolean isMobile(NetworkInfo networkInfo) {
        return isNetworkType(networkInfo, 0) || isNetworkType(networkInfo, 6) != null;
    }

    public static boolean isNetworkType(NetworkInfo networkInfo, int i) {
        return (networkInfo == null || networkInfo.getType() != i) ? null : true;
    }

    public static boolean isSSDPAwareNetwork(NetworkInfo networkInfo) {
        if (!isWifi(networkInfo)) {
            if (isEthernet(networkInfo) == null) {
                return null;
            }
        }
        return true;
    }
}
