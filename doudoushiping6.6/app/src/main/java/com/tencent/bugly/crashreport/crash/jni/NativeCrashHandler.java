package com.tencent.bugly.crashreport.crash.jni;

import android.annotation.SuppressLint;
import android.content.Context;
import com.tencent.bugly.Bugly;
import com.tencent.bugly.crashreport.AbstractC12201a;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.C12229b;
import com.tencent.bugly.crashreport.crash.C12231c;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.C12294w;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12300z;
import com.tencent.smtt.utils.TbsLog;
import com.umeng.socialize.net.dplus.p431a.C16399a;
import java.io.File;

/* loaded from: classes5.dex */
public class NativeCrashHandler implements AbstractC12201a {

    /* renamed from: a */
    private static NativeCrashHandler f41676a = null;

    /* renamed from: l */
    private static boolean f41677l = false;

    /* renamed from: m */
    private static boolean f41678m = false;

    /* renamed from: o */
    private static boolean f41679o = true;

    /* renamed from: b */
    private final Context f41680b;

    /* renamed from: c */
    private final C12213a f41681c;

    /* renamed from: d */
    private final C12294w f41682d;

    /* renamed from: e */
    private NativeExceptionHandler f41683e;

    /* renamed from: f */
    private String f41684f;

    /* renamed from: g */
    private final boolean f41685g;

    /* renamed from: h */
    private boolean f41686h = false;

    /* renamed from: i */
    private boolean f41687i = false;

    /* renamed from: j */
    private boolean f41688j = false;

    /* renamed from: k */
    private boolean f41689k = false;

    /* renamed from: n */
    private C12229b f41690n;

    protected native boolean appendNativeLog(String str, String str2, String str3);

    protected native boolean appendWholeNativeLog(String str);

    protected native String getNativeKeyValueList();

    protected native String getNativeLog();

    protected native boolean putNativeKeyValue(String str, String str2);

    protected native String regist(String str, boolean z, int i);

    protected native String removeNativeKeyValue(String str);

    protected native void setNativeInfo(int i, String str);

    protected native void testCrash();

    protected native String unregist();

    @SuppressLint({"SdCardPath"})
    private NativeCrashHandler(Context context, C12213a aVar, C12229b bVar, C12294w wVar, boolean z, String str) {
        this.f41680b = C12300z.m30546a(context);
        try {
            if (C12300z.m30532a(str)) {
                str = context.getDir("bugly", 0).getAbsolutePath();
            }
        } catch (Throwable unused) {
            str = C16399a.f51338a + C12213a.m30993a(context).f41436c + "/app_bugly";
        }
        this.f41690n = bVar;
        this.f41684f = str;
        this.f41681c = aVar;
        this.f41682d = wVar;
        this.f41685g = z;
        this.f41683e = new C12241a(context, aVar, bVar, C12216a.m30917a());
    }

    public static synchronized NativeCrashHandler getInstance(Context context, C12213a aVar, C12229b bVar, C12216a aVar2, C12294w wVar, boolean z, String str) {
        NativeCrashHandler nativeCrashHandler;
        synchronized (NativeCrashHandler.class) {
            if (f41676a == null) {
                f41676a = new NativeCrashHandler(context, aVar, bVar, wVar, z, str);
            }
            nativeCrashHandler = f41676a;
        }
        return nativeCrashHandler;
    }

    public static synchronized NativeCrashHandler getInstance() {
        NativeCrashHandler nativeCrashHandler;
        synchronized (NativeCrashHandler.class) {
            nativeCrashHandler = f41676a;
        }
        return nativeCrashHandler;
    }

    public synchronized String getDumpFilePath() {
        return this.f41684f;
    }

    public synchronized void setDumpFilePath(String str) {
        this.f41684f = str;
    }

    public static void setShouldHandleInJava(boolean z) {
        f41679o = z;
        NativeCrashHandler nativeCrashHandler = f41676a;
        if (nativeCrashHandler != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(z);
            nativeCrashHandler.m30809a(TbsLog.TBSLOG_CODE_SDK_INIT, sb.toString());
        }
    }

