package com.zzz.ipfssdk;

import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes4.dex */
public class LogUtil {
    public static final int LOG_DEBUG = 1;
    public static final int LOG_ERROR = 4;
    public static final int LOG_INFO = 2;
    public static final int LOG_OFF = 5;
    public static final int LOG_VERBOSE = 0;
    public static final int LOG_WARN = 3;
    public static final String TAG_IPFS_SDK = "IpfsSDK";
    public static final String TAG_IPFS_SDK_CZ = "IpfsSDKByCZ";

    /* renamed from: a  reason: collision with root package name */
    public static volatile int f2036a = 3;

    /* renamed from: b  reason: collision with root package name */
    public static volatile boolean f2037b;
    public static FileOutputStream c;

    public static void d(String str, String str2) {
        if (f2036a <= 1) {
            Log.d(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (f2036a <= 4) {
            Log.e(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    public static void i(String str, String str2) {
        if (f2036a <= 2) {
            Log.i(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    public static void saveLog(String str, String str2) {
        if (f2037b) {
            String format = String.format("%s %s:%s", new SimpleDateFormat("dd-MM-yyyy HH:mm:ss:SSS").format(new Date()), str, str2);
            FileOutputStream fileOutputStream = c;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.write(format.getBytes());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void setLogLevel(int i) {
        if (i < 0 || i > 5) {
            i = 3;
        }
        f2036a = i;
    }

    public static void setSaveFlag(boolean z) {
        f2037b = z;
        if (z) {
            FileOutputStream fileOutputStream = c;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.flush();
                    c.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            String str = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "ipfs/log";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            try {
                c = new FileOutputStream(new File(str + "/" + new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date()) + ".log"));
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void v(String str, String str2) {
        if (f2036a <= 0) {
            Log.v(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (f2036a <= 3) {
            Log.w(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }
}
