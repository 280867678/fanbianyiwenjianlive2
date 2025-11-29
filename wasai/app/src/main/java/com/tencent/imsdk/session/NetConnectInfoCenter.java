package com.tencent.imsdk.session;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import com.tencent.imsdk.log.QLog;

/* loaded from: classes.dex */
public class NetConnectInfoCenter extends BroadcastReceiver {
    private static final int NETWORK_1xRTT = 107;
    private static final int NETWORK_2G3G = 2;
    private static final int NETWORK_CDMA = 104;
    private static final int NETWORK_CDMA1X = 98;
    private static final int NETWORK_EDGE = 102;
    private static final int NETWORK_EHRPD = 114;
    private static final int NETWORK_EVDO_0 = 105;
    private static final int NETWORK_EVDO_A = 106;
    private static final int NETWORK_EVDO_B = 112;
    private static final int NETWORK_GPRS = 101;
    private static final int NETWORK_HSDPA = 108;
    private static final int NETWORK_HSPA = 110;
    private static final int NETWORK_HSPAP = 115;
    private static final int NETWORK_HSUPA = 109;
    private static final int NETWORK_IDEN = 111;
    private static final int NETWORK_LTE = 113;
    private static final int NETWORK_UMTS = 103;
    private static final int NETWORK_UNDEFINED = 0;
    private static final int NETWORK_WCDMA = 99;
    private static final int NETWORK_WIFI = 1;
    private static final String TAG = "NetConnectInfoCenter";
    private ConnectivityManager mConnectivityManager;
    private String mNetworkSSID;
    private String mServiceProvider;
    private TelephonyManager mTelephonyManager;
    private WifiManager mWifiManager;
    private Context context = null;
    private EventListener eventListener = null;
    private boolean isNetworkConnected = false;
    private int mNetworkType = 0;

    /* loaded from: classes.dex */
    public interface EventListener {
        void onNetworkChanged(boolean z);

        void onTimeChanged();
    }

    /* loaded from: classes.dex */
    private static class Holder {
        static NetConnectInfoCenter instance = new NetConnectInfoCenter();

        private Holder() {
        }
    }

    public static NetConnectInfoCenter getInstance() {
        return Holder.instance;
    }

    public void setEventListener(EventListener eventListener) {
        this.eventListener = eventListener;
    }

    public void init(Context context) {
        this.context = context;
        this.mConnectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        if (connectivityManager != null) {
            updateNetworkType(connectivityManager.getActiveNetworkInfo());
        }
        updateNetworkSSID();
        updateProviderName();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            QLog.m5693e(TAG, "receive broadcast intent == null return");
        } else if (intent.getAction() == null) {
            QLog.m5693e(TAG, "receive broadcast intent.getAction == null return");
        } else if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE") || intent.getAction().equals("android.net.wifi.STATE_CHANGE") || intent.getAction().equals("android.net.wifi.WIFI_STATE_CHANGED")) {
            onNetworkChanged(context, intent);
        } else if (intent.getAction().equals("android.intent.action.TIME_SET") || intent.getAction().equals("android.intent.action.DATE_CHANGED") || intent.getAction().equals("android.intent.action.TIMEZONE_CHANGED")) {
            onTimeChanged(intent);
        }
    }

    private void onTimeChanged(Intent intent) {
        String str = TAG;
        QLog.m5692i(str, "time changed, action: " + intent.getAction());
        EventListener eventListener = this.eventListener;
        if (eventListener != null) {
            eventListener.onTimeChanged();
        }
    }

    private void onNetworkChanged(Context context, Intent intent) {
        String str = TAG;
        QLog.m5692i(str, "network changed, action: " + intent.getAction());
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isConnected()) {
                    String str2 = TAG;
                    QLog.m5692i(str2, "network connected type = " + activeNetworkInfo.getType() + ", name = " + activeNetworkInfo.getTypeName());
                    this.isNetworkConnected = true;
                } else {
                    QLog.m5693e(TAG, "network disconnected");
                    this.isNetworkConnected = false;
                }
                updateNetworkType(activeNetworkInfo);
                updateNetworkSSID();
                updateProviderName();
                String str3 = TAG;
                QLog.m5692i(str3, "current network: " + activeNetworkInfo.toString());
            } else {
                QLog.m5693e(TAG, "no network connection found");
                this.isNetworkConnected = false;
            }
            EventListener eventListener = this.eventListener;
            if (eventListener != null) {
                eventListener.onNetworkChanged(this.isNetworkConnected);
            }
        }
    }

    private void updateNetworkType(NetworkInfo networkInfo) {
        NetworkInfo.State state;
        if (this.mConnectivityManager == null) {
            this.mConnectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
        }
        if (this.mConnectivityManager == null) {
            this.mNetworkType = 0;
        } else if (networkInfo == null || !networkInfo.isAvailable()) {
            this.mNetworkType = 0;
        } else {
            NetworkInfo networkInfo2 = this.mConnectivityManager.getNetworkInfo(1);
            if (networkInfo2 == null || (state = networkInfo2.getState()) == null || !(state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING)) {
                TelephonyManager telephonyManager = (TelephonyManager) this.context.getSystemService("phone");
                if (telephonyManager == null) {
                    this.mNetworkType = 0;
                    return;
                }
                switch (telephonyManager.getNetworkType()) {
                    case 1:
                        this.mNetworkType = 101;
                        return;
                    case 2:
                        this.mNetworkType = 102;
                        return;
                    case 3:
                        this.mNetworkType = 103;
                        return;
                    case 4:
                        this.mNetworkType = 104;
                        return;
                    case 5:
                        this.mNetworkType = 105;
                        return;
                    case 6:
                        this.mNetworkType = 106;
                        return;
                    case 7:
                        this.mNetworkType = 107;
                        return;
                    case 8:
                        this.mNetworkType = 108;
                        return;
                    case 9:
                        this.mNetworkType = 109;
                        return;
                    case 10:
                        this.mNetworkType = 110;
                        return;
                    case 11:
                        this.mNetworkType = 111;
                        return;
                    case 12:
                        this.mNetworkType = 112;
                        return;
                    case 13:
                        this.mNetworkType = 113;
                        return;
                    case 14:
                        this.mNetworkType = 114;
                        return;
                    case 15:
                        this.mNetworkType = 115;
                        return;
                    default:
                        this.mNetworkType = 0;
                        return;
                }
            } else {
                this.mNetworkType = 1;
            }
        }
    }

    public int getNetworkType() {
        return this.mNetworkType;
    }

    private void updateNetworkSSID() {
        if (this.mWifiManager == null) {
            this.mWifiManager = (WifiManager) this.context.getSystemService("wifi");
        }
        WifiManager wifiManager = this.mWifiManager;
        if (wifiManager != null) {
            this.mNetworkSSID = wifiManager.getConnectionInfo().getSSID();
        }
    }

    private void updateProviderName() {
        if (this.mTelephonyManager == null) {
            this.mTelephonyManager = (TelephonyManager) this.context.getSystemService("phone");
        }
        TelephonyManager telephonyManager = this.mTelephonyManager;
        if (telephonyManager != null) {
            this.mServiceProvider = telephonyManager.getSimOperatorName();
        }
    }

    public String getNetworkSSID() {
        return this.mNetworkSSID;
    }

    public String getProviderName() {
        return this.mServiceProvider;
    }

    public String getNetID() {
        int networkType = getNetworkType();
        if (1 == networkType) {
            return (("" + networkType) + ":") + getNetworkSSID();
        }
        return (("" + networkType) + ":") + getProviderName();
    }
}
