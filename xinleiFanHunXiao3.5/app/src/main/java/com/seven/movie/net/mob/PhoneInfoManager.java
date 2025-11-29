package com.seven.movie.net.mob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.slzhibo.library.analytics.AopConstants;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class PhoneInfoManager {
    private static final String IDENTITY_FULL_PHONE = "identity_full_phone";
    public static final String KEY_OAID = "key_oaid";
    public static PhoneInfoManager instance;
    List<String> addFullIdentity = new ArrayList<String>() { // from class: com.seven.movie.net.mob.PhoneInfoManager.1
        {
            add("startup");
            add("signOut");
            add("queryDetail");
        }
    };

    public static PhoneInfoManager getInstance() {
        if (instance == null) {
            instance = new PhoneInfoManager();
        }
        return instance;
    }

    public String getAndroidId(Context context) {
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public String getIMEI(Context context) {
        String str = "";
        SimCardBean simCardBean = new SimCardBean();
        String sim1Imei = MobCardUtils.getSim1Imei();
        if (sim1Imei != null) {
            return sim1Imei;
        }
        try {
            simCardBean.setHaveCard(MobCardUtils.hasSimCard(context));
            MobCardUtils.mobGetCardInfo(context, simCardBean);
        } catch (Exception e) {
            Log.e("TTT", e.toString());
        }
        if (simCardBean.isSim1Ready()) {
            str = simCardBean.getSim1Imei();
        } else {
            if (simCardBean.isSim2Ready()) {
                str = simCardBean.getSim2Imei();
            }
            MobCardUtils.setSim1Imei(str);
            return str;
        }
        MobCardUtils.setSim1Imei(str);
        return str;
    }

    private String getMacForBuild() {
        byte[] hardwareAddress;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (!(!"wlan0".equals(nextElement.getName()) || (hardwareAddress = nextElement.getHardwareAddress()) == null || hardwareAddress.length == 0)) {
                    StringBuilder sb = new StringBuilder();
                    int length = hardwareAddress.length;
                    for (int i = 0; i < length; i++) {
                        sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
            return "";
        } catch (SocketException e) {
            e.printStackTrace();
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    private WifiInfo getWifiInfo(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI);
        if (wifiManager != null) {
            return wifiManager.getConnectionInfo();
        }
        return null;
    }

    @SuppressLint({"HardwareIds"})
    public String getMac(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return getMacForBuild();
        }
        try {
            return getWifiInfo(context).getMacAddress();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public String mobInfo(Context context) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{{1}}");
        stringBuffer.append(';');
        String commonCache = SessionManager.getDefault().getCommonCache(KEY_OAID);
        if (StringUtils.isEmpty(commonCache)) {
            stringBuffer.append("{{2}}");
            stringBuffer.append(';');
        } else {
            stringBuffer.append(commonCache);
            stringBuffer.append(';');
        }
        PhoneInfoManager phoneInfoManager = new PhoneInfoManager();
        String imei = phoneInfoManager.getIMEI(context);
        if (StringUtils.isEmpty(imei)) {
            stringBuffer.append("{{3}}");
            stringBuffer.append(';');
        } else {
            stringBuffer.append(imei);
            stringBuffer.append(';');
        }
        String androidId = phoneInfoManager.getAndroidId(context);
        if (StringUtils.isEmpty(androidId)) {
            stringBuffer.append("{{4}}");
            stringBuffer.append(';');
        } else {
            stringBuffer.append(androidId);
            stringBuffer.append(';');
        }
        String mac = phoneInfoManager.getMac(context);
        if (StringUtils.isEmpty(mac)) {
            stringBuffer.append("{{5}}");
        } else {
            stringBuffer.append(mac);
        }
        return stringBuffer.toString();
    }

    public String mobIdentity(String str) {
        boolean z;
        String markInfo = ClientIdentity.getDefault().getMarkInfo();
        Iterator<String> it2 = this.addFullIdentity.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (str.contains(it2.next())) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (!z) {
            return markInfo;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(markInfo);
        stringBuffer.append(" OID/");
        stringBuffer.append(mobInfo(AppManager.getAppManager().getApp()));
        return stringBuffer.toString();
    }
}
