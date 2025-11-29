package com.amazonaws.mobileconnectors.p091s3.transferutility;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType */
/* loaded from: classes2.dex */
public enum TransferNetworkConnectionType {
    ANY { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.1
        @Override // com.amazonaws.mobileconnectors.p091s3.transferutility.TransferNetworkConnectionType
        protected boolean verify(NetworkInfo networkInfo) {
            return networkInfo != null && networkInfo.isConnected();
        }
    },
    WIFI { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.2
        @Override // com.amazonaws.mobileconnectors.p091s3.transferutility.TransferNetworkConnectionType
        protected boolean verify(NetworkInfo networkInfo) {
            return networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 1;
        }
    },
    MOBILE { // from class: com.amazonaws.mobileconnectors.s3.transferutility.TransferNetworkConnectionType.3
        @Override // com.amazonaws.mobileconnectors.p091s3.transferutility.TransferNetworkConnectionType
        protected boolean verify(NetworkInfo networkInfo) {
            return networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 0;
        }
    };
    

    /* renamed from: a */
    private static final Map<String, TransferNetworkConnectionType> f7544a = new HashMap();

    /* renamed from: b */
    private static final Log f7545b;

    protected abstract boolean verify(NetworkInfo networkInfo);

    static {
        TransferNetworkConnectionType[] values;
        for (TransferNetworkConnectionType transferNetworkConnectionType : values()) {
            f7544a.put(transferNetworkConnectionType.toString(), transferNetworkConnectionType);
        }
        f7545b = LogFactory.m65837a(TransferNetworkConnectionType.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isConnected(ConnectivityManager connectivityManager) {
        return verify(connectivityManager.getActiveNetworkInfo());
    }

    public static TransferNetworkConnectionType getConnectionType(String str) {
        if (f7544a.containsKey(str)) {
            return f7544a.get(str);
        }
        Log log = f7545b;
        log.mo65841e("Unknown connection type " + str + " transfer will have connection type set to ANY.");
        return ANY;
    }
}
