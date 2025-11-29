package com.hex.wanshiwu.v2.nidongde.youshou.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import java.net.NetworkInterface;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouDeviceIDUtil */
/* loaded from: classes2.dex */
public class YouShouDeviceIDUtil {
    /* renamed from: a */
    public static String m9452a(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes(Charset.forName("UTF-8")));
            StringBuilder sb = new StringBuilder(digest.length * 2);
            for (byte b : digest) {
                String hexString = Integer.toHexString(b);
                if (b < 16) {
                    hexString = '0' + hexString;
                }
                sb.append(hexString.substring(hexString.length() - 2));
            }
            return sb.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    public static String m9450b(Context context) {
        String str;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                str = Build.getSerial();
            } else {
                str = Build.SERIAL;
            }
        } catch (Exception unused) {
            str = "";
        }
        try {
            return m9452a(m9453a(context) + str + Build.BRAND + Build.MODEL + Build.VERSION.SDK_INT + Build.DISPLAY + Build.DEVICE + Build.PRODUCT + Build.CPU_ABI + Build.CPU_ABI2 + Build.HOST + Build.ID + Build.VERSION.INCREMENTAL + m9454a() + "d2f36ab1-d350-4f53-9703-e9b6fa735236" + System.currentTimeMillis() + m9451b() + ' ');
        } catch (Exception unused2) {
            return "";
        }
    }

    /* renamed from: b */
    public static String m9451b() {
        return (System.currentTimeMillis() + "").substring(2, 10);
    }

    /* renamed from: a */
    public static String m9453a(Context context) {
        if (context == null) {
            return null;
        }
        return Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    /* renamed from: a */
    public static String m9454a() {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (networkInterface.getName().equals("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < hardwareAddress.length; i++) {
                        sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                    }
                    if (!TextUtils.isEmpty(sb)) {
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
}
