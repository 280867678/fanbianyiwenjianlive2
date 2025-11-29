package com.blankj.utilcode.util;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.blankj.utilcode.util.C3358c0;
import com.umeng.analytics.pro.C6448am;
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
import p006b.p020d.C0921g;

/* renamed from: com.blankj.utilcode.util.n */
/* loaded from: classes.dex */
public final class C3372n {

    /* renamed from: e */
    private static SimpleDateFormat f13730e;

    /* renamed from: a */
    private static final char[] f13726a = {'V', 'D', 'I', 'W', 'E', 'A'};

    /* renamed from: b */
    private static final String f13727b = System.getProperty("file.separator");

    /* renamed from: c */
    private static final String f13728c = System.getProperty("line.separator");

    /* renamed from: d */
    private static final C3376d f13729d = new C3376d(null);

    /* renamed from: f */
    private static final ExecutorService f13731f = Executors.newSingleThreadExecutor();

    /* renamed from: g */
    private static final C0921g<Class, AbstractC3378f> f13732g = new C0921g<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.n$a */
    /* loaded from: classes.dex */
    public static class RunnableC3373a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ int f13733a;

        /* renamed from: b */
        final /* synthetic */ C3382j f13734b;

        /* renamed from: c */
        final /* synthetic */ String f13735c;

