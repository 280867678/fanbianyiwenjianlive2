package com.blankj.utilcode.util;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.blankj.utilcode.util.C3376c0;
import com.umeng.analytics.pro.C6475am;
import java.io.File;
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
import p006b.p020d.C0939g;

/* renamed from: com.blankj.utilcode.util.n */
/* loaded from: classes.dex */
public final class C3390n {

    /* renamed from: e */
    private static SimpleDateFormat f13736e;

    /* renamed from: a */
    private static final char[] f13732a = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* renamed from: b */
    private static final String f13733b = System.getProperty("file.separator");

    /* renamed from: c */
    private static final String f13734c = System.getProperty("line.separator");

    /* renamed from: d */
    private static final C3394d f13735d = new C3394d(null);

    /* renamed from: f */
    private static final ExecutorService f13737f = Executors.newSingleThreadExecutor();

    /* renamed from: g */
    private static final C0939g<Class, AbstractC3396f> f13738g = new C0939g<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.n$a */
    /* loaded from: classes.dex */
    public static class RunnableC3391a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f13739a;

        /* renamed from: b */
        final /* synthetic */ C3400j f13740b;

        /* renamed from: c */
        final /* synthetic */ String f13741c;

        RunnableC3391a(int i, C3400j c3400j, String str) {
            this.f13739a = i;
            this.f13740b = c3400j;
            this.f13741c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f13739a;
            String str = this.f13740b.f13765a;
            C3390n.m14332w(i, str, this.f13740b.f13767c + this.f13741c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.n$b */
    /* loaded from: classes.dex */
    public static class C3392b implements FilenameFilter {
        C3392b() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return C3390n.m14336s(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.n$c */
    /* loaded from: classes.dex */
    public static class RunnableC3393c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ File f13742a;

        RunnableC3393c(File file) {
            this.f13742a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f13742a.delete()) {
                Log.e("LogUtils", "delete " + this.f13742a + " failed!");
            }
        }
    }

    /* renamed from: com.blankj.utilcode.util.n$d */
    /* loaded from: classes.dex */
    public static final class C3394d {

        /* renamed from: a */
        private String f13743a;

        /* renamed from: b */
        private String f13744b;

        /* renamed from: c */
        private String f13745c;

        /* renamed from: d */
        private String f13746d;

        /* renamed from: e */
        private boolean f13747e;

        /* renamed from: f */
        private boolean f13748f;

        /* renamed from: g */
        private String f13749g;

        /* renamed from: h */
        private boolean f13750h;

        /* renamed from: i */
        private boolean f13751i;

        /* renamed from: j */
        private boolean f13752j;

        /* renamed from: k */
        private boolean f13753k;

        /* renamed from: l */
        private boolean f13754l;

        /* renamed from: m */
        private int f13755m;

        /* renamed from: n */
        private int f13756n;

        /* renamed from: o */
        private int f13757o;

        /* renamed from: p */
        private int f13758p;

        /* renamed from: q */
        private int f13759q;

        /* renamed from: r */
        private String f13760r;

        /* renamed from: s */
        private AbstractC3395e f13761s;

        /* renamed from: t */
        private AbstractC3398h f13762t;

        /* renamed from: u */
        private AbstractC3399i f13763u;

        /* renamed from: v */
        private C3376c0.C3377a f13764v;

        private C3394d() {
            StringBuilder sb;
            File filesDir;
            this.f13745c = "util";
            this.f13746d = ".txt";
            this.f13747e = true;
            this.f13748f = true;
            this.f13749g = "";
            this.f13750h = true;
            this.f13751i = true;
            this.f13752j = false;
            this.f13753k = true;
            this.f13754l = true;
            this.f13755m = 2;
            this.f13756n = 2;
            this.f13757o = 1;
            this.f13758p = 0;
            this.f13759q = -1;
            this.f13760r = C3376c0.m14415k();
            this.f13764v = new C3376c0.C3377a("Log");
            if (!C3376c0.m14400z() || C3365a0.m14476a().getExternalFilesDir(null) == null) {
                sb = new StringBuilder();
                filesDir = C3365a0.m14476a().getFilesDir();
            } else {
                sb = new StringBuilder();
                filesDir = C3365a0.m14476a().getExternalFilesDir(null);
            }
            sb.append(filesDir);
            sb.append(C3390n.f13733b);
            sb.append("log");
            sb.append(C3390n.f13733b);
            this.f13743a = sb.toString();
        }

        /* synthetic */ C3394d(RunnableC3391a runnableC3391a) {
            this();
        }

        /* renamed from: h */
        public final char m14321h() {
            return C3390n.f13732a[this.f13755m - 2];
        }

        /* renamed from: i */
        public final String m14320i() {
            String str = this.f13744b;
            return str == null ? this.f13743a : str;
        }

        /* renamed from: j */
        public final String m14319j() {
            return this.f13746d;
        }

        /* renamed from: k */
        public final char m14318k() {
            return C3390n.f13732a[this.f13756n - 2];
        }

        /* renamed from: l */
        public final String m14317l() {
            return this.f13745c;
        }

        /* renamed from: m */
        public final String m14316m() {
            return C3376c0.m14435A(this.f13749g) ? "" : this.f13749g;
        }

        /* renamed from: n */
        public final String m14315n() {
            String str = this.f13760r;
            return str == null ? "" : str.replace(":", "_");
        }

        /* renamed from: o */
        public final int m14314o() {
            return this.f13759q;
        }

        /* renamed from: p */
        public final int m14313p() {
            return this.f13757o;
        }

        /* renamed from: q */
        public final int m14312q() {
            return this.f13758p;
        }

        /* renamed from: r */
        public final boolean m14311r() {
            return this.f13748f;
        }

        /* renamed from: s */
        public final boolean m14310s() {
            return this.f13752j;
        }

        /* renamed from: t */
        public final boolean m14309t() {
            return this.f13753k;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("process: ");
            sb.append(m14315n());
            sb.append(C3390n.f13734c);
            sb.append("logSwitch: ");
            sb.append(m14307v());
            sb.append(C3390n.f13734c);
            sb.append("consoleSwitch: ");
            sb.append(m14311r());
            sb.append(C3390n.f13734c);
            sb.append("tag: ");
            sb.append(m14316m().equals("") ? "null" : m14316m());
            sb.append(C3390n.f13734c);
            sb.append("headSwitch: ");
            sb.append(m14308u());
            sb.append(C3390n.f13734c);
            sb.append("fileSwitch: ");
            sb.append(m14310s());
            sb.append(C3390n.f13734c);
            sb.append("dir: ");
            sb.append(m14320i());
            sb.append(C3390n.f13734c);
            sb.append("filePrefix: ");
            sb.append(m14317l());
            sb.append(C3390n.f13734c);
            sb.append("borderSwitch: ");
            sb.append(m14309t());
            sb.append(C3390n.f13734c);
            sb.append("singleTagSwitch: ");
            sb.append(m14306w());
            sb.append(C3390n.f13734c);
            sb.append("consoleFilter: ");
            sb.append(m14321h());
            sb.append(C3390n.f13734c);
            sb.append("fileFilter: ");
            sb.append(m14318k());
            sb.append(C3390n.f13734c);
            sb.append("stackDeep: ");
            sb.append(m14313p());
            sb.append(C3390n.f13734c);
            sb.append("stackOffset: ");
            sb.append(m14312q());
            sb.append(C3390n.f13734c);
            sb.append("saveDays: ");
            sb.append(m14314o());
            sb.append(C3390n.f13734c);
            sb.append("formatter: ");
            sb.append(C3390n.f13738g);
            sb.append(C3390n.f13734c);
            sb.append("fileWriter: ");
            sb.append(this.f13761s);
            sb.append(C3390n.f13734c);
            sb.append("onConsoleOutputListener: ");
            sb.append(this.f13762t);
            sb.append(C3390n.f13734c);
            sb.append("onFileOutputListener: ");
            sb.append(this.f13763u);
            sb.append(C3390n.f13734c);
            sb.append("fileExtraHeader: ");
            sb.append(this.f13764v.m14397c());
            return sb.toString();
        }

        /* renamed from: u */
        public final boolean m14308u() {
            return this.f13751i;
        }

        /* renamed from: v */
        public final boolean m14307v() {
            return this.f13747e;
        }

        /* renamed from: w */
        public final boolean m14306w() {
            return this.f13754l;
        }
    }

    /* renamed from: com.blankj.utilcode.util.n$e */
    /* loaded from: classes.dex */
    public interface AbstractC3395e {
        /* renamed from: a */
        void m14305a(String str, String str2);
    }

    /* renamed from: com.blankj.utilcode.util.n$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3396f<T> {
        /* renamed from: a */
        public abstract String m14304a(T t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.n$g */
    /* loaded from: classes.dex */
    public static final class C3397g {
        /* renamed from: a */
        private static String m14303a(Object obj) {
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

        /* renamed from: b */
        private static String m14302b(Bundle bundle) {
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
                sb.append(obj instanceof Bundle ? obj == bundle ? "(this Bundle)" : m14302b((Bundle) obj) : C3390n.m14342m(obj));
                if (!it.hasNext()) {
                    sb.append(" }");
                    return sb.toString();
                }
                sb.append(',');
                sb.append(' ');
            }
        }

        /* renamed from: c */
        private static void m14301c(ClipData clipData, StringBuilder sb) {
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
            if (intent == null) {
                sb.append("NULL");
                sb.append("}");
                return;
            }
            sb.append("I:");
            sb.append(m14299e(intent));
            sb.append("}");
        }

        /* renamed from: d */
        private static String m14300d(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
                newTransformer.setOutputProperty("indent", "yes");
                newTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
                newTransformer.transform(streamSource, streamResult);
                String obj = streamResult.getWriter().toString();
                return obj.replaceFirst(">", ">" + C3390n.f13734c);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        /* renamed from: e */
        private static String m14299e(Intent intent) {
            boolean z;
            Intent selector;
            ClipData clipData;
            StringBuilder sb = new StringBuilder(128);
            sb.append("Intent { ");
            String action = intent.getAction();
            boolean z2 = true;
            boolean z3 = false;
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
            int i = Build.VERSION.SDK_INT;
            if (i >= 16 && (clipData = intent.getClipData()) != null) {
                if (!z) {
                    sb.append(' ');
                }
                m14301c(clipData, sb);
                z = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("extras={");
                sb.append(m14302b(extras));
                sb.append('}');
            } else {
                z3 = z;
            }
            if (i >= 15 && (selector = intent.getSelector()) != null) {
                if (!z3) {
                    sb.append(' ');
                }
                sb.append("sel={");
                sb.append(selector == intent ? "(this Intent)" : m14299e(selector));
                sb.append("}");
            }
            sb.append(" }");
            return sb.toString();
        }

        /* renamed from: f */
        private static String m14298f(Object obj) {
            if (obj instanceof CharSequence) {
                return C3376c0.m14419g(obj.toString());
            }
            try {
                return C3376c0.m14412n().m16034r(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }

        /* renamed from: g */
        static String m14297g(Object obj) {
            return m14296h(obj, -1);
        }

        /* renamed from: h */
        static String m14296h(Object obj, int i) {
            if (obj.getClass().isArray()) {
                return m14303a(obj);
            }
            if (obj instanceof Throwable) {
                return C3376c0.m14413m((Throwable) obj);
            }
            if (obj instanceof Bundle) {
                return m14302b((Bundle) obj);
            }
            if (obj instanceof Intent) {
                return m14299e((Intent) obj);
            }
            if (i == 32) {
                return m14298f(obj);
            }
            String obj2 = obj.toString();
            return i == 48 ? m14300d(obj2) : obj2;
        }
    }

    /* renamed from: com.blankj.utilcode.util.n$h */
    /* loaded from: classes.dex */
    public interface AbstractC3398h {
        /* renamed from: a */
        void m14295a(int i, String str, String str2);
    }

    /* renamed from: com.blankj.utilcode.util.n$i */
    /* loaded from: classes.dex */
    public interface AbstractC3399i {
        /* renamed from: a */
        void m14294a(String str, String str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.n$j */
    /* loaded from: classes.dex */
    public static final class C3400j {

        /* renamed from: a */
        String f13765a;

        /* renamed from: b */
        String[] f13766b;

        /* renamed from: c */
        String f13767c;

        C3400j(String str, String[] strArr, String str2) {
            this.f13765a = str;
            this.f13766b = strArr;
            this.f13767c = str2;
        }
    }

    /* renamed from: A */
    private static void m14360A(int i, String str, String str2) {
        int length = str2.length();
        int i2 = length / 1100;
        if (i2 > 0) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i4 + 1100;
                m14358C(i, str, str2.substring(i4, i5));
                i3++;
                i4 = i5;
            }
            if (i4 == length) {
                return;
            }
            str2 = str2.substring(i4, length);
        }
        m14358C(i, str, str2);
    }

    /* renamed from: B */
    private static void m14359B(int i, String str, String str2) {
        int length = str2.length();
        C3394d c3394d = f13735d;
        int i2 = 1100;
        int i3 = c3394d.m14309t() ? (length - 113) / 1100 : length / 1100;
        if (i3 > 0) {
            int i4 = 1;
            if (c3394d.m14309t()) {
                m14334u(i, str, str2.substring(0, 1100) + f13734c + "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                while (i4 < i3) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(" ");
                    String str3 = f13734c;
                    sb.append(str3);
                    sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    sb.append(str3);
                    sb.append("│ ");
                    int i5 = i2 + 1100;
                    sb.append(str2.substring(i2, i5));
                    sb.append(str3);
                    sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    m14334u(i, str, sb.toString());
                    i4++;
                    i2 = i5;
                }
                if (i2 == length - 113) {
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" ");
                String str4 = f13734c;
                sb2.append(str4);
                sb2.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                sb2.append(str4);
                sb2.append("│ ");
                sb2.append(str2.substring(i2, length));
                str2 = sb2.toString();
            } else {
                m14334u(i, str, str2.substring(0, 1100));
                while (i4 < i3) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(" ");
                    sb3.append(f13734c);
                    int i6 = i2 + 1100;
                    sb3.append(str2.substring(i2, i6));
                    m14334u(i, str, sb3.toString());
                    i4++;
                    i2 = i6;
                }
                if (i2 == length) {
                    return;
                }
                str2 = " " + f13734c + str2.substring(i2, length);
            }
        }
        m14334u(i, str, str2);
    }

    /* renamed from: C */
    private static void m14358C(int i, String str, String str2) {
        String[] split;
        if (!f13735d.m14309t()) {
            m14334u(i, str, str2);
            return;
        }
        for (String str3 : str2.split(f13734c)) {
            m14334u(i, str, "│ " + str3);
        }
    }

    /* renamed from: D */
    private static String m14357D(int i, Object... objArr) {
        String str;
        if (objArr != null) {
            if (objArr.length == 1) {
                str = m14343l(i, objArr[0]);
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
                    sb.append(m14342m(obj));
                    sb.append(f13734c);
                }
                str = sb.toString();
            }
        } else {
            str = "null";
        }
        return str.length() == 0 ? "log nothing" : str;
    }

    /* renamed from: E */
    private static String m14356E(int i, String str, String[] strArr, String str2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (f13735d.m14309t()) {
            sb.append(" ");
            String str3 = f13734c;
            sb.append(str3);
            sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb.append(str3);
            if (strArr != null) {
                for (String str4 : strArr) {
                    sb.append("│ ");
                    sb.append(str4);
                    sb.append(f13734c);
                }
                sb.append("├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                sb.append(f13734c);
            }
            String[] split = str2.split(f13734c);
            int length = split.length;
            while (i2 < length) {
                String str5 = split[i2];
                sb.append("│ ");
                sb.append(str5);
                sb.append(f13734c);
                i2++;
            }
            sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        } else {
            if (strArr != null) {
                sb.append(" ");
                sb.append(f13734c);
                int length2 = strArr.length;
                while (i2 < length2) {
                    sb.append(strArr[i2]);
                    sb.append(f13734c);
                    i2++;
                }
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    /* renamed from: F */
    private static C3400j m14355F(String str) {
        String str2;
        String str3;
        String name;
        String str4;
        C3394d c3394d = f13735d;
        if (c3394d.f13750h || c3394d.m14308u()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int m14312q = c3394d.m14312q() + 3;
            if (m14312q >= stackTrace.length) {
                String m14339p = m14339p(stackTrace[3]);
                if (!c3394d.f13750h || !C3376c0.m14435A(str)) {
                    str4 = str;
                } else {
                    int indexOf = m14339p.indexOf(46);
                    str4 = indexOf == -1 ? m14339p : m14339p.substring(0, indexOf);
                }
                return new C3400j(str4, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[m14312q];
            String m14339p2 = m14339p(stackTraceElement);
            if (!c3394d.f13750h || !C3376c0.m14435A(str)) {
                str2 = str;
            } else {
                int indexOf2 = m14339p2.indexOf(46);
                str2 = indexOf2 == -1 ? m14339p2 : m14339p2.substring(0, indexOf2);
            }
            if (c3394d.m14308u()) {
                String formatter = new Formatter().format("%s, %s.%s(%s:%d)", Thread.currentThread().getName(), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), m14339p2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str5 = " [" + formatter + "]: ";
                if (c3394d.m14313p() <= 1) {
                    return new C3400j(str2, new String[]{formatter}, str5);
                }
                int min = Math.min(c3394d.m14313p(), stackTrace.length - m14312q);
                String[] strArr = new String[min];
                strArr[0] = formatter;
                String formatter2 = new Formatter().format("%" + (name.length() + 2) + C6475am.f26134aB, "").toString();
                for (int i = 1; i < min; i++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i + m14312q];
                    strArr[i] = new Formatter().format("%s%s.%s(%s:%d)", formatter2, stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), m14339p(stackTraceElement2), Integer.valueOf(stackTraceElement2.getLineNumber())).toString();
                }
                return new C3400j(str2, strArr, str5);
            }
            str3 = str2;
        } else {
            str3 = c3394d.m14316m();
        }
        return new C3400j(str3, null, ": ");
    }

    /* renamed from: h */
    private static boolean m14347h(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!C3376c0.m14424b(file.getParentFile())) {
            return false;
        }
        try {
            m14345j(str, str2);
            boolean createNewFile = file.createNewFile();
            if (createNewFile) {
                m14330y(str, str2);
            }
            return createNewFile;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: i */
    public static void m14346i(Object... objArr) {
        m14335t(3, f13735d.m14316m(), objArr);
    }

    /* renamed from: j */
    private static void m14345j(String str, String str2) {
        C3394d c3394d;
        File[] listFiles;
        if (f13735d.m14314o() > 0 && (listFiles = new File(str).getParentFile().listFiles(new C3392b())) != null && listFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (c3394d.m14314o() * 86400000);
                for (File file : listFiles) {
                    String name = file.getName();
                    name.length();
                    if (simpleDateFormat.parse(m14344k(name)).getTime() <= time) {
                        f13737f.execute(new RunnableC3393c(file));
                    }
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: k */
    private static String m14344k(String str) {
        Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    /* renamed from: l */
    private static String m14343l(int i, Object obj) {
        return obj == null ? "null" : i == 32 ? C3397g.m14296h(obj, 32) : i == 48 ? C3397g.m14296h(obj, 48) : m14342m(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static String m14342m(Object obj) {
        AbstractC3396f abstractC3396f;
        if (obj == null) {
            return "null";
        }
        C0939g<Class, AbstractC3396f> c0939g = f13738g;
        return (c0939g.isEmpty() || (abstractC3396f = c0939g.get(m14341n(obj))) == null) ? C3397g.m14297g(obj) : abstractC3396f.m14304a(obj);
    }

    /* renamed from: n */
    private static Class m14341n(Object obj) {
        Type genericSuperclass;
        int i;
        Class<?> cls = obj.getClass();
        if (cls.isAnonymousClass() || cls.isSynthetic()) {
            Type[] genericInterfaces = cls.getGenericInterfaces();
            if (genericInterfaces.length == 1) {
                genericSuperclass = genericInterfaces[0];
                while (genericSuperclass instanceof ParameterizedType) {
                    genericSuperclass = ((ParameterizedType) genericSuperclass).getRawType();
                }
            } else {
                genericSuperclass = cls.getGenericSuperclass();
                while (genericSuperclass instanceof ParameterizedType) {
                    genericSuperclass = ((ParameterizedType) genericSuperclass).getRawType();
                }
            }
            String obj2 = genericSuperclass.toString();
            try {
                if (!obj2.startsWith("class ")) {
                    if (obj2.startsWith("interface ")) {
                        i = 10;
                    }
                    return Class.forName(obj2);
                }
                i = 6;
                return Class.forName(obj2);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
            obj2 = obj2.substring(i);
        }
        return cls;
    }

    /* renamed from: o */
    private static String m14340o(Date date) {
        String substring = m14338q().format(date).substring(0, 10);
        StringBuilder sb = new StringBuilder();
        C3394d c3394d = f13735d;
        sb.append(c3394d.m14320i());
        sb.append(c3394d.m14317l());
        sb.append("_");
        sb.append(substring);
        sb.append("_");
        sb.append(c3394d.m14315n());
        sb.append(c3394d.m14319j());
        return sb.toString();
    }

    /* renamed from: p */
    private static String m14339p(StackTraceElement stackTraceElement) {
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

    /* renamed from: q */
    private static SimpleDateFormat m14338q() {
        if (f13736e == null) {
            f13736e = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
        }
        return f13736e;
    }

    /* renamed from: r */
    private static void m14337r(String str, String str2) {
        C3394d c3394d = f13735d;
        if (c3394d.f13761s == null) {
            C3376c0.m14426J(str, str2, true);
        } else {
            c3394d.f13761s.m14305a(str, str2);
        }
        if (c3394d.f13763u != null) {
            c3394d.f13763u.m14294a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public static boolean m14336s(String str) {
        return str.matches("^" + f13735d.m14317l() + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
    }

    /* renamed from: t */
    public static void m14335t(int i, String str, Object... objArr) {
        C3394d c3394d = f13735d;
        if (!c3394d.m14307v()) {
            return;
        }
        int i2 = i & 15;
        int i3 = i & 240;
        if (!c3394d.m14311r() && !c3394d.m14310s() && i3 != 16) {
            return;
        }
        if (i2 < c3394d.f13755m && i2 < c3394d.f13756n) {
            return;
        }
        C3400j m14355F = m14355F(str);
        String m14357D = m14357D(i3, objArr);
        if (c3394d.m14311r() && i3 != 16 && i2 >= c3394d.f13755m) {
            m14333v(i2, m14355F.f13765a, m14355F.f13766b, m14357D);
        }
        if ((!c3394d.m14310s() && i3 != 16) || i2 < c3394d.f13756n) {
            return;
        }
        f13737f.execute(new RunnableC3391a(i2, m14355F, m14357D));
    }

    /* renamed from: u */
    private static void m14334u(int i, String str, String str2) {
        Log.println(i, str, str2);
        C3394d c3394d = f13735d;
        if (c3394d.f13762t != null) {
            c3394d.f13762t.m14295a(i, str, str2);
        }
    }

    /* renamed from: v */
    private static void m14333v(int i, String str, String[] strArr, String str2) {
        if (f13735d.m14306w()) {
            m14359B(i, str, m14356E(i, str, strArr, str2));
            return;
        }
        m14331x(i, str, true);
        m14329z(i, str, strArr);
        m14360A(i, str, str2);
        m14331x(i, str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public static void m14332w(int i, String str, String str2) {
        Date date = new Date();
        String format = m14338q().format(date);
        String substring = format.substring(0, 10);
        String m14340o = m14340o(date);
        if (!m14347h(m14340o, substring)) {
            Log.e("LogUtils", "create " + m14340o + " failed!");
            return;
        }
        String substring2 = format.substring(11);
        m14337r(m14340o, substring2 + f13732a[i - 2] + "/" + str + str2 + f13734c);
    }

    /* renamed from: x */
    private static void m14331x(int i, String str, boolean z) {
        if (f13735d.m14309t()) {
            m14334u(i, str, z ? "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────" : "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    /* renamed from: y */
    private static void m14330y(String str, String str2) {
        C3394d c3394d = f13735d;
        c3394d.f13764v.m14399a("Date of Log", str2);
        m14337r(str, c3394d.f13764v.toString());
    }

    /* renamed from: z */
    private static void m14329z(int i, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (f13735d.m14309t()) {
                    str2 = "│ " + str2;
                }
                m14334u(i, str, str2);
            }
            if (!f13735d.m14309t()) {
                return;
            }
            m14334u(i, str, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
        }
    }
}
