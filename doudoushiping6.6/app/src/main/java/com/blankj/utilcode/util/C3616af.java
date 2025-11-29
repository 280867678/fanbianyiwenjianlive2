package com.blankj.utilcode.util;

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
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0250x;
import android.support.p019v4.util.SimpleArrayMap;
import android.util.Log;
import cd.C22358;
import com.alipay.sdk.util.C2794j;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.one.cucumber.utils.C10723w;
import com.umeng.commonsdk.proguard.C16041ao;
import com.xiaomi.mipush.sdk.C16737c;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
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
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.blankj.utilcode.util.af */
/* loaded from: classes3.dex */
public final class C3616af {

    /* renamed from: B */
    private static SimpleDateFormat f10865B = null;

    /* renamed from: a */
    public static final int f10868a = 2;

    /* renamed from: b */
    public static final int f10869b = 3;

    /* renamed from: c */
    public static final int f10870c = 4;

    /* renamed from: d */
    public static final int f10871d = 5;

    /* renamed from: e */
    public static final int f10872e = 6;

    /* renamed from: f */
    public static final int f10873f = 7;

    /* renamed from: h */
    private static final int f10875h = 16;

    /* renamed from: i */
    private static final int f10876i = 32;

    /* renamed from: j */
    private static final int f10877j = 48;

    /* renamed from: m */
    private static final String f10880m = "┌";

    /* renamed from: n */
    private static final String f10881n = "├";

    /* renamed from: o */
    private static final String f10882o = "│ ";

    /* renamed from: p */
    private static final String f10883p = "└";

    /* renamed from: q */
    private static final String f10884q = "────────────────────────────────────────────────────────";

    /* renamed from: r */
    private static final String f10885r = "┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";

    /* renamed from: s */
    private static final String f10886s = "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────";

    /* renamed from: t */
    private static final String f10887t = "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";

    /* renamed from: u */
    private static final String f10888u = "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────";

    /* renamed from: v */
    private static final int f10889v = 1100;

    /* renamed from: w */
    private static final String f10890w = "log nothing";

    /* renamed from: x */
    private static final String f10891x = "null";

    /* renamed from: y */
    private static final String f10892y = "args";

    /* renamed from: z */
    private static final String f10893z = " ";

    /* renamed from: g */
    private static final char[] f10874g = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* renamed from: k */
    private static final String f10878k = System.getProperty("file.separator");

    /* renamed from: l */
    private static final String f10879l = System.getProperty("line.separator");

    /* renamed from: A */
    private static final C3620a f10864A = new C3620a();

    /* renamed from: C */
    private static final ExecutorService f10866C = Executors.newSingleThreadExecutor();

    /* renamed from: D */
    private static final SimpleArrayMap<Class, AbstractC3622c> f10867D = new SimpleArrayMap<>();

    /* renamed from: com.blankj.utilcode.util.af$b */
    /* loaded from: classes2.dex */
    public interface AbstractC3621b {
        /* renamed from: a */
        void m59357a(String str, String str2);
    }

    /* renamed from: com.blankj.utilcode.util.af$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC3622c<T> {
        /* renamed from: a */
        public abstract String m59356a(T t);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.blankj.utilcode.util.af$e */
    /* loaded from: classes3.dex */
    public @interface AbstractC3624e {
    }

    private C3616af() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static C3620a m59452a() {
        return f10864A;
    }

    /* renamed from: a */
    public static void m59434a(Object... objArr) {
        m59446a(2, f10864A.m59367g(), objArr);
    }

    /* renamed from: a */
    public static void m59435a(String str, Object... objArr) {
        m59446a(2, str, objArr);
    }

    /* renamed from: b */
    public static void m59422b(Object... objArr) {
        m59446a(3, f10864A.m59367g(), objArr);
    }

    /* renamed from: b */
    public static void m59423b(String str, Object... objArr) {
        m59446a(3, str, objArr);
    }

    /* renamed from: c */
    public static void m59414c(Object... objArr) {
        m59446a(4, f10864A.m59367g(), objArr);
    }

    /* renamed from: c */
    public static void m59415c(String str, Object... objArr) {
        m59446a(4, str, objArr);
    }

    /* renamed from: d */
    public static void m59407d(Object... objArr) {
        m59446a(5, f10864A.m59367g(), objArr);
    }

    /* renamed from: d */
    public static void m59408d(String str, Object... objArr) {
        m59446a(5, str, objArr);
    }

