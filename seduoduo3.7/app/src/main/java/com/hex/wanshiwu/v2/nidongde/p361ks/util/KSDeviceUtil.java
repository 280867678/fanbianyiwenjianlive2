package com.hex.wanshiwu.v2.nidongde.p361ks.util;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.fanchen.imovie.AbstractMovieApplication;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.security.MessageDigest;
import java.util.UUID;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ks.util.KSDeviceUtil */
/* loaded from: classes2.dex */
public class KSDeviceUtil {
    /* renamed from: a */
    public static String m12829a() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(m12828a(AbstractMovieApplication.getContext()));
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            sb.append(m12825b(AbstractMovieApplication.getContext()).replace(":", ""));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (sb.length() <= 0) {
            sb.append(UUID.randomUUID().toString().replace("-", ""));
            sb.append(System.currentTimeMillis());
        }
        return m12827a(sb.toString());
    }

    /* renamed from: b */
    public static String m12826b() {
        return m12827a(UUID.randomUUID().toString().replace("-", "") + System.currentTimeMillis());
    }

    /* renamed from: b */
    public static String m12825b(Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth1");
            if (byName == null) {
                byName = NetworkInterface.getByName("wlan0");
            }
            if (byName == null) {
                return "";
            }
            byte[] hardwareAddress = byName.getHardwareAddress();
            int length = hardwareAddress.length;
            for (int i = 0; i < length; i++) {
                sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (SocketException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: a */
    public static String m12828a(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
    }

    /* renamed from: a */
    public static String m12827a(String str) {
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(str.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() < 2) {
                    sb.append(0);
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
