package com.youdao.sdk.app.other;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.youdao.sdk.app.other.C4827h;
import com.youdao.sdk.common.YouDaoLog;
import java.net.NetworkInterface;
import java.net.SocketException;

/* renamed from: com.youdao.sdk.app.other.t */
public abstract class AbstractC4833t extends AbstractC4826g {
    protected String appKey;
    protected Context mContext;
    protected String mKeywords;
    protected WifiManager mWifiManager;

    public AbstractC4833t(Context context) {
        this.mContext = context;
        TelephonyManager telephonyManager = (TelephonyManager) this.mContext.getSystemService("phone");
        this.mWifiManager = (WifiManager) context.getSystemService("wifi");
    }

    /* access modifiers changed from: protected */
    public void setAppKey(String str) {
        addParam("appKey", str);
    }

    /* access modifiers changed from: protected */
    public void setKeywords(String str) {
        addParam("q", str);
    }

    /* access modifiers changed from: protected */
    public void setTimezone(String str) {
        addParam("z", str);
    }

    /* access modifiers changed from: protected */
    public void setOrientation(String str) {
        addParam("o", str);
    }

    /* access modifiers changed from: protected */
    public void setDensity(float f) {
        addParam("sc_a", "" + f);
    }

    /* access modifiers changed from: protected */
    public void setMccCode(String str) {
        String str2;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str.substring(0, mncPortionLength(str));
        }
        addParam("mcc", str2);
    }

    /* access modifiers changed from: protected */
    public void setMncCode(String str) {
        addParam("mnc", str == null ? "" : str.substring(mncPortionLength(str)));
    }

    /* access modifiers changed from: protected */
    public void setIsoCountryCode(String str) {
        addParam("iso", str);
    }

    /* access modifiers changed from: protected */
    public void setCarrierName(String str) {
        addParam("cn", str);
    }

    /* access modifiers changed from: protected */
    public void setNetworkType(C4827h.EnumC4828a aVar) {
        addParam("ct", aVar);
    }

    /* access modifiers changed from: protected */
    public void setDetailNetworkType(int i) {
        addParam("dct", String.valueOf(i));
    }

    /* access modifiers changed from: protected */
    public void setImei(String str) {
        addParam("imei", str);
    }

    private void addParam(String str, C4827h.EnumC4828a aVar) {
        addParam(str, aVar.toString());
    }

    private int mncPortionLength(String str) {
        return Math.min(3, str.length());
    }

    public void setWifi() {
        WifiManager wifiManager = this.mWifiManager;
        if (wifiManager != null) {
            WifiInfo wifiInfo = null;
            try {
                wifiInfo = wifiManager.getConnectionInfo();
            } catch (Exception e) {
                YouDaoLog.m3208d("Unable to fectch connection wifi info", e);
            }
            if (wifiInfo != null) {
                String str = "";
                StringBuilder sb = new StringBuilder(str);
                String macAddress = wifiInfo.getMacAddress();
                if (TextUtils.isEmpty(macAddress) || "02:00:00:00:00:00".equals(macAddress)) {
                    macAddress = getMacAddress();
                }
                sb.append(macAddress);
                sb.append(",");
                if (wifiInfo.getSSID() != null) {
                    str = wifiInfo.getSSID();
                }
                sb.append(str);
                addParam("wifi", sb.toString());
            }
        }
    }

    public static String getMacAddress() {
        byte[] hardwareAddress;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth1");
            if (byName == null) {
                byName = NetworkInterface.getByName("wlan0");
            }
            if (byName == null || (hardwareAddress = byName.getHardwareAddress()) == null) {
                return "02:00:00:00:00:00";
            }
            if (hardwareAddress.length == 0) {
                return "02:00:00:00:00:00";
            }
            int length = hardwareAddress.length;
            for (int i = 0; i < length; i++) {
                stringBuffer.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
            }
            if (stringBuffer.length() > 0) {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
            return stringBuffer.toString();
        } catch (SocketException e) {
            YouDaoLog.m3210e("Exception encounted", e);
            return "02:00:00:00:00:00";
        }
    }

    public void setPackage(String str) {
        addParam("pkn", str);
    }
}