        RunnableC3373a(int i, C3382j c3382j, String str) {
            this.f13733a = i;
            this.f13734b = c3382j;
            this.f13735c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f13733a;
            String str = this.f13734b.f13759a;
            C3372n.m15492w(i, str, this.f13734b.f13761c + this.f13735c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.n$b */
    /* loaded from: classes.dex */
    public static class C3374b implements FilenameFilter {
        C3374b() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return C3372n.m15488s(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.blankj.utilcode.util.n$c */
    /* loaded from: classes.dex */
    public static class RunnableC3375c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ File f13736a;

        RunnableC3375c(File file) {
            this.f13736a = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f13736a.delete()) {
                Log.e("LogUtils", "delete " + this.f13736a + " failed!");
            }
        }
    }

    /* renamed from: com.blankj.utilcode.util.n$d */
    /* loaded from: classes.dex */
    public static final class C3376d {

        /* renamed from: a */
        private String f13737a;

        /* renamed from: b */
        private String f13738b;

        /* renamed from: c */
        private String f13739c;

        /* renamed from: d */
        private String f13740d;

        /* renamed from: e */
        private boolean f13741e;

        /* renamed from: f */
        private boolean f13742f;

        /* renamed from: g */
        private String f13743g;

        /* renamed from: h */
        private boolean f13744h;

        /* renamed from: i */
        private boolean f13745i;

        /* renamed from: j */
        private boolean f13746j;

        /* renamed from: k */
        private boolean f13747k;

        /* renamed from: l */
        private boolean f13748l;

        /* renamed from: m */
        private int f13749m;

        /* renamed from: n */
        private int f13750n;

        /* renamed from: o */
        private int f13751o;

        /* renamed from: p */
        private int f13752p;

        /* renamed from: q */
        private int f13753q;

        /* renamed from: r */
        private String f13754r;

        /* renamed from: s */
        private AbstractC3377e f13755s;

        /* renamed from: t */
        private AbstractC3380h f13756t;

        /* renamed from: u */
        private AbstractC3381i f13757u;

        /* renamed from: v */
        private C3358c0.C3359a f13758v;

        private C3376d() {
            StringBuilder sb;
            File filesDir;
            this.f13739c = "util";
            this.f13740d = ".txt";
            this.f13741e = true;
            this.f13742f = true;
            this.f13743g = "";
            this.f13744h = true;
            this.f13745i = true;
            this.f13746j = false;
            this.f13747k = true;
            this.f13748l = true;
            this.f13749m = 2;
            this.f13750n = 2;
            this.f13751o = 1;
            this.f13752p = 0;
            this.f13753q = -1;
            this.f13754r = C3358c0.m15409k();
            this.f13758v = new C3358c0.C3359a("Log");
            if (!C3358c0.m15424z() || C3347a0.m15347a().getExternalFilesDir(null) == null) {
                sb = new StringBuilder();
                filesDir = C3347a0.m15347a().getFilesDir();
            } else {
                sb = new StringBuilder();
                filesDir = C3347a0.m15347a().getExternalFilesDir(null);
            }
            sb.append(filesDir);
            sb.append(C3372n.f13727b);
            sb.append("log");
            sb.append(C3372n.f13727b);
            this.f13737a = sb.toString();
        }

        /* synthetic */ C3376d(RunnableC3373a runnableC3373a) {
            this();
        }

        /* renamed from: h */
        public final char mo12658h() {
            return C3372n.f13726a[this.f13749m - 2];
        }

        /* renamed from: i */
        public final String mo12659i() {
            String str = this.f13738b;
            return str == null ? this.f13737a : str;
        }

        /* renamed from: j */
        public final String mo12660j() {
            return this.f13740d;
        }

        /* renamed from: k */
        public final char mo12661k() {
            return C3372n.f13726a[this.f13750n - 2];
        }

        /* renamed from: l */
        public final String mo12662l() {
            return this.f13739c;
        }

        /* renamed from: m */
        public final String mo12663m() {
            return C3358c0.m15389A(this.f13743g) ? "" : this.f13743g;
        }

        /* renamed from: n */
        public final String mo12664n() {
            String str = this.f13754r;
            return str == null ? "" : str.replace(":", "_");
        }

        /* renamed from: o */
        public final int mo12665o() {
            return this.f13753q;
        }

        /* renamed from: p */
        public final int mo12666p() {
            return this.f13751o;
        }

        /* renamed from: q */
        public final int mo12667q() {
            return this.f13752p;
        }

        /* renamed from: r */
        public final boolean mo12668r() {
            return this.f13742f;
        }

        /* renamed from: s */
        public final boolean mo12669s() {
            return this.f13746j;
        }

        /* renamed from: t */
        public final boolean mo12670t() {
            return this.f13747k;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("process: ");
            sb.append(mo12664n());
            sb.append(C3372n.f13728c);
            sb.append("logSwitch: ");
            sb.append(mo12673v());
            sb.append(C3372n.f13728c);
            sb.append("consoleSwitch: ");
            sb.append(mo12668r());
            sb.append(C3372n.f13728c);
            sb.append("tag: ");
            sb.append(mo12663m().equals("") ? "null" : mo12663m());
            sb.append(C3372n.f13728c);
            sb.append("headSwitch: ");
            sb.append(mo12672u());
            sb.append(C3372n.f13728c);
            sb.append("fileSwitch: ");
            sb.append(mo12669s());
            sb.append(C3372n.f13728c);
            sb.append("dir: ");
            sb.append(mo12659i());
            sb.append(C3372n.f13728c);
            sb.append("filePrefix: ");
            sb.append(mo12662l());
            sb.append(C3372n.f13728c);
            sb.append("borderSwitch: ");
            sb.append(mo12670t());
            sb.append(C3372n.f13728c);
            sb.append("singleTagSwitch: ");
            sb.append(mo12674w());
            sb.append(C3372n.f13728c);
            sb.append("consoleFilter: ");
            sb.append(mo12658h());
            sb.append(C3372n.f13728c);
            sb.append("fileFilter: ");
            sb.append(mo12661k());
            sb.append(C3372n.f13728c);
            sb.append("stackDeep: ");
            sb.append(mo12666p());
            sb.append(C3372n.f13728c);
            sb.append("stackOffset: ");
            sb.append(mo12667q());
            sb.append(C3372n.f13728c);
            sb.append("saveDays: ");
            sb.append(mo12665o());
            sb.append(C3372n.f13728c);
            sb.append("formatter: ");
            sb.append(C3372n.f13732g);
            sb.append(C3372n.f13728c);
            sb.append("fileWriter: ");
            sb.append(this.f13755s);
            sb.append(C3372n.f13728c);
            sb.append("onConsoleOutputListener: ");
            sb.append(this.f13756t);
            sb.append(C3372n.f13728c);
            sb.append("onFileOutputListener: ");
            sb.append(this.f13757u);
            sb.append(C3372n.f13728c);
            sb.append("fileExtraHeader: ");
            sb.append(this.f13758v.mo12652c());
            return sb.toString();
        }

        /* renamed from: u */
        public final boolean mo12672u() {
            return this.f13745i;
        }

        /* renamed from: v */
        public final boolean mo12673v() {
            return this.f13741e;
        }

        /* renamed from: w */
        public final boolean mo12674w() {
            return this.f13748l;
        }
    }

    /* renamed from: com.blankj.utilcode.util.n$e */
    /* loaded from: classes.dex */
    public interface AbstractC3377e {
        /* renamed from: a */
        void mo12675a(String str, String str2);
    }

    /* renamed from: com.blankj.utilcode.util.n$f */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3378f<T> {
        /* renamed from: a */
        public abstract String mo12676a(T t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.n$g */
    /* loaded from: classes.dex */
    public static final class C3379g {
        /* renamed from: a */
        private static String m15521a(Object obj) {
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
        private static String m15522b(Bundle bundle) {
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
                sb.append(obj instanceof Bundle ? obj == bundle ? "(this Bundle)" : m15522b((Bundle) obj) : C3372n.m15482m(obj));
                if (!it.hasNext()) {
                    sb.append(" }");
                    return sb.toString();
                }
                sb.append(',');
                sb.append(' ');
            }
        }

        /* renamed from: c */
        private static void m15523c(ClipData clipData, StringBuilder sb) {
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
            sb.append(m15525e(intent));
            sb.append("}");
        }

        /* renamed from: d */
        private static String m15524d(String str) {
            try {
                StreamSource streamSource = new StreamSource(new StringReader(str));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
                newTransformer.setOutputProperty("indent", "yes");
                newTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
                newTransformer.transform(streamSource, streamResult);
                String obj = streamResult.getWriter().toString();
                return obj.replaceFirst(">", ">" + C3372n.f13728c);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        /* renamed from: e */
        private static String m15525e(Intent intent) {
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
                m15523c(clipData, sb);
                z = false;
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                if (!z) {
                    sb.append(' ');
                }
                sb.append("extras={");
                sb.append(m15522b(extras));
                sb.append('}');
            } else {
                z3 = z;
            }
            if (i >= 15 && (selector = intent.getSelector()) != null) {
                if (!z3) {
                    sb.append(' ');
                }
                sb.append("sel={");
                sb.append(selector == intent ? "(this Intent)" : m15525e(selector));
                sb.append("}");
            }
            sb.append(" }");
            return sb.toString();
        }

        /* renamed from: f */
        private static String m15526f(Object obj) {
            if (obj instanceof CharSequence) {
                return C3358c0.m15405g(obj.toString());
            }
            try {
                return C3358c0.m15412n().mo9876r(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }

        /* renamed from: g */
        static String m15527g(Object obj) {
            return m15528h(obj, -1);
        }

        /* renamed from: h */
        static String m15528h(Object obj, int i) {
            if (obj.getClass().isArray()) {
                return m15521a(obj);
            }
            if (obj instanceof Throwable) {
                return C3358c0.m15411m((Throwable) obj);
            }
            if (obj instanceof Bundle) {
                return m15522b((Bundle) obj);
            }
            if (obj instanceof Intent) {
                return m15525e((Intent) obj);
            }
            if (i == 32) {
                return m15526f(obj);
            }
            String obj2 = obj.toString();
            return i == 48 ? m15524d(obj2) : obj2;
        }
    }

    /* renamed from: com.blankj.utilcode.util.n$h */
    /* loaded from: classes.dex */
    public interface AbstractC3380h {
        /* renamed from: a */
        void mo12677a(int i, String str, String str2);
    }

    /* renamed from: com.blankj.utilcode.util.n$i */
    /* loaded from: classes.dex */
    public interface AbstractC3381i {
        /* renamed from: a */
        void mo12678a(String str, String str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.blankj.utilcode.util.n$j */
    /* loaded from: classes.dex */
    public static final class C3382j {

        /* renamed from: a */
        String f13759a;

        /* renamed from: b */
        String[] f13760b;

        /* renamed from: c */
        String f13761c;

        C3382j(String str, String[] strArr, String str2) {
            this.f13759a = str;
            this.f13760b = strArr;
            this.f13761c = str2;
        }
    }

    /* renamed from: A */
    private static void m15464A(int i, String str, String str2) {
        int length = str2.length();
        int i2 = length / 1100;
        if (i2 > 0) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i2) {
                int i5 = i4 + 1100;
                m15466C(i, str, str2.substring(i4, i5));
                i3++;
                i4 = i5;
            }
            if (i4 == length) {
                return;
            }
            str2 = str2.substring(i4, length);
        }
        m15466C(i, str, str2);
    }

    /* renamed from: B */
    private static void m15465B(int i, String str, String str2) {
        int length = str2.length();
        C3376d c3376d = f13729d;
        int i2 = 1100;
        int i3 = c3376d.mo12670t() ? (length - 113) / 1100 : length / 1100;
        if (i3 > 0) {
            int i4 = 1;
            if (c3376d.mo12670t()) {
                m15490u(i, str, str2.substring(0, 1100) + f13728c + "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                while (i4 < i3) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(" ");
                    String str3 = f13728c;
                    sb.append(str3);
                    sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    sb.append(str3);
                    sb.append("│ ");
                    int i5 = i2 + 1100;
                    sb.append(str2.substring(i2, i5));
                    sb.append(str3);
                    sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                    m15490u(i, str, sb.toString());
                    i4++;
                    i2 = i5;
                }
                if (i2 == length - 113) {
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(" ");
                String str4 = f13728c;
                sb2.append(str4);
                sb2.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
                sb2.append(str4);
                sb2.append("│ ");
                sb2.append(str2.substring(i2, length));
                str2 = sb2.toString();
            } else {
                m15490u(i, str, str2.substring(0, 1100));
                while (i4 < i3) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(" ");
                    sb3.append(f13728c);
                    int i6 = i2 + 1100;
                    sb3.append(str2.substring(i2, i6));
                    m15490u(i, str, sb3.toString());
                    i4++;
                    i2 = i6;
                }
                if (i2 == length) {
                    return;
                }
                str2 = " " + f13728c + str2.substring(i2, length);
            }
        }
        m15490u(i, str, str2);
    }

    /* renamed from: C */
    private static void m15466C(int i, String str, String str2) {
        String[] split;
        if (!f13729d.mo12670t()) {
            m15490u(i, str, str2);
            return;
        }
        for (String str3 : str2.split(f13728c)) {
            m15490u(i, str, "│ " + str3);
        }
    }

    /* renamed from: D */
    private static String m15467D(int i, Object... objArr) {
        String str;
        if (objArr != null) {
            if (objArr.length == 1) {
                str = m15481l(i, objArr[0]);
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
                    sb.append(m15482m(obj));
                    sb.append(f13728c);
                }
                str = sb.toString();
            }
        } else {
            str = "null";
        }
        return str.length() == 0 ? "log nothing" : str;
    }

    /* renamed from: E */
    private static String m15468E(int i, String str, String[] strArr, String str2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        if (f13729d.mo12670t()) {
            sb.append(" ");
            String str3 = f13728c;
            sb.append(str3);
            sb.append("┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
            sb.append(str3);
            if (strArr != null) {
                for (String str4 : strArr) {
                    sb.append("│ ");
                    sb.append(str4);
                    sb.append(f13728c);
                }
                sb.append("├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
                sb.append(f13728c);
            }
            String[] split = str2.split(f13728c);
            int length = split.length;
            while (i2 < length) {
                String str5 = split[i2];
                sb.append("│ ");
                sb.append(str5);
                sb.append(f13728c);
                i2++;
            }
            sb.append("└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        } else {
            if (strArr != null) {
                sb.append(" ");
                sb.append(f13728c);
                int length2 = strArr.length;
                while (i2 < length2) {
                    sb.append(strArr[i2]);
                    sb.append(f13728c);
                    i2++;
                }
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    /* renamed from: F */
    private static C3382j m15469F(String str) {
        String str2;
        String str3;
        String name;
        String str4;
        C3376d c3376d = f13729d;
        if (c3376d.f13744h || c3376d.mo12672u()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            int mo12667q = c3376d.mo12667q() + 3;
            if (mo12667q >= stackTrace.length) {
                String m15485p = m15485p(stackTrace[3]);
                if (!c3376d.f13744h || !C3358c0.m15389A(str)) {
                    str4 = str;
                } else {
                    int indexOf = m15485p.indexOf(46);
                    str4 = indexOf == -1 ? m15485p : m15485p.substring(0, indexOf);
                }
                return new C3382j(str4, null, ": ");
            }
            StackTraceElement stackTraceElement = stackTrace[mo12667q];
            String m15485p2 = m15485p(stackTraceElement);
            if (!c3376d.f13744h || !C3358c0.m15389A(str)) {
                str2 = str;
            } else {
                int indexOf2 = m15485p2.indexOf(46);
                str2 = indexOf2 == -1 ? m15485p2 : m15485p2.substring(0, indexOf2);
            }
            if (c3376d.mo12672u()) {
                String formatter = new Formatter().format("%s, %s.%s(%s:%d)", Thread.currentThread().getName(), stackTraceElement.getClassName(), stackTraceElement.getMethodName(), m15485p2, Integer.valueOf(stackTraceElement.getLineNumber())).toString();
                String str5 = " [" + formatter + "]: ";
                if (c3376d.mo12666p() <= 1) {
                    return new C3382j(str2, new String[]{formatter}, str5);
                }
                int min = Math.min(c3376d.mo12666p(), stackTrace.length - mo12667q);
                String[] strArr = new String[min];
                strArr[0] = formatter;
                String formatter2 = new Formatter().format("%" + (name.length() + 2) + C6448am.f23973aB, "").toString();
                for (int i = 1; i < min; i++) {
                    StackTraceElement stackTraceElement2 = stackTrace[i + mo12667q];
                    strArr[i] = new Formatter().format("%s%s.%s(%s:%d)", formatter2, stackTraceElement2.getClassName(), stackTraceElement2.getMethodName(), m15485p(stackTraceElement2), Integer.valueOf(stackTraceElement2.getLineNumber())).toString();
                }
                return new C3382j(str2, strArr, str5);
            }
            str3 = str2;
        } else {
            str3 = c3376d.mo12663m();
        }
        return new C3382j(str3, null, ": ");
    }

    /* renamed from: h */
    private static boolean m15477h(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            return file.isFile();
        }
        if (!C3358c0.m15400b(file.getParentFile())) {
            return false;
        }
        try {
            m15479j(str, str2);
            boolean createNewFile = file.createNewFile();
            if (createNewFile) {
                m15494y(str, str2);
            }
            return createNewFile;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: i */
    public static void m15478i(Object... objArr) {
        m15489t(3, f13729d.mo12663m(), objArr);
    }

    /* renamed from: j */
    private static void m15479j(String str, String str2) {
        C3376d c3376d;
        File[] listFiles;
        if (f13729d.mo12665o() > 0 && (listFiles = new File(str).getParentFile().listFiles(new C3374b())) != null && listFiles.length > 0) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy_MM_dd", Locale.getDefault());
            try {
                long time = simpleDateFormat.parse(str2).getTime() - (c3376d.mo12665o() * 86400000);
                for (File file : listFiles) {
                    String name = file.getName();
                    name.length();
                    if (simpleDateFormat.parse(m15480k(name)).getTime() <= time) {
                        f13731f.execute(new RunnableC3375c(file));
                    }
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: k */
    private static String m15480k(String str) {
        Matcher matcher = Pattern.compile("[0-9]{4}_[0-9]{2}_[0-9]{2}").matcher(str);
        return matcher.find() ? matcher.group() : "";
    }

    /* renamed from: l */
    private static String m15481l(int i, Object obj) {
        return obj == null ? "null" : i == 32 ? C3379g.m15528h(obj, 32) : i == 48 ? C3379g.m15528h(obj, 48) : m15482m(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public static String m15482m(Object obj) {
        AbstractC3378f abstractC3378f;
        if (obj == null) {
            return "null";
        }
        C0921g<Class, AbstractC3378f> c0921g = f13732g;
        return (c0921g.isEmpty() || (abstractC3378f = c0921g.get(m15483n(obj))) == null) ? C3379g.m15527g(obj) : abstractC3378f.mo12676a(obj);
    }

    /* renamed from: n */
    private static Class m15483n(Object obj) {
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
    private static String m15484o(Date date) {
        String substring = m15486q().format(date).substring(0, 10);
        StringBuilder sb = new StringBuilder();
        C3376d c3376d = f13729d;
        sb.append(c3376d.mo12659i());
        sb.append(c3376d.mo12662l());
        sb.append("_");
        sb.append(substring);
        sb.append("_");
        sb.append(c3376d.mo12664n());
        sb.append(c3376d.mo12660j());
        return sb.toString();
    }

    /* renamed from: p */
    private static String m15485p(StackTraceElement stackTraceElement) {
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
    private static SimpleDateFormat m15486q() {
        if (f13730e == null) {
            f13730e = new SimpleDateFormat("yyyy_MM_dd HH:mm:ss.SSS ", Locale.getDefault());
        }
        return f13730e;
    }

    /* renamed from: r */
    private static void m15487r(String str, String str2) {
        C3376d c3376d = f13729d;
        if (c3376d.f13755s == null) {
            C3358c0.m15398J(str, str2, true);
        } else {
            c3376d.f13755s.mo12675a(str, str2);
        }
        if (c3376d.f13757u != null) {
            c3376d.f13757u.mo12678a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public static boolean m15488s(String str) {
        return str.matches("^" + f13729d.mo12662l() + "_[0-9]{4}_[0-9]{2}_[0-9]{2}_.*$");
    }

    /* renamed from: t */
    public static void m15489t(int i, String str, Object... objArr) {
        C3376d c3376d = f13729d;
        if (!c3376d.mo12673v()) {
            return;
        }
        int i2 = i & 15;
        int i3 = i & 240;
        if (!c3376d.mo12668r() && !c3376d.mo12669s() && i3 != 16) {
            return;
        }
        if (i2 < c3376d.f13749m && i2 < c3376d.f13750n) {
            return;
        }
        C3382j m15469F = m15469F(str);
        String m15467D = m15467D(i3, objArr);
        if (c3376d.mo12668r() && i3 != 16 && i2 >= c3376d.f13749m) {
            m15491v(i2, m15469F.f13759a, m15469F.f13760b, m15467D);
        }
        if ((!c3376d.mo12669s() && i3 != 16) || i2 < c3376d.f13750n) {
            return;
        }
        f13731f.execute(new RunnableC3373a(i2, m15469F, m15467D));
    }

    /* renamed from: u */
    private static void m15490u(int i, String str, String str2) {
        Log.println(i, str, str2);
        C3376d c3376d = f13729d;
        if (c3376d.f13756t != null) {
            c3376d.f13756t.mo12677a(i, str, str2);
        }
    }

    /* renamed from: v */
    private static void m15491v(int i, String str, String[] strArr, String str2) {
        if (f13729d.mo12674w()) {
            m15465B(i, str, m15468E(i, str, strArr, str2));
            return;
        }
        m15493x(i, str, true);
        m15495z(i, str, strArr);
        m15464A(i, str, str2);
        m15493x(i, str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public static void m15492w(int i, String str, String str2) {
        Date date = new Date();
        String format = m15486q().format(date);
        String substring = format.substring(0, 10);
        String m15484o = m15484o(date);
        if (!m15477h(m15484o, substring)) {
            Log.e("LogUtils", "create " + m15484o + " failed!");
            return;
        }
        String substring2 = format.substring(11);
        m15487r(m15484o, substring2 + f13726a[i - 2] + "/" + str + str2 + f13728c);
    }

    /* renamed from: x */
    private static void m15493x(int i, String str, boolean z) {
        if (f13729d.mo12670t()) {
            m15490u(i, str, z ? "┌────────────────────────────────────────────────────────────────────────────────────────────────────────────────" : "└────────────────────────────────────────────────────────────────────────────────────────────────────────────────");
        }
    }

    /* renamed from: y */
    private static void m15494y(String str, String str2) {
        C3376d c3376d = f13729d;
        c3376d.f13758v.mo12651a("Date of Log", str2);
        m15487r(str, c3376d.f13758v.toString());
    }

    /* renamed from: z */
    private static void m15495z(int i, String str, String[] strArr) {
        if (strArr != null) {
            for (String str2 : strArr) {
                if (f13729d.mo12670t()) {
                    str2 = "│ " + str2;
                }
                m15490u(i, str, str2);
            }
            if (!f13729d.mo12670t()) {
                return;
            }
            m15490u(i, str, "├┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄┄");
        }
    }
}
