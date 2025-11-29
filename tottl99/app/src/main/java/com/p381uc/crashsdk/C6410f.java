package com.p381uc.crashsdk;

import android.util.SparseArray;
import com.p381uc.crashsdk.export.CrashStatKey;
import com.p381uc.crashsdk.p382a.C6393a;
import com.p381uc.crashsdk.p382a.C6398f;
import com.p381uc.crashsdk.p382a.C6399g;
import com.p381uc.crashsdk.p382a.C6400h;
import com.p381uc.crashsdk.p382a.RunnableC6397e;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.uc.crashsdk.f */
/* loaded from: classes.dex */
public class C6410f {

    /* renamed from: a */
    static final /* synthetic */ boolean f23827a = true;

    /* renamed from: b */
    private static final Object f23828b = new Object();

    /* renamed from: c */
    private static final SparseArray<String> f23829c = new SparseArray<>();

    /* renamed from: d */
    private static final Object f23830d = new Object();

    /* renamed from: e */
    private static boolean f23831e = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m27923a() {
        File[] m27740d = C6402b.m27740d();
        if (m27740d != null) {
            int i = 0;
            for (File file : m27740d) {
                if (m27936a(file.getAbsolutePath(), false)) {
                    i++;
                }
            }
            return i;
        }
        return 0;
    }

