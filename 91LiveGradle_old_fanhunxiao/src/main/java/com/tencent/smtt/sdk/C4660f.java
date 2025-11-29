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

/* access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.f */
public class C4660f {

    /* renamed from: a */
    static int f2474a = 0;

    /* renamed from: b */
    static boolean f2475b = false;

    /* renamed from: e */
    private static C4660f f2476e = null;

    /* renamed from: h */
    private static int f2477h = 0;

    /* renamed from: i */
    private static int f2478i = 3;

    /* renamed from: k */
    private static String f2479k;

    /* renamed from: c */
    private C4699u f2480c = null;

    /* renamed from: d */
    private C4699u f2481d = null;

    /* renamed from: f */
    private boolean f2482f = false;

    /* renamed from: g */
    private boolean f2483g = false;

    /* renamed from: j */
    private File f2484j = null;

    private C4660f() {
    }

    /* renamed from: a */
    public static C4660f m2539a(boolean z) {
        if (f2476e == null && z) {
            synchronized (C4660f.class) {
                if (f2476e == null) {
                    f2476e = new C4660f();
                }
            }
        }
        return f2476e;
    }

    /* renamed from: a */
    static void m2540a(int i) {
        f2477h = i;
    }

    /* renamed from: b */
    private void m2541b(int i) {
        String valueOf = String.valueOf(i);
        Properties properties = new Properties();
        properties.setProperty(f2479k, valueOf);
        try {
            properties.store(new FileOutputStream(new File(this.f2484j, "count.prop")), (String) null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: d */
    public static int m2542d() {
        return f2477h;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x004f A[SYNTHETIC, Splitter:B:22:0x004f] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x005a A[SYNTHETIC, Splitter:B:28:0x005a] */
    /* renamed from: i */
    private int m2543i() {
        Throwable th;
        Exception e;
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(this.f2484j, "count.prop");
            if (!file.exists()) {
                return 0;
            }
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream2);
                int intValue = Integer.valueOf(properties.getProperty(f2479k, "1")).intValue();
                try {
                    bufferedInputStream2.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return intValue;
            } catch (Exception e3) {
                e = e3;
                bufferedInputStream = bufferedInputStream2;
                try {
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
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            e.printStackTrace();
            if (bufferedInputStream != null) {
            }
            return 0;
        }
    }

    /* renamed from: a */
    public C4699u mo52302a() {
        if (this.f2482f) {
            return this.f2480c;
        }
        return null;
    }

    /* renamed from: a */
    public synchronized void mo52303a(Context context, boolean z, boolean z2) {
        File file;
        File file2;
        Context context2;
        TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_INIT, null, new Object[0]);
        TbsLog.initIfNeed(context);
        TbsLog.m2975i("SDKEngine", "init -- context: " + context + ", isPreIniting: " + z2);
        f2474a = f2474a + 1;
        TbsCoreLoadStat.getInstance().mo51749a();
        C4678o.m2633a().mo52369b(context, f2474a == 1);
        C4678o.m2633a().mo52387k(context);
        TbsShareManager.forceToLoadX5ForThirdApp(context, true);
        boolean a = QbSdk.m2327a(context, z, z2);
        boolean z3 = Build.VERSION.SDK_INT >= 7;
        boolean z4 = a && z3;
        if (z4) {
            long currentTimeMillis = System.currentTimeMillis();
            z4 = C4678o.m2633a().mo52383g(context, m2542d());
            TbsLog.m2975i("SDKEngine", "isTbsCoreLegal: " + z4 + "; cost: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        if (!z4) {
            String str = "can_load_x5=" + a + "; is_compatible=" + z3;
            TbsLog.m2973e("SDKEngine", "SDKEngine.init canLoadTbs=false; failure: " + str);
            if (!QbSdk.f2124a || !this.f2482f) {
                this.f2482f = false;
                TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS, new Throwable(str));
            }
        } else if (!this.f2482f) {
            try {
                if (TbsShareManager.isThirdPartyApp(context)) {
                    TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_THIRD_MODE, null, new Object[0]);
                    if (TbsShareManager.m2434j(context)) {
                        file2 = new File(TbsShareManager.m2425c(context));
                        file = C4678o.m2633a().mo52393q(context);
                        context2 = TbsShareManager.m2429e(context);
                        if (file == null) {
                            this.f2482f = false;
                            QbSdk.m2321a(context, "SDKEngine::useSystemWebView by error_tbs_core_dexopt_dir null!");
                            return;
                        }
                    } else {
                        this.f2482f = false;
                        QbSdk.m2321a(context, "SDKEngine::useSystemWebView by error_host_unavailable");
                        return;
                    }
                } else {
                    TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_SELF_MODE, null, new Object[0]);
                    file2 = C4678o.m2633a().mo52393q(context);
                    context2 = f2477h == 25436 || f2477h == 25437 ? context.getApplicationContext() : context;
                    if (file2 == null) {
                        this.f2482f = false;
                        QbSdk.m2321a(context, "SDKEngine::useSystemWebView by tbs_core_share_dir null!");
                        return;
                    }
                    file = file2;
                }
                String[] dexLoaderFileList = QbSdk.getDexLoaderFileList(context, context2, file2.getAbsolutePath());
                for (int i = 0; i < dexLoaderFileList.length; i++) {
                }
                String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : file.getAbsolutePath();
                TbsLog.m2975i("SDKEngine", "SDKEngine init optDir is " + hostCorePathAppDefined);
                if (this.f2481d != null) {
                    this.f2480c = this.f2481d;
                    this.f2480c.mo52443a(context, context2, file2.getAbsolutePath(), hostCorePathAppDefined, dexLoaderFileList, QbSdk.f2127d);
                } else {
                    this.f2480c = new C4699u(context, context2, file2.getAbsolutePath(), hostCorePathAppDefined, dexLoaderFileList, QbSdk.f2127d);
                }
                this.f2482f = true;
            } catch (Throwable th) {
                TbsLog.m2973e("SDKEngine", "useSystemWebView by exception: " + th);
                TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.TEST_THROWABLE_ISNOT_NULL, th);
                this.f2482f = false;
                QbSdk.m2321a(context, "SDKEngine::useSystemWebView by exception: " + th);
            }
        } else {
            return;
        }
        C4655c a2 = C4655c.m2521a();
        if (this.f2480c != null) {
            a2.mo52299a(this.f2480c.mo52445b());
        }
        a2.mo52297a(context);
        this.f2484j = C4678o.m2656s(context);
        this.f2483g = true;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52304a(String str) {
        f2479k = str;
    }

    /* renamed from: b */
    public boolean mo52305b() {
        return this.f2482f;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public boolean mo52306b(boolean z) {
        f2475b = z;
        return z;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public C4699u mo52307c() {
        return this.f2480c;
    }

    /* renamed from: e */
    public String mo52308e() {
        C4699u uVar = this.f2480c;
        return (uVar == null || QbSdk.f2124a) ? "system webview get nothing..." : uVar.mo52441a();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: f */
    public boolean mo52309f() {
        if (f2475b) {
            if (f2479k == null) {
                return false;
            }
            int i = m2543i();
            if (i == 0) {
                m2541b(1);
            } else {
                int i2 = i + 1;
                if (i2 > f2478i) {
                    return false;
                }
                m2541b(i2);
            }
        }
        return f2475b;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: g */
    public boolean mo52310g() {
        return this.f2483g;
    }

    /* renamed from: h */
    public boolean mo52311h() {
        return QbSdk.useSoftWare();
    }
}
