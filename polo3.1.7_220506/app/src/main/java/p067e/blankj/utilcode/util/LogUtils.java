package p067e.blankj.utilcode.util;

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
import android.support.annotation.RequiresApi;
import android.support.p001v4.util.SimpleArrayMap;
import android.util.Log;
import com.blankj.utilcode.util.Utils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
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
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: e.b.a.b.j */
/* loaded from: classes.dex */
public final class LogUtils {

    /* renamed from: e */
    public static SimpleDateFormat f12127e;

    /* renamed from: a */
    public static final char[] f12123a = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* renamed from: b */
    public static final String f12124b = System.getProperty("file.separator");

    /* renamed from: c */
    public static final String f12125c = System.getProperty("line.separator");

    /* renamed from: d */
    public static final C3966d f12126d = new C3966d(null);

    /* renamed from: f */
    public static final ExecutorService f12128f = Executors.newSingleThreadExecutor();

    /* renamed from: g */
    public static final SimpleArrayMap<Class, AbstractC3968f> f12129g = new SimpleArrayMap<>();

    /* compiled from: LogUtils.java */
    /* renamed from: e.b.a.b.j$a */
    /* loaded from: classes.dex */
    public static class RunnableC3963a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ int f12130b;

        /* renamed from: c */
        public final /* synthetic */ C3970h f12131c;

        /* renamed from: d */
        public final /* synthetic */ String f12132d;

