package com.youdao.sdk.app.other;

import android.content.Context;
import android.location.Location;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.seven.movie.commonres.utils.CommonUtils;
import com.slzhibo.library.analytics.AopConstants;
import com.youdao.sdk.app.other.C8939h;
import com.youdao.sdk.common.YouDaoLog;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Map;
import org.apache.commons.compress.compressors.CompressorStreamFactory;

/* renamed from: com.youdao.sdk.app.other.t */
/* loaded from: classes10.dex */
public abstract class AbstractC8953t extends AbstractC8938g {
    public static final String MCC_CMCC = "00";
    public static final String MCC_CTCC = "03";
    public static final String MCC_CUCC = "01";
    protected String appKey;
    protected Context mContext;
    protected String mKeywords;
    protected Location mLocation;
    protected TelephonyManager mTelephonyManager;
    protected WifiManager mWifiManager;

    public abstract Map<String, String> generateUrlMap();

    @Deprecated
    public AbstractC8953t withFacebookSupported(boolean z) {
        return this;
    }

    public AbstractC8953t(Context context) {
        this.mContext = context;
        this.mTelephonyManager = (TelephonyManager) this.mContext.getSystemService("phone");
        this.mWifiManager = (WifiManager) context.getSystemService(AopConstants.WIFI);
    }

    public AbstractC8953t withAppKey(String str) {
        this.appKey = str;
        return this;
    }

    public AbstractC8953t withKeywords(String str) {
        this.mKeywords = str;
        return this;
    }

    public AbstractC8953t withLocation(Location location) {
        this.mLocation = location;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setAppKey(String str) {
        addParam("appKey", str);
    }

    protected void setSdkVersion(String str) {
        addParam("nv", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setKeywords(String str) {
        addParam("q", str);
    }

    protected void setLocation(Location location) {
        if (location != null) {
            addParam("ll", location.getLatitude() + CommonUtils.COMMA_STR + location.getLongitude());
            StringBuilder sb = new StringBuilder();
            sb.append("");
            sb.append((int) location.getAccuracy());
            addParam("lla", sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setTimezone(String str) {
        addParam(CompressorStreamFactory.f4554Z, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setOrientation(String str) {
        addParam("o", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setDensity(float f) {
        addParam("sc_a", "" + f);
    }

    protected void setMraidFlag(boolean z) {
        if (z) {
            addParam("mr", "1");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setMccCode(String str) {
        addParam("mcc", str == null ? "" : str.substring(0, mncPortionLength(str)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setMncCode(String str) {
        addParam("mnc", str == null ? "" : str.substring(mncPortionLength(str)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setIsoCountryCode(String str) {
        addParam("iso", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setCarrierName(String str) {
        addParam("cn", str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setNetworkType(C8939h.EnumC8940a aVar) {
        addParam("ct", aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setDetailNetworkType(int i) {
        addParam("dct", String.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setImei(String str) {
        addParam("imei", str);
    }

    private void addParam(String str, C8939h.EnumC8940a aVar) {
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
                YouDaoLog.m161d("Unable to fectch connection wifi info", e);
            }
            if (wifiInfo != null) {
                String str = "";
                StringBuilder sb = new StringBuilder(str);
                String macAddress = wifiInfo.getMacAddress();
                if (TextUtils.isEmpty(macAddress) || "02:00:00:00:00:00".equals(macAddress)) {
                    macAddress = getMacAddress();
                }
                sb.append(macAddress);
                sb.append(CommonUtils.COMMA_STR);
                if (wifiInfo.getSSID() != null) {
                    str = wifiInfo.getSSID();
                }
                sb.append(str);
                addParam(AopConstants.WIFI, sb.toString());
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
            if (!(byName == null || (hardwareAddress = byName.getHardwareAddress()) == null || hardwareAddress.length == 0)) {
                int length = hardwareAddress.length;
                for (int i = 0; i < length; i++) {
                    stringBuffer.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                }
                if (stringBuffer.length() > 0) {
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                }
                return stringBuffer.toString();
            }
            return "02:00:00:00:00:00";
        } catch (SocketException e) {
            YouDaoLog.m159e("Exception encounted", e);
            return "02:00:00:00:00:00";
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