    /* renamed from: e */
    public static void m59400e(Object... objArr) {
        m59446a(6, f10864A.m59367g(), objArr);
    }

    /* renamed from: e */
    public static void m59401e(String str, Object... objArr) {
        m59446a(6, str, objArr);
    }

    /* renamed from: f */
    public static void m59396f(Object... objArr) {
        m59446a(7, f10864A.m59367g(), objArr);
    }

    /* renamed from: f */
    public static void m59397f(String str, Object... objArr) {
        m59446a(7, str, objArr);
    }

    /* renamed from: a */
    public static void m59440a(Object obj) {
        m59446a(19, f10864A.m59367g(), obj);
    }

    /* renamed from: a */
    public static void m59451a(int i, Object obj) {
        m59446a(i | 16, f10864A.m59367g(), obj);
    }

    /* renamed from: a */
    public static void m59437a(String str, Object obj) {
        m59446a(19, str, obj);
    }

    /* renamed from: a */
    public static void m59449a(int i, String str, Object obj) {
        m59446a(i | 16, str, obj);
    }

    /* renamed from: b */
    public static void m59427b(Object obj) {
        m59446a(35, f10864A.m59367g(), obj);
    }

    /* renamed from: b */
    public static void m59432b(int i, Object obj) {
        m59446a(i | 32, f10864A.m59367g(), obj);
    }

    /* renamed from: b */
    public static void m59425b(String str, Object obj) {
        m59446a(35, str, obj);
    }

    /* renamed from: b */
    public static void m59431b(int i, String str, Object obj) {
        m59446a(i | 32, str, obj);
    }

    /* renamed from: a */
    public static void m59438a(String str) {
        m59446a(51, f10864A.m59367g(), str);
    }

    /* renamed from: a */
    public static void m59450a(int i, String str) {
        m59446a(i | 48, f10864A.m59367g(), str);
    }

    /* renamed from: a */
    public static void m59436a(String str, String str2) {
        m59446a(51, str, str2);
    }

    /* renamed from: a */
    public static void m59448a(int i, String str, String str2) {
        m59446a(i | 48, str, str2);
    }

