package com.security.sdk.p092c;

import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigInteger;
import java.security.MessageDigest;

/* renamed from: com.security.sdk.c.a */
public class C2747a {
    /* renamed from: a */
    public static String m2137a() {
        StringBuilder sb;
        Exception e;
        try {
            String[] strArr = Build.VERSION.SDK_INT >= 21 ? Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
            sb = new StringBuilder();
            try {
                for (String str : strArr) {
                    sb.append(str);
                    sb.append(',');
                }
            } catch (Exception e2) {
                e = e2;
                e.printStackTrace();
                return sb.toString();
            }
        } catch (Exception e3) {
            e = e3;
            sb = null;
            e.printStackTrace();
            return sb.toString();
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static String m2138a(File file) {
        try {
            if (!file.isFile()) {
                return null;
            }
            byte[] bArr = new byte[1024];
            try {
                MessageDigest instance = MessageDigest.getInstance("MD5");
                FileInputStream fileInputStream = new FileInputStream(file);
                while (true) {
                    int read = fileInputStream.read(bArr, 0, 1024);
                    if (read != -1) {
                        instance.update(bArr, 0, read);
                    } else {
                        fileInputStream.close();
                        return new BigInteger(1, instance.digest()).toString(16);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
