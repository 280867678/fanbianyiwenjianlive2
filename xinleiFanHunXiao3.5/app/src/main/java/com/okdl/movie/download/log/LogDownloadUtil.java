package com.okdl.movie.download.log;

import android.os.Environment;
import android.util.Log;
import com.slzhibo.library.utils.DateUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import org.seamless.xhtml.XHTMLElement;

/* loaded from: classes8.dex */
public class LogDownloadUtil {
    private static Boolean MYLOG_SWITCH = false;
    public static Boolean MYLOG_WRITE_TO_FILE = true;
    private static char MYLOG_TYPE = 'i';
    private static String MYLOG_PATH_SDCARD_DIR = XHTMLElement.XPATH_PREFIX;
    private static int SDCARD_LOG_FILE_SAVE_DAYS = 0;
    private static String MYLOGFILEName = "_download_log.txt";
    private static SimpleDateFormat myLogSdf = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT);
    private static SimpleDateFormat logfile = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: w */
    public static void m1295w(String str, Object obj) {
        log(str, obj.toString(), 'w');
    }

    /* renamed from: e */
    public static void m1302e(String str, Object obj) {
        log(str, obj.toString(), 'e');
    }

    /* renamed from: d */
    public static void m1304d(String str, Object obj) {
        log(str, obj.toString(), 'd');
    }

    /* renamed from: i */
    public static void m1299i(String str, Object obj) {
        log(str, obj.toString(), 'i');
    }

    /* renamed from: v */
    public static void m1297v(String str, Object obj) {
        log(str, obj.toString(), 'v');
    }

    /* renamed from: w */
    public static void m1294w(String str, String str2) {
        log(str, str2, 'w');
    }

    /* renamed from: e */
    public static void m1301e(String str, String str2) {
        log(str, str2, 'e');
    }

    /* renamed from: d */
    public static void m1303d(String str, String str2) {
        log(str, str2, 'd');
    }

    /* renamed from: i */
    public static void m1298i(String str, String str2) {
        log(str, str2, 'i');
    }

    /* renamed from: i */
    public static void m1300i(String str) {
        m1298i("VideoDown", str);
    }

    /* renamed from: v */
    public static void m1296v(String str, String str2) {
        log(str, str2, 'v');
    }

    public static void enable() {
        MYLOG_SWITCH = true;
    }

    public static void disable() {
        MYLOG_SWITCH = false;
    }

    private static void log(String str, String str2, char c) {
        char c2;
        char c3;
        char c4;
        char c5;
        if (MYLOG_SWITCH.booleanValue()) {
            if ('e' == c && ('e' == (c5 = MYLOG_TYPE) || 'v' == c5)) {
                Log.e(str, str2);
            } else if ('w' == c && ('w' == (c4 = MYLOG_TYPE) || 'v' == c4)) {
                Log.w(str, str2);
            } else if ('d' == c && ('d' == (c3 = MYLOG_TYPE) || 'v' == c3)) {
                Log.d(str, str2);
            } else if ('i' == c && ('d' == (c2 = MYLOG_TYPE) || 'v' == c2)) {
                Log.i(str, str2);
            } else {
                Log.v(str, str2);
            }
            if (MYLOG_WRITE_TO_FILE.booleanValue()) {
                writeLogtoFile(String.valueOf(c), str, str2);
            }
        }
    }

    private static String getLogPath() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return "";
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        String format = logfile.format(new Date());
        return externalStorageDirectory.getAbsolutePath() + File.separator + MYLOG_PATH_SDCARD_DIR + File.separator + format;
    }

    private static void writeLogtoFile(String str, String str2, String str3) {
        Date date = new Date();
        String str4 = myLogSdf.format(date) + "    " + str + "    " + str2 + "    " + str3;
        try {
            FileWriter fileWriter = new FileWriter(new File(getFilePath()), true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.write(str4);
            bufferedWriter.newLine();
            bufferedWriter.close();
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getFilePath() {
        String logPath = getLogPath();
        File file = new File(logPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        String format = logfile.format(new Date());
        return logPath + File.separator + format + MYLOGFILEName;
    }

    public static void delFile() {
        String logPath = getLogPath();
        if (logPath != null && !"".equals(logPath)) {
            String format = logfile.format(getDateBefore());
            File file = new File(logPath, format + MYLOGFILEName);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    private static Date getDateBefore() {
        Date date = new Date();
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        instance.set(5, instance.get(5) - SDCARD_LOG_FILE_SAVE_DAYS);
        return instance.getTime();
    }
}