    /* renamed from: a */
    public static void m59446a(int i, String str, Object... objArr) {
        if (f10864A.m59372e()) {
            final int i2 = i & 15;
            int i3 = i & 240;
            if (!f10864A.m59369f() && !f10864A.m59365i() && i3 != 16) {
                return;
            }
            if (i2 >= f10864A.f10909l || i2 >= f10864A.f10910m) {
                final C3625f c = m59417c(str);
                final String a = m59443a(i3, objArr);
                if (f10864A.m59369f() && i3 != 16 && i2 >= f10864A.f10909l) {
                    m59444a(i2, c.f10917a, c.f10918b, a);
                }
                if ((f10864A.m59365i() || i3 == 16) && i2 >= f10864A.f10910m) {
                    f10866C.execute(new Runnable() { // from class: com.blankj.utilcode.util.af.1
                        @Override // java.lang.Runnable
                        public void run() {
                            int i4 = i2;
                            String str2 = c.f10917a;
                            C3616af.m59398f(i4, str2, c.f10919c + a);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: c */
    private static C3625f m59417c(String str) {
        String str2;
        String str3;
        String name;
        if (f10864A.f10904g || f10864A.m59366h()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int o = f10864A.m59359o() + 3;
            if (o >= stackTrace.length) {
                String a = m59439a(stackTrace[3]);
                if (!f10864A.f10904g || !m59403e(str)) {
                    a = str;
                } else {
                    int indexOf = a.indexOf(46);
                    if (indexOf != -1) {
                        a = a.substring(0, indexOf);
                    }
                }
                return new C3625f(a, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[o];
            String a2 = m59439a(stackTraceElement);
            if (!f10864A.f10904g || !m59403e(str)) {
                str3 = str;
            } else {
                int indexOf2 = a2.indexOf(46);
                str3 = indexOf2 == -1 ? a2 : a2.substring(0, indexOf2);
            }
            if (f10864A.m59366h()) {
                String formatter = new Formatter().format("%s, %s.%s(%s:%d)", Thread.currentThread().getName(), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), a2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str4 = " [" + formatter + "]: ";
                if (f10864A.m59360n() <= 1) {
                    return new C3625f(str3, new String[]{formatter}, str4);
                }
                String[] strArr = new String[Math.min(f10864A.m59360n(), stackTrace.length - o)];
                strArr[0] = formatter;
                String formatter2 = new Formatter().format("%" + (name.length() + 2) + C16041ao.f49863ap, "").toString();
                int length = strArr.length;
                for (int i = 1; i < length; i++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i + o];
                    strArr[i] = new Formatter().format("%s%s.%s(%s:%d)", formatter2, stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), m59439a(stackTraceElement2), Integer.valueOf(stackTraceElement2.getLineNumber())).toString();
                }
                return new C3625f(str3, strArr, str4);
            }
            str2 = str3;
        } else {
            str2 = f10864A.m59367g();
        }
        return new C3625f(str2, null, ": ");
    }

    /* renamed from: a */
    private static String m59439a(StackTraceElement stackTraceElement) {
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
    private static String m59443a(int i, Object... objArr) {
        String str;
        if (objArr != null) {
            if (objArr.length == 1) {
                str = m59420c(i, objArr[0]);
            } else {
                StringBuilder sb = new StringBuilder();
                int length = objArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj = objArr[i2];
                    sb.append(f10892y);
                    sb.append("[");
                    sb.append(i2);
                    sb.append("]");
                    sb.append(" = ");
                    sb.append(m59411d(obj));
                    sb.append(f10879l);
                }
                str = sb.toString();
            }
        } else {
            str = "null";
        }
        return str.length() == 0 ? f10890w : str;
    }

    /* renamed from: c */
    private static String m59420c(int i, Object obj) {
        if (obj == null) {
            return "null";
        }
        if (i == 32) {
            return C3623d.m59351a(obj, 32);
        }
        if (i == 48) {
            return C3623d.m59351a(obj, 48);
        }
        return m59411d(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static String m59411d(Object obj) {
        AbstractC3622c cVar;
        if (obj == null) {
            return "null";
        }
        if (f10867D.isEmpty() || (cVar = f10867D.get(m59404e(obj))) == null) {
            return C3623d.m59352a(obj);
        }
        return cVar.m59356a(obj);
    }

    /* renamed from: a */
    private static void m59444a(int i, String str, String[] strArr, String str2) {
        if (f10864A.m59363k()) {
            m59405e(i, str, m59429b(i, str, strArr, str2));
            return;
        }
        m59447a(i, str, true);
        m59445a(i, str, strArr);
        m59419c(i, str, str2);
        m59447a(i, str, false);
    }

    /* renamed from: a */
    private static void m59447a(int i, String str, boolean z) {
        if (f10864A.m59364j()) {
            Log.println(i, str, z ? f10886s : f10888u);
        }
    }

    /* renamed from: a */
    private static void m59445a(int i, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (f10864A.m59364j()) {
                    str2 = f10882o + str2;
                }
                Log.println(i, str, str2);
            }
            if (f10864A.m59364j()) {
                Log.println(i, str, f10887t);
            }
        }
    }

    /* renamed from: c */
    private static void m59419c(int i, String str, String str2) {
        int length = str2.length();
        int i2 = length / f10889v;
        if (i2 > 0) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i4 + f10889v;
                m59412d(i, str, str2.substring(i4, i5));
                i3++;
                i4 = i5;
            }
            if (i4 != length) {
                m59412d(i, str, str2.substring(i4, length));
                return;
            }
            return;
        }
        m59412d(i, str, str2);
    }

    /* renamed from: d */
    private static void m59412d(int i, String str, String str2) {
        String[] split;
        if (!f10864A.m59364j()) {
            Log.println(i, str, str2);
            return;
        }
        new StringBuilder();
        for (String str3 : str2.split(f10879l)) {
            Log.println(i, str, f10882o + str3);
        }
    }

    /* renamed from: b */
    private static String m59429b(int i, String str, String[] strArr, String str2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (f10864A.m59364j()) {
            sb.append(" ");
            sb.append(f10879l);
            sb.append(f10886s);
            sb.append(f10879l);
            if (strArr != null) {
                for (String str3 : strArr) {
                    sb.append(f10882o);
                    sb.append(str3);
                    sb.append(f10879l);
                }
                sb.append(f10887t);
                sb.append(f10879l);
            }
            String[] split = str2.split(f10879l);
            int length = split.length;
            while (i2 < length) {
                String str4 = split[i2];
                sb.append(f10882o);
                sb.append(str4);
                sb.append(f10879l);
                i2++;
            }
            sb.append(f10888u);
        } else {
            if (strArr != null) {
                sb.append(" ");
                sb.append(f10879l);
                int length2 = strArr.length;
                while (i2 < length2) {
                    sb.append(strArr[i2]);
                    sb.append(f10879l);
                    i2++;
                }
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    /* renamed from: e */
    private static void m59405e(int i, String str, String str2) {
        int length = str2.length();
        boolean j = f10864A.m59364j();
        int i2 = f10889v;
        int i3 = j ? (length - 113) / f10889v : length / f10889v;
        if (i3 > 0) {
            int i4 = 1;
            if (f10864A.m59364j()) {
                Log.println(i, str, str2.substring(0, f10889v) + f10879l + f10888u);
                while (i4 < i3) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(" ");
                    sb.append(f10879l);
                    sb.append(f10886s);
                    sb.append(f10879l);
                    sb.append(f10882o);
                    int i5 = i2 + f10889v;
                    sb.append(str2.substring(i2, i5));
                    sb.append(f10879l);
                    sb.append(f10888u);
                    Log.println(i, str, sb.toString());
                    i4++;
                    i2 = i5;
                }
                if (i2 != length - 113) {
                    Log.println(i, str, " " + f10879l + f10886s + f10879l + f10882o + str2.substring(i2, length));
                    return;
                }
                return;
            }
            Log.println(i, str, str2.substring(0, f10889v));
            while (i4 < i3) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" ");
                sb2.append(f10879l);
                int i6 = i2 + f10889v;
                sb2.append(str2.substring(i2, i6));
                Log.println(i, str, sb2.toString());
                i4++;
                i2 = i6;
            }
            if (i2 != length) {
                Log.println(i, str, " " + f10879l + str2.substring(i2, length));
                return;
            }
            return;
        }
        Log.println(i, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m59398f(int i, String str, String str2) {
        String format = m59395g().format(new Date());
        String substring = format.substring(0, 10);
        String substring2 = format.substring(11);
        String str3 = f10864A.m59381c() + f10864A.m59376d() + AbstractC17582d.f55805a + substring + AbstractC17582d.f55805a + f10864A.m59394a() + ".txt";
        if (!m59424b(str3, substring)) {
            Log.e(C22358.TAG, "create " + str3 + " failed!");
            return;
        }
        m59402e(substring2 + f10874g[i - 2] + "/" + str + str2 + f10879l, str3);
    }

    /* renamed from: g */
    private static SimpleDateFormat m59395g() {
        if (f10865B == null) {
            f10865B = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
        }
        return f10865B;
    }

    /* renamed from: b */
    private static boolean m59424b(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!m59441a(file.getParentFile())) {
            return false;
        }
        try {
            m59416c(str, str2);
            boolean createNewFile = file.createNewFile();
            if (createNewFile) {
                m59409d(str, str2);
            }
            return createNewFile;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    private static void m59416c(String str, String str2) {
        File[] listFiles;
        if (f10864A.m59358p() > 0 && (listFiles = new File(str).getParentFile().listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.af.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str3) {
                return str3.matches("^" + C3616af.f10864A.m59376d() + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
            }
        })) != null && listFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (f10864A.m59358p() * 86400000);
                for (final File file : listFiles) {
                    String name = file.getName();
                    name.length();
                    if (simpleDateFormat.parse(m59410d(name)).getTime() <= time) {
                        f10866C.execute(new Runnable() { // from class: com.blankj.utilcode.util.af.3
                            @Override // java.lang.Runnable
                            public void run() {
                                if (!file.delete()) {
                                    Log.e(C22358.TAG, "delete " + file + " failed!");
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

    /* renamed from: d */
    private static String m59410d(String str) {
        Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    /* renamed from: d */
    private static void m59409d(String str, String str2) {
        String str3 = "";
        int i = 0;
        try {
            PackageInfo packageInfo = Utils.m59791a().getPackageManager().getPackageInfo(Utils.m59791a().getPackageName(), 0);
            if (packageInfo != null) {
                str3 = packageInfo.versionName;
                i = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        m59402e("************* Log Head ****************\nDate of Log        : " + str2 + "\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nApp VersionName    : " + str3 + "\nApp VersionCode    : " + i + "\n************* Log Head ****************\n\n", str);
    }

    /* renamed from: a */
    private static boolean m59441a(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static boolean m59403e(String str) {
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

    /* renamed from: e */
    private static void m59402e(String str, String str2) {
        Throwable th;
        IOException e;
        BufferedWriter bufferedWriter;
        if (f10864A.f10915r == null) {
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    try {
                        bufferedWriter = new BufferedWriter(new FileWriter(str2, true));
                    } catch (IOException e2) {
                        e = e2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    bufferedWriter.write(str);
                    bufferedWriter.close();
                } catch (IOException e3) {
                    e = e3;
                    bufferedWriter2 = bufferedWriter;
                    e.printStackTrace();
                    Log.e(C22358.TAG, "log to " + str2 + " failed!");
                    if (bufferedWriter2 != null) {
                        bufferedWriter2.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    bufferedWriter2 = bufferedWriter;
                    if (bufferedWriter2 != null) {
                        try {
                            bufferedWriter2.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        } else {
            f10864A.f10915r.m59357a(str2, str);
        }
    }

    /* renamed from: com.blankj.utilcode.util.af$a */
    /* loaded from: classes2.dex */
    public static final class C3620a {

        /* renamed from: a */
        private String f10898a;

        /* renamed from: b */
        private String f10899b;

        /* renamed from: c */
        private String f10900c;

        /* renamed from: d */
        private boolean f10901d;

        /* renamed from: e */
        private boolean f10902e;

        /* renamed from: f */
        private String f10903f;

        /* renamed from: g */
        private boolean f10904g;

        /* renamed from: h */
        private boolean f10905h;

        /* renamed from: i */
        private boolean f10906i;

        /* renamed from: j */
        private boolean f10907j;

        /* renamed from: k */
        private boolean f10908k;

        /* renamed from: l */
        private int f10909l;

        /* renamed from: m */
        private int f10910m;

        /* renamed from: n */
        private int f10911n;

        /* renamed from: o */
        private int f10912o;

        /* renamed from: p */
        private int f10913p;

        /* renamed from: q */
        private String f10914q;

        /* renamed from: r */
        private AbstractC3621b f10915r;

        private C3620a() {
            this.f10900c = "util";
            this.f10901d = true;
            this.f10902e = true;
            this.f10903f = "";
            this.f10904g = true;
            this.f10905h = true;
            this.f10906i = false;
            this.f10907j = true;
            this.f10908k = true;
            this.f10909l = 2;
            this.f10910m = 2;
            this.f10911n = 1;
            this.f10912o = 0;
            this.f10913p = -1;
            this.f10914q = Utils.m59781f();
            if (this.f10898a == null) {
                if (!"mounted".equals(Environment.getExternalStorageState()) || Utils.m59791a().getExternalCacheDir() == null) {
                    this.f10898a = Utils.m59791a().getCacheDir() + C3616af.f10878k + C10723w.f36403b + C3616af.f10878k;
                    return;
                }
                this.f10898a = Utils.m59791a().getExternalCacheDir() + C3616af.f10878k + C10723w.f36403b + C3616af.f10878k;
            }
        }

        /* renamed from: a */
        public final C3620a m59387a(boolean z) {
            this.f10901d = z;
            return this;
        }

        /* renamed from: b */
        public final C3620a m59382b(boolean z) {
            this.f10902e = z;
            return this;
        }

        /* renamed from: a */
        public final C3620a m59388a(String str) {
            if (C3616af.m59403e(str)) {
                this.f10903f = "";
                this.f10904g = true;
            } else {
                this.f10903f = str;
                this.f10904g = false;
            }
            return this;
        }

        /* renamed from: c */
        public final C3620a m59377c(boolean z) {
            this.f10905h = z;
            return this;
        }

        /* renamed from: d */
        public final C3620a m59373d(boolean z) {
            this.f10906i = z;
            return this;
        }

        /* renamed from: b */
        public final C3620a m59383b(String str) {
            if (C3616af.m59403e(str)) {
                this.f10899b = null;
            } else {
                if (!str.endsWith(C3616af.f10878k)) {
                    str = str + C3616af.f10878k;
                }
                this.f10899b = str;
            }
            return this;
        }

        /* renamed from: a */
        public final C3620a m59389a(File file) {
            String str;
            if (file == null) {
                str = null;
            } else {
                str = file.getAbsolutePath() + C3616af.f10878k;
            }
            this.f10899b = str;
            return this;
        }

        /* renamed from: c */
        public final C3620a m59378c(String str) {
            if (C3616af.m59403e(str)) {
                this.f10900c = "util";
            } else {
                this.f10900c = str;
            }
            return this;
        }

        /* renamed from: e */
        public final C3620a m59370e(boolean z) {
            this.f10907j = z;
            return this;
        }

        /* renamed from: f */
        public final C3620a m59368f(boolean z) {
            this.f10908k = z;
            return this;
        }

        /* renamed from: a */
        public final C3620a m59393a(int i) {
            this.f10909l = i;
            return this;
        }

        /* renamed from: b */
        public final C3620a m59385b(int i) {
            this.f10910m = i;
            return this;
        }

        /* renamed from: c */
        public final C3620a m59380c(@AbstractC0250x(m72204a = 1) int i) {
            this.f10911n = i;
            return this;
        }

        /* renamed from: d */
        public final C3620a m59375d(@AbstractC0250x(m72204a = 0) int i) {
            this.f10912o = i;
            return this;
        }

        /* renamed from: e */
        public final C3620a m59371e(@AbstractC0250x(m72204a = 1) int i) {
            this.f10913p = i;
            return this;
        }

        /* renamed from: a */
        public final <T> C3620a m59390a(AbstractC3622c<T> cVar) {
            if (cVar != null) {
                C3616af.f10867D.put(C3616af.m59428b((AbstractC3622c) cVar), cVar);
            }
            return this;
        }

        /* renamed from: a */
        public final C3620a m59391a(AbstractC3621b bVar) {
            this.f10915r = bVar;
            return this;
        }

        /* renamed from: a */
        public final String m59394a() {
            String str = this.f10914q;
            return str == null ? "" : str.replace(C16737c.f52579I, AbstractC17582d.f55805a);
        }

        /* renamed from: b */
        public final String m59386b() {
            return this.f10898a;
        }

        /* renamed from: c */
        public final String m59381c() {
            String str = this.f10899b;
            return str == null ? this.f10898a : str;
        }

        /* renamed from: d */
        public final String m59376d() {
            return this.f10900c;
        }

        /* renamed from: e */
        public final boolean m59372e() {
            return this.f10901d;
        }

        /* renamed from: f */
        public final boolean m59369f() {
            return this.f10902e;
        }

        /* renamed from: g */
        public final String m59367g() {
            return C3616af.m59403e(this.f10903f) ? "" : this.f10903f;
        }

        /* renamed from: h */
        public final boolean m59366h() {
            return this.f10905h;
        }

        /* renamed from: i */
        public final boolean m59365i() {
            return this.f10906i;
        }

        /* renamed from: j */
        public final boolean m59364j() {
            return this.f10907j;
        }

        /* renamed from: k */
        public final boolean m59363k() {
            return this.f10908k;
        }

        /* renamed from: l */
        public final char m59362l() {
            return C3616af.f10874g[this.f10909l - 2];
        }

        /* renamed from: m */
        public final char m59361m() {
            return C3616af.f10874g[this.f10910m - 2];
        }

        /* renamed from: n */
        public final int m59360n() {
            return this.f10911n;
        }

        /* renamed from: o */
        public final int m59359o() {
            return this.f10912o;
        }

        /* renamed from: p */
        public final int m59358p() {
            return this.f10913p;
        }

        public String toString() {
            return "process: " + m59394a() + C3616af.f10879l + "switch: " + m59372e() + C3616af.f10879l + "console: " + m59369f() + C3616af.f10879l + "tag: " + m59367g() + C3616af.f10879l + "head: " + m59366h() + C3616af.f10879l + "file: " + m59365i() + C3616af.f10879l + "dir: " + m59381c() + C3616af.f10879l + "filePrefix: " + m59376d() + C3616af.f10879l + "border: " + m59364j() + C3616af.f10879l + "singleTag: " + m59363k() + C3616af.f10879l + "consoleFilter: " + m59362l() + C3616af.f10879l + "fileFilter: " + m59361m() + C3616af.f10879l + "stackDeep: " + m59360n() + C3616af.f10879l + "stackOffset: " + m59359o() + C3616af.f10879l + "saveDays: " + m59358p() + C3616af.f10879l + "formatter: " + C3616af.f10867D;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.af$f */
    /* loaded from: classes2.dex */
    public static final class C3625f {

        /* renamed from: a */
        String f10917a;

        /* renamed from: b */
        String[] f10918b;

        /* renamed from: c */
        String f10919c;

        C3625f(String str, String[] strArr, String str2) {
            this.f10917a = str;
            this.f10918b = strArr;
            this.f10919c = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.af$d */
    /* loaded from: classes2.dex */
    public static final class C3623d {

        /* renamed from: a */
        private static final Gson f10916a = new GsonBuilder().setPrettyPrinting().serializeNulls().create();

        private C3623d() {
        }

        /* renamed from: a */
        static String m59352a(Object obj) {
            return m59351a(obj, -1);
        }

        /* renamed from: a */
        static String m59351a(Object obj, int i) {
            if (obj.getClass().isArray()) {
                return m59346c(obj);
            }
            if (obj instanceof Throwable) {
                return m59349a((Throwable) obj);
            }
            if (obj instanceof Bundle) {
                return m59353a((Bundle) obj);
            }
            if (obj instanceof Intent) {
                return m59354a((Intent) obj);
            }
            if (i == 32) {
                return m59348b(obj);
            }
            if (i == 48) {
                return m59347b(obj.toString());
            }
            return obj.toString();
        }

        /* renamed from: a */
        private static String m59349a(Throwable th) {
            return C3651ay.m58974a(th);
        }

        /* renamed from: a */
        private static String m59353a(Bundle bundle) {
            Iterator<String> it2 = bundle.keySet().iterator();
            if (!it2.hasNext()) {
                return "Bundle {}";
            }
            StringBuilder sb = new StringBuilder(128);
            sb.append("Bundle { ");
            while (true) {
                String next = it2.next();
                Object obj = bundle.get(next);
                sb.append(next);
                sb.append('=');
                if (obj instanceof Bundle) {
                    sb.append(obj == bundle ? "(this Bundle)" : m59353a((Bundle) obj));
                } else {
                    sb.append(C3616af.m59411d(obj));
                }
                if (!it2.hasNext()) {
                    sb.append(" }");
                    return sb.toString();
                }
                sb.append(',');
                sb.append(' ');
            }
        }

        /* renamed from: a */
        private static String m59354a(Intent intent) {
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
                m59355a(clipData, sb);
                z = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("extras={");
                sb.append(m59353a(extras));
                sb.append('}');
                z = false;
            }
            if (Build.VERSION.SDK_INT >= 15 && (selector = intent.getSelector()) != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("sel={");
                sb.append(selector == intent ? "(this Intent)" : m59354a(selector));
                sb.append(C2794j.f5766d);
            }
            sb.append(" }");
            return sb.toString();
        }

        @AbstractC0213ak(m72228b = 16)
        /* renamed from: a */
        private static void m59355a(ClipData clipData, StringBuilder sb) {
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
                sb.append(C2794j.f5766d);
                return;
            }
            CharSequence text = itemAt.getText();
            if (text != null) {
                sb.append("T:");
                sb.append(text);
                sb.append(C2794j.f5766d);
                return;
            }
            Uri uri = itemAt.getUri();
            if (uri != null) {
                sb.append("U:");
                sb.append(uri);
                sb.append(C2794j.f5766d);
                return;
            }
            Intent intent = itemAt.getIntent();
            if (intent != null) {
                sb.append("I:");
                sb.append(m59354a(intent));
                sb.append(C2794j.f5766d);
                return;
            }
            sb.append("NULL");
            sb.append(C2794j.f5766d);
        }

        /* renamed from: b */
        private static String m59348b(Object obj) {
            if (obj instanceof CharSequence) {
                return m59350a(obj.toString());
            }
            try {
                return f10916a.toJson(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }

        /* renamed from: a */
        private static String m59350a(String str) {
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

        /* renamed from: b */
        private static String m59347b(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
                newTransformer.setOutputProperty(OutputKeys.INDENT, "yes");
                newTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
                newTransformer.transform(streamSource, streamResult);
                String obj = streamResult.getWriter().toString();
                return obj.replaceFirst(">", ">" + C3616af.f10879l);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        /* renamed from: c */
        private static String m59346c(Object obj) {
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
    public static <T> Class m59428b(AbstractC3622c<T> cVar) {
        Type type;
        Type[] genericInterfaces = cVar.getClass().getGenericInterfaces();
        if (genericInterfaces.length == 1) {
            type = genericInterfaces[0];
        } else {
            type = cVar.getClass().getGenericSuperclass();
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
    private static Class m59404e(Object obj) {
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
