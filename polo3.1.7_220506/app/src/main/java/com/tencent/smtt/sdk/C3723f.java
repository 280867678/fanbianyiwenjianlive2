package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* renamed from: com.tencent.smtt.sdk.f */
/* loaded from: classes2.dex */
public class C3723f {

    /* renamed from: a */
    public static int f11129a = 0;

    /* renamed from: b */
    public static boolean f11130b = false;

    /* renamed from: e */
    public static C3723f f11131e = null;

    /* renamed from: h */
    public static int f11132h = 0;

    /* renamed from: i */
    public static int f11133i = 3;

    /* renamed from: k */
    public static String f11134k;

    /* renamed from: c */
    public C3762u f11135c = null;

    /* renamed from: d */
    public C3762u f11136d = null;

    /* renamed from: f */
    public boolean f11137f = false;

    /* renamed from: g */
    public boolean f11138g = false;

    /* renamed from: j */
    public File f11139j = null;

    /* renamed from: a */
    public static C3723f m11762a(boolean z) {
        if (f11131e == null && z) {
            synchronized (C3723f.class) {
                if (f11131e == null) {
                    f11131e = new C3723f();
                }
            }
        }
        return f11131e;
    }

    /* renamed from: a */
    public static void m11765a(int i) {
        f11132h = i;
    }

    /* renamed from: b */
    private void m11760b(int i) {
        String valueOf = String.valueOf(i);
        Properties properties = new Properties();
        properties.setProperty(f11134k, valueOf);
        try {
            properties.store(new FileOutputStream(new File(this.f11139j, "count.prop")), (String) null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public static int m11757d() {
        return f11132h;
    }

    /* renamed from: i */
    private int m11752i() {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File file = new File(this.f11139j, "count.prop");
                if (!file.exists()) {
                    return 0;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream2);
                    int intValue = Integer.valueOf(properties.getProperty(f11134k, "1")).intValue();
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
    public C3762u m11766a() {
        if (this.f11137f) {
            return this.f11135c;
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
    public synchronized void m11764a(Context context, boolean z, boolean z2) {
        File file;
        File file2;
        Context context2;
        boolean z3;
        TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_INIT, null, new Object[0]);
        TbsLog.initIfNeed(context);
        TbsLog.m11334i("SDKEngine", "init -- context: " + context + ", isPreIniting: " + z2);
        f11129a = f11129a + 1;
        TbsCoreLoadStat.getInstance().m11959a();
        C3741o.m11672a().m11642b(context, f11129a == 1);
        C3741o.m11672a().m11614k(context);
        TbsShareManager.forceToLoadX5ForThirdApp(context, true);
        boolean a = QbSdk.m11973a(context, z, z2);
        boolean z4 = Build.VERSION.SDK_INT >= 7;
        boolean z5 = a && z4;
        if (z5) {
            long currentTimeMillis = System.currentTimeMillis();
            z5 = C3741o.m11672a().m11622g(context, m11757d());
            TbsLog.m11334i("SDKEngine", "isTbsCoreLegal: " + z5 + "; cost: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        if (!z5) {
            String str = "can_load_x5=" + a + "; is_compatible=" + z4;
            TbsLog.m11336e("SDKEngine", "SDKEngine.init canLoadTbs=false; failure: " + str);
            if (!QbSdk.f10779a || !this.f11137f) {
                this.f11137f = false;
                TbsCoreLoadStat.getInstance().m11957a(context, TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS, new Throwable(str));
            }
        } else if (!this.f11137f) {
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_THIRD_MODE, null, new Object[0]);
                if (TbsShareManager.m11870j(context)) {
                    file2 = new File(TbsShareManager.m11879c(context));
                    file = C3741o.m11672a().m11608q(context);
                    context2 = TbsShareManager.m11875e(context);
                    if (file == null) {
                        this.f11137f = false;
                        QbSdk.m11978a(context, "SDKEngine::useSystemWebView by error_tbs_core_dexopt_dir null!");
                        return;
                    }
                } else {
                    this.f11137f = false;
                    QbSdk.m11978a(context, "SDKEngine::useSystemWebView by error_host_unavailable");
                    return;
                }
            } else {
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_SELF_MODE, null, new Object[0]);
                file2 = C3741o.m11672a().m11608q(context);
                if (!(f11132h == 25436 || f11132h == 25437)) {
                    z3 = false;
                    context2 = !z3 ? context.getApplicationContext() : context;
                    if (file2 != null) {
                        this.f11137f = false;
                        QbSdk.m11978a(context, "SDKEngine::useSystemWebView by tbs_core_share_dir null!");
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
            TbsLog.m11334i("SDKEngine", "SDKEngine init optDir is " + hostCorePathAppDefined);
            if (this.f11136d != null) {
                this.f11135c = this.f11136d;
                this.f11135c.m11536a(context, context2, file2.getAbsolutePath(), hostCorePathAppDefined, dexLoaderFileList, QbSdk.f10782d);
            } else {
                this.f11135c = new C3762u(context, context2, file2.getAbsolutePath(), hostCorePathAppDefined, dexLoaderFileList, QbSdk.f10782d);
            }
            this.f11137f = true;
        } else {
            return;
        }
        C3718c a2 = C3718c.m11784a();
        if (this.f11135c != null) {
            a2.m11780a(this.f11135c.m11534b());
        }
        a2.m11783a(context);
        this.f11139j = C3741o.m11606s(context);
        this.f11138g = true;
    }

    /* renamed from: a */
    public void m11763a(String str) {
        f11134k = str;
    }

    /* renamed from: b */
    public boolean m11761b() {
        return this.f11137f;
    }

    /* renamed from: b */
    public boolean m11759b(boolean z) {
        f11130b = z;
        return z;
    }

    /* renamed from: c */
    public C3762u m11758c() {
        return this.f11135c;
    }

    /* renamed from: e */
    public String m11756e() {
        C3762u uVar = this.f11135c;
        return (uVar == null || QbSdk.f10779a) ? "system webview get nothing..." : uVar.m11538a();
    }

    /* renamed from: f */
    public boolean m11755f() {
        if (f11130b) {
            if (f11134k == null) {
                return false;
            }
            int i = m11752i();
            if (i == 0) {
                m11760b(1);
            } else {
                int i2 = i + 1;
                if (i2 > f11133i) {
                    return false;
                }
                m11760b(i2);
            }
        }
        return f11130b;
    }

    /* renamed from: g */
    public boolean m11754g() {
        return this.f11138g;
    }

    /* renamed from: h */
    public boolean m11753h() {
        return QbSdk.useSoftWare();
    }
}
