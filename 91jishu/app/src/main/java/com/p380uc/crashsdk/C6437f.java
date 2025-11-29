package com.p380uc.crashsdk;

import android.util.SparseArray;
import com.p380uc.crashsdk.export.CrashStatKey;
import com.p380uc.crashsdk.p381a.C6420a;
import com.p380uc.crashsdk.p381a.C6425f;
import com.p380uc.crashsdk.p381a.C6426g;
import com.p380uc.crashsdk.p381a.C6427h;
import com.p380uc.crashsdk.p381a.RunnableC6424e;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.uc.crashsdk.f */
/* loaded from: classes.dex */
public class C6437f {

    /* renamed from: a */
    static final /* synthetic */ boolean f25987a = true;

    /* renamed from: b */
    private static final Object f25988b = new Object();

    /* renamed from: c */
    private static final SparseArray<String> f25989c = new SparseArray<>();

    /* renamed from: d */
    private static final Object f25990d = new Object();

    /* renamed from: e */
    private static boolean f25991e = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m4181a() {
        File[] m4365d = C6429b.m4365d();
        if (m4365d != null) {
            int i = 0;
            for (File file : m4365d) {
                if (m4172a(file.getAbsolutePath(), false)) {
                    i++;
                }
            }
            return i;
        }
        return 0;
    }

