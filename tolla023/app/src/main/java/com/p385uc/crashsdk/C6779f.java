package com.p385uc.crashsdk;

import android.util.SparseArray;
import com.p385uc.crashsdk.export.CrashStatKey;
import com.p385uc.crashsdk.p386a.C6762a;
import com.p385uc.crashsdk.p386a.C6767f;
import com.p385uc.crashsdk.p386a.C6768g;
import com.p385uc.crashsdk.p386a.C6769h;
import com.p385uc.crashsdk.p386a.RunnableC6766e;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.uc.crashsdk.f */
/* loaded from: classes.dex */
public class C6779f {

    /* renamed from: a */
    static final /* synthetic */ boolean f26745a = true;

    /* renamed from: b */
    private static final Object f26746b = new Object();

    /* renamed from: c */
    private static final SparseArray<String> f26747c = new SparseArray<>();

    /* renamed from: d */
    private static final Object f26748d = new Object();

    /* renamed from: e */
    private static boolean f26749e = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m4310a() {
        File[] m4494d = C6771b.m4494d();
        if (m4494d != null) {
            int i = 0;
            for (File file : m4494d) {
                if (m4301a(file.getAbsolutePath(), false)) {
                    i++;
                }
            }
            return i;
        }
        return 0;
    }

    /* renamed from: a */
    private static int m4299a(StringBuffer stringBuffer, String str) {
        int indexOf = stringBuffer.indexOf(str);
        if (indexOf < 0) {
            return 0;
        }
        int indexOf2 = stringBuffer.indexOf("=", indexOf + str.length());
        if (indexOf2 < 0) {
            C6762a.m4668b(str + " line not contain '='!");
            return 0;
        }
        int i = indexOf2 + 1;
        int indexOf3 = stringBuffer.indexOf("\n", i);
        if (indexOf3 < 0) {
            indexOf3 = stringBuffer.length();
        }
        try {
            int parseInt = Integer.parseInt(stringBuffer.substring(i, indexOf3));
            if (parseInt >= 0) {
                return parseInt;
            }
            return 0;
        } catch (NumberFormatException e) {
            C6768g.m4613a(e);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m4297a(boolean z) {
        if (z) {
            return m4289c(C6771b.m4492e()) ? 1 : 0;
        }
        File[] m4490f = C6771b.m4490f();
        if (m4490f == null) {
            return 0;
        }
        int i = 0;
        for (File file : m4490f) {
            if (m4289c(file.getAbsolutePath())) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: a */
    private static String m4300a(StringBuffer stringBuffer) {
        String str;
        if (stringBuffer == null) {
            return null;
        }
        int indexOf = stringBuffer.indexOf("[");
        if (indexOf < 0) {
            str = "getProcessName: Can not found process name start!";
        } else {
            int i = indexOf + 1;
            int indexOf2 = stringBuffer.indexOf("]", i);
            if (indexOf2 < 0) {
                str = "getProcessName: Can not found process name end!";
            } else {
                String substring = stringBuffer.substring(i, indexOf2);
                if (substring.length() > 0) {
                    return substring;
                }
                str = "getProcessName: process name is empty";
            }
        }
        C6762a.m4669a("crashsdk", str, null);
        return null;
    }

    /* renamed from: a */
    private static StringBuffer m4306a(File file) {
        FileReader fileReader;
        FileReader fileReader2 = null;
        if (!file.exists()) {
            return null;
        }
        char[] m4287d = m4287d();
        if (m4287d == null) {
            C6762a.m4669a("crashsdk", "readCrashStatData alloc buffer failed!", null);
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        try {
            try {
                fileReader = new FileReader(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            int read = fileReader.read(m4287d);
            if (read > 0) {
                fileReader2 = null;
                stringBuffer.append(m4287d, 0, read);
            }
            C6768g.m4624a(fileReader);
        } catch (Exception e2) {
            e = e2;
            fileReader2 = fileReader;
            C6768g.m4613a(e);
            C6768g.m4624a(fileReader2);
            return stringBuffer;
        } catch (Throwable th2) {
            th = th2;
            fileReader2 = fileReader;
            C6768g.m4624a(fileReader2);
            throw th;
        }
        return stringBuffer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m4309a(int i) {
        m4308a(i, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m4308a(int i, int i2) {
        if (i2 != 0) {
            m4303a(C6771b.m4497c(), new RunnableC6766e(751, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}));
            return;
        }
        C6762a.m4668b("Add stat for type " + i + " with count 0!");
    }

    /* renamed from: a */
    private static void m4302a(String str, HashMap<String, Integer> hashMap, String str2) {
        try {
            C6771b.m4471x();
        } catch (Throwable th) {
            C6768g.m4613a(th);
        }
        try {
            File file = new File(str2);
            if (!file.exists()) {
                file.createNewFile();
            }
            StringBuffer m4306a = m4306a(file);
            if (C6768g.m4614a(m4306a)) {
                if (m4306a == null) {
                    m4306a = new StringBuffer();
                }
                m4306a.append("[");
                m4306a.append(str);
                m4306a.append("]\n");
            }
            boolean z = false;
            for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
                int intValue = entry.getValue().intValue();
                if (intValue > 0) {
                    String key = entry.getKey();
                    m4298a(m4306a, key, intValue + m4299a(m4306a, key));
                    z = true;
                }
            }
            if (!z) {
                return;
            }
            m4305a(file, m4306a);
        } catch (Throwable th2) {
            C6768g.m4613a(th2);
        }
    }

    /* renamed from: a */
    private static void m4298a(StringBuffer stringBuffer, String str, int i) {
        int indexOf = stringBuffer.indexOf(str);
        if (indexOf < 0) {
            if (i <= 0) {
                return;
            }
            stringBuffer.append(str);
            stringBuffer.append("=");
            stringBuffer.append(i);
            stringBuffer.append("\n");
            return;
        }
        int indexOf2 = stringBuffer.indexOf("\n", indexOf);
        if (indexOf2 < 0) {
            indexOf2 = stringBuffer.length();
        }
        stringBuffer.replace(indexOf, indexOf2, str + "=" + String.valueOf(i));
    }

    /* renamed from: a */
    public static boolean m4307a(int i, Object[] objArr) {
        switch (i) {
            case 751:
                if (!f26745a && objArr == null) {
                    throw new AssertionError();
                }
                return m4294b(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue());
            case 752:
                if (!f26745a && objArr == null) {
                    throw new AssertionError();
                }
                return m4293b((String) objArr[0]);
            case 753:
                if (!f26745a && objArr == null) {
                    throw new AssertionError();
                }
                File file = new File((String) objArr[0]);
                if (!file.exists()) {
                    return false;
                }
                file.delete();
                return true;
            case 754:
                if (!f26745a && objArr == null) {
                    throw new AssertionError();
                }
                m4302a((String) objArr[0], (HashMap) objArr[1], (String) objArr[2]);
                return true;
            case 755:
                if (!f26745a && objArr == null) {
                    throw new AssertionError();
                }
                return m4286d((String) objArr[0]);
            case 756:
                if (!f26745a && objArr == null) {
                    throw new AssertionError();
                }
                File file2 = new File((String) objArr[0]);
                if (!file2.exists()) {
                    return false;
                }
                file2.delete();
                return true;
            default:
                return false;
        }
    }

    /* renamed from: a */
    private static boolean m4305a(File file, StringBuffer stringBuffer) {
        FileWriter fileWriter;
        FileWriter fileWriter2 = null;
        try {
            try {
                fileWriter = new FileWriter(file);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            String stringBuffer2 = stringBuffer.toString();
            fileWriter.write(stringBuffer2, 0, stringBuffer2.length());
            C6768g.m4624a(fileWriter);
            return true;
        } catch (Exception e2) {
            e = e2;
            fileWriter2 = fileWriter;
            C6768g.m4613a(e);
            C6768g.m4624a(fileWriter2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileWriter2 = fileWriter;
            C6768g.m4624a(fileWriter2);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m4304a(String str) {
        return m4303a(str, new RunnableC6766e(753, new Object[]{str}));
    }

    /* renamed from: a */
    private static boolean m4303a(String str, RunnableC6766e runnableC6766e) {
        return C6771b.m4511a(f26746b, str, runnableC6766e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m4301a(String str, boolean z) {
        if (C6769h.m4575a(z, "crash detail report")) {
            return false;
        }
        return m4303a(str, new RunnableC6766e(752, new Object[]{str}));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m4296b() {
        File[] m4494d = C6771b.m4494d();
        if (m4494d != null) {
            int i = 0;
            for (File file : m4494d) {
                if (m4304a(file.getAbsolutePath())) {
                    i++;
                }
            }
            return i;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m4292b(boolean z) {
        if (z) {
            return m4283e(C6771b.m4492e()) ? 1 : 0;
        }
        File[] m4490f = C6771b.m4490f();
        if (m4490f == null) {
            return 0;
        }
        int i = 0;
        for (File file : m4490f) {
            if (m4283e(file.getAbsolutePath())) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: b */
    public static void m4295b(int i) {
        if (i != 700) {
            return;
        }
        m4285d(false);
    }

    /* renamed from: b */
    private static boolean m4294b(int i, int i2) {
        try {
            C6771b.m4471x();
        } catch (Throwable th) {
            C6768g.m4613a(th);
        }
        try {
            String m4290c = m4290c(i);
            if (m4290c == null) {
                C6762a.m4669a("crashsdk", "Stat type not exists: " + i, null);
                return false;
            }
            File file = new File(C6771b.m4497c());
            if (!file.exists()) {
                file.createNewFile();
            }
            StringBuffer m4306a = m4306a(file);
            if (C6768g.m4614a(m4306a)) {
                if (m4306a == null) {
                    m4306a = new StringBuffer();
                }
                m4306a.append("[");
                m4306a.append(C6774e.m4355h());
                m4306a.append("]\n");
            }
            m4298a(m4306a, m4290c, m4299a(m4306a, m4290c) + i2);
            return m4305a(file, m4306a);
        } catch (Throwable th2) {
            C6768g.m4613a(th2);
            return false;
        }
    }

    /* renamed from: b */
    private static boolean m4293b(String str) {
        StringBuffer stringBuffer;
        File file = new File(str);
        StringBuffer m4306a = m4306a(file);
        if (C6768g.m4614a(m4306a)) {
            return false;
        }
        String m4300a = m4300a(m4306a);
        if (m4300a == null || m4300a.length() <= 0) {
            C6762a.m4669a("crashsdk", "reportCrashStatImpl: process name is invalid", null);
            return false;
        }
        SparseArray<String> m4284e = m4284e();
        HashMap hashMap = new HashMap();
        boolean m4269M = C6780g.m4269M();
        if (m4269M) {
            stringBuffer = new StringBuffer();
            stringBuffer.append("reportCrashStatImpl: processName: ");
            stringBuffer.append(m4300a + "\n");
        } else {
            stringBuffer = null;
        }
        int i = 0;
        boolean z = false;
        while (i < m4284e.size()) {
            try {
                int keyAt = m4284e.keyAt(i);
                String str2 = m4284e.get(keyAt);
                SparseArray<String> sparseArray = m4284e;
                int m4299a = m4299a(m4306a, str2);
                if (m4299a > 0) {
                    if (m4269M) {
                        stringBuffer.append("name: ");
                        stringBuffer.append(str2);
                        stringBuffer.append(", key: ");
                        stringBuffer.append(keyAt);
                        stringBuffer.append(", count: ");
                        stringBuffer.append(m4299a);
                        stringBuffer.append("\n");
                    }
                    C6769h.m4582a(m4300a, keyAt, m4299a);
                    hashMap.put(str2, Integer.valueOf(m4299a));
                    m4298a(m4306a, str2, 0);
                    z = true;
                }
                i++;
                m4284e = sparseArray;
            } catch (Throwable th) {
                if (z) {
                    m4305a(file, m4306a);
                    if (hashMap.size() > 0) {
                        String m4510a = C6771b.m4510a(str);
                        if (hashMap.size() > 0) {
                            if (C6768g.m4617a(m4300a)) {
                                C6762a.m4669a("crashsdk", "cacheReportedStatsForCallback: processName is null", null);
                            } else if (C6768g.m4617a(m4510a)) {
                                C6762a.m4669a("crashsdk", "cacheReportedStatsForCallback: callbackCacheFilePathName is null", null);
                            } else {
                                m4303a(m4510a, new RunnableC6766e(754, new Object[]{m4300a, hashMap, m4510a}));
                            }
                        }
                    }
                }
                throw th;
            }
        }
        if (m4269M) {
            C6762a.m4671a(stringBuffer.toString());
        }
        if (z) {
            m4305a(file, m4306a);
            if (hashMap.size() > 0) {
                String m4510a2 = C6771b.m4510a(str);
                if (hashMap.size() > 0) {
                    if (C6768g.m4617a(m4300a)) {
                        C6762a.m4669a("crashsdk", "cacheReportedStatsForCallback: processName is null", null);
                    } else if (C6768g.m4617a(m4510a2)) {
                        C6762a.m4669a("crashsdk", "cacheReportedStatsForCallback: callbackCacheFilePathName is null", null);
                    } else {
                        m4303a(m4510a2, new RunnableC6766e(754, new Object[]{m4300a, hashMap, m4510a2}));
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: c */
    private static String m4290c(int i) {
        String str;
        m4282f();
        SparseArray<String> sparseArray = f26747c;
        synchronized (sparseArray) {
            str = sparseArray.get(i);
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m4291c() {
        C6767f.m4633a(1, new RunnableC6766e(700), 3000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m4288c(boolean z) {
        if (C6780g.m4267O() && !C6771b.m4530L()) {
            C6774e.m4349j();
            if (!C6769h.m4561e()) {
                C6769h.m4576a(z);
            }
            if (!C6771b.m4536F()) {
                return;
            }
            m4285d(z);
            m4301a(C6771b.m4497c(), z);
            C6769h.m4567b(z);
        }
    }

    /* renamed from: c */
    private static boolean m4289c(String str) {
        if (!C6768g.m4617a(str) && new File(str).exists()) {
            return m4303a(str, new RunnableC6766e(755, new Object[]{str}));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a A[Catch: all -> 0x0056, TryCatch #0 {, blocks: (B:8:0x0008, B:10:0x000c, B:12:0x000e, B:14:0x0016, B:16:0x0018, B:18:0x0020, B:20:0x002a, B:23:0x004a, B:24:0x004d, B:25:0x0054, B:27:0x0031, B:29:0x0037, B:31:0x0042), top: B:7:0x0008 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m4285d(boolean z) {
        if (f26749e) {
            return;
        }
        synchronized (f26748d) {
            if (f26749e) {
                return;
            }
            if (C6769h.m4575a(z, "crash detail")) {
                return;
            }
            boolean z2 = false;
            if (!C6771b.m4476s()) {
                if (C6771b.m4475t()) {
                    m4308a(101, 1);
                    if (C6771b.m4477r()) {
                        m4308a(43, 1);
                    }
                }
                if (z2) {
                    m4308a(1, 1);
                }
                m4308a(100, 1);
                f26749e = true;
            }
            m4308a(2, 1);
            if (C6771b.m4477r()) {
                m4308a(42, 1);
            }
            z2 = true;
            if (z2) {
            }
            m4308a(100, 1);
            f26749e = true;
        }
    }

    /* renamed from: d */
    private static boolean m4286d(String str) {
        if (f26745a || str != null) {
            File file = new File(str);
            StringBuffer m4306a = m4306a(file);
            if (C6768g.m4614a(m4306a)) {
                return false;
            }
            String m4300a = m4300a(m4306a);
            StringBuffer stringBuffer = null;
            if (m4300a == null || m4300a.length() <= 0) {
                C6762a.m4669a("crashsdk", "notifyStatsDetailImpl: process name is invalid", null);
                return false;
            }
            SparseArray<String> m4284e = m4284e();
            boolean m4269M = C6780g.m4269M();
            if (m4269M) {
                stringBuffer = new StringBuffer();
                stringBuffer.append("notifyStatsDetailImpl: processName: ");
                stringBuffer.append(m4300a + "\n");
            }
            boolean z = false;
            for (int i = 0; i < m4284e.size(); i++) {
                try {
                    int keyAt = m4284e.keyAt(i);
                    String str2 = m4284e.get(keyAt);
                    int m4299a = m4299a(m4306a, str2);
                    if (m4299a > 0) {
                        if (m4269M) {
                            stringBuffer.append("name: ");
                            stringBuffer.append(str2);
                            stringBuffer.append(", key: ");
                            stringBuffer.append(keyAt);
                            stringBuffer.append(", count: ");
                            stringBuffer.append(m4299a);
                            stringBuffer.append("\n");
                        }
                        C6773d.m4463a(m4300a, keyAt, m4299a);
                        m4298a(m4306a, str2, 0);
                        z = true;
                    }
                } finally {
                    if (z) {
                        m4305a(file, m4306a);
                    }
                }
            }
            if (m4269M) {
                C6762a.m4671a(stringBuffer.toString());
            }
            if (z) {
                C6773d.m4463a(m4300a, (int) CrashStatKey.STATS_REPORT_FINISHED, 0);
            }
            return z;
        }
        throw new AssertionError();
    }

    /* renamed from: d */
    private static char[] m4287d() {
        char[] cArr = null;
        int i = 1024;
        while (cArr == null && i > 0) {
            try {
                cArr = new char[i];
            } catch (Throwable unused) {
                i /= 2;
                if (i < 512) {
                    break;
                }
            }
        }
        return cArr;
    }

    /* renamed from: e */
    private static SparseArray<String> m4284e() {
        SparseArray<String> clone;
        m4282f();
        SparseArray<String> sparseArray = f26747c;
        synchronized (sparseArray) {
            clone = sparseArray.clone();
        }
        return clone;
    }

    /* renamed from: e */
    private static boolean m4283e(String str) {
        if (!C6768g.m4617a(str) && new File(str).exists()) {
            return m4303a(str, new RunnableC6766e(756, new Object[]{str}));
        }
        return false;
    }

    /* renamed from: f */
    private static void m4282f() {
        SparseArray<String> sparseArray = f26747c;
        synchronized (sparseArray) {
            if (sparseArray.size() != 0) {
                return;
            }
            sparseArray.put(100, "start_pv");
            sparseArray.put(102, "start_hpv");
            sparseArray.put(1, "all_all");
            sparseArray.put(2, "all_fg");
            sparseArray.put(101, "all_bg");
            sparseArray.put(3, "java_fg");
            sparseArray.put(4, "java_bg");
            sparseArray.put(7, "native_fg");
            sparseArray.put(8, "native_bg");
            sparseArray.put(27, "native_anr_fg");
            sparseArray.put(28, "native_anr_bg");
            sparseArray.put(9, "native_ok");
            sparseArray.put(10, "unexp_anr");
            sparseArray.put(29, "unexp_lowmem");
            sparseArray.put(30, "unexp_killed");
            sparseArray.put(31, "unexp_exit");
            sparseArray.put(32, "unexp_restart");
            sparseArray.put(11, "unexp_fg");
            sparseArray.put(12, "unexp_bg");
            sparseArray.put(40, "anr_fg");
            sparseArray.put(41, "anr_bg");
            sparseArray.put(42, "anr_cr_fg");
            sparseArray.put(43, "anr_cr_bg");
            sparseArray.put(13, "log_up_succ");
            sparseArray.put(14, "log_up_fail");
            sparseArray.put(15, "log_empty");
            sparseArray.put(200, "log_tmp");
            sparseArray.put(16, "log_abd_all");
            sparseArray.put(22, "log_abd_builtin");
            sparseArray.put(23, "log_abd_custom");
            sparseArray.put(17, "log_large");
            sparseArray.put(18, "log_up_all");
            sparseArray.put(19, "log_up_bytes");
            sparseArray.put(20, "log_up_crash");
            sparseArray.put(21, "log_up_custom");
            sparseArray.put(24, "log_zipped");
            sparseArray.put(CrashStatKey.LOG_UPLOAD_ENCRYPT_COUNT, "log_enced");
            sparseArray.put(25, "log_renamed");
            sparseArray.put(26, "log_safe_skip");
        }
    }
}
