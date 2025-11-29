package com.amazonaws.mobileconnectors.p053s3.transferutility;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType */
public enum TransferNetworkConnectionType {
    ANY {
        /* access modifiers changed from: protected */
        @Override // com.amazonaws.mobileconnectors.p053s3.transferutility.TransferNetworkConnectionType
        public boolean verify(NetworkInfo networkInfo) {
            return networkInfo != null && networkInfo.isConnected();
        }
    },
    WIFI {
        /* access modifiers changed from: protected */
        @Override // com.amazonaws.mobileconnectors.p053s3.transferutility.TransferNetworkConnectionType
        public boolean verify(NetworkInfo networkInfo) {
            if (networkInfo == null || !networkInfo.isConnected() || networkInfo.getType() != 1) {
                return false;
            }
            return true;
        }
    },
    MOBILE {
        /* access modifiers changed from: protected */
        @Override // com.amazonaws.mobileconnectors.p053s3.transferutility.TransferNetworkConnectionType
        public boolean verify(NetworkInfo networkInfo) {
            return networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 0;
        }
    };
    
    private static final Log LOGGER = LogFactory.getLog(TransferNetworkConnectionType.class);
    private static final Map<String, TransferNetworkConnectionType> MAP = new HashMap();

    /* access modifiers changed from: protected */
    public abstract boolean verify(NetworkInfo networkInfo);

    static {
        TransferNetworkConnectionType[] values = values();
        for (TransferNetworkConnectionType transferNetworkConnectionType : values) {
            MAP.put(transferNetworkConnectionType.toString(), transferNetworkConnectionType);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean isConnected(ConnectivityManager connectivityManager) {
        return verify(connectivityManager.getActiveNetworkInfo());
    }

    public static TransferNetworkConnectionType getConnectionType(String str) {
        if (MAP.containsKey(str)) {
            return MAP.get(str);
        }
        Log log = LOGGER;
        log.error("Unknown connection type " + str + " transfer will have connection type set to ANY.");
        return ANY;
    }
}
