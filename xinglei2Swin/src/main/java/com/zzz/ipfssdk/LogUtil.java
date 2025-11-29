package com.zzz.ipfssdk;

import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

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
    private static FileOutputStream outputStream;
    private static volatile boolean saveFlag;

    public static void setLogLevel(int i) {
        if (i < 0 || i > 5) {
            i = 3;
        }
        logLevel = i;
    }

    public static void setSaveFlag(boolean z) {
        saveFlag = z;
        if (z) {
            z = outputStream;
            if (z) {
                try {
                    z.flush();
                    outputStream.close();
                } catch (boolean z2) {
                    z2.printStackTrace();
                }
            }
            z2 = new StringBuilder();
            z2.append(Environment.getExternalStorageDirectory().getAbsolutePath());
            z2.append(File.separator);
            z2.append("ipfs/log");
            z2 = z2.toString();
            File file = new File(z2);
            if (!file.exists()) {
                file.mkdirs();
            }
            String format = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(z2);
            stringBuilder.append("/");
            stringBuilder.append(format);
            stringBuilder.append(".log");
            try {
                outputStream = new FileOutputStream(new File(stringBuilder.toString()));
            } catch (boolean z22) {
                z22.printStackTrace();
            }
        }
    }

    public static void v(String str, String str2) {
        if (logLevel <= 0) {
            Log.v(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (logLevel <= 1) {
            Log.d(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    public static void i(String str, String str2) {
        if (logLevel <= 2) {
            Log.i(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (logLevel <= 3) {
            Log.w(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (logLevel <= 4) {
            Log.e(str, str2 != null ? str2 : "the msg is null");
            saveLog(str, str2);
        }
    }

    public static void saveLog(String str, String str2) {
        if (saveFlag) {
            String format = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss:SSS").format(new Date());
            str = String.format("%s %s:%s", new Object[]{format, str, str2});
            str2 = outputStream;
            if (str2 != null) {
                try {
                    str2.write(str.getBytes());
                } catch (String str3) {
                    str3.printStackTrace();
                }
            }
        }
    }
}
