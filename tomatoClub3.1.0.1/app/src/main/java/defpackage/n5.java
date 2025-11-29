package defpackage;

import android.os.Environment;
import android.util.Log;
import com.tomatolive.library.utils.DateUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* compiled from: LogUtil.java */
/* renamed from: n5  reason: default package */
/* loaded from: classes.dex */
public class n5 {
    private static Boolean a = false;
    public static Boolean b = true;
    private static char c = 'i';
    private static String d = "MH-VTM";
    private static String e = "anzer_explain_log.txt";
    private static SimpleDateFormat f = new SimpleDateFormat(DateUtils.C_TIME_PATTON_DEFAULT);
    private static SimpleDateFormat g = new SimpleDateFormat(DateUtils.C_DATE_PATTON_DEFAULT);

    public static void a(String str, String str2) {
        a(str, str2, 'i');
    }

    private static void a(String str, String str2, char c2) {
        char c3;
        char c4;
        char c5;
        char c6;
        if (a.booleanValue()) {
            if ('e' == c2 && ('e' == (c6 = c) || 'v' == c6)) {
                Log.e(str, str2);
            } else if ('w' == c2 && ('w' == (c5 = c) || 'v' == c5)) {
                Log.w(str, str2);
            } else if ('d' == c2 && ('d' == (c4 = c) || 'v' == c4)) {
                Log.d(str, str2);
            } else if ('i' == c2 && ('d' == (c3 = c) || 'v' == c3)) {
                Log.i(str, str2);
            } else {
                Log.v(str, str2);
            }
            if (b.booleanValue()) {
                a(String.valueOf(c2), str, str2);
            }
        }
    }

    private static String a() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return "";
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        return externalStorageDirectory.getAbsolutePath() + File.separator + d;
    }

    private static void a(String str, String str2, String str3) {
        Date date;
        String format = g.format(new Date());
        String str4 = f.format(date) + "    " + str + "    " + str2 + "    " + str3;
        String a2 = a();
        if (a2 != null && !"".equals(a2)) {
            try {
                File file = new File(a2);
                if (!file.exists()) {
                    file.mkdir();
                }
                FileWriter fileWriter = new FileWriter(new File(a2 + File.separator + format + e), true);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                bufferedWriter.write(str4);
                bufferedWriter.newLine();
                bufferedWriter.close();
                fileWriter.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }
}
