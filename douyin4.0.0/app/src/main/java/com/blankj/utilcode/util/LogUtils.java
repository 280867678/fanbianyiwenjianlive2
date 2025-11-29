package com.blankj.utilcode.util;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.RequiresApi;
import androidx.p013b.SimpleArrayMap;
import com.alipay.sdk.util.C1705g;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import java.io.File;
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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class LogUtils {

    /* renamed from: B */
    private static SimpleDateFormat f12315B = null;

    /* renamed from: a */
    public static final int f12318a = 2;

    /* renamed from: b */
    public static final int f12319b = 3;

    /* renamed from: c */
    public static final int f12320c = 4;

    /* renamed from: d */
    public static final int f12321d = 5;

    /* renamed from: e */
    public static final int f12322e = 6;

    /* renamed from: f */
    public static final int f12323f = 7;

    /* renamed from: h */
    private static final int f12325h = 16;

    /* renamed from: i */
    private static final int f12326i = 32;

    /* renamed from: j */
    private static final int f12327j = 48;

    /* renamed from: m */
    private static final String f12330m = "┌";

    /* renamed from: n */
    private static final String f12331n = "├";

    /* renamed from: o */
    private static final String f12332o = "│ ";

    /* renamed from: p */
    private static final String f12333p = "└";

    /* renamed from: q */
    private static final String f12334q = "────────────────────────────────────────────────────────";

    /* renamed from: r */
    private static final String f12335r = "┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";

    /* renamed from: s */
    private static final String f12336s = "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────";

    /* renamed from: t */
    private static final String f12337t = "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄";

    /* renamed from: u */
    private static final String f12338u = "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────";

    /* renamed from: v */
    private static final int f12339v = 1100;

    /* renamed from: w */
    private static final String f12340w = "log nothing";

    /* renamed from: x */
    private static final String f12341x = "null";

    /* renamed from: y */
    private static final String f12342y = "args";

    /* renamed from: z */
    private static final String f12343z = " ";

    /* renamed from: g */
    private static final char[] f12324g = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* renamed from: k */
    private static final String f12328k = System.getProperty("file.separator");

    /* renamed from: l */
    private static final String f12329l = System.getProperty("line.separator");

    /* renamed from: A */
    private static final C1870a f12314A = new C1870a();

    /* renamed from: C */
    private static final ExecutorService f12316C = Executors.newSingleThreadExecutor();

    /* renamed from: D */
    private static final SimpleArrayMap<Class, AbstractC1872c> f12317D = new SimpleArrayMap<>();

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TYPE {
    }

    /* renamed from: com.blankj.utilcode.util.LogUtils$b */
    /* loaded from: classes.dex */
    public interface AbstractC1871b {
        /* renamed from: a */
        void m31346a(String str, String str2);
    }

    /* renamed from: com.blankj.utilcode.util.LogUtils$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC1872c<T> {
        /* renamed from: a */
        public abstract String m31345a(T t);
    }

    private LogUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static C1870a m31442a() {
        return f12314A;
    }

    /* renamed from: a */
    public static void m31425a(Object... objArr) {
        m31436a(2, f12314A.m31356h(), objArr);
    }

    /* renamed from: a */
    public static void m31426a(String str, Object... objArr) {
        m31436a(2, str, objArr);
    }

    /* renamed from: b */
    public static void m31413b(Object... objArr) {
        m31436a(3, f12314A.m31356h(), objArr);
    }

    /* renamed from: b */
    public static void m31414b(String str, Object... objArr) {
        m31436a(3, str, objArr);
    }

    /* renamed from: c */
    public static void m31405c(Object... objArr) {
        m31436a(4, f12314A.m31356h(), objArr);
    }

    /* renamed from: c */
    public static void m31406c(String str, Object... objArr) {
        m31436a(4, str, objArr);
    }

    /* renamed from: d */
    public static void m31398d(Object... objArr) {
        m31436a(5, f12314A.m31356h(), objArr);
    }

    /* renamed from: d */
    public static void m31399d(String str, Object... objArr) {
        m31436a(5, str, objArr);
    }

    /* renamed from: e */
    public static void m31391e(Object... objArr) {
        m31436a(6, f12314A.m31356h(), objArr);
    }

    /* renamed from: e */
    public static void m31392e(String str, Object... objArr) {
        m31436a(6, str, objArr);
    }

    /* renamed from: f */
    public static void m31387f(Object... objArr) {
        m31436a(7, f12314A.m31356h(), objArr);
    }

    /* renamed from: f */
    public static void m31388f(String str, Object... objArr) {
        m31436a(7, str, objArr);
    }

    /* renamed from: a */
    public static void m31431a(Object obj) {
        m31436a(19, f12314A.m31356h(), obj);
    }

    /* renamed from: a */
    public static void m31441a(int i, Object obj) {
        m31436a(i | 16, f12314A.m31356h(), obj);
    }

    /* renamed from: a */
    public static void m31428a(String str, Object obj) {
        m31436a(19, str, obj);
    }

    /* renamed from: a */
    public static void m31439a(int i, String str, Object obj) {
        m31436a(i | 16, str, obj);
    }

    /* renamed from: b */
    public static void m31418b(Object obj) {
        m31436a(35, f12314A.m31356h(), obj);
    }

    /* renamed from: b */
    public static void m31423b(int i, Object obj) {
        m31436a(i | 32, f12314A.m31356h(), obj);
    }

    /* renamed from: b */
    public static void m31416b(String str, Object obj) {
        m31436a(35, str, obj);
    }

    /* renamed from: b */
    public static void m31422b(int i, String str, Object obj) {
        m31436a(i | 32, str, obj);
    }

    /* renamed from: a */
    public static void m31429a(String str) {
        m31436a(51, f12314A.m31356h(), str);
    }

    /* renamed from: a */
    public static void m31440a(int i, String str) {
        m31436a(i | 48, f12314A.m31356h(), str);
    }

    /* renamed from: a */
    public static void m31427a(String str, String str2) {
        m31436a(51, str, str2);
    }

    /* renamed from: a */
    public static void m31438a(int i, String str, String str2) {
        m31436a(i | 48, str, str2);
    }

    /* renamed from: a */
    public static void m31436a(int i, String str, Object... objArr) {
        if (f12314A.m31359f()) {
            final int i2 = i & 15;
            int i3 = i & PsExtractor.f17129i;
            if (!f12314A.m31357g() && !f12314A.m31354j() && i3 != 16) {
                return;
            }
            if (i2 >= f12314A.f12360m || i2 >= f12314A.f12361n) {
                final C1874e c = m31408c(str);
                final String a = m31433a(i3, objArr);
                if (f12314A.m31357g() && i3 != 16 && i2 >= f12314A.f12360m) {
                    m31434a(i2, c.f12367a, c.f12368b, a);
                }
                if ((f12314A.m31354j() || i3 == 16) && i2 >= f12314A.f12361n) {
                    f12316C.execute(new Runnable() { // from class: com.blankj.utilcode.util.LogUtils.1
                        @Override // java.lang.Runnable
                        public void run() {
                            int i4 = i2;
                            String str2 = c.f12367a;
                            LogUtils.m31389f(i4, str2, c.f12369c + a);
                        }
                    });
                }
            }
        }
    }

    /* renamed from: b */
    public static List<File> m31424b() {
        File file = new File(f12314A.m31372c());
        if (!file.exists()) {
            return new ArrayList();
        }
        File[] listFiles = file.listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.LogUtils.2
            @Override // java.io.FilenameFilter
            public boolean accept(File file2, String str) {
                return LogUtils.m31401d(str);
            }
        });
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, listFiles);
        return arrayList;
    }

    /* renamed from: c */
    private static C1874e m31408c(String str) {
        String str2;
        String str3;
        String name;
        if (f12314A.f12355h || f12314A.m31355i()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int p = f12314A.m31348p() + 3;
            if (p >= stackTrace.length) {
                String a = m31430a(stackTrace[3]);
                if (!f12314A.f12355h || !UtilsBridge.m29853o(str)) {
                    a = str;
                } else {
                    int indexOf = a.indexOf(46);
                    if (indexOf != -1) {
                        a = a.substring(0, indexOf);
                    }
                }
                return new C1874e(a, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[p];
            String a2 = m31430a(stackTraceElement);
            if (!f12314A.f12355h || !UtilsBridge.m29853o(str)) {
                str3 = str;
            } else {
                int indexOf2 = a2.indexOf(46);
                str3 = indexOf2 == -1 ? a2 : a2.substring(0, indexOf2);
            }
            if (f12314A.m31355i()) {
                String formatter = new Formatter().format("%s, %s.%s(%s:%d)", Thread.currentThread().getName(), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), a2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str4 = " [" + formatter + "]: ";
                if (f12314A.m31349o() <= 1) {
                    return new C1874e(str3, new String[]{formatter}, str4);
                }
                String[] strArr = new String[Math.min(f12314A.m31349o(), stackTrace.length - p)];
                strArr[0] = formatter;
                String formatter2 = new Formatter().format("%" + (name.length() + 2) + "s", "").toString();
                int length = strArr.length;
                for (int i = 1; i < length; i++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i + p];
                    strArr[i] = new Formatter().format("%s%s.%s(%s:%d)", formatter2, stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), m31430a(stackTraceElement2), Integer.valueOf(stackTraceElement2.getLineNumber())).toString();
                }
                return new C1874e(str3, strArr, str4);
            }
            str2 = str3;
        } else {
            str2 = f12314A.m31356h();
        }
        return new C1874e(str2, null, ": ");
    }

    /* renamed from: a */
    private static String m31430a(StackTraceElement stackTraceElement) {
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
    private static String m31433a(int i, Object... objArr) {
        String str = f12341x;
        if (objArr != null) {
            if (objArr.length == 1) {
                str = m31411c(i, objArr[0]);
            } else {
                StringBuilder sb = new StringBuilder();
                int length = objArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj = objArr[i2];
                    sb.append(f12342y);
                    sb.append("[");
                    sb.append(i2);
                    sb.append("]");
                    sb.append(" = ");
                    sb.append(m31402d(obj));
                    sb.append(f12329l);
                }
                str = sb.toString();
            }
        }
        return str.length() == 0 ? f12340w : str;
    }

    /* renamed from: c */
    private static String m31411c(int i, Object obj) {
        if (obj == null) {
            return f12341x;
        }
        if (i == 32) {
            return C1873d.m31340a(obj, 32);
        }
        if (i == 48) {
            return C1873d.m31340a(obj, 48);
        }
        return m31402d(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static String m31402d(Object obj) {
        AbstractC1872c cVar;
        if (obj == null) {
            return f12341x;
        }
        if (f12317D.isEmpty() || (cVar = f12317D.get(m31395e(obj))) == null) {
            return C1873d.m31341a(obj);
        }
        return cVar.m31345a(obj);
    }

    /* renamed from: a */
    private static void m31434a(int i, String str, String[] strArr, String str2) {
        if (f12314A.m31352l()) {
            m31396e(i, str, m31420b(i, str, strArr, str2));
            return;
        }
        m31437a(i, str, true);
        m31435a(i, str, strArr);
        m31410c(i, str, str2);
        m31437a(i, str, false);
    }

    /* renamed from: a */
    private static void m31437a(int i, String str, boolean z) {
        if (f12314A.m31353k()) {
            Log.println(i, str, z ? f12336s : f12338u);
        }
    }

    /* renamed from: a */
    private static void m31435a(int i, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (f12314A.m31353k()) {
                    str2 = f12332o + str2;
                }
                Log.println(i, str, str2);
            }
            if (f12314A.m31353k()) {
                Log.println(i, str, f12337t);
            }
        }
    }

    /* renamed from: c */
    private static void m31410c(int i, String str, String str2) {
        int length = str2.length();
        int i2 = length / f12339v;
        if (i2 > 0) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i4 + f12339v;
                m31403d(i, str, str2.substring(i4, i5));
                i3++;
                i4 = i5;
            }
            if (i4 != length) {
                m31403d(i, str, str2.substring(i4, length));
                return;
            }
            return;
        }
        m31403d(i, str, str2);
    }

    /* renamed from: d */
    private static void m31403d(int i, String str, String str2) {
        String[] split;
        if (!f12314A.m31353k()) {
            Log.println(i, str, str2);
            return;
        }
        new StringBuilder();
        for (String str3 : str2.split(f12329l)) {
            Log.println(i, str, f12332o + str3);
        }
    }

    /* renamed from: b */
    private static String m31420b(int i, String str, String[] strArr, String str2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (f12314A.m31353k()) {
            sb.append(f12343z);
            sb.append(f12329l);
            sb.append(f12336s);
            sb.append(f12329l);
            if (strArr != null) {
                for (String str3 : strArr) {
                    sb.append(f12332o);
                    sb.append(str3);
                    sb.append(f12329l);
                }
                sb.append(f12337t);
                sb.append(f12329l);
            }
            String[] split = str2.split(f12329l);
            int length = split.length;
            while (i2 < length) {
                String str4 = split[i2];
                sb.append(f12332o);
                sb.append(str4);
                sb.append(f12329l);
                i2++;
            }
            sb.append(f12338u);
        } else {
            if (strArr != null) {
                sb.append(f12343z);
                sb.append(f12329l);
                int length2 = strArr.length;
                while (i2 < length2) {
                    sb.append(strArr[i2]);
                    sb.append(f12329l);
                    i2++;
                }
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    /* renamed from: e */
    private static void m31396e(int i, String str, String str2) {
        int length = str2.length();
        boolean k = f12314A.m31353k();
        int i2 = f12339v;
        int i3 = k ? (length - 113) / f12339v : length / f12339v;
        if (i3 > 0) {
            int i4 = 1;
            if (f12314A.m31353k()) {
                Log.println(i, str, str2.substring(0, f12339v) + f12329l + f12338u);
                while (i4 < i3) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(f12343z);
                    sb.append(f12329l);
                    sb.append(f12336s);
                    sb.append(f12329l);
                    sb.append(f12332o);
                    int i5 = i2 + f12339v;
                    sb.append(str2.substring(i2, i5));
                    sb.append(f12329l);
                    sb.append(f12338u);
                    Log.println(i, str, sb.toString());
                    i4++;
                    i2 = i5;
                }
                if (i2 != length - 113) {
                    Log.println(i, str, f12343z + f12329l + f12336s + f12329l + f12332o + str2.substring(i2, length));
                    return;
                }
                return;
            }
            Log.println(i, str, str2.substring(0, f12339v));
            while (i4 < i3) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(f12343z);
                sb2.append(f12329l);
                int i6 = i2 + f12339v;
                sb2.append(str2.substring(i2, i6));
                Log.println(i, str, sb2.toString());
                i4++;
                i2 = i6;
            }
            if (i2 != length) {
                Log.println(i, str, f12343z + f12329l + str2.substring(i2, length));
                return;
            }
            return;
        }
        Log.println(i, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m31389f(int i, String str, String str2) {
        String format = m31386g().format(new Date());
        String substring = format.substring(0, 10);
        String substring2 = format.substring(11);
        String str3 = f12314A.m31372c() + f12314A.m31367d() + "_" + substring + "_" + f12314A.m31385a() + f12314A.m31362e();
        if (!m31415b(str3, substring)) {
            Log.e("LogUtils", "create " + str3 + " failed!");
            return;
        }
        m31393e(str3, substring2 + f12324g[i - 2] + "/" + str + str2 + f12329l);
    }

    /* renamed from: g */
    private static SimpleDateFormat m31386g() {
        if (f12315B == null) {
            f12315B = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
        }
        return f12315B;
    }

    /* renamed from: b */
    private static boolean m31415b(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!UtilsBridge.m29883e(file.getParentFile())) {
            return false;
        }
        try {
            m31407c(str, str2);
            boolean createNewFile = file.createNewFile();
            if (createNewFile) {
                m31400d(str, str2);
            }
            return createNewFile;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    private static void m31407c(String str, String str2) {
        File[] listFiles;
        if (f12314A.m31347q() > 0 && (listFiles = new File(str).getParentFile().listFiles(new FilenameFilter() { // from class: com.blankj.utilcode.util.LogUtils.3
            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str3) {
                return LogUtils.m31401d(str3);
            }
        })) != null && listFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (f12314A.m31347q() * 86400000);
                for (final File file : listFiles) {
                    String name = file.getName();
                    name.length();
                    if (simpleDateFormat.parse(m31394e(name)).getTime() <= time) {
                        f12316C.execute(new Runnable() { // from class: com.blankj.utilcode.util.LogUtils.4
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static boolean m31401d(String str) {
        return str.matches("^" + f12314A.m31367d() + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
    }

    /* renamed from: e */
    private static String m31394e(String str) {
        Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    /* renamed from: d */
    private static void m31400d(String str, String str2) {
        m31393e(str, "************* Log Head ****************\nDate of Log        : " + str2 + "\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nApp VersionName    : " + UtilsBridge.m29868i() + "\nApp VersionCode    : " + UtilsBridge.m29864j() + "\n************* Log Head ****************\n\n");
    }

    /* renamed from: e */
    private static void m31393e(String str, String str2) {
        if (f12314A.f12366s == null) {
            UtilsBridge.m29921a(str, str2, true);
        } else {
            f12314A.f12366s.m31346a(str, str2);
        }
    }

    /* renamed from: com.blankj.utilcode.util.LogUtils$a */
    /* loaded from: classes.dex */
    public static final class C1870a {

        /* renamed from: a */
        private String f12348a;

        /* renamed from: b */
        private String f12349b;

        /* renamed from: c */
        private String f12350c;

        /* renamed from: d */
        private String f12351d;

        /* renamed from: e */
        private boolean f12352e;

        /* renamed from: f */
        private boolean f12353f;

        /* renamed from: g */
        private String f12354g;

        /* renamed from: h */
        private boolean f12355h;

        /* renamed from: i */
        private boolean f12356i;

        /* renamed from: j */
        private boolean f12357j;

        /* renamed from: k */
        private boolean f12358k;

        /* renamed from: l */
        private boolean f12359l;

        /* renamed from: m */
        private int f12360m;

        /* renamed from: n */
        private int f12361n;

        /* renamed from: o */
        private int f12362o;

        /* renamed from: p */
        private int f12363p;

        /* renamed from: q */
        private int f12364q;

        /* renamed from: r */
        private String f12365r;

        /* renamed from: s */
        private AbstractC1871b f12366s;

        private C1870a() {
            this.f12350c = "util";
            this.f12351d = ".txt";
            this.f12352e = true;
            this.f12353f = true;
            this.f12354g = "";
            this.f12355h = true;
            this.f12356i = true;
            this.f12357j = false;
            this.f12358k = true;
            this.f12359l = true;
            this.f12360m = 2;
            this.f12361n = 2;
            this.f12362o = 1;
            this.f12363p = 0;
            this.f12364q = -1;
            this.f12365r = UtilsBridge.m29850r();
            if (!UtilsBridge.m29848t() || C1973bg.m29992a().getExternalFilesDir(null) == null) {
                this.f12348a = C1973bg.m29992a().getFilesDir() + LogUtils.f12328k + "log" + LogUtils.f12328k;
                return;
            }
            this.f12348a = C1973bg.m29992a().getExternalFilesDir(null) + LogUtils.f12328k + "log" + LogUtils.f12328k;
        }

        /* renamed from: a */
        public final C1870a m31378a(boolean z) {
            this.f12352e = z;
            return this;
        }

        /* renamed from: b */
        public final C1870a m31373b(boolean z) {
            this.f12353f = z;
            return this;
        }

        /* renamed from: a */
        public final C1870a m31379a(String str) {
            if (UtilsBridge.m29853o(str)) {
                this.f12354g = "";
                this.f12355h = true;
            } else {
                this.f12354g = str;
                this.f12355h = false;
            }
            return this;
        }

        /* renamed from: c */
        public final C1870a m31368c(boolean z) {
            this.f12356i = z;
            return this;
        }

        /* renamed from: d */
        public final C1870a m31363d(boolean z) {
            this.f12357j = z;
            return this;
        }

        /* renamed from: b */
        public final C1870a m31374b(String str) {
            if (UtilsBridge.m29853o(str)) {
                this.f12349b = null;
            } else {
                if (!str.endsWith(LogUtils.f12328k)) {
                    str = str + LogUtils.f12328k;
                }
                this.f12349b = str;
            }
            return this;
        }

        /* renamed from: a */
        public final C1870a m31380a(File file) {
            String str;
            if (file == null) {
                str = null;
            } else {
                str = file.getAbsolutePath() + LogUtils.f12328k;
            }
            this.f12349b = str;
            return this;
        }

        /* renamed from: c */
        public final C1870a m31369c(String str) {
            if (UtilsBridge.m29853o(str)) {
                this.f12350c = "util";
            } else {
                this.f12350c = str;
            }
            return this;
        }

        /* renamed from: d */
        public final C1870a m31364d(String str) {
            if (UtilsBridge.m29853o(str)) {
                this.f12351d = ".txt";
            } else if (str.startsWith(".")) {
                this.f12351d = str;
            } else {
                this.f12351d = "." + str;
            }
            return this;
        }

        /* renamed from: e */
        public final C1870a m31360e(boolean z) {
            this.f12358k = z;
            return this;
        }

        /* renamed from: f */
        public final C1870a m31358f(boolean z) {
            this.f12359l = z;
            return this;
        }

        /* renamed from: a */
        public final C1870a m31384a(int i) {
            this.f12360m = i;
            return this;
        }

        /* renamed from: b */
        public final C1870a m31376b(int i) {
            this.f12361n = i;
            return this;
        }

        /* renamed from: c */
        public final C1870a m31371c(@IntRange(from = 1) int i) {
            this.f12362o = i;
            return this;
        }

        /* renamed from: d */
        public final C1870a m31366d(@IntRange(from = 0) int i) {
            this.f12363p = i;
            return this;
        }

        /* renamed from: e */
        public final C1870a m31361e(@IntRange(from = 1) int i) {
            this.f12364q = i;
            return this;
        }

        /* renamed from: a */
        public final <T> C1870a m31381a(AbstractC1872c<T> cVar) {
            if (cVar != null) {
                LogUtils.f12317D.put(LogUtils.m31419b((AbstractC1872c) cVar), cVar);
            }
            return this;
        }

        /* renamed from: a */
        public final C1870a m31382a(AbstractC1871b bVar) {
            this.f12366s = bVar;
            return this;
        }

        /* renamed from: a */
        public final String m31385a() {
            String str = this.f12365r;
            return str == null ? "" : str.replace(":", "_");
        }

        /* renamed from: b */
        public final String m31377b() {
            return this.f12348a;
        }

        /* renamed from: c */
        public final String m31372c() {
            String str = this.f12349b;
            return str == null ? this.f12348a : str;
        }

        /* renamed from: d */
        public final String m31367d() {
            return this.f12350c;
        }

        /* renamed from: e */
        public final String m31362e() {
            return this.f12351d;
        }

        /* renamed from: f */
        public final boolean m31359f() {
            return this.f12352e;
        }

        /* renamed from: g */
        public final boolean m31357g() {
            return this.f12353f;
        }

        /* renamed from: h */
        public final String m31356h() {
            return UtilsBridge.m29853o(this.f12354g) ? "" : this.f12354g;
        }

        /* renamed from: i */
        public final boolean m31355i() {
            return this.f12356i;
        }

        /* renamed from: j */
        public final boolean m31354j() {
            return this.f12357j;
        }

        /* renamed from: k */
        public final boolean m31353k() {
            return this.f12358k;
        }

        /* renamed from: l */
        public final boolean m31352l() {
            return this.f12359l;
        }

        /* renamed from: m */
        public final char m31351m() {
            return LogUtils.f12324g[this.f12360m - 2];
        }

        /* renamed from: n */
        public final char m31350n() {
            return LogUtils.f12324g[this.f12361n - 2];
        }

        /* renamed from: o */
        public final int m31349o() {
            return this.f12362o;
        }

        /* renamed from: p */
        public final int m31348p() {
            return this.f12363p;
        }

        /* renamed from: q */
        public final int m31347q() {
            return this.f12364q;
        }

        public String toString() {
            return "process: " + m31385a() + LogUtils.f12329l + "switch: " + m31359f() + LogUtils.f12329l + "console: " + m31357g() + LogUtils.f12329l + "tag: " + m31356h() + LogUtils.f12329l + "head: " + m31355i() + LogUtils.f12329l + "file: " + m31354j() + LogUtils.f12329l + "dir: " + m31372c() + LogUtils.f12329l + "filePrefix: " + m31367d() + LogUtils.f12329l + "border: " + m31353k() + LogUtils.f12329l + "singleTag: " + m31352l() + LogUtils.f12329l + "consoleFilter: " + m31351m() + LogUtils.f12329l + "fileFilter: " + m31350n() + LogUtils.f12329l + "stackDeep: " + m31349o() + LogUtils.f12329l + "stackOffset: " + m31348p() + LogUtils.f12329l + "saveDays: " + m31347q() + LogUtils.f12329l + "formatter: " + LogUtils.f12317D;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.LogUtils$e */
    /* loaded from: classes.dex */
    public static final class C1874e {

        /* renamed from: a */
        String f12367a;

        /* renamed from: b */
        String[] f12368b;

        /* renamed from: c */
        String f12369c;

        C1874e(String str, String[] strArr, String str2) {
            this.f12367a = str;
            this.f12368b = strArr;
            this.f12369c = str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.LogUtils$d */
    /* loaded from: classes.dex */
    public static final class C1873d {
        private C1873d() {
        }

        /* renamed from: a */
        static String m31341a(Object obj) {
            return m31340a(obj, -1);
        }

        /* renamed from: a */
        static String m31340a(Object obj, int i) {
            if (obj.getClass().isArray()) {
                return m31336c(obj);
            }
            if (obj instanceof Throwable) {
                return UtilsBridge.m29918a((Throwable) obj);
            }
            if (obj instanceof Bundle) {
                return m31342a((Bundle) obj);
            }
            if (obj instanceof Intent) {
                return m31343a((Intent) obj);
            }
            if (i == 32) {
                return m31338b(obj);
            }
            if (i == 48) {
                return m31337b(obj.toString());
            }
            return obj.toString();
        }

        /* renamed from: a */
        private static String m31342a(Bundle bundle) {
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
                    sb.append(obj == bundle ? "(this Bundle)" : m31342a((Bundle) obj));
                } else {
                    sb.append(LogUtils.m31402d(obj));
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
        private static String m31343a(Intent intent) {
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
                m31344a(clipData, sb);
                z = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("extras={");
                sb.append(m31342a(extras));
                sb.append('}');
                z = false;
            }
            if (Build.VERSION.SDK_INT >= 15 && (selector = intent.getSelector()) != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("sel={");
                sb.append(selector == intent ? "(this Intent)" : m31343a(selector));
                sb.append(C1705g.f11538d);
            }
            sb.append(" }");
            return sb.toString();
        }

        @RequiresApi(api = 16)
        /* renamed from: a */
        private static void m31344a(ClipData clipData, StringBuilder sb) {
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
                sb.append(C1705g.f11538d);
                return;
            }
            CharSequence text = itemAt.getText();
            if (text != null) {
                sb.append("T:");
                sb.append(text);
                sb.append(C1705g.f11538d);
                return;
            }
            Uri uri = itemAt.getUri();
            if (uri != null) {
                sb.append("U:");
                sb.append(uri);
                sb.append(C1705g.f11538d);
                return;
            }
            Intent intent = itemAt.getIntent();
            if (intent != null) {
                sb.append("I:");
                sb.append(m31343a(intent));
                sb.append(C1705g.f11538d);
                return;
            }
            sb.append("NULL");
            sb.append(C1705g.f11538d);
        }

        /* renamed from: b */
        private static String m31338b(Object obj) {
            if (obj instanceof CharSequence) {
                return UtilsBridge.m29857m(obj.toString());
            }
            try {
                return UtilsBridge.m29856n().m16409b(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }

        /* renamed from: a */
        private static String m31339a(String str) {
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
        private static String m31337b(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
                newTransformer.setOutputProperty("indent", "yes");
                newTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
                newTransformer.transform(streamSource, streamResult);
                String obj = streamResult.getWriter().toString();
                return obj.replaceFirst(">", ">" + LogUtils.f12329l);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        /* renamed from: c */
        private static String m31336c(Object obj) {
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
    public static <T> Class m31419b(AbstractC1872c<T> cVar) {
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
    private static Class m31395e(Object obj) {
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