    public static boolean isShouldHandleInJava() {
        return f41679o;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:13|(1:15)(16:17|(1:19)|66|20|(1:22)|23|(1:25)|26|(1:28)(1:29)|30|(1:32)(1:33)|34|(1:36)|37|38|39)|16|66|20|(0)|23|(0)|26|(0)(0)|30|(0)(0)|34|(0)|37|38|39) */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f A[Catch: Throwable -> 0x008d, TryCatch #0 {Throwable -> 0x008d, blocks: (B:20:0x0075, B:22:0x007f, B:23:0x0081, B:25:0x008b), top: B:66:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b A[Catch: Throwable -> 0x008d, TRY_LEAVE, TryCatch #0 {Throwable -> 0x008d, blocks: (B:20:0x0075, B:22:0x007f, B:23:0x0081, B:25:0x008b), top: B:66:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0091 A[Catch: Throwable -> 0x00f2, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0006, B:8:0x000f, B:40:0x00fb, B:59:0x01c6, B:11:0x0015, B:13:0x001d, B:15:0x004f, B:16:0x005c, B:17:0x0061, B:19:0x0067, B:26:0x008d, B:28:0x0091, B:29:0x0099, B:30:0x00a0, B:32:0x00a4, B:33:0x00ac, B:34:0x00b3, B:36:0x00cb, B:37:0x00e1), top: B:68:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099 A[Catch: Throwable -> 0x00f2, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0006, B:8:0x000f, B:40:0x00fb, B:59:0x01c6, B:11:0x0015, B:13:0x001d, B:15:0x004f, B:16:0x005c, B:17:0x0061, B:19:0x0067, B:26:0x008d, B:28:0x0091, B:29:0x0099, B:30:0x00a0, B:32:0x00a4, B:33:0x00ac, B:34:0x00b3, B:36:0x00cb, B:37:0x00e1), top: B:68:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a4 A[Catch: Throwable -> 0x00f2, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0006, B:8:0x000f, B:40:0x00fb, B:59:0x01c6, B:11:0x0015, B:13:0x001d, B:15:0x004f, B:16:0x005c, B:17:0x0061, B:19:0x0067, B:26:0x008d, B:28:0x0091, B:29:0x0099, B:30:0x00a0, B:32:0x00a4, B:33:0x00ac, B:34:0x00b3, B:36:0x00cb, B:37:0x00e1), top: B:68:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac A[Catch: Throwable -> 0x00f2, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0006, B:8:0x000f, B:40:0x00fb, B:59:0x01c6, B:11:0x0015, B:13:0x001d, B:15:0x004f, B:16:0x005c, B:17:0x0061, B:19:0x0067, B:26:0x008d, B:28:0x0091, B:29:0x0099, B:30:0x00a0, B:32:0x00a4, B:33:0x00ac, B:34:0x00b3, B:36:0x00cb, B:37:0x00e1), top: B:68:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb A[Catch: Throwable -> 0x00f2, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0006, B:8:0x000f, B:40:0x00fb, B:59:0x01c6, B:11:0x0015, B:13:0x001d, B:15:0x004f, B:16:0x005c, B:17:0x0061, B:19:0x0067, B:26:0x008d, B:28:0x0091, B:29:0x0099, B:30:0x00a0, B:32:0x00a4, B:33:0x00ac, B:34:0x00b3, B:36:0x00cb, B:37:0x00e1), top: B:68:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void m30805a(boolean r11) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler.m30805a(boolean):void");
    }

    public synchronized void startNativeMonitor() {
        if (!this.f41687i && !this.f41686h) {
            String str = "Bugly";
            boolean z = !C12300z.m30532a(this.f41681c.f41447n);
            str = this.f41681c.f41447n;
            if (!z) {
                this.f41681c.getClass();
            }
            this.f41687i = m30806a(str, z);
            if (this.f41687i || this.f41686h) {
                m30805a(this.f41685g);
                if (f41677l) {
                    setNativeAppVersion(this.f41681c.f41444k);
                    setNativeAppChannel(this.f41681c.f41446m);
                    setNativeAppPackage(this.f41681c.f41436c);
                    setNativeUserId(this.f41681c.m30975g());
                    setNativeIsAppForeground(this.f41681c.m30995a());
                    setNativeLaunchTime(this.f41681c.f41407a);
                }
                return;
            }
            return;
        }
        m30805a(this.f41685g);
    }

