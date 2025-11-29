package com.hex.wanshiwu.util;

import android.bluetooth.BluetoothAdapter;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes2.dex */
public class Android_ID_Utils {

    /* renamed from: a */
    public static String[] f28725a = {"/dev/socket/qemud", "/dev/qemu_pipe"};

    /* renamed from: a */
    public static boolean m14718a() {
        String c = m14716c();
        return c.contains("intel") || c.contains("amd");
    }

    /* renamed from: b */
    public static boolean m14717b() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        return defaultAdapter == null || TextUtils.isEmpty(defaultAdapter.getName());
    }

    /* renamed from: c */
    public static String m14716c() {
        try {
            Process start = new ProcessBuilder("/system/bin/cat", "/proc/cpuinfo").start();
            StringBuffer stringBuffer = new StringBuffer();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(start.getInputStream(), "utf-8"));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    stringBuffer.append(readLine);
                } else {
                    bufferedReader.close();
                    return stringBuffer.toString().toLowerCase();
                }
            }
        } catch (IOException unused) {
            return "";
        }
    }
}
