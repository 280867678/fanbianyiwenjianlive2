package com.seven.movie.player.mvp.ui.widget.log;

import android.os.Environment;
import android.util.Log;
import com.slzhibo.library.utils.DateUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import org.seamless.xhtml.XHTMLElement;

public class LogPlayerUtil {
    private static String MYLOGFILEName = "_player_log.txt";
    private static String MYLOG_PATH_SDCARD_DIR = XHTMLElement.XPATH_PREFIX;
    private static Boolean MYLOG_SWITCH;
    private static char MYLOG_TYPE = 'i';
    public static Boolean MYLOG_WRITE_TO_FILE;
    private static int SDCARD_LOG_FILE_SAVE_DAYS = 0;
    private static SimpleDateFormat logfile = new SimpleDateFormat("yyyy-MM-dd");
    private static SimpleDateFormat myLogSdf = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT);

    static {
        Boolean valueOf = Boolean.valueOf(true);
        MYLOG_SWITCH = valueOf;
        MYLOG_WRITE_TO_FILE = valueOf;
    }

    public static void w(String str, Object obj) {
        log(str, obj.toString(), 'w');
    }

    public static void e(String str, Object obj) {
        log(str, obj.toString(), 'e');
    }

    public static void d(String str, Object obj) {
        log(str, obj.toString(), 'd');
    }

    public static void i(String str, Object obj) {
        log(str, obj.toString(), 'i');
    }

    public static void v(String str, Object obj) {
        log(str, obj.toString(), 'v');
    }

    public static void w(String str, String str2) {
        log(str, str2, 'w');
    }

    public static void e(String str, String str2) {
        log(str, str2, 'e');
    }

    public static void d(String str, String str2) {
        log(str, str2, 'd');
    }

    public static void i(String str, String str2) {
        log(str, str2, 'i');
    }

    public static void v(String str, String str2) {
        log(str, str2, 'v');
    }

    public static void enable() {
        MYLOG_SWITCH = Boolean.valueOf(true);
    }

    public static void disable() {
        MYLOG_SWITCH = Boolean.valueOf(false);
    }

    private static void log(String str, String str2, char c) {
        if (MYLOG_SWITCH.booleanValue()) {
            char c2;
            if ('e' == c) {
                c2 = MYLOG_TYPE;
                if ('e' == c2 || 'v' == c2) {
                    Log.e(str, str2);
                    if (MYLOG_WRITE_TO_FILE.booleanValue()) {
                        writeLogtoFile(String.valueOf(c), str, str2);
                    }
                }
            }
            if ('w' == c) {
                c2 = MYLOG_TYPE;
                if ('w' == c2 || 'v' == c2) {
                    Log.w(str, str2);
                    if (MYLOG_WRITE_TO_FILE.booleanValue()) {
                        writeLogtoFile(String.valueOf(c), str, str2);
                    }
                }
            }
            if ('d' == c) {
                c2 = MYLOG_TYPE;
                if ('d' == c2 || 'v' == c2) {
                    Log.d(str, str2);
                    if (MYLOG_WRITE_TO_FILE.booleanValue()) {
                        writeLogtoFile(String.valueOf(c), str, str2);
                    }
                }
            }
            if ('i' == c) {
                c2 = MYLOG_TYPE;
                if ('d' == c2 || 'v' == c2) {
                    Log.i(str, str2);
                    if (MYLOG_WRITE_TO_FILE.booleanValue()) {
                        writeLogtoFile(String.valueOf(c), str, str2);
                    }
                }
            }
            Log.v(str, str2);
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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(externalStorageDirectory.getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append(MYLOG_PATH_SDCARD_DIR);
        stringBuilder.append(File.separator);
        stringBuilder.append(format);
        return stringBuilder.toString();
    }

    private static void writeLogtoFile(String str, String str2, String str3) {
        Date date = new Date();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(myLogSdf.format(date));
        String str4 = "    ";
        stringBuilder.append(str4);
        stringBuilder.append(str);
        stringBuilder.append(str4);
        stringBuilder.append(str2);
        stringBuilder.append(str4);
        stringBuilder.append(str3);
        str = stringBuilder.toString();
        try {
            str3 = new FileWriter(new File(getFilePath()), true);
            str2 = new BufferedWriter(str3);
            str2.write(str);
            str2.newLine();
            str2.close();
            str3.close();
        } catch (String str5) {
            str5.printStackTrace();
        }
    }

    public static String getFilePath() {
        String logPath = getLogPath();
        File file = new File(logPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        String format = logfile.format(new Date());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(logPath);
        stringBuilder.append(File.separator);
        stringBuilder.append(format);
        stringBuilder.append(MYLOGFILEName);
        return stringBuilder.toString();
    }

    public static void delFile() {
        String logPath = getLogPath();
        if (logPath != null && !"".equals(logPath)) {
            String format = logfile.format(getDateBefore());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(format);
            stringBuilder.append(MYLOGFILEName);
            File file = new File(logPath, stringBuilder.toString());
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
