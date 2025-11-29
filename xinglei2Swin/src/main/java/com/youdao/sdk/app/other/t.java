package com.youdao.sdk.app.other;

import android.content.Context;
import android.location.Location;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.slzhibo.library.analytics.AopConstants;
import com.youdao.sdk.app.other.h.a;
import com.youdao.sdk.common.YouDaoLog;
import java.net.NetworkInterface;
import java.util.Map;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

public abstract class t extends g {
    public static final String MCC_CMCC = "00";
    public static final String MCC_CTCC = "03";
    public static final String MCC_CUCC = "01";
    protected String appKey;
    protected Context mContext;
    protected String mKeywords;
    protected Location mLocation;
    protected TelephonyManager mTelephonyManager = ((TelephonyManager) this.mContext.getSystemService("phone"));
    protected WifiManager mWifiManager;

    public abstract Map<String, String> generateUrlMap();

    @Deprecated
    public t withFacebookSupported(boolean z) {
        return this;
    }

    public t(Context context) {
        this.mContext = context;
        this.mWifiManager = (WifiManager) context.getSystemService(AopConstants.WIFI);
    }

    public t withAppKey(String str) {
        this.appKey = str;
        return this;
    }

    public t withKeywords(String str) {
        this.mKeywords = str;
        return this;
    }

    public t withLocation(Location location) {
        this.mLocation = location;
        return this;
    }

    protected void setAppKey(String str) {
        addParam("appKey", str);
    }

    protected void setSdkVersion(String str) {
        addParam("nv", str);
    }

    protected void setKeywords(String str) {
        addParam("q", str);
    }

    protected void setLocation(Location location) {
        if (location != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(location.getLatitude());
            stringBuilder.append(",");
            stringBuilder.append(location.getLongitude());
            addParam("ll", stringBuilder.toString());
            stringBuilder = new StringBuilder();
            stringBuilder.append("");
            stringBuilder.append((int) location.getAccuracy());
            addParam("lla", stringBuilder.toString());
        }
    }

    protected void setTimezone(String str) {
        addParam(CompressorStreamFactory.Z, str);
    }

    protected void setOrientation(String str) {
        addParam("o", str);
    }

    protected void setDensity(float f) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("");
        stringBuilder.append(f);
        addParam("sc_a", stringBuilder.toString());
    }

    protected void setMraidFlag(boolean z) {
        if (z) {
            addParam("mr", "1");
        }
    }

    protected void setMccCode(String str) {
        if (str == null) {
            str = "";
        } else {
            str = str.substring(0, mncPortionLength(str));
        }
        addParam("mcc", str);
    }

    protected void setMncCode(String str) {
        addParam("mnc", str == null ? "" : str.substring(mncPortionLength(str)));
    }

    protected void setIsoCountryCode(String str) {
        addParam("iso", str);
    }

    protected void setCarrierName(String str) {
        addParam("cn", str);
    }

    protected void setNetworkType(a aVar) {
        addParam("ct", aVar);
    }

    protected void setDetailNetworkType(int i) {
        addParam("dct", String.valueOf(i));
    }

    protected void setImei(String str) {
        addParam("imei", str);
    }

    private void addParam(String str, a aVar) {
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
            } catch (Throwable e) {
                YouDaoLog.d("Unable to fectch connection wifi info", e);
            }
            if (wifiInfo != null) {
                String str = "";
                StringBuilder stringBuilder = new StringBuilder(str);
                String macAddress = wifiInfo.getMacAddress();
                if (TextUtils.isEmpty(macAddress) || "02:00:00:00:00:00".equals(macAddress)) {
                    macAddress = getMacAddress();
                }
                stringBuilder.append(macAddress);
                stringBuilder.append(",");
                if (wifiInfo.getSSID() != null) {
                    str = wifiInfo.getSSID();
                }
                stringBuilder.append(str);
                addParam(AopConstants.WIFI, stringBuilder.toString());
            }
        }
    }

    public static String getMacAddress() {
        String str = "02:00:00:00:00:00";
        StringBuffer stringBuffer = new StringBuffer();
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth1");
            if (byName == null) {
                byName = NetworkInterface.getByName("wlan0");
            }
            if (byName == null) {
                return str;
            }
            byte[] hardwareAddress = byName.getHardwareAddress();
            if (hardwareAddress != null) {
                if (hardwareAddress.length != 0) {
                    int length = hardwareAddress.length;
                    for (int i = 0; i < length; i++) {
                        stringBuffer.append(String.format("%02X:", new Object[]{Byte.valueOf(hardwareAddress[i])}));
                    }
                    if (stringBuffer.length() > 0) {
                        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                    }
                    str = stringBuffer.toString();
                }
            }
            return str;
        } catch (Throwable e) {
            YouDaoLog.e("Exception encounted", e);
            return str;
        }
    }

    protected String getNetworkOperator() {
        String networkOperator = this.mTelephonyManager.getNetworkOperator();
        return (this.mTelephonyManager.getPhoneType() == 2 && this.mTelephonyManager.getSimState() == 5) ? this.mTelephonyManager.getSimOperator() : networkOperator;
    }

    public void setPackage(String str) {
        addParam("pkn", str);
    }
}
