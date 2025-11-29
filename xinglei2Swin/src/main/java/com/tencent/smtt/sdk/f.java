package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Build.VERSION;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

class f {
    static int a = 0;
    static boolean b = false;
    private static f e = null;
    private static int h = 0;
    private static int i = 3;
    private static String k;
    private u c = null;
    private u d = null;
    private boolean f = false;
    private boolean g = false;
    private File j = null;

    private f() {
    }

    public static f a(boolean z) {
        if (e == null && z) {
            synchronized (f.class) {
                if (e == null) {
                    e = new f();
                }
            }
        }
        return e;
    }

    static void a(int i) {
        h = i;
    }

    private void b(int i) {
        String valueOf = String.valueOf(i);
        Properties properties = new Properties();
        properties.setProperty(k, valueOf);
        try {
            properties.store(new FileOutputStream(new File(this.j, "count.prop")), null);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static int d() {
        return h;
    }

    private int i() {
        Exception exception;
        Throwable th;
        int i = 0;
        BufferedInputStream bufferedInputStream = null;
        try {
            File file = new File(this.j, "count.prop");
            if (!file.exists()) {
                return 0;
            }
            InputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream2);
                i = Integer.valueOf(properties.getProperty(k, "1")).intValue();
                try {
                    bufferedInputStream2.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                return i;
            } catch (Exception e2) {
                InputStream inputStream = bufferedInputStream2;
                exception = e2;
                bufferedInputStream = inputStream;
                try {
                    exception.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return i;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException e32) {
                            e32.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = bufferedInputStream2;
                if (bufferedInputStream != null) {
                    bufferedInputStream.close();
                }
                throw th;
            }
        } catch (Exception e4) {
            exception = e4;
            exception.printStackTrace();
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
            return i;
        }
    }

    public u a() {
        return this.f ? this.c : null;
    }

    public synchronized void a(Context context, boolean z, boolean z2) {
        TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_INIT, null, new Object[0]);
        TbsLog.initIfNeed(context);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("init -- context: ");
        stringBuilder.append(context);
        stringBuilder.append(", isPreIniting: ");
        stringBuilder.append(z2);
        TbsLog.i("SDKEngine", stringBuilder.toString());
        a++;
        TbsCoreLoadStat.getInstance().a();
        o.a().b(context, a == 1);
        o.a().k(context);
        TbsShareManager.forceToLoadX5ForThirdApp(context, true);
        z = QbSdk.a(context, z, z2);
        z2 = VERSION.SDK_INT >= 7;
        boolean z3 = z && z2;
        if (z3) {
            long currentTimeMillis = System.currentTimeMillis();
            z3 = o.a().g(context, d());
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("isTbsCoreLegal: ");
            stringBuilder2.append(z3);
            stringBuilder2.append("; cost: ");
            stringBuilder2.append(System.currentTimeMillis() - currentTimeMillis);
            TbsLog.i("SDKEngine", stringBuilder2.toString());
        }
        StringBuilder stringBuilder3;
        if (!z3) {
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("can_load_x5=");
            stringBuilder3.append(z);
            stringBuilder3.append("; is_compatible=");
            stringBuilder3.append(z2);
            String stringBuilder4 = stringBuilder3.toString();
            stringBuilder3 = new StringBuilder();
            stringBuilder3.append("SDKEngine.init canLoadTbs=false; failure: ");
            stringBuilder3.append(stringBuilder4);
            TbsLog.e("SDKEngine", stringBuilder3.toString());
            if (!QbSdk.a || !this.f) {
                this.f = false;
                TbsCoreLoadStat.getInstance().a(context, 405, new Throwable(stringBuilder4));
            }
        } else if (!this.f) {
            try {
                File file;
                File q;
                Context e;
                if (TbsShareManager.isThirdPartyApp(context)) {
                    TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_THIRD_MODE, null, new Object[0]);
                    if (TbsShareManager.j(context)) {
                        file = new File(TbsShareManager.c(context));
                        q = o.a().q(context);
                        e = TbsShareManager.e(context);
                        if (q == null) {
                            this.f = false;
                            QbSdk.a(context, "SDKEngine::useSystemWebView by error_tbs_core_dexopt_dir null!");
                            return;
                        }
                    }
                    this.f = false;
                    QbSdk.a(context, "SDKEngine::useSystemWebView by error_host_unavailable");
                    return;
                }
                Object obj;
                TbsLog.addLog(TbsLog.TBSLOG_CODE_SDK_SELF_MODE, null, new Object[0]);
                file = o.a().q(context);
                if (h != 25436) {
                    if (h != 25437) {
                        obj = null;
                        e = obj == null ? context.getApplicationContext() : context;
                        if (file != null) {
                            this.f = false;
                            QbSdk.a(context, "SDKEngine::useSystemWebView by tbs_core_share_dir null!");
                            return;
                        }
                        q = file;
                    }
                }
                obj = 1;
                if (obj == null) {
                }
                if (file != null) {
                    q = file;
                } else {
                    this.f = false;
                    QbSdk.a(context, "SDKEngine::useSystemWebView by tbs_core_share_dir null!");
                    return;
                }
                Context context2 = e;
                String[] dexLoaderFileList = QbSdk.getDexLoaderFileList(context, context2, file.getAbsolutePath());
                for (int i = 0; i < dexLoaderFileList.length; i++) {
                }
                String hostCorePathAppDefined = TbsShareManager.getHostCorePathAppDefined() != null ? TbsShareManager.getHostCorePathAppDefined() : q.getAbsolutePath();
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("SDKEngine init optDir is ");
                stringBuilder3.append(hostCorePathAppDefined);
                TbsLog.i("SDKEngine", stringBuilder3.toString());
                if (this.d != null) {
                    this.c = this.d;
                    this.c.a(context, context2, file.getAbsolutePath(), hostCorePathAppDefined, dexLoaderFileList, QbSdk.d);
                } else {
                    this.c = new u(context, context2, file.getAbsolutePath(), hostCorePathAppDefined, dexLoaderFileList, QbSdk.d);
                }
                this.f = true;
            } catch (Throwable th) {
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("useSystemWebView by exception: ");
                stringBuilder3.append(th);
                TbsLog.e("SDKEngine", stringBuilder3.toString());
                TbsCoreLoadStat.getInstance().a(context, ErrorCode.TEST_THROWABLE_ISNOT_NULL, th);
                this.f = false;
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("SDKEngine::useSystemWebView by exception: ");
                stringBuilder5.append(th);
                QbSdk.a(context, stringBuilder5.toString());
            }
        } else {
            return;
        }
        c a = c.a();
        if (this.c != null) {
            a.a(this.c.b());
        }
        a.a(context);
        this.j = o.s(context);
        this.g = true;
    }

    void a(String str) {
        k = str;
    }

    public boolean b() {
        return this.f;
    }

    boolean b(boolean z) {
        b = z;
        return z;
    }

    u c() {
        return this.c;
    }

    public String e() {
        u uVar = this.c;
        if (uVar != null) {
            if (!QbSdk.a) {
                return uVar.a();
            }
        }
        return "system webview get nothing...";
    }

    boolean f() {
        if (b) {
            if (k == null) {
                return false;
            }
            int i = i();
            if (i == 0) {
                b(1);
            } else {
                i++;
                if (i > i) {
                    return false;
                }
                b(i);
            }
        }
        return b;
    }

    boolean g() {
        return this.g;
    }

    public boolean h() {
        return QbSdk.useSoftWare();
    }
}
