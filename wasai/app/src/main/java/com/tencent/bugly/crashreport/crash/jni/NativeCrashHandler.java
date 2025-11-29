package com.tencent.bugly.crashreport.crash.jni;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import cn.jiguang.internal.JConstants;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.tencent.bugly.BUGLY;
import com.tencent.bugly.crashreport.AbstractC3876a;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.C3908b;
import com.tencent.bugly.crashreport.crash.C3910c;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.proguard.C3969w;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3975z;
import java.io.File;

/* compiled from: BUGLY */
/* loaded from: classes.dex */
public class NativeCrashHandler implements AbstractC3876a {

    /* renamed from: a */
    private static NativeCrashHandler f18341a = null;

    /* renamed from: b */
    private static int f18342b = 1;

    /* renamed from: m */
    private static boolean f18343m = false;

    /* renamed from: n */
    private static boolean f18344n = false;

    /* renamed from: p */
    private static boolean f18345p = true;

    /* renamed from: c */
    private final Context f18346c;

    /* renamed from: d */
    private final C3888a f18347d;

    /* renamed from: e */
    private final C3969w f18348e;

    /* renamed from: f */
    private NativeExceptionHandler f18349f;

    /* renamed from: g */
    private String f18350g;

    /* renamed from: h */
    private final boolean f18351h;

    /* renamed from: i */
    private boolean f18352i = false;

    /* renamed from: j */
    private boolean f18353j = false;

    /* renamed from: k */
    private boolean f18354k = false;

    /* renamed from: l */
    private boolean f18355l = false;

    /* renamed from: o */
    private C3908b f18356o;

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
    private NativeCrashHandler(Context context, C3888a aVar, C3908b bVar, C3969w wVar, boolean z, String str) {
        this.f18346c = C3975z.m5843a(context);
        try {
            if (C3975z.m5828a(str)) {
                str = context.getDir("bugly", 0).getAbsolutePath();
            }
        } catch (Throwable unused) {
            str = "/data/data/" + C3888a.m6262a(context).f18101c + "/app_bugly";
        }
        this.f18356o = bVar;
        this.f18350g = str;
        this.f18347d = aVar;
        this.f18348e = wVar;
        this.f18351h = z;
        this.f18349f = new C3920a(context, aVar, bVar, C3891a.m6196a());
    }

    public static synchronized NativeCrashHandler getInstance(Context context, C3888a aVar, C3908b bVar, C3891a aVar2, C3969w wVar, boolean z, String str) {
        NativeCrashHandler nativeCrashHandler;
        synchronized (NativeCrashHandler.class) {
            if (f18341a == null) {
                f18341a = new NativeCrashHandler(context, aVar, bVar, wVar, z, str);
            }
            nativeCrashHandler = f18341a;
        }
        return nativeCrashHandler;
    }

    public static synchronized NativeCrashHandler getInstance() {
        NativeCrashHandler nativeCrashHandler;
        synchronized (NativeCrashHandler.class) {
            nativeCrashHandler = f18341a;
        }
        return nativeCrashHandler;
    }

    public synchronized String getDumpFilePath() {
        return this.f18350g;
    }

    public synchronized void setDumpFilePath(String str) {
        this.f18350g = str;
    }

    public static void setShouldHandleInJava(boolean z) {
        f18345p = z;
        NativeCrashHandler nativeCrashHandler = f18341a;
        if (nativeCrashHandler != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(z);
            nativeCrashHandler.m6081a(GLMapStaticValue.MAPRENDER_CAN_STOP_AND_FULLSCREEN_RENDEROVER, sb.toString());
        }
    }

