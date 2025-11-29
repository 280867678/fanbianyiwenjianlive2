package com.amazonaws.mobileconnectors.p009s3.transferutility;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.amazonaws.logging.LogFactory;
import java.util.HashMap;
import java.util.Map;
import p067e.p068a.p075o.Log;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType */
/* loaded from: classes.dex */
public enum TransferNetworkConnectionType {
    ANY { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.1
        @Override // com.amazonaws.mobileconnectors.p009s3.transferutility.TransferNetworkConnectionType
        public boolean verify(NetworkInfo networkInfo) {
            return networkInfo != null && networkInfo.isConnected();
        }
    },
    WIFI { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.2
        @Override // com.amazonaws.mobileconnectors.p009s3.transferutility.TransferNetworkConnectionType
        public boolean verify(NetworkInfo networkInfo) {
            return networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 1;
        }
    },
    MOBILE { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.3
        @Override // com.amazonaws.mobileconnectors.p009s3.transferutility.TransferNetworkConnectionType
        public boolean verify(NetworkInfo networkInfo) {
            return networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 0;
        }
    };
    
    public static final Log LOGGER;
    public static final Map<String, TransferNetworkConnectionType> MAP = new HashMap();

    static {
        TransferNetworkConnectionType[] values;
        for (TransferNetworkConnectionType transferNetworkConnectionType : values()) {
            MAP.put(transferNetworkConnectionType.toString(), transferNetworkConnectionType);
        }
        LOGGER = LogFactory.m21444a(TransferNetworkConnectionType.class);
    }

    public static TransferNetworkConnectionType getConnectionType(String str) {
        if (MAP.containsKey(str)) {
            return MAP.get(str);
        }
        Log cVar = LOGGER;
        cVar.mo10784d("Unknown connection type " + str + " transfer will have connection type set to ANY.");
        return ANY;
    }

    public boolean isConnected(ConnectivityManager connectivityManager) {
        return verify(connectivityManager.getActiveNetworkInfo());
    }

    public abstract boolean verify(NetworkInfo networkInfo);
}
