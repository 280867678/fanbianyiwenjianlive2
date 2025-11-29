package com.kuaishou.weapon.p0;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* renamed from: com.kuaishou.weapon.p0.ᐧ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0206 {
    /* renamed from: ʻ  reason: contains not printable characters */
    private String m2220(String str) {
        int read;
        try {
            File file = new File(str);
            if (!file.exists() || !file.canRead()) {
                return null;
            }
            byte[] bArr = new byte[1024];
            FileInputStream fileInputStream = new FileInputStream(file);
            String str2 = null;
            do {
                read = fileInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                str2 = new String(bArr, 0, read);
            } while (read <= 0);
            fileInputStream.close();
            return str2;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static boolean m2221() {
        if (!"nokia".equalsIgnoreCase(Build.MANUFACTURER) || (!"Nokia_N1".equalsIgnoreCase(Build.DEVICE) && !"N1".equalsIgnoreCase(Build.MODEL))) {
            try {
                Process start = new ProcessBuilder("/system/bin/cat", C0065.f16).start();
                StringBuffer stringBuffer = new StringBuffer();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(start.getInputStream(), "utf-8"));
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (TextUtils.isEmpty(readLine)) {
                        break;
                    }
                    stringBuffer.append(readLine);
                }
                bufferedReader.close();
                String lowerCase = stringBuffer.toString().toLowerCase();
                if (lowerCase.contains("intel") || lowerCase.contains("x86")) {
                    return true;
                }
                return lowerCase.contains("amd");
            } catch (IOException unused) {
                return false;
            }
        }
        return false;
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public boolean m2222() {
        try {
            String m2220 = m2220("/proc/tty/drivers");
            boolean z = !TextUtils.isEmpty(m2220) && m2220.contains("goldfish");
            if (!z) {
                String m22202 = m2220(C0065.f16);
                if (!TextUtils.isEmpty(m22202)) {
                    if (m22202.contains("goldfish")) {
                        return true;
                    }
                }
            }
            return z;
        } catch (Exception unused) {
            return false;
        }
    }
}
