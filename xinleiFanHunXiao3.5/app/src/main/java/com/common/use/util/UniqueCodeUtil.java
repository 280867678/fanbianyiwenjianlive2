package com.common.use.util;

import android.app.Activity;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.analytics.AopConstants;
import com.yanzhenjie.permission.runtime.Permission;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.UUID;

/* loaded from: classes7.dex */
public class UniqueCodeUtil {
    public static String getUniqueCode(Activity activity) {
        StringBuilder sb = new StringBuilder();
        String model = getModel();
        if (StringUtils.isNotEmpty(model)) {
            sb.append(model);
            sb.append(":");
        }
        String imei = getImei(activity);
        if (StringUtils.isNotEmpty(imei)) {
            sb.append(imei);
            sb.append(":");
        }
        String macAddress = getMacAddress(activity);
        if (StringUtils.isNotEmpty(macAddress)) {
            sb.append(macAddress);
            sb.append(":");
        }
        String serialNo = getSerialNo(activity);
        if (StringUtils.isNotEmpty(serialNo)) {
            sb.append(serialNo);
        }
        if (StringUtils.isEmpty(imei) && StringUtils.isEmpty(macAddress) && StringUtils.isEmpty(serialNo)) {
            sb.append(UUID.randomUUID().toString());
        }
        return EncryptUtils.encryptMD5ToString(sb.toString());
    }

    private static String getModel() {
        return Build.MODEL;
    }

    private static String getImei(Activity activity) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) activity.getSystemService("phone");
            if (ContextCompat.checkSelfPermission(activity, Permission.READ_PHONE_STATE) != 0) {
                ActivityCompat.requestPermissions(activity, new String[]{Permission.READ_PHONE_STATE}, 291);
                return "";
            } else if (Build.VERSION.SDK_INT >= 26) {
                return telephonyManager.getImei();
            } else {
                return telephonyManager.getDeviceId();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    private static String getMacAddress(Activity activity) {
        WifiInfo connectionInfo = ((WifiManager) activity.getApplicationContext().getSystemService(AopConstants.WIFI)).getConnectionInfo();
        if (!(connectionInfo == null || connectionInfo.getMacAddress().equals("02:00:00:00:00:00"))) {
            return connectionInfo.getMacAddress();
        }
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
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
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    private static String getSerialNo(Activity activity) {
        if (Build.VERSION.SDK_INT < 26) {
            return Build.SERIAL;
        }
        if (ContextCompat.checkSelfPermission(activity, Permission.READ_PHONE_STATE) != 0) {
            ActivityCompat.requestPermissions(activity, new String[]{Permission.READ_PHONE_STATE}, 291);
        }
        return Build.getSerial();
    }
}
