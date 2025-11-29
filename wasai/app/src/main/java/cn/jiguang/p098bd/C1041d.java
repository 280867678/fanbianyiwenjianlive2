package cn.jiguang.p098bd;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.p096bb.C1030d;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p110bp.AbstractRunnableC1142b;
import cn.jiguang.p110bp.C1146d;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1184c;
import cn.jiguang.p116f.C1186d;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: cn.jiguang.bd.d */
/* loaded from: classes.dex */
public class C1041d {

    /* renamed from: a */
    private static String f5616a;

    /* renamed from: b */
    private static String f5617b;

    /* renamed from: c */
    private static ConcurrentHashMap<File, Boolean> f5618c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private static final AtomicBoolean f5619d = new AtomicBoolean(false);

    /* renamed from: a */
    public static File m20314a(Context context, String str) {
        return new File(m20301e(context) + str + File.separator + UUID.randomUUID().toString());
    }

    /* renamed from: a */
    public static File m20313a(Context context, String str, JSONObject jSONObject, boolean z) {
        File a = m20314a(context, str);
        if (z) {
            m20307b(a);
        }
        C1184c.m19450b(a, jSONObject.toString());
        return a;
    }

    /* renamed from: a */
    public static FileFilter m20317a() {
        return new FileFilter() { // from class: cn.jiguang.bd.d.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file.getName().length() != 24 && !file.getName().equals("0");
            }
        };
    }

    /* renamed from: a */
    public static void m20316a(Context context) {
        C1184c.C1185a aVar = new C1184c.C1185a(false, true, "jpush_stat_history", 1);
        String e = C1170a.m19588e(context);
        File[] a = C1184c.m19455a(context.getFilesDir(), aVar, m20317a());
        if (a != null) {
            for (File file : a) {
                try {
                    C1184c.m19446e(new File(file, "nowrap"));
                    File file2 = new File(file.getParent() + File.separator + e + File.separator + file.getName());
                    if (!file2.getParentFile().exists()) {
                        file2.getParentFile().mkdirs();
                    }
                    file.renameTo(file2);
                } catch (Throwable th) {
                    C1037c.m20344c("updateByAppKey", "e=" + th);
                }
            }
        }
    }

    /* renamed from: a */
    private static void m20315a(Context context, File file) {
        if (((Long) C1193b.m19325a(context, C1192a.m19351f())).longValue() == 0) {
            C1037c.m20344c("ReportHistory", "can't get uid, skip upload history");
            return;
        }
        File[] a = C1184c.m19455a(file, C1184c.C1185a.f6125a);
        if (!(a == null || a.length == 0)) {
            LinkedList<File> linkedList = new LinkedList();
            for (File file2 : a) {
                if (!Boolean.TRUE.equals(f5618c.get(file2))) {
                    linkedList.add(file2);
                }
            }
            if (!linkedList.isEmpty()) {
                C1037c.m20344c("ReportHistory", "process space=" + m20300e(file) + " history[" + linkedList.size() + "]");
                Collections.sort(linkedList, new Comparator<File>() { // from class: cn.jiguang.bd.d.4
                    /* renamed from: a */
                    public int compare(File file3, File file4) {
                        int i = ((file3.lastModified() - file4.lastModified()) > 0L ? 1 : ((file3.lastModified() - file4.lastModified()) == 0L ? 0 : -1));
                        if (i < 0) {
                            return 1;
                        }
                        return i == 0 ? 0 : -1;
                    }
                });
                for (File file3 : linkedList) {
                    try {
                        JSONObject a2 = C1040c.m20320a(file3);
                        if (a2 == null) {
                            C1184c.m19458a(file3);
                        } else {
                            m20307b(file3);
                            Set<String> a3 = C1050f.m20268a(a2);
                            C1037c.m20344c("ReportHistory", "report history types=" + a3);
                            if (C1050f.m20279a(context, a3, a2, file3, null) == -2) {
                                return;
                            }
                        }
                    } catch (Throwable th) {
                        C1037c.m20337g("ReportHistory", "upload e:" + th);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static void m20312a(Context context, String... strArr) {
        FileFilter[] fileFilterArr;
        if (strArr == null || strArr.length == 0) {
            fileFilterArr = new FileFilter[1];
        } else {
            fileFilterArr = new FileFilter[strArr.length + 1];
            int i = 0;
            while (i < strArr.length) {
                int i2 = i + 1;
                fileFilterArr[i2] = C1184c.C1185a.m19445a(strArr[i]);
                i = i2;
            }
        }
        fileFilterArr[0] = new C1184c.C1185a(false, true, "jpush_stat_history", 1);
        File[] a = C1184c.m19455a(context.getFilesDir(), fileFilterArr);
        if (a != null) {
            for (File file : a) {
                C1184c.m19446e(file);
            }
        }
    }

    /* renamed from: a */
    public static void m20311a(File file) {
        if (file != null) {
            f5618c.remove(file);
        }
    }

    /* renamed from: b */
    private static Set<String> m20310b() {
        HashSet hashSet = new HashSet();
        hashSet.add("uid");
        hashSet.add("app_key");
        hashSet.add("sdk_ver");
        hashSet.add("channel");
        hashSet.add("app_version");
        JSONObject jSONObject = new JSONObject();
        ActionManager.getInstance().wrapSdkVersionInfo(jSONObject);
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            hashSet.add(keys.next());
        }
        return hashSet;
    }

    /* renamed from: b */
    public static void m20309b(final Context context) {
        AbstractRunnableC1142b bVar;
        String str;
        if (f5619d.get()) {
            C1037c.m20344c("ReportHistory", "isRunning, no need report");
            return;
        }
        if (TextUtils.isEmpty(C1030d.m20376b(context)) || !context.getPackageName().equals(C1180a.m19505a(context))) {
            str = "NORMAL_TASK";
            bVar = new AbstractRunnableC1142b("ReportHistory#submitReportAll") { // from class: cn.jiguang.bd.d.3
                @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                /* renamed from: a */
                public void mo19294a() {
                    C1041d.m20299f(context);
                }
            };
        } else {
            str = "MAJOR_TASK";
            bVar = new AbstractRunnableC1142b("ReportHistory#submitReportAll") { // from class: cn.jiguang.bd.d.2
                @Override // cn.jiguang.p110bp.AbstractRunnableC1142b
                /* renamed from: a */
                public void mo19294a() {
                    C1041d.m20299f(context);
                }
            };
        }
        C1146d.m19769a(str, bVar);
    }

    /* renamed from: b */
    private static void m20308b(Context context, File file) {
        try {
            JSONObject a = C1050f.m20287a(context);
            if (!C1186d.m19440c(a)) {
                File[] a2 = C1184c.m19455a(new File(file, "nowrap"), C1184c.C1185a.f6125a);
                if (!(a2 == null || a2.length == 0)) {
                    C1037c.m20344c("ReportHistory", "process space=" + m20300e(file) + " nowrap[" + a2.length + "]");
                    File file2 = new File(file, "tmp");
                    C1040c a3 = C1040c.m20318a(a2[0], a);
                    for (int i = 1; i < a2.length; i++) {
                        C1040c a4 = C1040c.m20318a(a2[i], a);
                        if (a4 != null) {
                            if (a3 != null && a3.m20321a(a4, file2)) {
                            }
                            a3 = a4;
                        }
                    }
                    if (a3 != null) {
                        a3.m20321a((C1040c) null, file2);
                    }
                }
            }
        } catch (Throwable th) {
            C1037c.m20337g("ReportHistory", "processNowrap e:" + th);
        }
    }

    /* renamed from: b */
    private static void m20307b(File file) {
        if (file != null) {
            f5618c.put(file, true);
        }
    }

    /* renamed from: c */
    private static void m20305c(Context context, File file) {
        C1037c.m20344c("ReportHistory", "upload space=" + m20300e(file));
        m20308b(context, file);
        m20302d(file);
        m20315a(context, file);
        m20304c(file);
    }

    /* renamed from: c */
    private static void m20304c(File file) {
        int i = 0;
        File[] a = C1184c.m19455a(file, C1184c.C1185a.f6125a);
        if (a != null && a.length > 1) {
            List<File> asList = Arrays.asList(a);
            Collections.sort(asList, new Comparator<File>() { // from class: cn.jiguang.bd.d.5
                /* renamed from: a */
                public int compare(File file2, File file3) {
                    int i2 = ((file2.lastModified() - file3.lastModified()) > 0L ? 1 : ((file2.lastModified() - file3.lastModified()) == 0L ? 0 : -1));
                    if (i2 < 0) {
                        return 1;
                    }
                    return i2 == 0 ? 0 : -1;
                }
            });
            for (File file2 : asList) {
                i = (int) (i + file2.length());
                if (i > 1048576) {
                    C1184c.m19458a(file2);
                }
            }
            if (asList.size() < a.length) {
                C1037c.m20344c("ReportHistory", "trim space history=" + m20300e(file) + "," + a.length + " to " + asList.size());
            }
        }
    }

    /* renamed from: d */
    private static synchronized String m20303d(Context context) {
        String str;
        String replaceFirst;
        synchronized (C1041d.class) {
            if (!TextUtils.isEmpty(f5617b)) {
                return f5617b;
            }
            if (f5616a == null) {
                String a = C1180a.m19505a(context);
                if (!TextUtils.isEmpty(a)) {
                    if (a.equals(context.getPackageName())) {
                        replaceFirst = "";
                    } else {
                        replaceFirst = a.replaceFirst(context.getPackageName() + ":", "_");
                    }
                    f5616a = replaceFirst;
                }
            }
            if (f5616a != null) {
                str = "jpush_stat_history" + f5616a;
            } else {
                str = "jpush_stat_history";
            }
            File a2 = C1184c.m19460a(context, str);
            if (a2 != null) {
                f5617b = a2.getAbsolutePath();
                return f5617b;
            }
            return "jpush_stat_history" + f5616a;
        }
    }

    /* renamed from: d */
    private static void m20302d(File file) {
        try {
            File[] a = C1184c.m19455a(new File(file, "tmp"), C1184c.C1185a.f6125a);
            if (!(a == null || a.length == 0)) {
                LinkedList<File> linkedList = new LinkedList();
                for (File file2 : a) {
                    if (!Boolean.TRUE.equals(f5618c.get(file2))) {
                        linkedList.add(file2);
                    }
                }
                if (!linkedList.isEmpty()) {
                    C1037c.m20344c("ReportHistory", "process space=" + m20300e(file) + " tmp[" + linkedList.size() + "]");
                    Set<String> b = m20310b();
                    HashMap hashMap = new HashMap();
                    C1040c a2 = C1040c.m20319a(C1184c.m19452a(C1184c.m19455a(file, C1184c.C1185a.f6125a)), b);
                    if (a2 != null) {
                        hashMap.put(String.valueOf(a2.f5611b), a2);
                    }
                    for (File file3 : linkedList) {
                        C1040c a3 = C1040c.m20319a(file3, b);
                        if (a3 != null) {
                            String valueOf = String.valueOf(a3.f5611b);
                            C1040c cVar = (C1040c) hashMap.get(valueOf);
                            if (cVar != null && cVar.m20321a(a3, file)) {
                            }
                            hashMap.put(valueOf, a3);
                        }
                    }
                    for (C1040c cVar2 : hashMap.values()) {
                        cVar2.m20321a((C1040c) null, file);
                    }
                }
            }
        } catch (Throwable th) {
            C1037c.m20337g("ReportHistory", "processTmp e:" + th);
        }
    }

    /* renamed from: e */
    private static String m20301e(Context context) {
        String e = C1170a.m19588e(context);
        if (TextUtils.isEmpty(e)) {
            e = "0";
        }
        return m20303d(context) + File.separator + e;
    }

    /* renamed from: e */
    private static String m20300e(File file) {
        try {
            File parentFile = file.getParentFile();
            return parentFile.getParentFile().getName() + File.separator + parentFile.getName() + File.separator + file.getName();
        } catch (Throwable unused) {
            return file.getAbsolutePath();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static void m20299f(Context context) {
        try {
            f5619d.set(true);
            File[] a = C1184c.m19453a(m20301e(context), C1184c.C1185a.f6126b);
            if (a != null) {
                for (File file : a) {
                    m20305c(context, file);
                }
            } else {
                C1037c.m20344c("ReportHistory", "no history, no report");
            }
        } catch (Throwable th) {
            try {
                C1037c.m20335i("ReportHistory", "run upload exception=" + th);
            } finally {
                f5619d.set(false);
            }
        }
    }
}