    /* renamed from: a */
    private static int m27924a(StringBuffer stringBuffer, String str) {
        int indexOf = stringBuffer.indexOf(str);
        if (indexOf < 0) {
            return 0;
        }
        int indexOf2 = stringBuffer.indexOf("=", indexOf + str.length());
        if (indexOf2 < 0) {
            C6393a.m27565b(str + " line not contain '='!");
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
            C6399g.m27616a(e);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m27925a(boolean z) {
        if (z) {
            return m27945c(C6402b.m27741e()) ? 1 : 0;
        }
        File[] m27744f = C6402b.m27744f();
        if (m27744f == null) {
            return 0;
        }
        int i = 0;
        for (File file : m27744f) {
            if (m27945c(file.getAbsolutePath())) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: a */
    private static String m27926a(StringBuffer stringBuffer) {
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
        C6393a.m27564a("crashsdk", str, null);
        return null;
    }

    /* renamed from: a */
    private static StringBuffer m27927a(File file) {
        FileReader fileReader;
        FileReader fileReader2 = null;
        if (!file.exists()) {
            return null;
        }
        char[] m27948d = m27948d();
        if (m27948d == null) {
            C6393a.m27564a("crashsdk", "readCrashStatData alloc buffer failed!", null);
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
            int read = fileReader.read(m27948d);
            if (read > 0) {
                fileReader2 = null;
                stringBuffer.append(m27948d, 0, read);
            }
            C6399g.m27614a(fileReader);
        } catch (Exception e2) {
            e = e2;
            fileReader2 = fileReader;
            C6399g.m27616a(e);
            C6399g.m27614a(fileReader2);
            return stringBuffer;
        } catch (Throwable th2) {
            th = th2;
            fileReader2 = fileReader;
            C6399g.m27614a(fileReader2);
            throw th;
        }
        return stringBuffer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m27928a(int i) {
        m27929a(i, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m27929a(int i, int i2) {
        if (i2 != 0) {
            m27935a(C6402b.m27736c(), new RunnableC6397e(751, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}));
            return;
        }
        C6393a.m27565b("Add stat for type " + i + " with count 0!");
    }

    /* renamed from: a */
    private static void m27930a(String str, HashMap<String, Integer> hashMap, String str2) {
        try {
            C6402b.m27762x();
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
        try {
            File file = new File(str2);
            if (!file.exists()) {
                file.createNewFile();
            }
            StringBuffer m27927a = m27927a(file);
            if (C6399g.m27622a(m27927a)) {
                if (m27927a == null) {
                    m27927a = new StringBuffer();
                }
                m27927a.append("[");
                m27927a.append(str);
                m27927a.append("]\n");
            }
            boolean z = false;
            for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
                int intValue = entry.getValue().intValue();
                if (intValue > 0) {
                    String key = entry.getKey();
                    m27931a(m27927a, key, intValue + m27924a(m27927a, key));
                    z = true;
                }
            }
            if (!z) {
                return;
            }
            m27933a(file, m27927a);
        } catch (Throwable th2) {
            C6399g.m27616a(th2);
        }
    }

    /* renamed from: a */
    private static void m27931a(StringBuffer stringBuffer, String str, int i) {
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
    public static boolean m27932a(int i, Object[] objArr) {
        switch (i) {
            case 751:
                if (!f23827a && objArr == null) {
                    throw new AssertionError();
                }
                return m27940b(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue());
            case 752:
                if (!f23827a && objArr == null) {
                    throw new AssertionError();
                }
                return m27941b((String) objArr[0]);
            case 753:
                if (!f23827a && objArr == null) {
                    throw new AssertionError();
                }
                File file = new File((String) objArr[0]);
                if (!file.exists()) {
                    return false;
                }
                file.delete();
                return true;
            case 754:
                if (!f23827a && objArr == null) {
                    throw new AssertionError();
                }
                m27930a((String) objArr[0], (HashMap) objArr[1], (String) objArr[2]);
                return true;
            case 755:
                if (!f23827a && objArr == null) {
                    throw new AssertionError();
                }
                return m27947d((String) objArr[0]);
            case 756:
                if (!f23827a && objArr == null) {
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
    private static boolean m27933a(File file, StringBuffer stringBuffer) {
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
            C6399g.m27614a(fileWriter);
            return true;
        } catch (Exception e2) {
            e = e2;
            fileWriter2 = fileWriter;
            C6399g.m27616a(e);
            C6399g.m27614a(fileWriter2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileWriter2 = fileWriter;
            C6399g.m27614a(fileWriter2);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m27934a(String str) {
        return m27935a(str, new RunnableC6397e(753, new Object[]{str}));
    }

    /* renamed from: a */
    private static boolean m27935a(String str, RunnableC6397e runnableC6397e) {
        return C6402b.m27725a(f23828b, str, runnableC6397e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m27936a(String str, boolean z) {
        if (C6400h.m27658a(z, "crash detail report")) {
            return false;
        }
        return m27935a(str, new RunnableC6397e(752, new Object[]{str}));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m27937b() {
        File[] m27740d = C6402b.m27740d();
        if (m27740d != null) {
            int i = 0;
            for (File file : m27740d) {
                if (m27934a(file.getAbsolutePath())) {
                    i++;
                }
            }
            return i;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m27938b(boolean z) {
        if (z) {
            return m27950e(C6402b.m27741e()) ? 1 : 0;
        }
        File[] m27744f = C6402b.m27744f();
        if (m27744f == null) {
            return 0;
        }
        int i = 0;
        for (File file : m27744f) {
            if (m27950e(file.getAbsolutePath())) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: b */
    public static void m27939b(int i) {
        if (i != 700) {
            return;
        }
        m27946d(false);
    }

    /* renamed from: b */
    private static boolean m27940b(int i, int i2) {
        try {
            C6402b.m27762x();
        } catch (Throwable th) {
            C6399g.m27616a(th);
        }
        try {
            String m27942c = m27942c(i);
            if (m27942c == null) {
                C6393a.m27564a("crashsdk", "Stat type not exists: " + i, null);
                return false;
            }
            File file = new File(C6402b.m27736c());
            if (!file.exists()) {
                file.createNewFile();
            }
            StringBuffer m27927a = m27927a(file);
            if (C6399g.m27622a(m27927a)) {
                if (m27927a == null) {
                    m27927a = new StringBuffer();
                }
                m27927a.append("[");
                m27927a.append(C6405e.m27879h());
                m27927a.append("]\n");
            }
            m27931a(m27927a, m27942c, m27924a(m27927a, m27942c) + i2);
            return m27933a(file, m27927a);
        } catch (Throwable th2) {
            C6399g.m27616a(th2);
            return false;
        }
    }

    /* renamed from: b */
    private static boolean m27941b(String str) {
        StringBuffer stringBuffer;
        File file = new File(str);
        StringBuffer m27927a = m27927a(file);
        if (C6399g.m27622a(m27927a)) {
            return false;
        }
        String m27926a = m27926a(m27927a);
        if (m27926a == null || m27926a.length() <= 0) {
            C6393a.m27564a("crashsdk", "reportCrashStatImpl: process name is invalid", null);
            return false;
        }
        SparseArray<String> m27949e = m27949e();
        HashMap hashMap = new HashMap();
        boolean m27964M = C6411g.m27964M();
        if (m27964M) {
            stringBuffer = new StringBuffer();
            stringBuffer.append("reportCrashStatImpl: processName: ");
            stringBuffer.append(m27926a + "\n");
        } else {
            stringBuffer = null;
        }
        int i = 0;
        boolean z = false;
        while (i < m27949e.size()) {
            try {
                int keyAt = m27949e.keyAt(i);
                String str2 = m27949e.get(keyAt);
                SparseArray<String> sparseArray = m27949e;
                int m27924a = m27924a(m27927a, str2);
                if (m27924a > 0) {
                    if (m27964M) {
                        stringBuffer.append("name: ");
                        stringBuffer.append(str2);
                        stringBuffer.append(", key: ");
                        stringBuffer.append(keyAt);
                        stringBuffer.append(", count: ");
                        stringBuffer.append(m27924a);
                        stringBuffer.append("\n");
                    }
                    C6400h.m27651a(m27926a, keyAt, m27924a);
                    hashMap.put(str2, Integer.valueOf(m27924a));
                    m27931a(m27927a, str2, 0);
                    z = true;
                }
                i++;
                m27949e = sparseArray;
            } catch (Throwable th) {
                if (z) {
                    m27933a(file, m27927a);
                    if (hashMap.size() > 0) {
                        String m27720a = C6402b.m27720a(str);
                        if (hashMap.size() > 0) {
                            if (C6399g.m27621a(m27926a)) {
                                C6393a.m27564a("crashsdk", "cacheReportedStatsForCallback: processName is null", null);
                            } else if (C6399g.m27621a(m27720a)) {
                                C6393a.m27564a("crashsdk", "cacheReportedStatsForCallback: callbackCacheFilePathName is null", null);
                            } else {
                                m27935a(m27720a, new RunnableC6397e(754, new Object[]{m27926a, hashMap, m27720a}));
                            }
                        }
                    }
                }
                throw th;
            }
        }
        if (m27964M) {
            C6393a.m27562a(stringBuffer.toString());
        }
        if (z) {
            m27933a(file, m27927a);
            if (hashMap.size() > 0) {
                String m27720a2 = C6402b.m27720a(str);
                if (hashMap.size() > 0) {
                    if (C6399g.m27621a(m27926a)) {
                        C6393a.m27564a("crashsdk", "cacheReportedStatsForCallback: processName is null", null);
                    } else if (C6399g.m27621a(m27720a2)) {
                        C6393a.m27564a("crashsdk", "cacheReportedStatsForCallback: callbackCacheFilePathName is null", null);
                    } else {
                        m27935a(m27720a2, new RunnableC6397e(754, new Object[]{m27926a, hashMap, m27720a2}));
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: c */
    private static String m27942c(int i) {
        String str;
        m27951f();
        SparseArray<String> sparseArray = f23829c;
        synchronized (sparseArray) {
            str = sparseArray.get(i);
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m27943c() {
        C6398f.m27602a(1, new RunnableC6397e(700), 3000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m27944c(boolean z) {
        if (C6411g.m27966O() && !C6402b.m27703L()) {
            C6405e.m27884j();
            if (!C6400h.m27672e()) {
                C6400h.m27655a(z);
            }
            if (!C6402b.m27697F()) {
                return;
            }
            m27946d(z);
            m27936a(C6402b.m27736c(), z);
            C6400h.m27663b(z);
        }
    }

    /* renamed from: c */
    private static boolean m27945c(String str) {
        if (!C6399g.m27621a(str) && new File(str).exists()) {
            return m27935a(str, new RunnableC6397e(755, new Object[]{str}));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a A[Catch: all -> 0x0056, TryCatch #0 {, blocks: (B:8:0x0008, B:10:0x000c, B:12:0x000e, B:14:0x0016, B:16:0x0018, B:18:0x0020, B:20:0x002a, B:23:0x004a, B:24:0x004d, B:25:0x0054, B:27:0x0031, B:29:0x0037, B:31:0x0042), top: B:7:0x0008 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m27946d(boolean z) {
        if (f23831e) {
            return;
        }
        synchronized (f23830d) {
            if (f23831e) {
                return;
            }
            if (C6400h.m27658a(z, "crash detail")) {
                return;
            }
            boolean z2 = false;
            if (!C6402b.m27757s()) {
                if (C6402b.m27758t()) {
                    m27929a(101, 1);
                    if (C6402b.m27756r()) {
                        m27929a(43, 1);
                    }
                }
                if (z2) {
                    m27929a(1, 1);
                }
                m27929a(100, 1);
                f23831e = true;
            }
            m27929a(2, 1);
            if (C6402b.m27756r()) {
                m27929a(42, 1);
            }
            z2 = true;
            if (z2) {
            }
            m27929a(100, 1);
            f23831e = true;
        }
    }

    /* renamed from: d */
    private static boolean m27947d(String str) {
        if (f23827a || str != null) {
            File file = new File(str);
            StringBuffer m27927a = m27927a(file);
            if (C6399g.m27622a(m27927a)) {
                return false;
            }
            String m27926a = m27926a(m27927a);
            StringBuffer stringBuffer = null;
            if (m27926a == null || m27926a.length() <= 0) {
                C6393a.m27564a("crashsdk", "notifyStatsDetailImpl: process name is invalid", null);
                return false;
            }
            SparseArray<String> m27949e = m27949e();
            boolean m27964M = C6411g.m27964M();
            if (m27964M) {
                stringBuffer = new StringBuffer();
                stringBuffer.append("notifyStatsDetailImpl: processName: ");
                stringBuffer.append(m27926a + "\n");
            }
            boolean z = false;
            for (int i = 0; i < m27949e.size(); i++) {
                try {
                    int keyAt = m27949e.keyAt(i);
                    String str2 = m27949e.get(keyAt);
                    int m27924a = m27924a(m27927a, str2);
                    if (m27924a > 0) {
                        if (m27964M) {
                            stringBuffer.append("name: ");
                            stringBuffer.append(str2);
                            stringBuffer.append(", key: ");
                            stringBuffer.append(keyAt);
                            stringBuffer.append(", count: ");
                            stringBuffer.append(m27924a);
                            stringBuffer.append("\n");
                        }
                        C6404d.m27770a(m27926a, keyAt, m27924a);
                        m27931a(m27927a, str2, 0);
                        z = true;
                    }
                } finally {
                    if (z) {
                        m27933a(file, m27927a);
                    }
                }
            }
            if (m27964M) {
                C6393a.m27562a(stringBuffer.toString());
            }
            if (z) {
                C6404d.m27770a(m27926a, (int) CrashStatKey.STATS_REPORT_FINISHED, 0);
            }
            return z;
        }
        throw new AssertionError();
    }

    /* renamed from: d */
    private static char[] m27948d() {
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
    private static SparseArray<String> m27949e() {
        SparseArray<String> clone;
        m27951f();
        SparseArray<String> sparseArray = f23829c;
        synchronized (sparseArray) {
            clone = sparseArray.clone();
        }
        return clone;
    }

    /* renamed from: e */
    private static boolean m27950e(String str) {
        if (!C6399g.m27621a(str) && new File(str).exists()) {
            return m27935a(str, new RunnableC6397e(756, new Object[]{str}));
        }
        return false;
    }

    /* renamed from: f */
    private static void m27951f() {
        SparseArray<String> sparseArray = f23829c;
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