    public static boolean isShouldHandleInJava() {
        return f18345p;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:13|(1:15)(16:17|(1:19)|66|20|(1:22)|23|(1:25)|26|(1:28)(1:29)|30|(1:32)(1:33)|34|(1:36)|37|38|39)|16|66|20|(0)|23|(0)|26|(0)(0)|30|(0)(0)|34|(0)|37|38|39) */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081 A[Catch: Throwable -> 0x008f, TryCatch #0 {Throwable -> 0x008f, blocks: (B:20:0x0077, B:22:0x0081, B:23:0x0083, B:25:0x008d), top: B:66:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008d A[Catch: Throwable -> 0x008f, TRY_LEAVE, TryCatch #0 {Throwable -> 0x008f, blocks: (B:20:0x0077, B:22:0x0081, B:23:0x0083, B:25:0x008d), top: B:66:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0093 A[Catch: Throwable -> 0x00f4, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0006, B:8:0x000f, B:40:0x00fd, B:59:0x01c8, B:11:0x0015, B:13:0x001f, B:15:0x0051, B:16:0x005e, B:17:0x0063, B:19:0x0069, B:26:0x008f, B:28:0x0093, B:29:0x009b, B:30:0x00a2, B:32:0x00a6, B:33:0x00ae, B:34:0x00b5, B:36:0x00cd, B:37:0x00e3), top: B:68:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b A[Catch: Throwable -> 0x00f4, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0006, B:8:0x000f, B:40:0x00fd, B:59:0x01c8, B:11:0x0015, B:13:0x001f, B:15:0x0051, B:16:0x005e, B:17:0x0063, B:19:0x0069, B:26:0x008f, B:28:0x0093, B:29:0x009b, B:30:0x00a2, B:32:0x00a6, B:33:0x00ae, B:34:0x00b5, B:36:0x00cd, B:37:0x00e3), top: B:68:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6 A[Catch: Throwable -> 0x00f4, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0006, B:8:0x000f, B:40:0x00fd, B:59:0x01c8, B:11:0x0015, B:13:0x001f, B:15:0x0051, B:16:0x005e, B:17:0x0063, B:19:0x0069, B:26:0x008f, B:28:0x0093, B:29:0x009b, B:30:0x00a2, B:32:0x00a6, B:33:0x00ae, B:34:0x00b5, B:36:0x00cd, B:37:0x00e3), top: B:68:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ae A[Catch: Throwable -> 0x00f4, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0006, B:8:0x000f, B:40:0x00fd, B:59:0x01c8, B:11:0x0015, B:13:0x001f, B:15:0x0051, B:16:0x005e, B:17:0x0063, B:19:0x0069, B:26:0x008f, B:28:0x0093, B:29:0x009b, B:30:0x00a2, B:32:0x00a6, B:33:0x00ae, B:34:0x00b5, B:36:0x00cd, B:37:0x00e3), top: B:68:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cd A[Catch: Throwable -> 0x00f4, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0006, B:8:0x000f, B:40:0x00fd, B:59:0x01c8, B:11:0x0015, B:13:0x001f, B:15:0x0051, B:16:0x005e, B:17:0x0063, B:19:0x0069, B:26:0x008f, B:28:0x0093, B:29:0x009b, B:30:0x00a2, B:32:0x00a6, B:33:0x00ae, B:34:0x00b5, B:36:0x00cd, B:37:0x00e3), top: B:68:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void m6077a(boolean r11) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler.m6077a(boolean):void");
    }

    public synchronized void startNativeMonitor() {
        if (!this.f18353j && !this.f18352i) {
            String str = "Bugly";
            boolean z = !C3975z.m5828a(this.f18347d.f18111m);
            str = this.f18347d.f18111m;
            if (!z) {
                this.f18347d.getClass();
            }
            this.f18353j = m6078a(str, z);
            if (this.f18353j || this.f18352i) {
                m6077a(this.f18351h);
                if (f18343m) {
                    setNativeAppVersion(this.f18347d.f18108j);
                    setNativeAppChannel(this.f18347d.f18110l);
                    setNativeAppPackage(this.f18347d.f18101c);
                    setNativeUserId(this.f18347d.m6244g());
                    setNativeIsAppForeground(this.f18347d.m6264a());
                    setNativeLaunchTime(this.f18347d.f18084a);
                }
                return;
            }
            return;
        }
        m6077a(this.f18351h);
    }