        public RunnableC3963a(int i, C3970h hVar, String str) {
            this.f12130b = i;
            this.f12131c = hVar;
            this.f12132d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f12130b;
            String str = this.f12131c.f12154a;
            LogUtils.m10310b(i, str, this.f12131c.f12156c + this.f12132d);
        }
    }

    /* compiled from: LogUtils.java */
    /* renamed from: e.b.a.b.j$b */
    /* loaded from: classes.dex */
    public static class C3964b implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return LogUtils.m10296d(str);
        }
    }

    /* compiled from: LogUtils.java */
    /* renamed from: e.b.a.b.j$c */
    /* loaded from: classes.dex */
    public static class RunnableC3965c implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ File f12133b;

        public RunnableC3965c(File file) {
            this.f12133b = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f12133b.delete()) {
                Log.e("LogUtils", "delete " + this.f12133b + " failed!");
            }
        }
    }

    /* compiled from: LogUtils.java */
    /* renamed from: e.b.a.b.j$d */
    /* loaded from: classes.dex */
    public static final class C3966d {

        /* renamed from: a */
        public String f12134a;

        /* renamed from: b */
        public String f12135b;

        /* renamed from: c */
        public String f12136c;

        /* renamed from: d */
        public String f12137d;

        /* renamed from: e */
        public boolean f12138e;

        /* renamed from: f */
        public boolean f12139f;

        /* renamed from: g */
        public String f12140g;

        /* renamed from: h */
        public boolean f12141h;

        /* renamed from: i */
        public boolean f12142i;

        /* renamed from: j */
        public boolean f12143j;

        /* renamed from: k */
        public boolean f12144k;

        /* renamed from: l */
        public boolean f12145l;

        /* renamed from: m */
        public int f12146m;

        /* renamed from: n */
        public int f12147n;

        /* renamed from: o */
        public int f12148o;

        /* renamed from: p */
        public int f12149p;

        /* renamed from: q */
        public int f12150q;

        /* renamed from: r */
        public String f12151r;

        /* renamed from: s */
        public AbstractC3967e f12152s;

        public /* synthetic */ C3966d(RunnableC3963a aVar) {
            this();
        }

        /* renamed from: e */
        public final String m10282e() {
            return this.f12136c;
        }

        /* renamed from: f */
        public final String m10281f() {
            return LogUtils.m10292e(this.f12140g) ? "" : this.f12140g;
        }

        /* renamed from: g */
        public final String m10280g() {
            String str = this.f12151r;
            return str == null ? "" : str.replace(":", "_");
        }

        /* renamed from: h */
        public final int m10279h() {
            return this.f12150q;
        }

        /* renamed from: i */
        public final int m10278i() {
            return this.f12148o;
        }

        /* renamed from: j */
        public final int m10277j() {
            return this.f12149p;
        }

        /* renamed from: k */
        public final boolean m10276k() {
            return this.f12139f;
        }

        /* renamed from: l */
        public final boolean m10275l() {
            return this.f12143j;
        }

        /* renamed from: m */
        public final boolean m10274m() {
            return this.f12144k;
        }

        /* renamed from: n */
        public final boolean m10273n() {
            return this.f12142i;
        }

        /* renamed from: o */
        public final boolean m10272o() {
            return this.f12138e;
        }

        /* renamed from: p */
        public final boolean m10271p() {
            return this.f12145l;
        }

        public String toString() {
            return "process: " + m10280g() + LogUtils.f12125c + "switch: " + m10272o() + LogUtils.f12125c + "console: " + m10276k() + LogUtils.f12125c + "tag: " + m10281f() + LogUtils.f12125c + "head: " + m10273n() + LogUtils.f12125c + "file: " + m10275l() + LogUtils.f12125c + "dir: " + m10288b() + LogUtils.f12125c + "filePrefix: " + m10282e() + LogUtils.f12125c + "border: " + m10274m() + LogUtils.f12125c + "singleTag: " + m10271p() + LogUtils.f12125c + "consoleFilter: " + m10290a() + LogUtils.f12125c + "fileFilter: " + m10284d() + LogUtils.f12125c + "stackDeep: " + m10278i() + LogUtils.f12125c + "stackOffset: " + m10277j() + LogUtils.f12125c + "saveDays: " + m10279h() + LogUtils.f12125c + "formatter: " + LogUtils.f12129g;
        }

        public C3966d() {
            this.f12136c = "util";
            this.f12137d = ".txt";
            this.f12138e = true;
            this.f12139f = true;
            this.f12140g = "";
            this.f12141h = true;
            this.f12142i = true;
            this.f12143j = false;
            this.f12144k = true;
            this.f12145l = true;
            this.f12146m = 2;
            this.f12147n = 2;
            this.f12148o = 1;
            this.f12149p = 0;
            this.f12150q = -1;
            this.f12151r = Utils.m21316e();
            if (this.f12134a == null) {
                if (!"mounted".equals(Environment.getExternalStorageState()) || Utils.m21318c().getExternalCacheDir() == null) {
                    this.f12134a = Utils.m21318c().getCacheDir() + LogUtils.f12124b + "log" + LogUtils.f12124b;
                    return;
                }
                this.f12134a = Utils.m21318c().getExternalCacheDir() + LogUtils.f12124b + "log" + LogUtils.f12124b;
            }
        }

        /* renamed from: a */
        public final char m10290a() {
            return LogUtils.f12123a[this.f12146m - 2];
        }

        /* renamed from: b */
        public final String m10288b() {
            String str = this.f12135b;
            return str == null ? this.f12134a : str;
        }

        /* renamed from: c */
        public final String m10286c() {
            return this.f12137d;
        }

        /* renamed from: d */
        public final char m10284d() {
            return LogUtils.f12123a[this.f12147n - 2];
        }
    }

    /* compiled from: LogUtils.java */
    /* renamed from: e.b.a.b.j$e */
    /* loaded from: classes.dex */
    public interface AbstractC3967e {
        /* renamed from: a */
        void m10270a(String str, String str2);
    }

    /* compiled from: LogUtils.java */
    /* renamed from: e.b.a.b.j$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3968f<T> {
        /* renamed from: a */
        public abstract String m10269a(T t);
    }

    /* compiled from: LogUtils.java */
    /* renamed from: e.b.a.b.j$h */
    /* loaded from: classes.dex */
    public static final class C3970h {

        /* renamed from: a */
        public String f12154a;

        /* renamed from: b */
        public String[] f12155b;

        /* renamed from: c */
        public String f12156c;

        public C3970h(String str, String[] strArr, String str2) {
            this.f12154a = str;
            this.f12155b = strArr;
            this.f12156c = str2;
        }
    }

    /* renamed from: e */
    public static void m10293e(int i, String str, String str2) {
        String[] split;
        if (!f12126d.m10274m()) {
            Log.println(i, str, str2);
            return;
        }
        for (String str3 : str2.split(f12125c)) {
            Log.println(i, str, "│ " + str3);
        }
    }

    /* renamed from: f */
    public static C3970h m10291f(String str) {
        String str2;
        String str3;
        String name;
        if (f12126d.f12141h || f12126d.m10273n()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int j = f12126d.m10277j() + 3;
            if (j >= stackTrace.length) {
                String a = m10317a(stackTrace[3]);
                if (!f12126d.f12141h || !m10292e(str)) {
                    a = str;
                } else {
                    int indexOf = a.indexOf(46);
                    if (indexOf != -1) {
                        a = a.substring(0, indexOf);
                    }
                }
                return new C3970h(a, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[j];
            String a2 = m10317a(stackTraceElement);
            if (!f12126d.f12141h || !m10292e(str)) {
                str3 = str;
            } else {
                int indexOf2 = a2.indexOf(46);
                str3 = indexOf2 == -1 ? a2 : a2.substring(0, indexOf2);
            }
            if (f12126d.m10273n()) {
                String formatter = new Formatter().format("%s, %s.%s(%s:%d)", Thread.currentThread().getName(), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), a2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str4 = " [" + formatter + "]: ";
                if (f12126d.m10278i() <= 1) {
                    return new C3970h(str3, new String[]{formatter}, str4);
                }
                String[] strArr = new String[Math.min(f12126d.m10278i(), stackTrace.length - j)];
                strArr[0] = formatter;
                String formatter2 = new Formatter().format("%" + (name.length() + 2) + "s", "").toString();
                int length = strArr.length;
                for (int i = 1; i < length; i++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i + j];
                    strArr[i] = new Formatter().format("%s%s.%s(%s:%d)", formatter2, stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), m10317a(stackTraceElement2), Integer.valueOf(stackTraceElement2.getLineNumber())).toString();
                }
                return new C3970h(str3, strArr, str4);
            }
            str2 = str3;
        } else {
            str2 = f12126d.m10281f();
        }
        return new C3970h(str2, null, ": ");
    }

    /* renamed from: c */
    public static void m10303c(int i, String str, String str2) {
        int length = str2.length();
        int i2 = length / 1100;
        if (i2 > 0) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i4 + 1100;
                m10293e(i, str, str2.substring(i4, i5));
                i3++;
                i4 = i5;
            }
            if (i4 != length) {
                m10293e(i, str, str2.substring(i4, length));
                return;
            }
            return;
        }
        m10293e(i, str, str2);
    }

    /* renamed from: d */
    public static void m10297d(Object obj) {
        m10323a(35, f12126d.m10281f(), obj);
    }

    /* renamed from: b */
    public static void m10305b(Object... objArr) {
        m10323a(4, f12126d.m10281f(), objArr);
    }

    /* renamed from: d */
    public static void m10298d(int i, String str, String str2) {
        int length = str2.length();
        int i2 = 1100;
        int i3 = f12126d.m10274m() ? (length - 113) / 1100 : length / 1100;
        if (i3 > 0) {
            int i4 = 1;
            if (f12126d.m10274m()) {
                Log.println(i, str, str2.substring(0, 1100) + f12125c + "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                while (i4 < i3) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    sb.append(f12125c);
                    sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    sb.append(f12125c);
                    sb.append("│ ");
                    int i5 = i2 + 1100;
                    sb.append(str2.substring(i2, i5));
                    sb.append(f12125c);
                    sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    Log.println(i, str, sb.toString());
                    i4++;
                    i2 = i5;
                }
                if (i2 != length - 113) {
                    Log.println(i, str, ConstantUtils.PLACEHOLDER_STR_ONE + f12125c + "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────" + f12125c + "│ " + str2.substring(i2, length));
                    return;
                }
                return;
            }
            Log.println(i, str, str2.substring(0, 1100));
            while (i4 < i3) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb2.append(f12125c);
                int i6 = i2 + 1100;
                sb2.append(str2.substring(i2, i6));
                Log.println(i, str, sb2.toString());
                i4++;
                i2 = i6;
            }
            if (i2 != length) {
                Log.println(i, str, ConstantUtils.PLACEHOLDER_STR_ONE + f12125c + str2.substring(i2, length));
                return;
            }
            return;
        }
        Log.println(i, str, str2);
    }

    /* compiled from: LogUtils.java */
    /* renamed from: e.b.a.b.j$g */
    /* loaded from: classes.dex */
    public static final class C3969g {

        /* renamed from: a */
        public static final Gson f12153a = new GsonBuilder().setPrettyPrinting().serializeNulls().create();

        /* renamed from: a */
        public static String m10264a(Object obj, int i) {
            if (obj.getClass().isArray()) {
                return m10265a(obj);
            }
            if (obj instanceof Throwable) {
                return m10262a((Throwable) obj);
            }
            if (obj instanceof Bundle) {
                return m10266a((Bundle) obj);
            }
            if (obj instanceof Intent) {
                return m10267a((Intent) obj);
            }
            if (i == 32) {
                return m10261b(obj);
            }
            if (i == 48) {
                return m10260b(obj.toString());
            }
            return obj.toString();
        }

        /* renamed from: b */
        public static String m10261b(Object obj) {
            if (obj instanceof CharSequence) {
                return m10263a(obj.toString());
            }
            try {
                return f12153a.toJson(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }

        /* renamed from: c */
        public static String m10259c(Object obj) {
            return m10264a(obj, -1);
        }

        /* renamed from: b */
        public static String m10260b(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
                newTransformer.setOutputProperty("indent", "yes");
                newTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
                newTransformer.transform(streamSource, streamResult);
                String obj = streamResult.getWriter().toString();
                return obj.replaceFirst(">", ">" + LogUtils.f12125c);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        /* renamed from: a */
        public static String m10262a(Throwable th) {
            return ThrowableUtils.m10227a(th);
        }

        /* renamed from: a */
        public static String m10266a(Bundle bundle) {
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
                    sb.append(obj == bundle ? "(this Bundle)" : m10266a((Bundle) obj));
                } else {
                    sb.append(LogUtils.m10308b(obj));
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
        public static String m10267a(Intent intent) {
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
                m10268a(clipData, sb);
                z = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("extras={");
                sb.append(m10266a(extras));
                sb.append('}');
                z = false;
            }
            if (Build.VERSION.SDK_INT >= 15 && (selector = intent.getSelector()) != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("sel={");
                sb.append(selector == intent ? "(this Intent)" : m10267a(selector));
                sb.append("}");
            }
            sb.append(" }");
            return sb.toString();
        }

        @RequiresApi(api = 16)
        /* renamed from: a */
        public static void m10268a(ClipData clipData, StringBuilder sb) {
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
                sb.append("}");
                return;
            }
            CharSequence text = itemAt.getText();
            if (text != null) {
                sb.append("T:");
                sb.append(text);
                sb.append("}");
                return;
            }
            Uri uri = itemAt.getUri();
            if (uri != null) {
                sb.append("U:");
                sb.append(uri);
                sb.append("}");
                return;
            }
            Intent intent = itemAt.getIntent();
            if (intent != null) {
                sb.append("I:");
                sb.append(m10267a(intent));
                sb.append("}");
                return;
            }
            sb.append("NULL");
            sb.append("}");
        }

        /* renamed from: a */
        public static String m10263a(String str) {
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

        /* renamed from: a */
        public static String m10265a(Object obj) {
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

    /* renamed from: b */
    public static String m10308b(Object obj) {
        AbstractC3968f fVar;
        if (obj == null) {
            return "null";
        }
        if (f12129g.isEmpty() || (fVar = f12129g.get(m10302c(obj))) == null) {
            return C3969g.m10259c(obj);
        }
        return fVar.m10269a(obj);
    }

    /* renamed from: a */
    public static void m10313a(String str, Object... objArr) {
        m10323a(4, str, objArr);
    }

    /* renamed from: a */
    public static void m10312a(Object... objArr) {
        m10323a(6, f12126d.m10281f(), objArr);
    }

    /* renamed from: e */
    public static SimpleDateFormat m10294e() {
        if (f12127e == null) {
            f12127e = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
        }
        return f12127e;
    }

    /* renamed from: a */
    public static void m10315a(String str, Object obj) {
        m10323a(35, str, obj);
    }

    /* renamed from: c */
    public static String m10301c(String str) {
        Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    /* renamed from: a */
    public static void m10323a(int i, String str, Object... objArr) {
        if (f12126d.m10272o()) {
            int i2 = i & 15;
            int i3 = i & 240;
            if (!f12126d.m10276k() && !f12126d.m10275l() && i3 != 16) {
                return;
            }
            if (i2 >= f12126d.f12146m || i2 >= f12126d.f12147n) {
                C3970h f = m10291f(str);
                String a = m10320a(i3, objArr);
                if (f12126d.m10276k() && i3 != 16 && i2 >= f12126d.f12146m) {
                    m10321a(i2, f.f12154a, f.f12155b, a);
                }
                if ((f12126d.m10275l() || i3 == 16) && i2 >= f12126d.f12147n) {
                    f12128f.execute(new RunnableC3963a(i2, f, a));
                }
            }
        }
    }

    /* renamed from: b */
    public static String m10309b(int i, String str, String[] strArr, String str2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (f12126d.m10274m()) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(f12125c);
            sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb.append(f12125c);
            if (strArr != null) {
                for (String str3 : strArr) {
                    sb.append("│ ");
                    sb.append(str3);
                    sb.append(f12125c);
                }
                sb.append("├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                sb.append(f12125c);
            }
            String[] split = str2.split(f12125c);
            int length = split.length;
            while (i2 < length) {
                String str4 = split[i2];
                sb.append("│ ");
                sb.append(str4);
                sb.append(f12125c);
                i2++;
            }
            sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        } else {
            if (strArr != null) {
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(f12125c);
                int length2 = strArr.length;
                while (i2 < length2) {
                    sb.append(strArr[i2]);
                    sb.append(f12125c);
                    i2++;
                }
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    /* renamed from: e */
    public static boolean m10292e(String str) {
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

    /* renamed from: c */
    public static void m10300c(String str, String str2) {
        Throwable th;
        IOException e;
        BufferedWriter bufferedWriter;
        if (f12126d.f12152s == null) {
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
            f12126d.f12152s.m10270a(str2, str);
        }
    }

    /* renamed from: a */
    public static String m10317a(StackTraceElement stackTraceElement) {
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

    /* renamed from: d */
    public static boolean m10296d(String str) {
        return str.matches("^" + f12126d.m10282e() + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
    }

    /* renamed from: d */
    public static void m10295d(String str, String str2) {
        String str3 = "";
        int i = 0;
        try {
            PackageInfo packageInfo = Utils.m21318c().getPackageManager().getPackageInfo(Utils.m21318c().getPackageName(), 0);
            if (packageInfo != null) {
                str3 = packageInfo.versionName;
                i = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        m10300c("************* Log Head ****************\nDate of Log        : " + str2 + "\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nApp VersionName    : " + str3 + "\nApp VersionCode    : " + i + "\n************* Log Head ****************\n\n", str);
    }

    /* renamed from: c */
    public static Class m10302c(Object obj) {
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

    /* renamed from: b */
    public static void m10310b(int i, String str, String str2) {
        String format = m10294e().format(new Date());
        String substring = format.substring(0, 10);
        String substring2 = format.substring(11);
        String str3 = f12126d.m10288b() + f12126d.m10282e() + "_" + substring + "_" + f12126d.m10280g() + f12126d.m10286c();
        if (!m10314a(str3, substring)) {
            Log.e("LogUtils", "create " + str3 + " failed!");
            return;
        }
        m10300c(substring2 + f12123a[i - 2] + "/" + str + str2 + f12125c, str3);
    }

    /* renamed from: a */
    public static String m10320a(int i, Object... objArr) {
        String str;
        if (objArr != null) {
            if (objArr.length == 1) {
                str = m10326a(i, objArr[0]);
            } else {
                StringBuilder sb = new StringBuilder();
                int length = objArr.length;
                for (int i2 = 0; i2 < length; i2++) {
                    Object obj = objArr[i2];
                    sb.append("args");
                    sb.append("[");
                    sb.append(i2);
                    sb.append("]");
                    sb.append(" = ");
                    sb.append(m10308b(obj));
                    sb.append(f12125c);
                }
                str = sb.toString();
            }
        } else {
            str = "null";
        }
        return str.length() == 0 ? "log nothing" : str;
    }

    /* renamed from: b */
    public static void m10306b(String str, String str2) {
        File[] listFiles;
        if (f12126d.m10279h() > 0 && (listFiles = new File(str).getParentFile().listFiles(new C3964b())) != null && listFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (f12126d.m10279h() * 86400000);
                for (File file : listFiles) {
                    String name = file.getName();
                    name.length();
                    if (simpleDateFormat.parse(m10301c(name)).getTime() <= time) {
                        f12128f.execute(new RunnableC3965c(file));
                    }
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static String m10326a(int i, Object obj) {
        if (obj == null) {
            return "null";
        }
        if (i == 32) {
            return C3969g.m10264a(obj, 32);
        }
        if (i == 48) {
            return C3969g.m10264a(obj, 48);
        }
        return m10308b(obj);
    }

    /* renamed from: a */
    public static void m10321a(int i, String str, String[] strArr, String str2) {
        if (f12126d.m10271p()) {
            m10298d(i, str, m10309b(i, str, strArr, str2));
            return;
        }
        m10324a(i, str, true);
        m10322a(i, str, strArr);
        m10303c(i, str, str2);
        m10324a(i, str, false);
    }

    /* renamed from: a */
    public static void m10324a(int i, String str, boolean z) {
        if (f12126d.m10274m()) {
            Log.println(i, str, z ? "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────" : "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    /* renamed from: a */
    public static void m10322a(int i, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (f12126d.m10274m()) {
                    str2 = "│ " + str2;
                }
                Log.println(i, str, str2);
            }
            if (f12126d.m10274m()) {
                Log.println(i, str, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
            }
        }
    }

    /* renamed from: a */
    public static boolean m10314a(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!m10319a(file.getParentFile())) {
            return false;
        }
        try {
            m10306b(str, str2);
            boolean createNewFile = file.createNewFile();
            if (createNewFile) {
                m10295d(str, str2);
            }
            return createNewFile;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m10319a(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }
}
