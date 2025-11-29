package e.b.a.b;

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
import android.support.v4.util.SimpleArrayMap;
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

/* compiled from: LogUtils.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: e  reason: collision with root package name */
    public static SimpleDateFormat f7885e;

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f7881a = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* renamed from: b  reason: collision with root package name */
    public static final String f7882b = System.getProperty("file.separator");

    /* renamed from: c  reason: collision with root package name */
    public static final String f7883c = System.getProperty("line.separator");

    /* renamed from: d  reason: collision with root package name */
    public static final d f7884d = new d(null);

    /* renamed from: f  reason: collision with root package name */
    public static final ExecutorService f7886f = Executors.newSingleThreadExecutor();

    /* renamed from: g  reason: collision with root package name */
    public static final SimpleArrayMap<Class, f> f7887g = new SimpleArrayMap<>();

    /* compiled from: LogUtils.java */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f7888b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ h f7889c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ String f7890d;

        public a(int i2, h hVar, String str) {
            this.f7888b = i2;
            this.f7889c = hVar;
            this.f7890d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = this.f7888b;
            String str = this.f7889c.f7902a;
            j.b(i2, str, this.f7889c.f7904c + this.f7890d);
        }
    }

    /* compiled from: LogUtils.java */
    /* loaded from: classes.dex */
    public static class b implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return j.d(str);
        }
    }

    /* compiled from: LogUtils.java */
    /* loaded from: classes.dex */
    public static class c implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ File f7891b;

        public c(File file) {
            this.f7891b = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f7891b.delete()) {
                Log.e("LogUtils", "delete " + this.f7891b + " failed!");
            }
        }
    }

    /* compiled from: LogUtils.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public String f7892a;

        /* renamed from: b  reason: collision with root package name */
        public String f7893b;

        /* renamed from: c  reason: collision with root package name */
        public String f7894c;

        /* renamed from: d  reason: collision with root package name */
        public String f7895d;

        /* renamed from: e  reason: collision with root package name */
        public boolean f7896e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f7897f;

        /* renamed from: g  reason: collision with root package name */
        public String f7898g;

        /* renamed from: h  reason: collision with root package name */
        public boolean f7899h;

        /* renamed from: i  reason: collision with root package name */
        public boolean f7900i;
        public boolean j;
        public boolean k;
        public boolean l;
        public int m;
        public int n;
        public int o;
        public int p;
        public int q;
        public String r;
        public e s;

        public /* synthetic */ d(a aVar) {
            this();
        }

        public final String e() {
            return this.f7894c;
        }

        public final String f() {
            return j.e(this.f7898g) ? "" : this.f7898g;
        }

        public final String g() {
            String str = this.r;
            return str == null ? "" : str.replace(":", "_");
        }

        public final int h() {
            return this.q;
        }

        public final int i() {
            return this.o;
        }

        public final int j() {
            return this.p;
        }

        public final boolean k() {
            return this.f7897f;
        }

        public final boolean l() {
            return this.j;
        }

        public final boolean m() {
            return this.k;
        }

        public final boolean n() {
            return this.f7900i;
        }

        public final boolean o() {
            return this.f7896e;
        }

        public final boolean p() {
            return this.l;
        }

        public String toString() {
            return "process: " + g() + j.f7883c + "switch: " + o() + j.f7883c + "console: " + k() + j.f7883c + "tag: " + f() + j.f7883c + "head: " + n() + j.f7883c + "file: " + l() + j.f7883c + "dir: " + b() + j.f7883c + "filePrefix: " + e() + j.f7883c + "border: " + m() + j.f7883c + "singleTag: " + p() + j.f7883c + "consoleFilter: " + a() + j.f7883c + "fileFilter: " + d() + j.f7883c + "stackDeep: " + i() + j.f7883c + "stackOffset: " + j() + j.f7883c + "saveDays: " + h() + j.f7883c + "formatter: " + j.f7887g;
        }

        public d() {
            this.f7894c = "util";
            this.f7895d = ".txt";
            this.f7896e = true;
            this.f7897f = true;
            this.f7898g = "";
            this.f7899h = true;
            this.f7900i = true;
            this.j = false;
            this.k = true;
            this.l = true;
            this.m = 2;
            this.n = 2;
            this.o = 1;
            this.p = 0;
            this.q = -1;
            this.r = Utils.e();
            if (this.f7892a == null) {
                if (!"mounted".equals(Environment.getExternalStorageState()) || Utils.c().getExternalCacheDir() == null) {
                    this.f7892a = Utils.c().getCacheDir() + j.f7882b + "log" + j.f7882b;
                    return;
                }
                this.f7892a = Utils.c().getExternalCacheDir() + j.f7882b + "log" + j.f7882b;
            }
        }

        public final char a() {
            return j.f7881a[this.m - 2];
        }

        public final String b() {
            String str = this.f7893b;
            return str == null ? this.f7892a : str;
        }

        public final String c() {
            return this.f7895d;
        }

        public final char d() {
            return j.f7881a[this.n - 2];
        }
    }

    /* compiled from: LogUtils.java */
    /* loaded from: classes.dex */
    public interface e {
        void a(String str, String str2);
    }

    /* compiled from: LogUtils.java */
    /* loaded from: classes.dex */
    public static abstract class f<T> {
        public abstract String a(T t);
    }

    /* compiled from: LogUtils.java */
    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: a  reason: collision with root package name */
        public String f7902a;

        /* renamed from: b  reason: collision with root package name */
        public String[] f7903b;

        /* renamed from: c  reason: collision with root package name */
        public String f7904c;

        public h(String str, String[] strArr, String str2) {
            this.f7902a = str;
            this.f7903b = strArr;
            this.f7904c = str2;
        }
    }

    public static void e(int i2, String str, String str2) {
        String[] split;
        if (!f7884d.m()) {
            Log.println(i2, str, str2);
            return;
        }
        for (String str3 : str2.split(f7883c)) {
            Log.println(i2, str, "│ " + str3);
        }
    }

    public static h f(String str) {
        String str2;
        String str3;
        String name;
        if (f7884d.f7899h || f7884d.n()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int j = f7884d.j() + 3;
            if (j >= stackTrace.length) {
                String a2 = a(stackTrace[3]);
                if (!f7884d.f7899h || !e(str)) {
                    a2 = str;
                } else {
                    int indexOf = a2.indexOf(46);
                    if (indexOf != -1) {
                        a2 = a2.substring(0, indexOf);
                    }
                }
                return new h(a2, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[j];
            String a3 = a(stackTraceElement);
            if (!f7884d.f7899h || !e(str)) {
                str3 = str;
            } else {
                int indexOf2 = a3.indexOf(46);
                str3 = indexOf2 == -1 ? a3 : a3.substring(0, indexOf2);
            }
            if (f7884d.n()) {
                String formatter = new Formatter().format("%s, %s.%s(%s:%d)", Thread.currentThread().getName(), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), a3, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str4 = " [" + formatter + "]: ";
                if (f7884d.i() <= 1) {
                    return new h(str3, new String[]{formatter}, str4);
                }
                String[] strArr = new String[Math.min(f7884d.i(), stackTrace.length - j)];
                strArr[0] = formatter;
                String formatter2 = new Formatter().format("%" + (name.length() + 2) + "s", "").toString();
                int length = strArr.length;
                for (int i2 = 1; i2 < length; i2++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i2 + j];
                    strArr[i2] = new Formatter().format("%s%s.%s(%s:%d)", formatter2, stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), a(stackTraceElement2), Integer.valueOf(stackTraceElement2.getLineNumber())).toString();
                }
                return new h(str3, strArr, str4);
            }
            str2 = str3;
        } else {
            str2 = f7884d.f();
        }
        return new h(str2, null, ": ");
    }

    public static void c(int i2, String str, String str2) {
        int length = str2.length();
        int i3 = length / 1100;
        if (i3 > 0) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < i3) {
                int i6 = i5 + 1100;
                e(i2, str, str2.substring(i5, i6));
                i4++;
                i5 = i6;
            }
            if (i5 != length) {
                e(i2, str, str2.substring(i5, length));
                return;
            }
            return;
        }
        e(i2, str, str2);
    }

    public static void d(Object obj) {
        a(35, f7884d.f(), obj);
    }

    public static void b(Object... objArr) {
        a(4, f7884d.f(), objArr);
    }

    public static void d(int i2, String str, String str2) {
        int length = str2.length();
        int i3 = 1100;
        int i4 = f7884d.m() ? (length - 113) / 1100 : length / 1100;
        if (i4 > 0) {
            int i5 = 1;
            if (f7884d.m()) {
                Log.println(i2, str, str2.substring(0, 1100) + f7883c + "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                while (i5 < i4) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                    sb.append(f7883c);
                    sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    sb.append(f7883c);
                    sb.append("│ ");
                    int i6 = i3 + 1100;
                    sb.append(str2.substring(i3, i6));
                    sb.append(f7883c);
                    sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    Log.println(i2, str, sb.toString());
                    i5++;
                    i3 = i6;
                }
                if (i3 != length - 113) {
                    Log.println(i2, str, ConstantUtils.PLACEHOLDER_STR_ONE + f7883c + "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────" + f7883c + "│ " + str2.substring(i3, length));
                    return;
                }
                return;
            }
            Log.println(i2, str, str2.substring(0, 1100));
            while (i5 < i4) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb2.append(f7883c);
                int i7 = i3 + 1100;
                sb2.append(str2.substring(i3, i7));
                Log.println(i2, str, sb2.toString());
                i5++;
                i3 = i7;
            }
            if (i3 != length) {
                Log.println(i2, str, ConstantUtils.PLACEHOLDER_STR_ONE + f7883c + str2.substring(i3, length));
                return;
            }
            return;
        }
        Log.println(i2, str, str2);
    }

    /* compiled from: LogUtils.java */
    /* loaded from: classes.dex */
    public static final class g {

        /* renamed from: a  reason: collision with root package name */
        public static final Gson f7901a = new GsonBuilder().setPrettyPrinting().serializeNulls().create();

        public static String a(Object obj, int i2) {
            if (obj.getClass().isArray()) {
                return a(obj);
            }
            if (obj instanceof Throwable) {
                return a((Throwable) obj);
            }
            if (obj instanceof Bundle) {
                return a((Bundle) obj);
            }
            if (obj instanceof Intent) {
                return a((Intent) obj);
            }
            if (i2 == 32) {
                return b(obj);
            }
            if (i2 == 48) {
                return b(obj.toString());
            }
            return obj.toString();
        }

        public static String b(Object obj) {
            if (obj instanceof CharSequence) {
                return a(obj.toString());
            }
            try {
                return f7901a.toJson(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }

        public static String c(Object obj) {
            return a(obj, -1);
        }

        public static String b(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
                newTransformer.setOutputProperty("indent", "yes");
                newTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
                newTransformer.transform(streamSource, streamResult);
                String obj = streamResult.getWriter().toString();
                return obj.replaceFirst(">", ">" + j.f7883c);
            } catch (Exception e2) {
                e2.printStackTrace();
                return str;
            }
        }

        public static String a(Throwable th) {
            return q.a(th);
        }

        public static String a(Bundle bundle) {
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
                    sb.append(obj == bundle ? "(this Bundle)" : a((Bundle) obj));
                } else {
                    sb.append(j.b(obj));
                }
                if (!it.hasNext()) {
                    sb.append(" }");
                    return sb.toString();
                }
                sb.append(',');
                sb.append(' ');
            }
        }

        public static String a(Intent intent) {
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
                a(clipData, sb);
                z = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("extras={");
                sb.append(a(extras));
                sb.append('}');
                z = false;
            }
            if (Build.VERSION.SDK_INT >= 15 && (selector = intent.getSelector()) != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("sel={");
                sb.append(selector == intent ? "(this Intent)" : a(selector));
                sb.append("}");
            }
            sb.append(" }");
            return sb.toString();
        }

        @RequiresApi(api = 16)
        public static void a(ClipData clipData, StringBuilder sb) {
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
                sb.append(a(intent));
                sb.append("}");
                return;
            }
            sb.append("NULL");
            sb.append("}");
        }

        public static String a(String str) {
            try {
                int length = str.length();
                for (int i2 = 0; i2 < length; i2++) {
                    char charAt = str.charAt(i2);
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
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            return str;
        }

        public static String a(Object obj) {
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

    public static String b(Object obj) {
        f fVar;
        if (obj == null) {
            return "null";
        }
        if (f7887g.isEmpty() || (fVar = f7887g.get(c(obj))) == null) {
            return g.c(obj);
        }
        return fVar.a(obj);
    }

    public static void a(String str, Object... objArr) {
        a(4, str, objArr);
    }

    public static void a(Object... objArr) {
        a(6, f7884d.f(), objArr);
    }

    public static SimpleDateFormat e() {
        if (f7885e == null) {
            f7885e = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
        }
        return f7885e;
    }

    public static void a(String str, Object obj) {
        a(35, str, obj);
    }

    public static String c(String str) {
        Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    public static void a(int i2, String str, Object... objArr) {
        if (f7884d.o()) {
            int i3 = i2 & 15;
            int i4 = i2 & 240;
            if (!f7884d.k() && !f7884d.l() && i4 != 16) {
                return;
            }
            if (i3 >= f7884d.m || i3 >= f7884d.n) {
                h f2 = f(str);
                String a2 = a(i4, objArr);
                if (f7884d.k() && i4 != 16 && i3 >= f7884d.m) {
                    a(i3, f2.f7902a, f2.f7903b, a2);
                }
                if ((f7884d.l() || i4 == 16) && i3 >= f7884d.n) {
                    f7886f.execute(new a(i3, f2, a2));
                }
            }
        }
    }

    public static String b(int i2, String str, String[] strArr, String str2) {
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        if (f7884d.m()) {
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(f7883c);
            sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb.append(f7883c);
            if (strArr != null) {
                for (String str3 : strArr) {
                    sb.append("│ ");
                    sb.append(str3);
                    sb.append(f7883c);
                }
                sb.append("├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                sb.append(f7883c);
            }
            String[] split = str2.split(f7883c);
            int length = split.length;
            while (i3 < length) {
                String str4 = split[i3];
                sb.append("│ ");
                sb.append(str4);
                sb.append(f7883c);
                i3++;
            }
            sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        } else {
            if (strArr != null) {
                sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                sb.append(f7883c);
                int length2 = strArr.length;
                while (i3 < length2) {
                    sb.append(strArr[i3]);
                    sb.append(f7883c);
                    i3++;
                }
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    public static boolean e(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (!Character.isWhitespace(str.charAt(i2))) {
                return false;
            }
        }
        return true;
    }

    public static void c(String str, String str2) {
        Throwable th;
        IOException e2;
        BufferedWriter bufferedWriter;
        if (f7884d.s == null) {
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    try {
                        bufferedWriter = new BufferedWriter(new FileWriter(str2, true));
                    } catch (IOException e3) {
                        e2 = e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    bufferedWriter.write(str);
                    bufferedWriter.close();
                } catch (IOException e4) {
                    e2 = e4;
                    bufferedWriter2 = bufferedWriter;
                    e2.printStackTrace();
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
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        } else {
            f7884d.s.a(str2, str);
        }
    }

    public static String a(StackTraceElement stackTraceElement) {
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

    public static boolean d(String str) {
        return str.matches("^" + f7884d.e() + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
    }

    public static void d(String str, String str2) {
        String str3 = "";
        int i2 = 0;
        try {
            PackageInfo packageInfo = Utils.c().getPackageManager().getPackageInfo(Utils.c().getPackageName(), 0);
            if (packageInfo != null) {
                str3 = packageInfo.versionName;
                i2 = packageInfo.versionCode;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
        }
        c("************* Log Head ****************\nDate of Log        : " + str2 + "\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nApp VersionName    : " + str3 + "\nApp VersionCode    : " + i2 + "\n************* Log Head ****************\n\n", str);
    }

    public static Class c(Object obj) {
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
            } catch (ClassNotFoundException e2) {
                e2.printStackTrace();
            }
        }
        return cls;
    }

    public static void b(int i2, String str, String str2) {
        String format = e().format(new Date());
        String substring = format.substring(0, 10);
        String substring2 = format.substring(11);
        String str3 = f7884d.b() + f7884d.e() + "_" + substring + "_" + f7884d.g() + f7884d.c();
        if (!a(str3, substring)) {
            Log.e("LogUtils", "create " + str3 + " failed!");
            return;
        }
        c(substring2 + f7881a[i2 - 2] + "/" + str + str2 + f7883c, str3);
    }

    public static String a(int i2, Object... objArr) {
        String str;
        if (objArr != null) {
            if (objArr.length == 1) {
                str = a(i2, objArr[0]);
            } else {
                StringBuilder sb = new StringBuilder();
                int length = objArr.length;
                for (int i3 = 0; i3 < length; i3++) {
                    Object obj = objArr[i3];
                    sb.append("args");
                    sb.append("[");
                    sb.append(i3);
                    sb.append("]");
                    sb.append(" = ");
                    sb.append(b(obj));
                    sb.append(f7883c);
                }
                str = sb.toString();
            }
        } else {
            str = "null";
        }
        return str.length() == 0 ? "log nothing" : str;
    }

    public static void b(String str, String str2) {
        File[] listFiles;
        if (f7884d.h() > 0 && (listFiles = new File(str).getParentFile().listFiles(new b())) != null && listFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (f7884d.h() * 86400000);
                for (File file : listFiles) {
                    String name = file.getName();
                    name.length();
                    if (simpleDateFormat.parse(c(name)).getTime() <= time) {
                        f7886f.execute(new c(file));
                    }
                }
            } catch (ParseException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static String a(int i2, Object obj) {
        if (obj == null) {
            return "null";
        }
        if (i2 == 32) {
            return g.a(obj, 32);
        }
        if (i2 == 48) {
            return g.a(obj, 48);
        }
        return b(obj);
    }

    public static void a(int i2, String str, String[] strArr, String str2) {
        if (f7884d.p()) {
            d(i2, str, b(i2, str, strArr, str2));
            return;
        }
        a(i2, str, true);
        a(i2, str, strArr);
        c(i2, str, str2);
        a(i2, str, false);
    }

    public static void a(int i2, String str, boolean z) {
        if (f7884d.m()) {
            Log.println(i2, str, z ? "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────" : "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    public static void a(int i2, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (f7884d.m()) {
                    str2 = "│ " + str2;
                }
                Log.println(i2, str, str2);
            }
            if (f7884d.m()) {
                Log.println(i2, str, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
            }
        }
    }

    public static boolean a(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!a(file.getParentFile())) {
            return false;
        }
        try {
            b(str, str2);
            boolean createNewFile = file.createNewFile();
            if (createNewFile) {
                d(str, str2);
            }
            return createNewFile;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean a(File file) {
        return file != null && (!file.exists() ? file.mkdirs() : file.isDirectory());
    }
}