    public void checkUploadRecordCrash() {
        this.f18348e.m5878a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                if (!C3975z.m5840a(NativeCrashHandler.this.f18346c, "native_record_lock", 10000L)) {
                    C3971x.m5871a("[Native] Failed to lock file for handling native crash record.", new Object[0]);
                    return;
                }
                if (!NativeCrashHandler.f18345p) {
                    NativeCrashHandler.this.m6081a(GLMapStaticValue.MAPRENDER_CAN_STOP_AND_FULLSCREEN_RENDEROVER, BUGLY.SDK_IS_DEV);
                }
                CrashDetailBean a = C3921b.m6069a(NativeCrashHandler.this.f18346c, NativeCrashHandler.this.f18350g, NativeCrashHandler.this.f18349f);
                if (a != null) {
                    C3971x.m5871a("[Native] Get crash from native record.", new Object[0]);
                    if (!NativeCrashHandler.this.f18356o.m6148a(a)) {
                        NativeCrashHandler.this.f18356o.m6147a(a, 3000L, false);
                    }
                    C3921b.m6063a(false, NativeCrashHandler.this.f18350g);
                }
                NativeCrashHandler.this.m6082a();
                C3975z.m5817b(NativeCrashHandler.this.f18346c, "native_record_lock");
            }
        });
    }

    /* renamed from: a */
    private static boolean m6078a(String str, boolean z) {
        Throwable th;
        boolean z2;
        try {
            C3971x.m5871a("[Native] Trying to load so: %s", str);
            if (z) {
                System.load(str);
            } else {
                System.loadLibrary(str);
            }
            try {
                C3971x.m5871a("[Native] Successfully loaded SO: %s", str);
                return true;
            } catch (Throwable th2) {
                th = th2;
                z2 = true;
                C3971x.m5865d(th.getMessage(), new Object[0]);
                C3971x.m5865d("[Native] Failed to load so: %s", str);
                return z2;
            }
        } catch (Throwable th3) {
            th = th3;
            z2 = false;
        }
    }

    /* renamed from: c */
    private synchronized void m6073c() {
        if (!this.f18354k) {
            C3971x.m5865d("[Native] Native crash report has already unregistered.", new Object[0]);
        } else if (unregist() != null) {
            C3971x.m5871a("[Native] Successfully closed native crash report.", new Object[0]);
            this.f18354k = false;
        } else {
            C3975z.m5825a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "enableHandler", null, new Class[]{Boolean.TYPE}, new Object[]{false});
            this.f18354k = false;
            C3971x.m5871a("[Native] Successfully closed native crash report.", new Object[0]);
        }
    }

    public void testNativeCrash() {
        if (!this.f18353j) {
            C3971x.m5865d("[Native] Bugly SO file has not been load.", new Object[0]);
        } else {
            testCrash();
        }
    }

    public void testNativeCrash(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        sb.append(z);
        m6081a(16, sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z2);
        m6081a(17, sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(z3);
        m6081a(18, sb3.toString());
        testNativeCrash();
    }

    public void dumpAnrNativeStack() {
        m6081a(19, "1");
    }

    public NativeExceptionHandler getNativeExceptionHandler() {
        return this.f18349f;
    }

    /* renamed from: a */
    protected final void m6082a() {
        long b = C3975z.m5819b() - C3910c.f18273g;
        long b2 = C3975z.m5819b() + JConstants.DAY;
        File file = new File(this.f18350g);
        if (file.exists() && file.isDirectory()) {
            try {
                File[] listFiles = file.listFiles();
                if (!(listFiles == null || listFiles.length == 0)) {
                    int i = 0;
                    int i2 = 0;
                    for (File file2 : listFiles) {
                        long lastModified = file2.lastModified();
                        if (lastModified < b || lastModified >= b2) {
                            C3971x.m5871a("[Native] Delete record file: %s", file2.getAbsolutePath());
                            i++;
                            if (file2.delete()) {
                                i2++;
                            }
                        }
                    }
                    C3971x.m5866c("[Native] Number of record files overdue: %d, has deleted: %d", Integer.valueOf(i), Integer.valueOf(i2));
                }
            } catch (Throwable th) {
                C3971x.m5870a(th);
            }
        }
    }

    public void removeEmptyNativeRecordFiles() {
        C3921b.m6060c(this.f18350g);
    }

    /* renamed from: b */
    private synchronized void m6074b(boolean z) {
        if (z) {
            startNativeMonitor();
        } else {
            m6073c();
        }
    }

    public synchronized boolean isUserOpened() {
        return this.f18355l;
    }

    /* renamed from: c */
    private synchronized void m6071c(boolean z) {
        if (this.f18355l != z) {
            C3971x.m5871a("user change native %b", Boolean.valueOf(z));
            this.f18355l = z;
        }
    }

    public synchronized void setUserOpened(boolean z) {
        m6071c(z);
        boolean isUserOpened = isUserOpened();
        C3891a a = C3891a.m6196a();
        if (a != null) {
            isUserOpened = isUserOpened && a.m6186c().f18132e;
        }
        if (isUserOpened != this.f18354k) {
            C3971x.m5871a("native changed to %b", Boolean.valueOf(isUserOpened));
            m6074b(isUserOpened);
        }
    }

    public synchronized void onStrategyChanged(StrategyBean strategyBean) {
        if (strategyBean != null) {
            if (strategyBean.f18132e != this.f18354k) {
                C3971x.m5865d("server native changed to %b", Boolean.valueOf(strategyBean.f18132e));
            }
        }
        boolean z = C3891a.m6196a().m6186c().f18132e && this.f18355l;
        if (z != this.f18354k) {
            C3971x.m5871a("native changed to %b", Boolean.valueOf(z));
            m6074b(z);
        }
    }

    public boolean appendLogToNative(String str, String str2, String str3) {
        if ((!this.f18352i && !this.f18353j) || !f18343m || str == null || str2 == null || str3 == null) {
            return false;
        }
        try {
            if (this.f18353j) {
                return appendNativeLog(str, str2, str3);
            }
            Boolean bool = (Boolean) C3975z.m5825a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "appendNativeLog", null, new Class[]{String.class, String.class, String.class}, new Object[]{str, str2, str3});
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (UnsatisfiedLinkError unused) {
            f18343m = false;
            return false;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    public String getLogFromNative() {
        if ((!this.f18352i && !this.f18353j) || !f18343m) {
            return null;
        }
        try {
            if (this.f18353j) {
                return getNativeLog();
            }
            return (String) C3975z.m5825a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "getNativeLog", null, null, null);
        } catch (UnsatisfiedLinkError unused) {
            f18343m = false;
            return null;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public boolean putKeyValueToNative(String str, String str2) {
        if ((!this.f18352i && !this.f18353j) || !f18343m || str == null || str2 == null) {
            return false;
        }
        try {
            if (this.f18353j) {
                return putNativeKeyValue(str, str2);
            }
            Boolean bool = (Boolean) C3975z.m5825a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "putNativeKeyValue", null, new Class[]{String.class, String.class}, new Object[]{str, str2});
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (UnsatisfiedLinkError unused) {
            f18343m = false;
            return false;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m6081a(int i, String str) {
        if (!this.f18353j || !f18344n) {
            return false;
        }
        try {
            setNativeInfo(i, str);
            return true;
        } catch (UnsatisfiedLinkError unused) {
            f18344n = false;
            return false;
        } catch (Throwable th) {
            if (!C3971x.m5870a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    public boolean filterSigabrtSysLog() {
        return m6081a(998, "true");
    }

    public boolean setNativeAppVersion(String str) {
        return m6081a(10, str);
    }

    public boolean setNativeAppChannel(String str) {
        return m6081a(12, str);
    }

    public boolean setNativeAppPackage(String str) {
        return m6081a(13, str);
    }

    public boolean setNativeUserId(String str) {
        return m6081a(11, str);
    }

    @Override // com.tencent.bugly.crashreport.AbstractC3876a
    public boolean setNativeIsAppForeground(boolean z) {
        return m6081a(14, z ? "true" : BUGLY.SDK_IS_DEV);
    }

    public boolean setNativeLaunchTime(long j) {
        try {
            return m6081a(15, String.valueOf(j));
        } catch (NumberFormatException e) {
            if (C3971x.m5870a(e)) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }

    public void enableCatchAnrTrace() {
        if (Build.VERSION.SDK_INT <= 30 && Build.VERSION.SDK_INT >= 23) {
            f18342b |= 2;
        }
    }

    public boolean isEnableCatchAnrTrace() {
        return (f18342b & 2) == 2;
    }
}
