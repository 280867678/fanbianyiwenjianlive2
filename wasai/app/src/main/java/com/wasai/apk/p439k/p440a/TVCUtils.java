package com.wasai.apk.p439k.p440a;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.UUID;

/* renamed from: com.wasai.apk.k.a.g */
/* loaded from: classes2.dex */
public class TVCUtils {

    /* renamed from: a */
    private static final char[] f23177a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    private static String m3712a(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (int i2 = 0; i2 < bArr.length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f23177a;
            cArr[i] = cArr2[(bArr[i2] & 240) >>> 4];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & 15];
        }
        return new String(cArr);
    }

    /* renamed from: a */
    public static String m3713a(String str) {
        String str2 = "";
        if (str == null) {
            return str2;
        }
        try {
            str2 = m3712a(MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8")));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str2 == null ? "" : str2;
    }

    /* renamed from: a */
    public static String m3715a(Context context) {
        String str = "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                str = telephonyManager.getDeviceId();
            }
            if (str == null) {
                str = "";
            }
        } catch (Exception unused) {
        }
        return m3713a(str);
    }

    /* renamed from: b */
    public static String m3711b(Context context) {
        String str = "";
        try {
            str = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable unused) {
        }
        return m3713a(str);
    }

    /* renamed from: c */
    public static String m3710c(Context context) {
        String str = "";
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
            str = connectionInfo != null ? connectionInfo.getMacAddress() : null;
            if (str != null) {
                str = m3713a(str.replaceAll(":", "").toUpperCase());
            }
        } catch (Exception unused) {
        }
        return str == null ? "" : str;
    }

    /* renamed from: d */
    public static String m3709d(Context context) {
        return m3715a(context) + ";" + m3710c(context) + ";" + m3711b(context);
    }

    /* renamed from: e */
    public static String m3708e(Context context) {
        return m3714a(context, m3709d(context));
    }

    /* renamed from: a */
    public static String m3714a(Context context, String str) {
        String str2;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.tencent.ugcpublish.dev_uuid", 0);
        String string = sharedPreferences.getString("com.tencent.ugcpublish.key_dev_uuid", "");
        String str3 = "";
        try {
            File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/txrtmp/spuid");
            if (file.exists()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                int available = fileInputStream.available();
                if (available > 0) {
                    byte[] bArr = new byte[available];
                    fileInputStream.read(bArr);
                    str3 = new String(bArr, "UTF-8");
                }
                fileInputStream.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        String str4 = "";
        if (!string.isEmpty()) {
            str4 = string;
        }
        if (!str3.isEmpty()) {
            str4 = str3;
        }
        if (str4.isEmpty()) {
            str2 = m3713a(str + UUID.randomUUID().toString());
        } else {
            str2 = str4;
        }
        if (str3.isEmpty()) {
            try {
                File file2 = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/txrtmp");
                if (!file2.exists()) {
                    file2.mkdir();
                }
                File file3 = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/txrtmp/spuid");
                if (!file3.exists()) {
                    file3.createNewFile();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                fileOutputStream.write(str2.getBytes());
                fileOutputStream.close();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            str3 = str2;
        }
        if (!string.equals(str3)) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString("key_user_id", str2);
            edit.commit();
        }
        return str2;
    }

    /* renamed from: f */
    public static boolean m3707f(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED;
    }

    /* renamed from: g */
    public static int m3706g(Context context) {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            String typeName = activeNetworkInfo.getTypeName();
            if (typeName.equalsIgnoreCase("WIFI")) {
                return 1;
            }
            if (typeName.equalsIgnoreCase("MOBILE") && (networkInfo = connectivityManager.getNetworkInfo(0)) != null && networkInfo.getType() == 0) {
                switch (networkInfo.getSubtype()) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                        return 4;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        return 3;
                    case 13:
                        return 2;
                    default:
                        return 0;
                }
            }
        }
        return 0;
    }
}