    public void checkUploadRecordCrash() {
        this.f41682d.m30583a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                if (!C12300z.m30543a(NativeCrashHandler.this.f41680b, "native_record_lock", 10000L)) {
                    C12296x.m30576a("[Native] Failed to lock file for handling native crash record.", new Object[0]);
                    return;
                }
                if (!NativeCrashHandler.f41679o) {
                    NativeCrashHandler.this.m30809a(TbsLog.TBSLOG_CODE_SDK_INIT, Bugly.SDK_IS_DEV);
                }
                CrashDetailBean a = C12242b.m30797a(NativeCrashHandler.this.f41680b, NativeCrashHandler.this.f41684f, NativeCrashHandler.this.f41683e);
                if (a != null) {
                    C12296x.m30576a("[Native] Get crash from native record.", new Object[0]);
                    if (!NativeCrashHandler.this.f41690n.m30874a(a)) {
                        NativeCrashHandler.this.f41690n.m30873a(a, 3000L, false);
                    }
                    C12242b.m30791a(false, NativeCrashHandler.this.f41684f);
                }
                NativeCrashHandler.this.m30810a();
                C12300z.m30518b(NativeCrashHandler.this.f41680b, "native_record_lock");
            }
        });
    }

    /* renamed from: a */
    private static boolean m30806a(String str, boolean z) {
        Throwable th;
        boolean z2;
        try {
            C12296x.m30576a("[Native] Trying to load so: %s", str);
            if (z) {
                System.load(str);
            } else {
                System.loadLibrary(str);
            }
            try {
                C12296x.m30576a("[Native] Successfully loaded SO: %s", str);
                return true;
            } catch (Throwable th2) {
                th = th2;
                z2 = true;
                C12296x.m30570d(th.getMessage(), new Object[0]);
                C12296x.m30570d("[Native] Failed to load so: %s", str);
                return z2;
            }
        } catch (Throwable th3) {
            th = th3;
            z2 = false;
        }
    }

    /* renamed from: c */
    private synchronized void m30801c() {
        if (!this.f41688j) {
            C12296x.m30570d("[Native] Native crash report has already unregistered.", new Object[0]);
        } else if (unregist() != null) {
            C12296x.m30576a("[Native] Successfully closed native crash report.", new Object[0]);
            this.f41688j = false;
        } else {
            C12300z.m30529a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "enableHandler", null, new Class[]{Boolean.TYPE}, new Object[]{false});
            this.f41688j = false;
            C12296x.m30576a("[Native] Successfully closed native crash report.", new Object[0]);
        }
    }

    public void testNativeCrash() {
        if (!this.f41687i) {
            C12296x.m30570d("[Native] Bugly SO file has not been load.", new Object[0]);
        } else {
            testCrash();
        }
    }

    public void testNativeCrash(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        sb.append(z);
        m30809a(16, sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z2);
        m30809a(17, sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(z3);
        m30809a(18, sb3.toString());
        testNativeCrash();
    }

    public NativeExceptionHandler getNativeExceptionHandler() {
        return this.f41683e;
    }

    /* renamed from: a */
    protected final void m30810a() {
        long b = C12300z.m30521b() - C12231c.f41608g;
        long b2 = C12300z.m30521b() + 86400000;
        File file = new File(this.f41684f);
        if (file.exists() && file.isDirectory()) {
            try {
                File[] listFiles = file.listFiles();
                if (!(listFiles == null || listFiles.length == 0)) {
                    int i = 0;
                    int i2 = 0;
                    for (File file2 : listFiles) {
                        long lastModified = file2.lastModified();
                        if (lastModified < b || lastModified >= b2) {
                            C12296x.m30576a("[Native] Delete record file: %s", file2.getAbsolutePath());
                            i++;
                            if (file2.delete()) {
                                i2++;
                            }
                        }
                    }
                    C12296x.m30571c("[Native] Number of record files overdue: %d, has deleted: %d", Integer.valueOf(i), Integer.valueOf(i2));
                }
            } catch (Throwable th) {
                C12296x.m30575a(th);
            }
        }
    }

    public void removeEmptyNativeRecordFiles() {
        C12242b.m30788c(this.f41684f);
    }

    /* renamed from: b */
    private synchronized void m30802b(boolean z) {
        if (z) {
            startNativeMonitor();
        } else {
            m30801c();
        }
    }

    public synchronized boolean isUserOpened() {
        return this.f41689k;
    }

    /* renamed from: c */
    private synchronized void m30799c(boolean z) {
        if (this.f41689k != z) {
            C12296x.m30576a("user change native %b", Boolean.valueOf(z));
            this.f41689k = z;
        }
    }

    public synchronized void setUserOpened(boolean z) {
        m30799c(z);
        boolean isUserOpened = isUserOpened();
        C12216a a = C12216a.m30917a();
        if (a != null) {
            isUserOpened = isUserOpened && a.m30907c().f41471g;
        }
        if (isUserOpened != this.f41688j) {
            C12296x.m30576a("native changed to %b", Boolean.valueOf(isUserOpened));
            m30802b(isUserOpened);
        }
    }

    public synchronized void onStrategyChanged(StrategyBean strategyBean) {
        if (strategyBean != null) {
            if (strategyBean.f41471g != this.f41688j) {
                C12296x.m30570d("server native changed to %b", Boolean.valueOf(strategyBean.f41471g));
            }
        }
        boolean z = C12216a.m30917a().m30907c().f41471g && this.f41689k;
        if (z != this.f41688j) {
            C12296x.m30576a("native changed to %b", Boolean.valueOf(z));
            m30802b(z);
        }
    }

    public boolean appendLogToNative(String str, String str2, String str3) {
        if (!((!this.f41686h && !this.f41687i) || !f41677l || str == null || str2 == null || str3 == null)) {
            try {
                if (this.f41687i) {
                    return appendNativeLog(str, str2, str3);
                }
                Boolean bool = (Boolean) C12300z.m30529a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "appendNativeLog", null, new Class[]{String.class, String.class, String.class}, new Object[]{str, str2, str3});
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            } catch (UnsatisfiedLinkError unused) {
                f41677l = false;
            } catch (Throwable th) {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
                return false;
            }
        }
        return false;
    }

    public String getLogFromNative() {
        if ((!this.f41686h && !this.f41687i) || !f41677l) {
            return null;
        }
        try {
            if (this.f41687i) {
                return getNativeLog();
            }
            return (String) C12300z.m30529a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "getNativeLog", null, null, null);
        } catch (UnsatisfiedLinkError unused) {
            f41677l = false;
            return null;
        } catch (Throwable th) {
            if (!C12296x.m30575a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public boolean putKeyValueToNative(String str, String str2) {
        if ((this.f41686h || this.f41687i) && f41677l && str != null && str2 != null) {
            try {
                if (this.f41687i) {
                    return putNativeKeyValue(str, str2);
                }
                Boolean bool = (Boolean) C12300z.m30529a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "putNativeKeyValue", null, new Class[]{String.class, String.class}, new Object[]{str, str2});
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            } catch (UnsatisfiedLinkError unused) {
                f41677l = false;
            } catch (Throwable th) {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m30809a(int i, String str) {
        if (this.f41687i && f41678m) {
            try {
                setNativeInfo(i, str);
                return true;
            } catch (UnsatisfiedLinkError unused) {
                f41678m = false;
            } catch (Throwable th) {
                if (!C12296x.m30575a(th)) {
                    th.printStackTrace();
                }
                return false;
            }
        }
        return false;
    }

    public boolean filterSigabrtSysLog() {
        return m30809a(TbsLog.TBSLOG_CODE_SDK_LOAD_ERROR, "true");
    }

    public boolean setNativeAppVersion(String str) {
        return m30809a(10, str);
    }

    public boolean setNativeAppChannel(String str) {
        return m30809a(12, str);
    }

    public boolean setNativeAppPackage(String str) {
        return m30809a(13, str);
    }

    public boolean setNativeUserId(String str) {
        return m30809a(11, str);
    }

    @Override // com.tencent.bugly.crashreport.AbstractC12201a
    public boolean setNativeIsAppForeground(boolean z) {
        return m30809a(14, z ? "true" : Bugly.SDK_IS_DEV);
    }

    public boolean setNativeLaunchTime(long j) {
        try {
            return m30809a(15, String.valueOf(j));
        } catch (NumberFormatException e) {
            if (C12296x.m30575a(e)) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }
}