    /* renamed from: a */
    private static int m4170a(StringBuffer stringBuffer, String str) {
        int indexOf = stringBuffer.indexOf(str);
        if (indexOf < 0) {
            return 0;
        }
        int indexOf2 = stringBuffer.indexOf("=", indexOf + str.length());
        if (indexOf2 < 0) {
            C6420a.m4539b(str + " line not contain '='!");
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
            C6426g.m4484a(e);
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m4168a(boolean z) {
        if (z) {
            return m4160c(C6429b.m4363e()) ? 1 : 0;
        }
        File[] m4361f = C6429b.m4361f();
        if (m4361f == null) {
            return 0;
        }
        int i = 0;
        for (File file : m4361f) {
            if (m4160c(file.getAbsolutePath())) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: a */
    private static String m4171a(StringBuffer stringBuffer) {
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
        C6420a.m4540a("crashsdk", str, null);
        return null;
    }

    /* renamed from: a */
    private static StringBuffer m4177a(File file) {
        FileReader fileReader;
        FileReader fileReader2 = null;
        if (!file.exists()) {
            return null;
        }
        char[] m4158d = m4158d();
        if (m4158d == null) {
            C6420a.m4540a("crashsdk", "readCrashStatData alloc buffer failed!", null);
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
            int read = fileReader.read(m4158d);
            if (read > 0) {
                fileReader2 = null;
                stringBuffer.append(m4158d, 0, read);
            }
            C6426g.m4495a(fileReader);
        } catch (Exception e2) {
            e = e2;
            fileReader2 = fileReader;
            C6426g.m4484a(e);
            C6426g.m4495a(fileReader2);
            return stringBuffer;
        } catch (Throwable th2) {
            th = th2;
            fileReader2 = fileReader;
            C6426g.m4495a(fileReader2);
            throw th;
        }
        return stringBuffer;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m4180a(int i) {
        m4179a(i, 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m4179a(int i, int i2) {
        if (i2 != 0) {
            m4174a(C6429b.m4368c(), new RunnableC6424e(751, new Object[]{Integer.valueOf(i), Integer.valueOf(i2)}));
            return;
        }
        C6420a.m4539b("Add stat for type " + i + " with count 0!");
    }

    /* renamed from: a */
    private static void m4173a(String str, HashMap<String, Integer> hashMap, String str2) {
        try {
            C6429b.m4342x();
        } catch (Throwable th) {
            C6426g.m4484a(th);
        }
        try {
            File file = new File(str2);
            if (!file.exists()) {
                file.createNewFile();
            }
            StringBuffer m4177a = m4177a(file);
            if (C6426g.m4485a(m4177a)) {
                if (m4177a == null) {
                    m4177a = new StringBuffer();
                }
                m4177a.append("[");
                m4177a.append(str);
                m4177a.append("]\n");
            }
            boolean z = false;
            for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
                int intValue = entry.getValue().intValue();
                if (intValue > 0) {
                    String key = entry.getKey();
                    m4169a(m4177a, key, intValue + m4170a(m4177a, key));
                    z = true;
                }
            }
            if (!z) {
                return;
            }
            m4176a(file, m4177a);
        } catch (Throwable th2) {
            C6426g.m4484a(th2);
        }
    }

    /* renamed from: a */
    private static void m4169a(StringBuffer stringBuffer, String str, int i) {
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
    public static boolean m4178a(int i, Object[] objArr) {
        switch (i) {
            case 751:
                if (!f25987a && objArr == null) {
                    throw new AssertionError();
                }
                return m4165b(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue());
            case 752:
                if (!f25987a && objArr == null) {
                    throw new AssertionError();
                }
                return m4164b((String) objArr[0]);
            case 753:
                if (!f25987a && objArr == null) {
                    throw new AssertionError();
                }
                File file = new File((String) objArr[0]);
                if (!file.exists()) {
                    return false;
                }
                file.delete();
                return true;
            case 754:
                if (!f25987a && objArr == null) {
                    throw new AssertionError();
                }
                m4173a((String) objArr[0], (HashMap) objArr[1], (String) objArr[2]);
                return true;
            case 755:
                if (!f25987a && objArr == null) {
                    throw new AssertionError();
                }
                return m4157d((String) objArr[0]);
            case 756:
                if (!f25987a && objArr == null) {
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
    private static boolean m4176a(File file, StringBuffer stringBuffer) {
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
            C6426g.m4495a(fileWriter);
            return true;
        } catch (Exception e2) {
            e = e2;
            fileWriter2 = fileWriter;
            C6426g.m4484a(e);
            C6426g.m4495a(fileWriter2);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileWriter2 = fileWriter;
            C6426g.m4495a(fileWriter2);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m4175a(String str) {
        return m4174a(str, new RunnableC6424e(753, new Object[]{str}));
    }

    /* renamed from: a */
    private static boolean m4174a(String str, RunnableC6424e runnableC6424e) {
        return C6429b.m4382a(f25988b, str, runnableC6424e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m4172a(String str, boolean z) {
        if (C6427h.m4446a(z, "crash detail report")) {
            return false;
        }
        return m4174a(str, new RunnableC6424e(752, new Object[]{str}));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m4167b() {
        File[] m4365d = C6429b.m4365d();
        if (m4365d != null) {
            int i = 0;
            for (File file : m4365d) {
                if (m4175a(file.getAbsolutePath())) {
                    i++;
                }
            }
            return i;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m4163b(boolean z) {
        if (z) {
            return m4154e(C6429b.m4363e()) ? 1 : 0;
        }
        File[] m4361f = C6429b.m4361f();
        if (m4361f == null) {
            return 0;
        }
        int i = 0;
        for (File file : m4361f) {
            if (m4154e(file.getAbsolutePath())) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: b */
    public static void m4166b(int i) {
        if (i != 700) {
            return;
        }
        m4156d(false);
    }

    /* renamed from: b */
    private static boolean m4165b(int i, int i2) {
        try {
            C6429b.m4342x();
        } catch (Throwable th) {
            C6426g.m4484a(th);
        }
        try {
            String m4161c = m4161c(i);
            if (m4161c == null) {
                C6420a.m4540a("crashsdk", "Stat type not exists: " + i, null);
                return false;
            }
            File file = new File(C6429b.m4368c());
            if (!file.exists()) {
                file.createNewFile();
            }
            StringBuffer m4177a = m4177a(file);
            if (C6426g.m4485a(m4177a)) {
                if (m4177a == null) {
                    m4177a = new StringBuffer();
                }
                m4177a.append("[");
                m4177a.append(C6432e.m4226h());
                m4177a.append("]\n");
            }
            m4169a(m4177a, m4161c, m4170a(m4177a, m4161c) + i2);
            return m4176a(file, m4177a);
        } catch (Throwable th2) {
            C6426g.m4484a(th2);
            return false;
        }
    }

    /* renamed from: b */
    private static boolean m4164b(String str) {
        StringBuffer stringBuffer;
        File file = new File(str);
        StringBuffer m4177a = m4177a(file);
        if (C6426g.m4485a(m4177a)) {
            return false;
        }
        String m4171a = m4171a(m4177a);
        if (m4171a == null || m4171a.length() <= 0) {
            C6420a.m4540a("crashsdk", "reportCrashStatImpl: process name is invalid", null);
            return false;
        }
        SparseArray<String> m4155e = m4155e();
        HashMap hashMap = new HashMap();
        boolean m4140M = C6438g.m4140M();
        if (m4140M) {
            stringBuffer = new StringBuffer();
            stringBuffer.append("reportCrashStatImpl: processName: ");
            stringBuffer.append(m4171a + "\n");
        } else {
            stringBuffer = null;
        }
        int i = 0;
        boolean z = false;
        while (i < m4155e.size()) {
            try {
                int keyAt = m4155e.keyAt(i);
                String str2 = m4155e.get(keyAt);
                SparseArray<String> sparseArray = m4155e;
                int m4170a = m4170a(m4177a, str2);
                if (m4170a > 0) {
                    if (m4140M) {
                        stringBuffer.append("name: ");
                        stringBuffer.append(str2);
                        stringBuffer.append(", key: ");
                        stringBuffer.append(keyAt);
                        stringBuffer.append(", count: ");
                        stringBuffer.append(m4170a);
                        stringBuffer.append("\n");
                    }
                    C6427h.m4453a(m4171a, keyAt, m4170a);
                    hashMap.put(str2, Integer.valueOf(m4170a));
                    m4169a(m4177a, str2, 0);
                    z = true;
                }
                i++;
                m4155e = sparseArray;
            } catch (Throwable th) {
                if (z) {
                    m4176a(file, m4177a);
                    if (hashMap.size() > 0) {
                        String m4381a = C6429b.m4381a(str);
                        if (hashMap.size() > 0) {
                            if (C6426g.m4488a(m4171a)) {
                                C6420a.m4540a("crashsdk", "cacheReportedStatsForCallback: processName is null", null);
                            } else if (C6426g.m4488a(m4381a)) {
                                C6420a.m4540a("crashsdk", "cacheReportedStatsForCallback: callbackCacheFilePathName is null", null);
                            } else {
                                m4174a(m4381a, new RunnableC6424e(754, new Object[]{m4171a, hashMap, m4381a}));
                            }
                        }
                    }
                }
                throw th;
            }
        }
        if (m4140M) {
            C6420a.m4542a(stringBuffer.toString());
        }
        if (z) {
            m4176a(file, m4177a);
            if (hashMap.size() > 0) {
                String m4381a2 = C6429b.m4381a(str);
                if (hashMap.size() > 0) {
                    if (C6426g.m4488a(m4171a)) {
                        C6420a.m4540a("crashsdk", "cacheReportedStatsForCallback: processName is null", null);
                    } else if (C6426g.m4488a(m4381a2)) {
                        C6420a.m4540a("crashsdk", "cacheReportedStatsForCallback: callbackCacheFilePathName is null", null);
                    } else {
                        m4174a(m4381a2, new RunnableC6424e(754, new Object[]{m4171a, hashMap, m4381a2}));
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: c */
    private static String m4161c(int i) {
        String str;
        m4153f();
        SparseArray<String> sparseArray = f25989c;
        synchronized (sparseArray) {
            str = sparseArray.get(i);
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m4162c() {
        C6425f.m4504a(1, new RunnableC6424e(700), 3000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m4159c(boolean z) {
        if (C6438g.m4138O() && !C6429b.m4401L()) {
            C6432e.m4220j();
            if (!C6427h.m4432e()) {
                C6427h.m4447a(z);
            }
            if (!C6429b.m4407F()) {
                return;
            }
            m4156d(z);
            m4172a(C6429b.m4368c(), z);
            C6427h.m4438b(z);
        }
    }

    /* renamed from: c */
    private static boolean m4160c(String str) {
        if (!C6426g.m4488a(str) && new File(str).exists()) {
            return m4174a(str, new RunnableC6424e(755, new Object[]{str}));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004a A[Catch: all -> 0x0056, TryCatch #0 {, blocks: (B:8:0x0008, B:10:0x000c, B:12:0x000e, B:14:0x0016, B:16:0x0018, B:18:0x0020, B:20:0x002a, B:23:0x004a, B:24:0x004d, B:25:0x0054, B:27:0x0031, B:29:0x0037, B:31:0x0042), top: B:7:0x0008 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m4156d(boolean z) {
        if (f25991e) {
            return;
        }
        synchronized (f25990d) {
            if (f25991e) {
                return;
            }
            if (C6427h.m4446a(z, "crash detail")) {
                return;
            }
            boolean z2 = false;
            if (!C6429b.m4347s()) {
                if (C6429b.m4346t()) {
                    m4179a(101, 1);
                    if (C6429b.m4348r()) {
                        m4179a(43, 1);
                    }
                }
                if (z2) {
                    m4179a(1, 1);
                }
                m4179a(100, 1);
                f25991e = true;
            }
            m4179a(2, 1);
            if (C6429b.m4348r()) {
                m4179a(42, 1);
            }
            z2 = true;
            if (z2) {
            }
            m4179a(100, 1);
            f25991e = true;
        }
    }

    /* renamed from: d */
    private static boolean m4157d(String str) {
        if (f25987a || str != null) {
            File file = new File(str);
            StringBuffer m4177a = m4177a(file);
            if (C6426g.m4485a(m4177a)) {
                return false;
            }
            String m4171a = m4171a(m4177a);
            StringBuffer stringBuffer = null;
            if (m4171a == null || m4171a.length() <= 0) {
                C6420a.m4540a("crashsdk", "notifyStatsDetailImpl: process name is invalid", null);
                return false;
            }
            SparseArray<String> m4155e = m4155e();
            boolean m4140M = C6438g.m4140M();
            if (m4140M) {
                stringBuffer = new StringBuffer();
                stringBuffer.append("notifyStatsDetailImpl: processName: ");
                stringBuffer.append(m4171a + "\n");
            }
            boolean z = false;
            for (int i = 0; i < m4155e.size(); i++) {
                try {
                    int keyAt = m4155e.keyAt(i);
                    String str2 = m4155e.get(keyAt);
                    int m4170a = m4170a(m4177a, str2);
                    if (m4170a > 0) {
                        if (m4140M) {
                            stringBuffer.append("name: ");
                            stringBuffer.append(str2);
                            stringBuffer.append(", key: ");
                            stringBuffer.append(keyAt);
                            stringBuffer.append(", count: ");
                            stringBuffer.append(m4170a);
                            stringBuffer.append("\n");
                        }
                        C6431d.m4334a(m4171a, keyAt, m4170a);
                        m4169a(m4177a, str2, 0);
                        z = true;
                    }
                } finally {
                    if (z) {
                        m4176a(file, m4177a);
                    }
                }
            }
            if (m4140M) {
                C6420a.m4542a(stringBuffer.toString());
            }
            if (z) {
                C6431d.m4334a(m4171a, (int) CrashStatKey.STATS_REPORT_FINISHED, 0);
            }
            return z;
        }
        throw new AssertionError();
    }

    /* renamed from: d */
    private static char[] m4158d() {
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
    private static SparseArray<String> m4155e() {
        SparseArray<String> clone;
        m4153f();
        SparseArray<String> sparseArray = f25989c;
        synchronized (sparseArray) {
            clone = sparseArray.clone();
        }
        return clone;
    }

    /* renamed from: e */
    private static boolean m4154e(String str) {
        if (!C6426g.m4488a(str) && new File(str).exists()) {
            return m4174a(str, new RunnableC6424e(756, new Object[]{str}));
        }
        return false;
    }

    /* renamed from: f */
    private static void m4153f() {
        SparseArray<String> sparseArray = f25989c;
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
