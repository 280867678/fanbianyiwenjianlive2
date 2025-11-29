package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.f */
/* loaded from: classes9.dex */
public class C8561f {

    /* renamed from: a */
    static int f3724a = 0;

    /* renamed from: b */
    static boolean f3725b = false;

    /* renamed from: e */
    private static C8561f f3726e = null;

    /* renamed from: h */
    private static int f3727h = 0;

    /* renamed from: i */
    private static int f3728i = 3;

    /* renamed from: k */
    private static String f3729k;

    /* renamed from: c */
    private C8600u f3730c = null;

    /* renamed from: d */
    private C8600u f3731d = null;

    /* renamed from: f */
    private boolean f3732f = false;

    /* renamed from: g */
    private boolean f3733g = false;

    /* renamed from: j */
    private File f3734j = null;

    private C8561f() {
    }

    /* renamed from: a */
    public static C8561f m822a(boolean z) {
        if (f3726e == null && z) {
            synchronized (C8561f.class) {
                if (f3726e == null) {
                    f3726e = new C8561f();
                }
            }
        }
        return f3726e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m825a(int i) {
        f3727h = i;
    }

    /* renamed from: b */
    private void m820b(int i) {
        String valueOf = String.valueOf(i);
        Properties properties = new Properties();
        properties.setProperty(f3729k, valueOf);
        try {
            properties.store(new FileOutputStream(new File(this.f3734j, "count.prop")), (String) null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public static int m817d() {
        return f3727h;
    }

    /* renamed from: i */
    private int m812i() {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(this.f3734j, "count.prop");
                if (!file.exists()) {
                    return 0;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream2);
                    int intValue = Integer.valueOf(properties.getProperty(f3729k, "1")).intValue();
                    try {
                        bufferedInputStream2.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    return intValue;
                } catch (Exception e3) {
                    e = e3;
                    bufferedInputStream = bufferedInputStream2;
                    e.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    return 0;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Exception e6) {
            e = e6;
        }
    }

    /* renamed from: a */
    public C8600u m826a() {
        if (this.f3732f) {
            return this.f3730c;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fd A[Catch: all -> 0x016e, TryCatch #2 {, blocks: (B:4:0x0004, B:8:0x0043, B:17:0x0065, B:19:0x009a, B:65:0x01a5, B:67:0x01d8, B:70:0x01dd, B:71:0x01ed, B:73:0x01f5, B:74:0x01fe, B:23:0x00a0, B:25:0x00a6, B:27:0x00b3, B:29:0x00ca, B:32:0x00d3, B:36:0x00de, B:38:0x00f1, B:44:0x00fd, B:47:0x0106, B:52:0x0111, B:53:0x011a, B:55:0x011d, B:56:0x0120, B:58:0x0126, B:59:0x012b, B:60:0x012f, B:62:0x014a, B:63:0x015b, B:64:0x016a), top: B:79:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0106 A[Catch: all -> 0x016e, TRY_LEAVE, TryCatch #2 {, blocks: (B:4:0x0004, B:8:0x0043, B:17:0x0065, B:19:0x009a, B:65:0x01a5, B:67:0x01d8, B:70:0x01dd, B:71:0x01ed, B:73:0x01f5, B:74:0x01fe, B:23:0x00a0, B:25:0x00a6, B:27:0x00b3, B:29:0x00ca, B:32:0x00d3, B:36:0x00de, B:38:0x00f1, B:44:0x00fd, B:47:0x0106, B:52:0x0111, B:53:0x011a, B:55:0x011d, B:56:0x0120, B:58:0x0126, B:59:0x012b, B:60:0x012f, B:62:0x014a, B:63:0x015b, B:64:0x016a), top: B:79:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010f  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m824a(Context context, boolean z, boolean z2) {
        File file;
        File file2;
        Context context2;
        boolean z3;
        TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_INIT, null, new Object[0]);
        TbsLog.initIfNeed(context);
        TbsLog.m394i("SDKEngine", "init -- context: " + context + ", isPreIniting: " + z2);
        f3724a = f3724a + 1;
        TbsCoreLoadStat.getInstance().m1019a();
        C8579o.m732a().m702b(context, f3724a == 1);
        C8579o.m732a().m674k(context);
        TbsShareManager.forceToLoadX5ForThirdApp(context, true);
        boolean a = QbSdk.m1033a(context, z, z2);
        boolean z4 = Build.VERSION.SDK_INT >= 7;
        boolean z5 = a && z4;
        if (z5) {
            long currentTimeMillis = System.currentTimeMillis();
            z5 = C8579o.m732a().m682g(context, m817d());
            TbsLog.m394i("SDKEngine", "isTbsCoreLegal: " + z5 + "; cost: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        if (!z5) {
            String str = "can_load_x5=" + a + "; is_compatible=" + z4;
            TbsLog.m396e("SDKEngine", "SDKEngine.init canLoadTbs=false; failure: " + str);
            if (!QbSdk.f3374a || !this.f3732f) {
                this.f3732f = false;
                TbsCoreLoadStat.getInstance().m1017a(context, 405, new Throwable(str));
            }
        } else if (!this.f3732f) {
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_THIRD_MODE, null, new Object[0]);
                if (TbsShareManager.m930j(context)) {
                    file2 = new File(TbsShareManager.m939c(context));
                    file = C8579o.m732a().m668q(context);
                    context2 = TbsShareManager.m935e(context);
                    if (file == null) {
                        this.f3732f = false;
                        QbSdk.m1038a(context, "SDKEngine::useSystemWebView by error_tbs_core_dexopt_dir null!");
                        return;
                    }
                } else {
                    this.f3732f = false;
                    QbSdk.m1038a(context, "SDKEngine::useSystemWebView by error_host_unavailable");
                    return;
                }
            } else {
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_SELF_MODE, null, new Object[0]);
                file2 = C8579o.m732a().m668q(context);
                if (!(f3727h == 25436 || f3727h == 25437)) {
                    z3 = false;
                    context2 = !z3 ? context.getApplicationContext() : context;
                    if (file2 != null) {
                        this.f3732f = false;
                        QbSdk.m1038a(context, "SDKEngine::useSystemWebView by tbs_core_share_dir null!");
                        return;
                    }
                    file = file2;
                }
                z3 = true;
                if (!z3) {
                }
                if (file2 != null) {
                }
            }
            String[] dexLoaderFileList = QbSdk.getDexLoaderFileList(context, context2, file2.getAbsolutePath());
            for (int i = 0; i < dexLoaderFileList.length; i++) {
            }
            String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : file.getAbsolutePath();
            TbsLog.m394i("SDKEngine", "SDKEngine init optDir is " + hostCorePathAppDefined);
            if (this.f3731d != null) {
                this.f3730c = this.f3731d;
                this.f3730c.m596a(context, context2, file2.getAbsolutePath(), hostCorePathAppDefined, dexLoaderFileList, QbSdk.f3377d);
            } else {
                this.f3730c = new C8600u(context, context2, file2.getAbsolutePath(), hostCorePathAppDefined, dexLoaderFileList, QbSdk.f3377d);
            }
            this.f3732f = true;
        } else {
            return;
        }
        C8556c a2 = C8556c.m844a();
        if (this.f3730c != null) {
            a2.m840a(this.f3730c.m594b());
        }
        a2.m843a(context);
        this.f3734j = C8579o.m666s(context);
        this.f3733g = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m823a(String str) {
        f3729k = str;
    }

    /* renamed from: b */
    public boolean m821b() {
        return this.f3732f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean m819b(boolean z) {
        f3725b = z;
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public C8600u m818c() {
        return this.f3730c;
    }

    /* renamed from: e */
    public String m816e() {
        C8600u uVar = this.f3730c;
        return (uVar == null || QbSdk.f3374a) ? "system webview get nothing..." : uVar.m598a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean m815f() {
        if (f3725b) {
            if (f3729k == null) {
                return false;
            }
            int i = m812i();
            if (i == 0) {
                m820b(1);
            } else {
                int i2 = i + 1;
                if (i2 > f3728i) {
                    return false;
                }
                m820b(i2);
            }
        }
        return f3725b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean m814g() {
        return this.f3733g;
    }

    /* renamed from: h */
    public boolean m813h() {
        return QbSdk.useSoftWare();
    }
}
