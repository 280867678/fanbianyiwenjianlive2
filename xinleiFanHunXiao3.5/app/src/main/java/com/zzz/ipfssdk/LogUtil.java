package com.zzz.ipfssdk;

import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes11.dex */
public class LogUtil {
    public static final int LOG_DEBUG = 1;
    public static final int LOG_ERROR = 4;
    public static final int LOG_INFO = 2;
    public static final int LOG_OFF = 5;
    public static final int LOG_VERBOSE = 0;
    public static final int LOG_WARN = 3;
    public static final String TAG_IPFS_SDK = "IpfsSDK";
    public static final String TAG_IPFS_SDK_CZ = "IpfsSDKByCZ";
    private static volatile int logLevel = 3;
    private static FileOutputStream outputStream = null;
    private static volatile boolean saveFlag = false;

    public static void setLogLevel(int i) {
        if (i < 0 || i > 5) {
            i = 3;
        }
        logLevel = i;
    }

    public static void setSaveFlag(boolean z) {
        saveFlag = z;
        if (z) {
            FileOutputStream fileOutputStream = outputStream;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.flush();
                    outputStream.close();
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
                outputStream = new FileOutputStream(new File(str + "/" + new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date()) + ".log"));
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: v */
    public static void m130v(String str, String str2) {
        if (logLevel <= 0) {
            Log.v(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    /* renamed from: d */
    public static void m133d(String str, String str2) {
        if (logLevel <= 1) {
            Log.d(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    /* renamed from: i */
    public static void m131i(String str, String str2) {
        if (logLevel <= 2) {
            Log.i(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    /* renamed from: w */
    public static void m129w(String str, String str2) {
        if (logLevel <= 3) {
            Log.w(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    /* renamed from: e */
    public static void m132e(String str, String str2) {
        if (logLevel <= 4) {
            Log.e(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    public static void saveLog(String str, String str2) {
        if (saveFlag) {
            String format = String.format("%s %s:%s", new SimpleDateFormat("dd-MM-yyyy HH:mm:ss:SSS").format(new Date()), str, str2);
            FileOutputStream fileOutputStream = outputStream;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.write(format.getBytes());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
