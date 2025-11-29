package p063c.p064a.p065a.p066a.p072f;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Log;
import com.alibaba.android.arouter.facade.template.ILogger;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p063c.p064a.p065a.p066a.p070d.C1377a;
import p063c.p064a.p065a.p066a.p071e.C1384b;

/* renamed from: c.a.a.a.f.a */
/* loaded from: classes.dex */
public class C1388a {

    /* renamed from: a */
    private static final String f6486a = "code_cache" + File.separator + "secondary-dexes";

    /* renamed from: c.a.a.a.f.a$a */
    /* loaded from: classes.dex */
    static class RunnableC1389a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f6487a;

        /* renamed from: b */
        final /* synthetic */ String f6488b;

        /* renamed from: c */
        final /* synthetic */ Set f6489c;

        /* renamed from: d */
        final /* synthetic */ CountDownLatch f6490d;

        RunnableC1389a(String str, String str2, Set set, CountDownLatch countDownLatch) {
            this.f6487a = str;
            this.f6488b = str2;
            this.f6489c = set;
            this.f6490d = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            DexFile dexFile = null;
            try {
                if (this.f6487a.endsWith(".zip")) {
                    String str = this.f6487a;
                    dexFile = DexFile.loadDex(str, this.f6487a + ".tmp", 0);
                } else {
                    dexFile = new DexFile(this.f6487a);
                }
                Enumeration<String> entries = dexFile.entries();
                while (entries.hasMoreElements()) {
                    String nextElement = entries.nextElement();
                    if (nextElement.startsWith(this.f6488b)) {
                        this.f6489c.add(nextElement);
                    }
                }
            } catch (Throwable th) {
                try {
                    Log.e("ARouter", "Scan map file in dex files made error.", th);
                } finally {
                    if (dexFile != null) {
                        try {
                            dexFile.close();
                        } catch (Throwable unused) {
                        }
                    }
                    this.f6490d.countDown();
                }
            }
        }
    }

    /* renamed from: a */
    public static Set<String> m20831a(Context context, String str) {
        HashSet hashSet = new HashSet();
        List<String> m20829c = m20829c(context);
        CountDownLatch countDownLatch = new CountDownLatch(m20829c.size());
        for (String str2 : m20829c) {
            C1384b.m20832a().execute(new RunnableC1389a(str2, str, hashSet, countDownLatch));
        }
        countDownLatch.await();
        Log.d(ILogger.defaultTag, "Filter " + hashSet.size() + " classes by packageName <" + str + ">");
        return hashSet;
    }

    /* renamed from: b */
    private static SharedPreferences m20830b(Context context) {
        return context.getSharedPreferences("multidex.version", Build.VERSION.SDK_INT < 11 ? 0 : 4);
    }

    /* renamed from: c */
    public static List<String> m20829c(Context context) {
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
        File file = new File(applicationInfo.sourceDir);
        ArrayList arrayList = new ArrayList();
        arrayList.add(applicationInfo.sourceDir);
        String str = file.getName() + ".classes";
        if (!m20828d()) {
            int i = m20830b(context).getInt("dex.number", 1);
            File file2 = new File(applicationInfo.dataDir, f6486a);
            for (int i2 = 2; i2 <= i; i2++) {
                File file3 = new File(file2, str + i2 + ".zip");
                if (!file3.isFile()) {
                    throw new IOException("Missing extracted secondary dex file '" + file3.getPath() + "'");
                }
                arrayList.add(file3.getAbsolutePath());
            }
        }
        if (C1377a.m20853b()) {
            arrayList.addAll(m20826f(applicationInfo));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004e, code lost:
        if (r2 < 1) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001b, code lost:
        if (java.lang.Integer.valueOf(java.lang.System.getProperty("ro.build.version.sdk")).intValue() >= 21) goto L7;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m20828d() {
        boolean z = false;
        String str = null;
        if (!m20827e()) {
            str = "'Android'";
            String property = System.getProperty("java.vm.version");
            if (property != null) {
                Matcher matcher = Pattern.compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(property);
                if (matcher.matches()) {
                    int parseInt = Integer.parseInt(matcher.group(1));
                    int parseInt2 = Integer.parseInt(matcher.group(2));
                    if (parseInt <= 2) {
                        if (parseInt == 2) {
                        }
                    }
                    z = true;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("VM with name ");
            sb.append(str);
            sb.append(!z ? " has multidex support" : " does not have multidex support");
            Log.i(ILogger.defaultTag, sb.toString());
            return z;
        }
        str = "'YunOS'";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("VM with name ");
        sb2.append(str);
        sb2.append(!z ? " has multidex support" : " does not have multidex support");
        Log.i(ILogger.defaultTag, sb2.toString());
        return z;
    }

    /* renamed from: e */
    private static boolean m20827e() {
        try {
            String property = System.getProperty("ro.yunos.version");
            String property2 = System.getProperty("java.vm.name");
            if (property2 == null || !property2.toLowerCase().contains("lemur")) {
                if (property == null) {
                    return false;
                }
                if (property.trim().length() <= 0) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: f */
    private static List<String> m20826f(ApplicationInfo applicationInfo) {
        File[] listFiles;
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT < 21 || (strArr = applicationInfo.splitSourceDirs) == null) {
            try {
                File file = new File((String) Class.forName("com.android.tools.fd.runtime.Paths").getMethod("getDexFileDirectory", String.class).invoke(null, applicationInfo.packageName));
                if (file.exists() && file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        if (file2 != null && file2.exists() && file2.isFile() && file2.getName().endsWith(".dex")) {
                            arrayList.add(file2.getAbsolutePath());
                        }
                    }
                    Log.d(ILogger.defaultTag, "Found InstantRun support");
                }
            } catch (Exception e) {
                Log.e(ILogger.defaultTag, "InstantRun support error, " + e.getMessage());
            }
        } else {
            arrayList.addAll(Arrays.asList(strArr));
            Log.d(ILogger.defaultTag, "Found InstantRun support");
        }
        return arrayList;
    }
}
