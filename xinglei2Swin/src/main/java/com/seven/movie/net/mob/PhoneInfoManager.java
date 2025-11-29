package com.seven.movie.net.mob;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build.VERSION;
import android.provider.Settings.Secure;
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
import java.util.List;

public class PhoneInfoManager {
    private static final String IDENTITY_FULL_PHONE = "identity_full_phone";
    public static final String KEY_OAID = "key_oaid";
    public static PhoneInfoManager instance;
    List<String> addFullIdentity = new ArrayList<String>() {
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
            return Secure.getString(context.getContentResolver(), "android_id");
        } catch (Context context2) {
            context2.printStackTrace();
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
            if (simCardBean.isSim1Ready() != null) {
                context = simCardBean.getSim1Imei();
            } else {
                if (simCardBean.isSim2Ready() != null) {
                    context = simCardBean.getSim2Imei();
                }
                MobCardUtils.setSim1Imei(str);
                return str;
            }
            str = context;
        } catch (Context context2) {
            Log.e("TTT", context2.toString());
        }
        MobCardUtils.setSim1Imei(str);
        return str;
    }

    private String getMacForBuild() {
        try {
            Enumeration networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterface = (NetworkInterface) networkInterfaces.nextElement();
                if ("wlan0".equals(networkInterface.getName())) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        continue;
                    } else if (hardwareAddress.length != 0) {
                        StringBuilder stringBuilder = new StringBuilder();
                        int length = hardwareAddress.length;
                        for (int i = 0; i < length; i++) {
                            stringBuilder.append(String.format("%02X:", new Object[]{Byte.valueOf(hardwareAddress[i])}));
                        }
                        if (stringBuilder.length() > 0) {
                            stringBuilder.deleteCharAt(stringBuilder.length() - 1);
                        }
                        return stringBuilder.toString();
                    }
                }
            }
        } catch (SocketException e) {
            e.printStackTrace();
        }
        return "";
    }

    @SuppressLint({"MissingPermission"})
    private WifiInfo getWifiInfo(Context context) {
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(AopConstants.WIFI);
        return wifiManager != null ? wifiManager.getConnectionInfo() : null;
    }

    @SuppressLint({"HardwareIds"})
    public String getMac(Context context) {
        if (VERSION.SDK_INT >= 23) {
            return getMacForBuild();
        }
        try {
            return getWifiInfo(context).getMacAddress();
        } catch (Context context2) {
            context2.printStackTrace();
            return "";
        }
    }

    public String mobInfo(Context context) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("{{1}}");
        stringBuffer.append(';');
        Object commonCache = SessionManager.getDefault().getCommonCache(KEY_OAID);
        if (StringUtils.isEmpty(commonCache)) {
            stringBuffer.append("{{2}}");
            stringBuffer.append(';');
        } else {
            stringBuffer.append(commonCache);
            stringBuffer.append(';');
        }
        PhoneInfoManager phoneInfoManager = new PhoneInfoManager();
        Object imei = phoneInfoManager.getIMEI(context);
        if (StringUtils.isEmpty(imei)) {
            stringBuffer.append("{{3}}");
            stringBuffer.append(';');
        } else {
            stringBuffer.append(imei);
            stringBuffer.append(';');
        }
        imei = phoneInfoManager.getAndroidId(context);
        if (StringUtils.isEmpty(imei)) {
            stringBuffer.append("{{4}}");
            stringBuffer.append(';');
        } else {
            stringBuffer.append(imei);
            stringBuffer.append(';');
        }
        context = phoneInfoManager.getMac(context);
        if (StringUtils.isEmpty(context)) {
            stringBuffer.append("{{5}}");
        } else {
            stringBuffer.append(context);
        }
        return stringBuffer.toString();
    }

    public String mobIdentity(String str) {
        String markInfo = ClientIdentity.getDefault().getMarkInfo();
        for (String contains : this.addFullIdentity) {
            if (str.contains(contains)) {
                str = true;
                break;
            }
        }
        str = null;
        if (str == null) {
            return markInfo;
        }
        str = new StringBuffer();
        str.append(markInfo);
        str.append(" OID/");
        str.append(mobInfo(AppManager.getAppManager().getApp()));
        return str.toString();
    }
}
