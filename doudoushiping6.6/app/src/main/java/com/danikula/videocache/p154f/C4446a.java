package com.danikula.videocache.p154f;

import android.os.Environment;
import android.util.Log;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* renamed from: com.danikula.videocache.f.a */
/* loaded from: classes2.dex */
public class C4446a {

    /* renamed from: b */
    private static Boolean f12961b = false;

    /* renamed from: a */
    public static Boolean f12960a = true;

    /* renamed from: c */
    private static char f12962c = 'i';

    /* renamed from: d */
    private static String f12963d = "MH-VTM";

    /* renamed from: e */
    private static int f12964e = 0;

    /* renamed from: f */
    private static String f12965f = "anzer_explain_log.txt";

    /* renamed from: g */
    private static SimpleDateFormat f12966g = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: h */
    private static SimpleDateFormat f12967h = new SimpleDateFormat("yyyy-MM-dd");

    /* renamed from: a */
    public static void m55765a(String str, Object obj) {
        m55763a(str, obj.toString(), 'w');
    }

    /* renamed from: b */
    public static void m55760b(String str, Object obj) {
        m55763a(str, obj.toString(), 'e');
    }

    /* renamed from: c */
    public static void m55757c(String str, Object obj) {
        m55763a(str, obj.toString(), 'd');
    }

    /* renamed from: d */
    public static void m55754d(String str, Object obj) {
        m55763a(str, obj.toString(), 'i');
    }

    /* renamed from: e */
    public static void m55751e(String str, Object obj) {
        m55763a(str, obj.toString(), 'v');
    }

    /* renamed from: a */
    public static void m55764a(String str, String str2) {
        m55763a(str, str2, 'w');
    }

    /* renamed from: b */
    public static void m55759b(String str, String str2) {
        m55763a(str, str2, 'e');
    }

    /* renamed from: c */
    public static void m55756c(String str, String str2) {
        m55763a(str, str2, 'd');
    }

    /* renamed from: d */
    public static void m55753d(String str, String str2) {
        m55763a(str, str2, 'i');
    }

    /* renamed from: e */
    public static void m55750e(String str, String str2) {
        m55763a(str, str2, 'v');
    }

    /* renamed from: a */
    public static void m55766a() {
        f12961b = true;
    }

    /* renamed from: b */
    public static void m55761b() {
        f12961b = false;
    }

    /* renamed from: a */
    private static void m55763a(String str, String str2, char c) {
        char c2;
        char c3;
        char c4;
        char c5;
        if (f12961b.booleanValue()) {
            if ('e' == c && ('e' == (c5 = f12962c) || 'v' == c5)) {
                Log.e(str, str2);
            } else if ('w' == c && ('w' == (c4 = f12962c) || 'v' == c4)) {
                Log.w(str, str2);
            } else if ('d' == c && ('d' == (c3 = f12962c) || 'v' == c3)) {
                Log.d(str, str2);
            } else if ('i' == c && ('d' == (c2 = f12962c) || 'v' == c2)) {
                Log.i(str, str2);
            } else {
                Log.v(str, str2);
            }
            if (f12960a.booleanValue()) {
                m55762a(String.valueOf(c), str, str2);
            }
        }
    }

    /* renamed from: d */
    private static String m55755d() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return "";
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        return externalStorageDirectory.getAbsolutePath() + File.separator + f12963d;
    }

    /* renamed from: a */
    private static void m55762a(String str, String str2, String str3) {
        Date date;
        String format = f12967h.format(new Date());
        String str4 = f12966g.format(date) + "    " + str + "    " + str2 + "    " + str3;
        String d = m55755d();
        if (d != null && !"".equals(d)) {
            try {
                File file = new File(d);
                if (!file.exists()) {
                    file.mkdir();
                }
                FileWriter fileWriter = new FileWriter(new File(d + File.separator + format + f12965f), true);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                bufferedWriter.write(str4);
                bufferedWriter.newLine();
                bufferedWriter.close();
                fileWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public static void m55758c() {
        String d = m55755d();
        if (d != null && !"".equals(d)) {
            String format = f12967h.format(m55752e());
            File file = new File(d, format + f12965f);
            if (file.exists()) {
                file.delete();
            }
        }
    }

    /* renamed from: e */
    private static Date m55752e() {
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(5, calendar.get(5) - f12964e);
        return calendar.getTime();
    }
}
