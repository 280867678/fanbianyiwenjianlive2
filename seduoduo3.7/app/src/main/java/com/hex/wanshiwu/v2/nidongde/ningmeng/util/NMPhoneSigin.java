package com.hex.wanshiwu.v2.nidongde.ningmeng.util;

import android.os.Build;
import java.net.NetworkInterface;
import java.net.SocketException;

/* renamed from: com.hex.wanshiwu.v2.nidongde.ningmeng.util.NMPhoneSigin */
/* loaded from: classes2.dex */
public class NMPhoneSigin {
    /* renamed from: a */
    public static String m11721a() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            NetworkInterface byName = NetworkInterface.getByName("eth1");
            if (byName == null) {
                byName = NetworkInterface.getByName("wlan0");
            }
            if (byName == null) {
                return "0";
            }
            byte[] hardwareAddress = byName.getHardwareAddress();
            int length = hardwareAddress.length;
            for (int i = 0; i < length; i++) {
                stringBuffer.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
            }
            if (stringBuffer.length() > 0) {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
            String stringBuffer2 = stringBuffer.toString();
            Build.CPU_ABI.length();
            return stringBuffer2;
        } catch (SocketException e) {
            e.printStackTrace();
            return "0";
        }
    }
}
