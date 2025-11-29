package com.blankj.utilcode.util;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.blankj.utilcode.util.C3449c0;
import com.umeng.analytics.pro.C6817am;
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
import p006b.p020d.C0947g;

/* renamed from: com.blankj.utilcode.util.n */
/* loaded from: classes.dex */
public final class C3463n {

    /* renamed from: e */
    private static SimpleDateFormat f13909e;

    /* renamed from: a */
    private static final char[] f13905a = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* renamed from: b */
    private static final String f13906b = System.getProperty("file.separator");

    /* renamed from: c */
    private static final String f13907c = System.getProperty("line.separator");

    /* renamed from: d */
    private static final C3467d f13908d = new C3467d(null);

    /* renamed from: f */
    private static final ExecutorService f13910f = Executors.newSingleThreadExecutor();

    /* renamed from: g */
    private static final C0947g<Class, AbstractC3469f> f13911g = new C0947g<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.n$a */
    /* loaded from: classes.dex */
    public static class RunnableC3464a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f13912a;

        /* renamed from: b */
        final /* synthetic */ C3473j f13913b;

        /* renamed from: c */
        final /* synthetic */ String f13914c;

        RunnableC3464a(int i, C3473j c3473j, String str) {
            this.f13912a = i;
            this.f13913b = c3473j;
            this.f13914c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f13912a;
            String str = this.f13913b.f13938a;
            C3463n.m15243w(i, str, this.f13913b.f13940c + this.f13914c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.n$b */
    /* loaded from: classes.dex */
    public static class C3465b implements FilenameFilter {
        C3465b() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return C3463n.m15247s(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.n$c */
    /* loaded from: classes.dex */
    public static class RunnableC3466c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ File f13915a;

        RunnableC3466c(File file) {
            this.f13915a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f13915a.delete()) {
                Log.e("LogUtils", "delete " + this.f13915a + " failed!");
            }
        }
    }

    /* renamed from: com.blankj.utilcode.util.n$d */
    /* loaded from: classes.dex */
    public static final class C3467d {

        /* renamed from: a */
        private String f13916a;

        /* renamed from: b */
        private String f13917b;

        /* renamed from: c */
        private String f13918c;

        /* renamed from: d */
        private String f13919d;

        /* renamed from: e */
        private boolean f13920e;

        /* renamed from: f */
        private boolean f13921f;

        /* renamed from: g */
        private String f13922g;

        /* renamed from: h */
        private boolean f13923h;

        /* renamed from: i */
        private boolean f13924i;

        /* renamed from: j */
        private boolean f13925j;

        /* renamed from: k */
        private boolean f13926k;

        /* renamed from: l */
        private boolean f13927l;

        /* renamed from: m */
        private int f13928m;

        /* renamed from: n */
        private int f13929n;

        /* renamed from: o */
        private int f13930o;

        /* renamed from: p */
        private int f13931p;

        /* renamed from: q */
        private int f13932q;

        /* renamed from: r */
        private String f13933r;

        /* renamed from: s */
        private AbstractC3468e f13934s;

        /* renamed from: t */
        private AbstractC3471h f13935t;

        /* renamed from: u */
        private AbstractC3472i f13936u;

        /* renamed from: v */
        private C3449c0.C3450a f13937v;

        private C3467d() {
            StringBuilder sb;
            File filesDir;
            this.f13918c = "util";
            this.f13919d = ".txt";
            this.f13920e = true;
            this.f13921f = true;
            this.f13922g = "";
            this.f13923h = true;
            this.f13924i = true;
            this.f13925j = false;
            this.f13926k = true;
            this.f13927l = true;
            this.f13928m = 2;
            this.f13929n = 2;
            this.f13930o = 1;
            this.f13931p = 0;
            this.f13932q = -1;
            this.f13933r = C3449c0.m15324k();
            this.f13937v = new C3449c0.C3450a("Log");
            if (!C3449c0.m15345A() || C3438a0.m15386a().getExternalFilesDir(null) == null) {
                sb = new StringBuilder();
                filesDir = C3438a0.m15386a().getFilesDir();
            } else {
                sb = new StringBuilder();
                filesDir = C3438a0.m15386a().getExternalFilesDir(null);
            }
            sb.append(filesDir);
            sb.append(C3463n.f13906b);
            sb.append("log");
            sb.append(C3463n.f13906b);
            this.f13916a = sb.toString();
        }

        /* synthetic */ C3467d(RunnableC3464a runnableC3464a) {
            this();
        }

        /* renamed from: h */
        public final char m15232h() {
            return C3463n.f13905a[this.f13928m - 2];
        }

        /* renamed from: i */
        public final String m15231i() {
            String str = this.f13917b;
            return str == null ? this.f13916a : str;
        }

        /* renamed from: j */
        public final String m15230j() {
            return this.f13919d;
        }

        /* renamed from: k */
        public final char m15229k() {
            return C3463n.f13905a[this.f13929n - 2];
        }

        /* renamed from: l */
        public final String m15228l() {
            return this.f13918c;
        }

        /* renamed from: m */
        public final String m15227m() {
            return C3449c0.m15344B(this.f13922g) ? "" : this.f13922g;
        }

        /* renamed from: n */
        public final String m15226n() {
            String str = this.f13933r;
            return str == null ? "" : str.replace(":", "_");
        }

        /* renamed from: o */
        public final int m15225o() {
            return this.f13932q;
        }

        /* renamed from: p */
        public final int m15224p() {
            return this.f13930o;
        }

        /* renamed from: q */
        public final int m15223q() {
            return this.f13931p;
        }

        /* renamed from: r */
        public final boolean m15222r() {
            return this.f13921f;
        }

        /* renamed from: s */
        public final boolean m15221s() {
            return this.f13925j;
        }

        /* renamed from: t */
        public final boolean m15220t() {
            return this.f13926k;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("process: ");
            sb.append(m15226n());
            sb.append(C3463n.f13907c);
            sb.append("logSwitch: ");
            sb.append(m15218v());
            sb.append(C3463n.f13907c);
            sb.append("consoleSwitch: ");
            sb.append(m15222r());
            sb.append(C3463n.f13907c);
            sb.append("tag: ");
            sb.append(m15227m().equals("") ? "null" : m15227m());
            sb.append(C3463n.f13907c);
            sb.append("headSwitch: ");
            sb.append(m15219u());
            sb.append(C3463n.f13907c);
            sb.append("fileSwitch: ");
            sb.append(m15221s());
            sb.append(C3463n.f13907c);
            sb.append("dir: ");
            sb.append(m15231i());
            sb.append(C3463n.f13907c);
            sb.append("filePrefix: ");
            sb.append(m15228l());
            sb.append(C3463n.f13907c);
            sb.append("borderSwitch: ");
            sb.append(m15220t());
            sb.append(C3463n.f13907c);
            sb.append("singleTagSwitch: ");
            sb.append(m15217w());
            sb.append(C3463n.f13907c);
            sb.append("consoleFilter: ");
            sb.append(m15232h());
            sb.append(C3463n.f13907c);
            sb.append("fileFilter: ");
            sb.append(m15229k());
            sb.append(C3463n.f13907c);
            sb.append("stackDeep: ");
            sb.append(m15224p());
            sb.append(C3463n.f13907c);
            sb.append("stackOffset: ");
            sb.append(m15223q());
            sb.append(C3463n.f13907c);
            sb.append("saveDays: ");
            sb.append(m15225o());
            sb.append(C3463n.f13907c);
            sb.append("formatter: ");
            sb.append(C3463n.f13911g);
            sb.append(C3463n.f13907c);
            sb.append("fileWriter: ");
            sb.append(this.f13934s);
            sb.append(C3463n.f13907c);
            sb.append("onConsoleOutputListener: ");
            sb.append(this.f13935t);
            sb.append(C3463n.f13907c);
            sb.append("onFileOutputListener: ");
            sb.append(this.f13936u);
            sb.append(C3463n.f13907c);
            sb.append("fileExtraHeader: ");
            sb.append(this.f13937v.m15306c());
            return sb.toString();
        }

        /* renamed from: u */
        public final boolean m15219u() {
            return this.f13924i;
        }

        /* renamed from: v */
        public final boolean m15218v() {
            return this.f13920e;
        }

        /* renamed from: w */
        public final boolean m15217w() {
            return this.f13927l;
        }
    }

    /* renamed from: com.blankj.utilcode.util.n$e */
    /* loaded from: classes.dex */
    public interface AbstractC3468e {
        /* renamed from: a */
        void m15216a(String str, String str2);
    }

    /* renamed from: com.blankj.utilcode.util.n$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3469f<T> {
        /* renamed from: a */
        public abstract String m15215a(T t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.n$g */
    /* loaded from: classes.dex */
    public static final class C3470g {
        /* renamed from: a */
        private static String m15214a(Object obj) {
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
        private static String m15213b(Bundle bundle) {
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
                sb.append(obj instanceof Bundle ? obj == bundle ? "(this Bundle)" : m15213b((Bundle) obj) : C3463n.m15253m(obj));
                if (!it.hasNext()) {
                    sb.append(" }");
                    return sb.toString();
                }
                sb.append(',');
                sb.append(' ');
            }
        }

        /* renamed from: c */
        private static void m15212c(ClipData clipData, StringBuilder sb) {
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
            sb.append(m15210e(intent));
            sb.append("}");
        }

        /* renamed from: d */
        private static String m15211d(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
                newTransformer.setOutputProperty("indent", "yes");
                newTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
                newTransformer.transform(streamSource, streamResult);
                String obj = streamResult.getWriter().toString();
                return obj.replaceFirst(">", ">" + C3463n.f13907c);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        /* renamed from: e */
        private static String m15210e(Intent intent) {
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
                m15212c(clipData, sb);
                z = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("extras={");
                sb.append(m15213b(extras));
                sb.append('}');
            } else {
                z3 = z;
            }
            if (i >= 15 && (selector = intent.getSelector()) != null) {
                if (!z3) {
                    sb.append(' ');
                }
                sb.append("sel={");
                sb.append(selector == intent ? "(this Intent)" : m15210e(selector));
                sb.append("}");
            }
            sb.append(" }");
            return sb.toString();
        }

        /* renamed from: f */
        private static String m15209f(Object obj) {
            if (obj instanceof CharSequence) {
                return C3449c0.m15328g(obj.toString());
            }
            try {
                return C3449c0.m15321n().m17041r(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }

        /* renamed from: g */
        static String m15208g(Object obj) {
            return m15207h(obj, -1);
        }

        /* renamed from: h */
        static String m15207h(Object obj, int i) {
            if (obj.getClass().isArray()) {
                return m15214a(obj);
            }
            if (obj instanceof Throwable) {
                return C3449c0.m15322m((Throwable) obj);
            }
            if (obj instanceof Bundle) {
                return m15213b((Bundle) obj);
            }
            if (obj instanceof Intent) {
                return m15210e((Intent) obj);
            }
            if (i == 32) {
                return m15209f(obj);
            }
            String obj2 = obj.toString();
            return i == 48 ? m15211d(obj2) : obj2;
        }
    }

    /* renamed from: com.blankj.utilcode.util.n$h */
    /* loaded from: classes.dex */
    public interface AbstractC3471h {
        /* renamed from: a */
        void m15206a(int i, String str, String str2);
    }

    /* renamed from: com.blankj.utilcode.util.n$i */
    /* loaded from: classes.dex */
    public interface AbstractC3472i {
        /* renamed from: a */
        void m15205a(String str, String str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.n$j */
    /* loaded from: classes.dex */
    public static final class C3473j {

        /* renamed from: a */
        String f13938a;

        /* renamed from: b */
        String[] f13939b;

        /* renamed from: c */
        String f13940c;

        C3473j(String str, String[] strArr, String str2) {
            this.f13938a = str;
            this.f13939b = strArr;
            this.f13940c = str2;
        }
    }

    /* renamed from: A */
    private static void m15271A(int i, String str, String str2) {
        int length = str2.length();
        int i2 = length / 1100;
        if (i2 > 0) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i4 + 1100;
                m15269C(i, str, str2.substring(i4, i5));
                i3++;
                i4 = i5;
            }
            if (i4 == length) {
                return;
            }
            str2 = str2.substring(i4, length);
        }
        m15269C(i, str, str2);
    }

    /* renamed from: B */
    private static void m15270B(int i, String str, String str2) {
        int length = str2.length();
        C3467d c3467d = f13908d;
        int i2 = 1100;
        int i3 = c3467d.m15220t() ? (length - 113) / 1100 : length / 1100;
        if (i3 > 0) {
            int i4 = 1;
            if (c3467d.m15220t()) {
                m15245u(i, str, str2.substring(0, 1100) + f13907c + "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                while (i4 < i3) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(" ");
                    String str3 = f13907c;
                    sb.append(str3);
                    sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    sb.append(str3);
                    sb.append("│ ");
                    int i5 = i2 + 1100;
                    sb.append(str2.substring(i2, i5));
                    sb.append(str3);
                    sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    m15245u(i, str, sb.toString());
                    i4++;
                    i2 = i5;
                }
                if (i2 == length - 113) {
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" ");
                String str4 = f13907c;
                sb2.append(str4);
                sb2.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                sb2.append(str4);
                sb2.append("│ ");
                sb2.append(str2.substring(i2, length));
                str2 = sb2.toString();
            } else {
                m15245u(i, str, str2.substring(0, 1100));
                while (i4 < i3) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(" ");
                    sb3.append(f13907c);
                    int i6 = i2 + 1100;
                    sb3.append(str2.substring(i2, i6));
                    m15245u(i, str, sb3.toString());
                    i4++;
                    i2 = i6;
                }
                if (i2 == length) {
                    return;
                }
                str2 = " " + f13907c + str2.substring(i2, length);
            }
        }
        m15245u(i, str, str2);
    }

    /* renamed from: C */
    private static void m15269C(int i, String str, String str2) {
        String[] split;
        if (!f13908d.m15220t()) {
            m15245u(i, str, str2);
            return;
        }
        for (String str3 : str2.split(f13907c)) {
            m15245u(i, str, "│ " + str3);
        }
    }

    /* renamed from: D */
    private static String m15268D(int i, Object... objArr) {
        String str;
        if (objArr != null) {
            if (objArr.length == 1) {
                str = m15254l(i, objArr[0]);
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
                    sb.append(m15253m(obj));
                    sb.append(f13907c);
                }
                str = sb.toString();
            }
        } else {
            str = "null";
        }
        return str.length() == 0 ? "log nothing" : str;
    }

    /* renamed from: E */
    private static String m15267E(int i, String str, String[] strArr, String str2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (f13908d.m15220t()) {
            sb.append(" ");
            String str3 = f13907c;
            sb.append(str3);
            sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb.append(str3);
            if (strArr != null) {
                for (String str4 : strArr) {
                    sb.append("│ ");
                    sb.append(str4);
                    sb.append(f13907c);
                }
                sb.append("├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                sb.append(f13907c);
            }
            String[] split = str2.split(f13907c);
            int length = split.length;
            while (i2 < length) {
                String str5 = split[i2];
                sb.append("│ ");
                sb.append(str5);
                sb.append(f13907c);
                i2++;
            }
            sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        } else {
            if (strArr != null) {
                sb.append(" ");
                sb.append(f13907c);
                int length2 = strArr.length;
                while (i2 < length2) {
                    sb.append(strArr[i2]);
                    sb.append(f13907c);
                    i2++;
                }
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    /* renamed from: F */
    private static C3473j m15266F(String str) {
        String str2;
        String str3;
        String name;
        String str4;
        C3467d c3467d = f13908d;
        if (c3467d.f13923h || c3467d.m15219u()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int m15223q = c3467d.m15223q() + 3;
            if (m15223q >= stackTrace.length) {
                String m15250p = m15250p(stackTrace[3]);
                if (!c3467d.f13923h || !C3449c0.m15344B(str)) {
                    str4 = str;
                } else {
                    int indexOf = m15250p.indexOf(46);
                    str4 = indexOf == -1 ? m15250p : m15250p.substring(0, indexOf);
                }
                return new C3473j(str4, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[m15223q];
            String m15250p2 = m15250p(stackTraceElement);
            if (!c3467d.f13923h || !C3449c0.m15344B(str)) {
                str2 = str;
            } else {
                int indexOf2 = m15250p2.indexOf(46);
                str2 = indexOf2 == -1 ? m15250p2 : m15250p2.substring(0, indexOf2);
            }
            if (c3467d.m15219u()) {
                String formatter = new Formatter().format("%s, %s.%s(%s:%d)", Thread.currentThread().getName(), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), m15250p2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str5 = " [" + formatter + "]: ";
                if (c3467d.m15224p() <= 1) {
                    return new C3473j(str2, new String[]{formatter}, str5);
                }
                int min = Math.min(c3467d.m15224p(), stackTrace.length - m15223q);
                String[] strArr = new String[min];
                strArr[0] = formatter;
                String formatter2 = new Formatter().format("%" + (name.length() + 2) + C6817am.f26892aB, "").toString();
                for (int i = 1; i < min; i++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i + m15223q];
                    strArr[i] = new Formatter().format("%s%s.%s(%s:%d)", formatter2, stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), m15250p(stackTraceElement2), Integer.valueOf(stackTraceElement2.getLineNumber())).toString();
                }
                return new C3473j(str2, strArr, str5);
            }
            str3 = str2;
        } else {
            str3 = c3467d.m15227m();
        }
        return new C3473j(str3, null, ": ");
    }

    /* renamed from: h */
    private static boolean m15258h(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!C3449c0.m15333b(file.getParentFile())) {
            return false;
        }
        try {
            m15256j(str, str2);
            boolean createNewFile = file.createNewFile();
            if (createNewFile) {
                m15241y(str, str2);
            }
            return createNewFile;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: i */
    public static void m15257i(Object... objArr) {
        m15246t(3, f13908d.m15227m(), objArr);
    }

    /* renamed from: j */
    private static void m15256j(String str, String str2) {
        C3467d c3467d;
        File[] listFiles;
        if (f13908d.m15225o() > 0 && (listFiles = new File(str).getParentFile().listFiles(new C3465b())) != null && listFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (c3467d.m15225o() * 86400000);
                for (File file : listFiles) {
                    String name = file.getName();
                    name.length();
                    if (simpleDateFormat.parse(m15255k(name)).getTime() <= time) {
                        f13910f.execute(new RunnableC3466c(file));
                    }
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: k */
    private static String m15255k(String str) {
        Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    /* renamed from: l */
    private static String m15254l(int i, Object obj) {
        return obj == null ? "null" : i == 32 ? C3470g.m15207h(obj, 32) : i == 48 ? C3470g.m15207h(obj, 48) : m15253m(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static String m15253m(Object obj) {
        AbstractC3469f abstractC3469f;
        if (obj == null) {
            return "null";
        }
        C0947g<Class, AbstractC3469f> c0947g = f13911g;
        return (c0947g.isEmpty() || (abstractC3469f = c0947g.get(m15252n(obj))) == null) ? C3470g.m15208g(obj) : abstractC3469f.m15215a(obj);
    }

    /* renamed from: n */
    private static Class m15252n(Object obj) {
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
    private static String m15251o(Date date) {
        String substring = m15249q().format(date).substring(0, 10);
        StringBuilder sb = new StringBuilder();
        C3467d c3467d = f13908d;
        sb.append(c3467d.m15231i());
        sb.append(c3467d.m15228l());
        sb.append("_");
        sb.append(substring);
        sb.append("_");
        sb.append(c3467d.m15226n());
        sb.append(c3467d.m15230j());
        return sb.toString();
    }

    /* renamed from: p */
    private static String m15250p(StackTraceElement stackTraceElement) {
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
    private static SimpleDateFormat m15249q() {
        if (f13909e == null) {
            f13909e = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
        }
        return f13909e;
    }

    /* renamed from: r */
    private static void m15248r(String str, String str2) {
        C3467d c3467d = f13908d;
        if (c3467d.f13934s == null) {
            C3449c0.m15335K(str, str2, true);
        } else {
            c3467d.f13934s.m15216a(str, str2);
        }
        if (c3467d.f13936u != null) {
            c3467d.f13936u.m15205a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public static boolean m15247s(String str) {
        return str.matches("^" + f13908d.m15228l() + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
    }

    /* renamed from: t */
    public static void m15246t(int i, String str, Object... objArr) {
        C3467d c3467d = f13908d;
        if (!c3467d.m15218v()) {
            return;
        }
        int i2 = i & 15;
        int i3 = i & 240;
        if (!c3467d.m15222r() && !c3467d.m15221s() && i3 != 16) {
            return;
        }
        if (i2 < c3467d.f13928m && i2 < c3467d.f13929n) {
            return;
        }
        C3473j m15266F = m15266F(str);
        String m15268D = m15268D(i3, objArr);
        if (c3467d.m15222r() && i3 != 16 && i2 >= c3467d.f13928m) {
            m15244v(i2, m15266F.f13938a, m15266F.f13939b, m15268D);
        }
        if ((!c3467d.m15221s() && i3 != 16) || i2 < c3467d.f13929n) {
            return;
        }
        f13910f.execute(new RunnableC3464a(i2, m15266F, m15268D));
    }

    /* renamed from: u */
    private static void m15245u(int i, String str, String str2) {
        Log.println(i, str, str2);
        C3467d c3467d = f13908d;
        if (c3467d.f13935t != null) {
            c3467d.f13935t.m15206a(i, str, str2);
        }
    }

    /* renamed from: v */
    private static void m15244v(int i, String str, String[] strArr, String str2) {
        if (f13908d.m15217w()) {
            m15270B(i, str, m15267E(i, str, strArr, str2));
            return;
        }
        m15242x(i, str, true);
        m15240z(i, str, strArr);
        m15271A(i, str, str2);
        m15242x(i, str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public static void m15243w(int i, String str, String str2) {
        Date date = new Date();
        String format = m15249q().format(date);
        String substring = format.substring(0, 10);
        String m15251o = m15251o(date);
        if (!m15258h(m15251o, substring)) {
            Log.e("LogUtils", "create " + m15251o + " failed!");
            return;
        }
        String substring2 = format.substring(11);
        m15248r(m15251o, substring2 + f13905a[i - 2] + "/" + str + str2 + f13907c);
    }

    /* renamed from: x */
    private static void m15242x(int i, String str, boolean z) {
        if (f13908d.m15220t()) {
            m15245u(i, str, z ? "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────" : "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    /* renamed from: y */
    private static void m15241y(String str, String str2) {
        C3467d c3467d = f13908d;
        c3467d.f13937v.m15308a("Date of Log", str2);
        m15248r(str, c3467d.f13937v.toString());
    }

    /* renamed from: z */
    private static void m15240z(int i, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (f13908d.m15220t()) {
                    str2 = "│ " + str2;
                }
                m15245u(i, str, str2);
            }
            if (!f13908d.m15220t()) {
                return;
            }
            m15245u(i, str, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
        }
    }
}
