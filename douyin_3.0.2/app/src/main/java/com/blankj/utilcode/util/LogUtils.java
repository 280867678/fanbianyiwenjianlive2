package com.blankj.utilcode.util;

import android.app.ActivityManager;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.RequiresApi;
import androidx.p013b.SimpleArrayMap;
import com.alipay.sdk.util.C1493g;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class LogUtils {

    /* renamed from: a */
    public static final int f10764a = 2;

    /* renamed from: b */
    public static final int f10765b = 3;

    /* renamed from: c */
    public static final int f10766c = 4;

    /* renamed from: d */
    public static final int f10767d = 5;

    /* renamed from: e */
    public static final int f10768e = 6;

    /* renamed from: f */
    public static final int f10769f = 7;

    /* renamed from: h */
    private static final int f10771h = 16;

    /* renamed from: i */
    private static final int f10772i = 32;

    /* renamed from: j */
    private static final int f10773j = 48;

    /* renamed from: m */
    private static final String f10776m = "┌";

    /* renamed from: n */
    private static final String f10777n = "├";

    /* renamed from: o */
    private static final String f10778o = "│ ";

    /* renamed from: p */
    private static final String f10779p = "└";

    /* renamed from: q */
    private static final String f10780q = "────────────────────────────────────────────────────────";

    /* renamed from: r */
    private static final String f10781r = "┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";

    /* renamed from: s */
    private static final String f10782s = "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────";

    /* renamed from: t */
    private static final String f10783t = "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";

    /* renamed from: u */
    private static final String f10784u = "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────";

    /* renamed from: v */
    private static final int f10785v = 3000;

    /* renamed from: w */
    private static final String f10786w = "log nothing";

    /* renamed from: x */
    private static final String f10787x = "null";

    /* renamed from: y */
    private static final String f10788y = "args";

    /* renamed from: z */
    private static final String f10789z = " ";

    /* renamed from: g */
    private static final char[] f10770g = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* renamed from: k */
    private static final String f10774k = System.getProperty("file.separator");

    /* renamed from: l */
    private static final String f10775l = System.getProperty("line.separator");

    /* renamed from: A */
    private static final C1650a f10759A = new C1650a();

    /* renamed from: B */
    private static final Gson f10760B = new GsonBuilder().m13787f().m13790c().m13783j();

    /* renamed from: C */
    private static final ThreadLocal<SimpleDateFormat> f10761C = new ThreadLocal<>();

    /* renamed from: D */
    private static final ExecutorService f10762D = Executors.newSingleThreadExecutor();

    /* renamed from: E */
    private static final SimpleArrayMap<Class, AbstractC1651b> f10763E = new SimpleArrayMap<>();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TYPE {
    }

    /* renamed from: com.blankj.utilcode.util.LogUtils$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1651b<T> {
        /* renamed from: a */
        public abstract String m27608a(T t);
    }

    private LogUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static C1650a m27701a() {
        return f10759A;
    }

    /* renamed from: a */
    public static void m27683a(Object... objArr) {
        m27695a(2, f10759A.m27619g(), objArr);
    }

    /* renamed from: a */
    public static void m27684a(String str, Object... objArr) {
        m27695a(2, str, objArr);
    }

    /* renamed from: b */
    public static void m27671b(Object... objArr) {
        m27695a(3, f10759A.m27619g(), objArr);
    }

    /* renamed from: b */
    public static void m27672b(String str, Object... objArr) {
        m27695a(3, str, objArr);
    }

    /* renamed from: c */
    public static void m27664c(Object... objArr) {
        m27695a(4, f10759A.m27619g(), objArr);
    }

    /* renamed from: c */
    public static void m27665c(String str, Object... objArr) {
        m27695a(4, str, objArr);
    }

    /* renamed from: d */
    public static void m27658d(Object... objArr) {
        m27695a(5, f10759A.m27619g(), objArr);
    }

    /* renamed from: d */
    public static void m27659d(String str, Object... objArr) {
        m27695a(5, str, objArr);
    }

    /* renamed from: e */
    public static void m27652e(Object... objArr) {
        m27695a(6, f10759A.m27619g(), objArr);
    }

    /* renamed from: e */
    public static void m27653e(String str, Object... objArr) {
        m27695a(6, str, objArr);
    }

    /* renamed from: f */
    public static void m27648f(Object... objArr) {
        m27695a(7, f10759A.m27619g(), objArr);
    }

    /* renamed from: f */
    public static void m27649f(String str, Object... objArr) {
        m27695a(7, str, objArr);
    }

    /* renamed from: a */
    public static void m27689a(Object obj) {
        m27695a(19, f10759A.m27619g(), obj);
    }

    /* renamed from: a */
    public static void m27700a(int i, Object obj) {
        m27695a(i | 16, f10759A.m27619g(), obj);
    }

    /* renamed from: a */
    public static void m27686a(String str, Object obj) {
        m27695a(19, str, obj);
    }

    /* renamed from: a */
    public static void m27698a(int i, String str, Object obj) {
        m27695a(i | 16, str, obj);
    }

    /* renamed from: b */
    public static void m27676b(Object obj) {
        m27695a(35, f10759A.m27619g(), obj);
    }

    /* renamed from: b */
    public static void m27681b(int i, Object obj) {
        m27695a(i | 32, f10759A.m27619g(), obj);
    }

    /* renamed from: b */
    public static void m27674b(String str, Object obj) {
        m27695a(35, str, obj);
    }

    /* renamed from: b */
    public static void m27680b(int i, String str, Object obj) {
        m27695a(i | 32, str, obj);
    }

    /* renamed from: a */
    public static void m27687a(String str) {
        m27695a(51, f10759A.m27619g(), str);
    }

    /* renamed from: a */
    public static void m27699a(int i, String str) {
        m27695a(i | 48, f10759A.m27619g(), str);
    }

    /* renamed from: a */
    public static void m27685a(String str, String str2) {
        m27695a(51, str, str2);
    }

    /* renamed from: a */
    public static void m27697a(int i, String str, String str2) {
        m27695a(i | 48, str, str2);
    }

    /* renamed from: a */
    public static void m27695a(int i, String str, Object... objArr) {
        if (f10759A.m27624e()) {
            int i2 = i & 15;
            int i3 = i & PsExtractor.f15103i;
            if (!f10759A.m27621f() && !f10759A.m27617i() && i3 != 16) {
                return;
            }
            if (i2 >= f10759A.f10804l || i2 >= f10759A.f10805m) {
                C1653d c = m27666c(str);
                String a = m27692a(i3, objArr);
                if (f10759A.m27621f() && i3 != 16 && i2 >= f10759A.f10804l) {
                    m27693a(i2, c.f10810a, c.f10811b, a);
                }
                if ((f10759A.m27617i() || i3 == 16) && i2 >= f10759A.f10805m) {
                    String str2 = c.f10810a;
                    m27656e(i2, str2, c.f10812c + a);
                }
            }
        }
    }

    /* renamed from: c */
    private static C1653d m27666c(String str) {
        String str2;
        String str3;
        String name;
        if (f10759A.f10799g || f10759A.m27618h()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int o = f10759A.m27611o() + 3;
            if (o >= stackTrace.length) {
                String a = m27688a(stackTrace[3]);
                if (!f10759A.f10799g || !m27646g(str)) {
                    a = str;
                } else {
                    int indexOf = a.indexOf(46);
                    if (indexOf != -1) {
                        a = a.substring(0, indexOf);
                    }
                }
                return new C1653d(a, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[o];
            String a2 = m27688a(stackTraceElement);
            if (!f10759A.f10799g || !m27646g(str)) {
                str3 = str;
            } else {
                int indexOf2 = a2.indexOf(46);
                str3 = indexOf2 == -1 ? a2 : a2.substring(0, indexOf2);
            }
            if (f10759A.m27618h()) {
                String formatter = new Formatter().format("%s, %s.%s(%s:%d)", Thread.currentThread().getName(), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), a2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str4 = " [" + formatter + "]: ";
                if (f10759A.m27612n() <= 1) {
                    return new C1653d(str3, new String[]{formatter}, str4);
                }
                String[] strArr = new String[Math.min(f10759A.m27612n(), stackTrace.length - o)];
                strArr[0] = formatter;
                String formatter2 = new Formatter().format("%" + (name.length() + 2) + "s", "").toString();
                int length = strArr.length;
                for (int i = 1; i < length; i++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i + o];
                    strArr[i] = new Formatter().format("%s%s.%s(%s:%d)", formatter2, stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), m27688a(stackTraceElement2), Integer.valueOf(stackTraceElement2.getLineNumber())).toString();
                }
                return new C1653d(str3, strArr, str4);
            }
            str2 = str3;
        } else {
            str2 = f10759A.m27619g();
        }
        return new C1653d(str2, null, ": ");
    }

    /* renamed from: a */
    private static String m27688a(StackTraceElement stackTraceElement) {
        String fileName = stackTraceElement.getFileName();
        if (fileName != null) {
            return fileName;
        }
        String className = stackTraceElement.getClassName();
        String[] split = className.split("\\.");
        if (split.length > 0) {
            className = split[split.length - 1];
        }
        int indexOf = className.indexOf(36);
        if (indexOf != -1) {
            className = className.substring(0, indexOf);
        }
        return className + ".java";
    }

    /* renamed from: a */
    private static String m27692a(int i, Object... objArr) {
        String str = f10787x;
        if (objArr != null) {
            if (objArr.length == 1) {
                str = m27669c(i, objArr[0]);
            } else {
                StringBuilder sb = new StringBuilder();
                int length = objArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj = objArr[i2];
                    sb.append(f10788y);
                    sb.append("[");
                    sb.append(i2);
                    sb.append("]");
                    sb.append(" = ");
                    sb.append(m27661d(obj));
                    sb.append(f10775l);
                }
                str = sb.toString();
            }
        }
        return str.length() == 0 ? f10786w : str;
    }

    /* renamed from: c */
    private static String m27669c(int i, Object obj) {
        if (obj == null) {
            return f10787x;
        }
        if (i == 32) {
            return C1652c.m27601b(obj);
        }
        if (i == 48) {
            return C1652c.m27603a(obj.toString());
        }
        return m27661d(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static String m27661d(Object obj) {
        AbstractC1651b bVar;
        if (obj == null) {
            return f10787x;
        }
        if (f10763E.isEmpty() || (bVar = f10763E.get(m27655e(obj))) == null) {
            return C1652c.m27604a(obj);
        }
        return bVar.m27608a(obj);
    }

    /* renamed from: a */
    private static void m27693a(int i, String str, String[] strArr, String str2) {
        if (f10759A.m27615k()) {
            m27662d(i, str, m27678b(i, str, strArr, str2));
            return;
        }
        m27696a(i, str, true);
        m27694a(i, str, strArr);
        m27679b(i, str, str2);
        m27696a(i, str, false);
    }

    /* renamed from: a */
    private static void m27696a(int i, String str, boolean z) {
        if (f10759A.m27616j()) {
            Log.println(i, str, z ? f10782s : f10784u);
        }
    }

    /* renamed from: a */
    private static void m27694a(int i, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (f10759A.m27616j()) {
                    str2 = f10778o + str2;
                }
                Log.println(i, str, str2);
            }
            if (f10759A.m27616j()) {
                Log.println(i, str, f10783t);
            }
        }
    }

    /* renamed from: b */
    private static void m27679b(int i, String str, String str2) {
        int length = str2.length();
        int i2 = length / 3000;
        if (i2 > 0) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i4 + 3000;
                m27668c(i, str, str2.substring(i4, i5));
                i3++;
                i4 = i5;
            }
            if (i4 != length) {
                m27668c(i, str, str2.substring(i4, length));
                return;
            }
            return;
        }
        m27668c(i, str, str2);
    }

    /* renamed from: c */
    private static void m27668c(int i, String str, String str2) {
        String[] split;
        if (!f10759A.m27616j()) {
            Log.println(i, str, str2);
            return;
        }
        new StringBuilder();
        for (String str3 : str2.split(f10775l)) {
            Log.println(i, str, f10778o + str3);
        }
    }

    /* renamed from: b */
    private static String m27678b(int i, String str, String[] strArr, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(f10789z);
        sb.append(f10775l);
        int i2 = 0;
        if (f10759A.m27616j()) {
            sb.append(f10782s);
            sb.append(f10775l);
            if (strArr != null) {
                for (String str3 : strArr) {
                    sb.append(f10778o);
                    sb.append(str3);
                    sb.append(f10775l);
                }
                sb.append(f10783t);
                sb.append(f10775l);
            }
            String[] split = str2.split(f10775l);
            int length = split.length;
            while (i2 < length) {
                String str4 = split[i2];
                sb.append(f10778o);
                sb.append(str4);
                sb.append(f10775l);
                i2++;
            }
            sb.append(f10784u);
        } else {
            if (strArr != null) {
                int length2 = strArr.length;
                while (i2 < length2) {
                    sb.append(strArr[i2]);
                    sb.append(f10775l);
                    i2++;
                }
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    /* renamed from: d */
    private static void m27662d(int i, String str, String str2) {
        int length = str2.length();
        int i2 = length / 3000;
        if (i2 > 0) {
            int i3 = 1;
            int i4 = 3000;
            if (f10759A.m27616j()) {
                Log.println(i, str, str2.substring(0, 3000) + f10775l + f10784u);
                while (i3 < i2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(f10789z);
                    sb.append(f10775l);
                    sb.append(f10782s);
                    sb.append(f10775l);
                    sb.append(f10778o);
                    int i5 = i4 + 3000;
                    sb.append(str2.substring(i4, i5));
                    sb.append(f10775l);
                    sb.append(f10784u);
                    Log.println(i, str, sb.toString());
                    i3++;
                    i4 = i5;
                }
                if (i4 != length) {
                    Log.println(i, str, f10789z + f10775l + f10782s + f10775l + f10778o + str2.substring(i4, length));
                    return;
                }
                return;
            }
            Log.println(i, str, str2.substring(0, 3000));
            while (i3 < i2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(f10789z);
                sb2.append(f10775l);
                int i6 = i4 + 3000;
                sb2.append(str2.substring(i4, i6));
                Log.println(i, str, sb2.toString());
                i3++;
                i4 = i6;
            }
            if (i4 != length) {
                Log.println(i, str, f10789z + f10775l + str2.substring(i4, length));
                return;
            }
            return;
        }
        Log.println(i, str, str2);
    }

    /* renamed from: e */
    private static void m27656e(int i, String str, String str2) {
        String format = m27645h().format(new Date(System.currentTimeMillis()));
        String substring = format.substring(0, 10);
        String substring2 = format.substring(11);
        String str3 = f10759A.m27632c() + f10759A.m27627d() + "-" + substring + "-" + f10759A.m27644a() + ".txt";
        if (!m27660d(str3)) {
            Log.e("LogUtils", "create " + str3 + " failed!");
            return;
        }
        m27673b(substring2 + f10770g[i - 2] + "/" + str + str2 + f10775l, str3);
    }

    /* renamed from: h */
    private static SimpleDateFormat m27645h() {
        SimpleDateFormat simpleDateFormat = f10761C.get();
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        f10761C.set(simpleDateFormat2);
        return simpleDateFormat2;
    }

    /* renamed from: d */
    private static boolean m27660d(String str) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!m27690a(file.getParentFile())) {
            return false;
        }
        try {
            m27654e(str);
            boolean createNewFile = file.createNewFile();
            if (createNewFile) {
                m27650f(str);
            }
            return createNewFile;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: e */
    private static void m27654e(String str) {
        File[] listFiles;
        if (f10759A.m27610p() > 0 && (listFiles = new File(str).getParentFile().listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.LogUtils.1
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str2) {
                return str2.matches("^" + LogUtils.f10759A.m27627d() + "-[0-9]{4}-[0-9]{2}-[0-9]{2}-" + LogUtils.f10759A.m27644a() + ".txt$");
            }
        })) != null && listFiles.length > 0) {
            int length = str.length();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str.substring(length - 14, length - 4)).getTime() - (f10759A.m27610p() * 86400000);
                for (final File file : listFiles) {
                    String name = file.getName();
                    int length2 = name.length();
                    if (simpleDateFormat.parse(name.substring(length2 - 14, length2 - 4)).getTime() <= time) {
                        f10762D.execute(new Runnable() { // from class: com.blankj.utilcode.util.LogUtils.2
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!file.delete()) {
                                    Log.e("LogUtils", "delete " + file + " failed!");
                                }
                            }
                        });
                    }
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: f */
    private static void m27650f(String str) {
        String str2 = "";
        int i = 0;
        try {
            PackageInfo packageInfo = Utils.m27424a().getPackageManager().getPackageInfo(Utils.m27424a().getPackageName(), 0);
            if (packageInfo != null) {
                str2 = packageInfo.versionName;
                i = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        String substring = str.substring(str.length() - 14, str.length() - 4);
        m27673b("************* Log Head ****************\nDate of Log        : " + substring + "\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nApp VersionName    : " + str2 + "\nApp VersionCode    : " + i + "\n************* Log Head ****************\n\n", str);
    }

    /* renamed from: a */
    private static boolean m27690a(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static boolean m27646g(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private static void m27673b(final String str, final String str2) {
        f10762D.execute(new Runnable() { // from class: com.blankj.utilcode.util.LogUtils.3
            @Override // java.lang.Runnable
            public void run() {
                Throwable th;
                IOException e;
                BufferedWriter bufferedWriter;
                BufferedWriter bufferedWriter2 = null;
                try {
                    try {
                        try {
                            bufferedWriter = new BufferedWriter(new FileWriter(str2, true));
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            return;
                        }
                    } catch (IOException e3) {
                        e = e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    bufferedWriter.write(str);
                    bufferedWriter.close();
                } catch (IOException e4) {
                    e = e4;
                    bufferedWriter2 = bufferedWriter;
                    e.printStackTrace();
                    Log.e("LogUtils", "log to " + str2 + " failed!");
                    if (bufferedWriter2 != null) {
                        bufferedWriter2.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedWriter2 = bufferedWriter;
                    if (bufferedWriter2 != null) {
                        try {
                            bufferedWriter2.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    throw th;
                }
            }
        });
    }

    /* renamed from: com.blankj.utilcode.util.LogUtils$a */
    /* loaded from: classes.dex */
    public static class C1650a {

        /* renamed from: a */
        private String f10793a;

        /* renamed from: b */
        private String f10794b;

        /* renamed from: c */
        private String f10795c;

        /* renamed from: d */
        private boolean f10796d;

        /* renamed from: e */
        private boolean f10797e;

        /* renamed from: f */
        private String f10798f;

        /* renamed from: g */
        private boolean f10799g;

        /* renamed from: h */
        private boolean f10800h;

        /* renamed from: i */
        private boolean f10801i;

        /* renamed from: j */
        private boolean f10802j;

        /* renamed from: k */
        private boolean f10803k;

        /* renamed from: l */
        private int f10804l;

        /* renamed from: m */
        private int f10805m;

        /* renamed from: n */
        private int f10806n;

        /* renamed from: o */
        private int f10807o;

        /* renamed from: p */
        private int f10808p;

        /* renamed from: q */
        private String f10809q;

        private C1650a() {
            this.f10795c = "util";
            this.f10796d = true;
            this.f10797e = true;
            this.f10798f = "";
            this.f10799g = true;
            this.f10800h = true;
            this.f10801i = false;
            this.f10802j = true;
            this.f10803k = true;
            this.f10804l = 2;
            this.f10805m = 2;
            this.f10806n = 1;
            this.f10807o = 0;
            this.f10808p = -1;
            this.f10809q = m27609q();
            if (this.f10793a == null) {
                if (!"mounted".equals(Environment.getExternalStorageState()) || Utils.m27424a().getExternalCacheDir() == null) {
                    this.f10793a = Utils.m27424a().getCacheDir() + LogUtils.f10774k + "log" + LogUtils.f10774k;
                    return;
                }
                this.f10793a = Utils.m27424a().getExternalCacheDir() + LogUtils.f10774k + "log" + LogUtils.f10774k;
            }
        }

        /* renamed from: a */
        public C1650a m27638a(boolean z) {
            this.f10796d = z;
            return this;
        }

        /* renamed from: b */
        public C1650a m27633b(boolean z) {
            this.f10797e = z;
            return this;
        }

        /* renamed from: a */
        public C1650a m27639a(String str) {
            if (LogUtils.m27646g(str)) {
                this.f10798f = "";
                this.f10799g = true;
            } else {
                this.f10798f = str;
                this.f10799g = false;
            }
            return this;
        }

        /* renamed from: c */
        public C1650a m27628c(boolean z) {
            this.f10800h = z;
            return this;
        }

        /* renamed from: d */
        public C1650a m27625d(boolean z) {
            this.f10801i = z;
            return this;
        }

        /* renamed from: b */
        public C1650a m27634b(String str) {
            if (LogUtils.m27646g(str)) {
                this.f10794b = null;
            } else {
                if (!str.endsWith(LogUtils.f10774k)) {
                    str = str + LogUtils.f10774k;
                }
                this.f10794b = str;
            }
            return this;
        }

        /* renamed from: a */
        public C1650a m27640a(File file) {
            String str;
            if (file == null) {
                str = null;
            } else {
                str = file.getAbsolutePath() + LogUtils.f10774k;
            }
            this.f10794b = str;
            return this;
        }

        /* renamed from: c */
        public C1650a m27629c(String str) {
            if (LogUtils.m27646g(str)) {
                this.f10795c = "util";
            } else {
                this.f10795c = str;
            }
            return this;
        }

        /* renamed from: e */
        public C1650a m27622e(boolean z) {
            this.f10802j = z;
            return this;
        }

        /* renamed from: f */
        public C1650a m27620f(boolean z) {
            this.f10803k = z;
            return this;
        }

        /* renamed from: a */
        public C1650a m27643a(int i) {
            this.f10804l = i;
            return this;
        }

        /* renamed from: b */
        public C1650a m27636b(int i) {
            this.f10805m = i;
            return this;
        }

        /* renamed from: c */
        public C1650a m27631c(@IntRange(from = 1) int i) {
            this.f10806n = i;
            return this;
        }

        /* renamed from: d */
        public C1650a m27626d(@IntRange(from = 0) int i) {
            this.f10807o = i;
            return this;
        }

        /* renamed from: e */
        public C1650a m27623e(@IntRange(from = 1) int i) {
            this.f10808p = i;
            return this;
        }

        /* renamed from: a */
        public final <T> C1650a m27641a(AbstractC1651b<T> bVar) {
            if (bVar != null) {
                LogUtils.f10763E.put(LogUtils.m27677b((AbstractC1651b) bVar), bVar);
            }
            return this;
        }

        /* renamed from: a */
        public String m27644a() {
            return this.f10809q;
        }

        /* renamed from: b */
        public String m27637b() {
            return this.f10793a;
        }

        /* renamed from: c */
        public String m27632c() {
            String str = this.f10794b;
            return str == null ? this.f10793a : str;
        }

        /* renamed from: d */
        public String m27627d() {
            return this.f10795c;
        }

        /* renamed from: e */
        public boolean m27624e() {
            return this.f10796d;
        }

        /* renamed from: f */
        public boolean m27621f() {
            return this.f10797e;
        }

        /* renamed from: g */
        public String m27619g() {
            return LogUtils.m27646g(this.f10798f) ? "" : this.f10798f;
        }

        /* renamed from: h */
        public boolean m27618h() {
            return this.f10800h;
        }

        /* renamed from: i */
        public boolean m27617i() {
            return this.f10801i;
        }

        /* renamed from: j */
        public boolean m27616j() {
            return this.f10802j;
        }

        /* renamed from: k */
        public boolean m27615k() {
            return this.f10803k;
        }

        /* renamed from: l */
        public char m27614l() {
            return LogUtils.f10770g[this.f10804l - 2];
        }

        /* renamed from: m */
        public char m27613m() {
            return LogUtils.f10770g[this.f10805m - 2];
        }

        /* renamed from: n */
        public int m27612n() {
            return this.f10806n;
        }

        /* renamed from: o */
        public int m27611o() {
            return this.f10807o;
        }

        /* renamed from: p */
        public int m27610p() {
            return this.f10808p;
        }

        /* renamed from: q */
        private static String m27609q() {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
            ActivityManager activityManager = (ActivityManager) Utils.m27424a().getSystemService("activity");
            if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null || runningAppProcesses.size() == 0) {
                return "";
            }
            int myPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == myPid && runningAppProcessInfo.processName != null) {
                    return runningAppProcessInfo.processName;
                }
            }
            return "";
        }

        public String toString() {
            return "process: " + m27644a() + LogUtils.f10775l + "switch: " + m27624e() + LogUtils.f10775l + "console: " + m27621f() + LogUtils.f10775l + "tag: " + m27619g() + LogUtils.f10775l + "head: " + m27618h() + LogUtils.f10775l + "file: " + m27617i() + LogUtils.f10775l + "dir: " + m27632c() + LogUtils.f10775l + "filePrefix: " + m27627d() + LogUtils.f10775l + "border: " + m27616j() + LogUtils.f10775l + "singleTag: " + m27615k() + LogUtils.f10775l + "consoleFilter: " + m27614l() + LogUtils.f10775l + "fileFilter: " + m27613m() + LogUtils.f10775l + "stackDeep: " + m27612n() + LogUtils.f10775l + "stackOffset: " + m27611o() + LogUtils.f10775l + "saveDays: " + m27610p() + LogUtils.f10775l + "formatter: " + LogUtils.f10763E;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.LogUtils$d */
    /* loaded from: classes.dex */
    public static class C1653d {

        /* renamed from: a */
        String f10810a;

        /* renamed from: b */
        String[] f10811b;

        /* renamed from: c */
        String f10812c;

        C1653d(String str, String[] strArr, String str2) {
            this.f10810a = str;
            this.f10811b = strArr;
            this.f10812c = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.LogUtils$c */
    /* loaded from: classes.dex */
    public static class C1652c {
        private C1652c() {
        }

        /* renamed from: a */
        static String m27604a(Object obj) {
            return obj.getClass().isArray() ? m27599c(obj) : obj instanceof Throwable ? m27602a((Throwable) obj) : obj instanceof Bundle ? m27605a((Bundle) obj) : obj instanceof Intent ? m27606a((Intent) obj) : obj.toString();
        }

        /* renamed from: b */
        static String m27601b(Object obj) {
            if (obj instanceof CharSequence) {
                return m27600b(obj.toString());
            }
            try {
                return LogUtils.f10760B.m13824b(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }

        /* renamed from: a */
        static String m27603a(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
                newTransformer.setOutputProperty("indent", "yes");
                newTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
                newTransformer.transform(streamSource, streamResult);
                String obj = streamResult.getWriter().toString();
                return obj.replaceFirst(">", ">" + LogUtils.f10775l);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        /* renamed from: a */
        private static String m27602a(Throwable th) {
            return ThrowableUtils.m26697a(th);
        }

        /* renamed from: a */
        private static String m27605a(Bundle bundle) {
            Iterator<String> it = bundle.keySet().iterator();
            if (!it.hasNext()) {
                return "Bundle {}";
            }
            StringBuilder sb = new StringBuilder(128);
            sb.append("Bundle { ");
            while (true) {
                String next = it.next();
                Object obj = bundle.get(next);
                sb.append(next);
                sb.append('=');
                if (obj instanceof Bundle) {
                    sb.append(obj == bundle ? "(this Bundle)" : m27605a((Bundle) obj));
                } else {
                    sb.append(LogUtils.m27661d(obj));
                }
                if (!it.hasNext()) {
                    sb.append(" }");
                    return sb.toString();
                }
                sb.append(',');
                sb.append(' ');
            }
        }

        /* renamed from: a */
        private static String m27606a(Intent intent) {
            boolean z;
            Intent selector;
            ClipData clipData;
            StringBuilder sb = new StringBuilder(128);
            sb.append("Intent { ");
            String action = intent.getAction();
            boolean z2 = true;
            if (action != null) {
                sb.append("act=");
                sb.append(action);
                z = false;
            } else {
                z = true;
            }
            Set<String> categories = intent.getCategories();
            if (categories != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("cat=[");
                for (String str : categories) {
                    if (!z2) {
                        sb.append(',');
                    }
                    sb.append(str);
                    z2 = false;
                }
                sb.append("]");
                z = false;
            }
            Uri data = intent.getData();
            if (data != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("dat=");
                sb.append(data);
                z = false;
            }
            String type = intent.getType();
            if (type != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("typ=");
                sb.append(type);
                z = false;
            }
            int flags = intent.getFlags();
            if (flags != 0) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("flg=0x");
                sb.append(Integer.toHexString(flags));
                z = false;
            }
            String str2 = intent.getPackage();
            if (str2 != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("pkg=");
                sb.append(str2);
                z = false;
            }
            ComponentName component = intent.getComponent();
            if (component != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("cmp=");
                sb.append(component.flattenToShortString());
                z = false;
            }
            Rect sourceBounds = intent.getSourceBounds();
            if (sourceBounds != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("bnds=");
                sb.append(sourceBounds.toShortString());
                z = false;
            }
            if (Build.VERSION.SDK_INT >= 16 && (clipData = intent.getClipData()) != null) {
                if (!z) {
                    sb.append(' ');
                }
                m27607a(clipData, sb);
                z = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("extras={");
                sb.append(m27605a(extras));
                sb.append('}');
                z = false;
            }
            if (Build.VERSION.SDK_INT >= 15 && (selector = intent.getSelector()) != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("sel={");
                sb.append(selector == intent ? "(this Intent)" : m27606a(selector));
                sb.append(C1493g.f10008d);
            }
            sb.append(" }");
            return sb.toString();
        }

        /* renamed from: b */
        private static String m27600b(String str) {
            try {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (charAt == '{') {
                        return new JSONObject(str).toString(2);
                    }
                    if (charAt == '[') {
                        return new JSONArray(str).toString(2);
                    }
                    if (!Character.isWhitespace(charAt)) {
                        return str;
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return str;
        }

        @RequiresApi(api = 16)
        /* renamed from: a */
        private static void m27607a(ClipData clipData, StringBuilder sb) {
            ClipData.Item itemAt = clipData.getItemAt(0);
            if (itemAt == null) {
                sb.append("ClipData.Item {}");
                return;
            }
            sb.append("ClipData.Item { ");
            String htmlText = itemAt.getHtmlText();
            if (htmlText != null) {
                sb.append("H:");
                sb.append(htmlText);
                sb.append(C1493g.f10008d);
                return;
            }
            CharSequence text = itemAt.getText();
            if (text != null) {
                sb.append("T:");
                sb.append(text);
                sb.append(C1493g.f10008d);
                return;
            }
            Uri uri = itemAt.getUri();
            if (uri != null) {
                sb.append("U:");
                sb.append(uri);
                sb.append(C1493g.f10008d);
                return;
            }
            Intent intent = itemAt.getIntent();
            if (intent != null) {
                sb.append("I:");
                sb.append(m27606a(intent));
                sb.append(C1493g.f10008d);
                return;
            }
            sb.append("NULL");
            sb.append(C1493g.f10008d);
        }

        /* renamed from: c */
        private static String m27599c(Object obj) {
            if (obj instanceof Object[]) {
                return Arrays.deepToString((Object[]) obj);
            }
            if (obj instanceof boolean[]) {
                return Arrays.toString((boolean[]) obj);
            }
            if (obj instanceof byte[]) {
                return Arrays.toString((byte[]) obj);
            }
            if (obj instanceof char[]) {
                return Arrays.toString((char[]) obj);
            }
            if (obj instanceof double[]) {
                return Arrays.toString((double[]) obj);
            }
            if (obj instanceof float[]) {
                return Arrays.toString((float[]) obj);
            }
            if (obj instanceof int[]) {
                return Arrays.toString((int[]) obj);
            }
            if (obj instanceof long[]) {
                return Arrays.toString((long[]) obj);
            }
            if (obj instanceof short[]) {
                return Arrays.toString((short[]) obj);
            }
            throw new IllegalArgumentException("Array has incompatible type: " + obj.getClass());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static <T> Class m27677b(AbstractC1651b<T> bVar) {
        Type type;
        Type[] genericInterfaces = bVar.getClass().getGenericInterfaces();
        if (genericInterfaces.length == 1) {
            type = genericInterfaces[0];
        } else {
            type = bVar.getClass().getGenericSuperclass();
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        while (type2 instanceof ParameterizedType) {
            type2 = ((ParameterizedType) type2).getRawType();
        }
        String obj = type2.toString();
        if (obj.startsWith("class ")) {
            obj = obj.substring(6);
        } else if (obj.startsWith("interface ")) {
            obj = obj.substring(10);
        }
        try {
            return Class.forName(obj);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: e */
    private static Class m27655e(Object obj) {
        String str;
        Class<?> cls = obj.getClass();
        if (cls.isAnonymousClass() || cls.isSynthetic()) {
            Type[] genericInterfaces = cls.getGenericInterfaces();
            if (genericInterfaces.length == 1) {
                Type type = genericInterfaces[0];
                while (type instanceof ParameterizedType) {
                    type = ((ParameterizedType) type).getRawType();
                }
                str = type.toString();
            } else {
                Type genericSuperclass = cls.getGenericSuperclass();
                while (genericSuperclass instanceof ParameterizedType) {
                    genericSuperclass = ((ParameterizedType) genericSuperclass).getRawType();
                }
                str = genericSuperclass.toString();
            }
            if (str.startsWith("class ")) {
                str = str.substring(6);
            } else if (str.startsWith("interface ")) {
                str = str.substring(10);
            }
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        return cls;
    }
}
