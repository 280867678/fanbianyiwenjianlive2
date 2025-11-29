package com.amazonaws.mobileconnectors.s3.transferutility;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.HashMap;
import java.util.Map;

public enum TransferNetworkConnectionType {
    ANY {
        protected boolean verify(NetworkInfo networkInfo) {
            return (networkInfo == null || networkInfo.isConnected() == null) ? null : true;
        }
    },
    WIFI {
        protected boolean verify(NetworkInfo networkInfo) {
            if (networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 1) {
                return true;
            }
            return false;
        }
    },
    MOBILE {
        protected boolean verify(NetworkInfo networkInfo) {
            return (networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == null) ? true : null;
        }
    };
    
    private static final Log LOGGER = null;
    private static final Map<String, TransferNetworkConnectionType> MAP = null;

    protected abstract boolean verify(NetworkInfo networkInfo);

    static {
        MAP = new HashMap();
        TransferNetworkConnectionType[] values = values();
        int length = values.length;
        int i;
        while (i < length) {
            Enum enumR = values[i];
            MAP.put(enumR.toString(), enumR);
            i++;
        }
        LOGGER = LogFactory.getLog(TransferNetworkConnectionType.class);
    }

    boolean isConnected(ConnectivityManager connectivityManager) {
        return verify(connectivityManager.getActiveNetworkInfo());
    }

    public static TransferNetworkConnectionType getConnectionType(String str) {
        if (MAP.containsKey(str)) {
            return (TransferNetworkConnectionType) MAP.get(str);
        }
        Log log = LOGGER;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown connection type ");
        stringBuilder.append(str);
        stringBuilder.append(" transfer will have connection type set to ANY.");
        log.error(stringBuilder.toString());
        return ANY;
    }
}
