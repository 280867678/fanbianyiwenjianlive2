package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* access modifiers changed from: package-private */
public class w {
    private static w a;
    private static FileLock e;
    private x b;
    private boolean c;
    private boolean d;

    private w() {
    }

    public static w a() {
        if (a == null) {
            synchronized (w.class) {
                if (a == null) {
                    a = new w();
                }
            }
        }
        return a;
    }

    public x a(boolean z) {
        return z ? this.b : c();
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x01a2  */
    public synchronized void a(Context context) {
        Throwable th;
        TbsCoreLoadStat instance;
        int i;
        Throwable th2;
        TbsCoreLoadStat instance2;
        int i2;
        Throwable th3;
        TbsLog.i("X5CoreEngine", "init #1");
        f a2 = f.a(true);
        a2.a(context, false, false);
        StringBuilder sb = new StringBuilder();
        u a3 = a2.a();
        Object obj = null;
        if (!a2.b() || a3 == null) {
            this.c = false;
            sb.append("can not use X5 by !tbs available");
        } else if (!this.d) {
            this.b = new x(a3.b());
            try {
                this.c = this.b.a();
                if (!this.c) {
                    sb.append("can not use X5 by x5corewizard return false");
                }
            } catch (NoSuchMethodException unused) {
                this.c = true;
            } catch (Throwable th4) {
                th = th4;
                this.c = false;
                sb.append("can not use x5 by throwable " + Log.getStackTraceString(th));
            }
            th = null;
            if (this.c) {
                CookieManager.getInstance().a(context, true, true);
                CookieManager.getInstance().a();
            }
            TbsLog.i("X5CoreEngine", "init  mCanUseX5 is " + this.c);
            if (this.c) {
                TbsLog.e("X5CoreEngine", "mCanUseX5 is false --> report");
                if (!a2.b() || a3 == null || th != null) {
                    if (a2.b()) {
                        instance = TbsCoreLoadStat.getInstance();
                        i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE;
                        th2 = new Throwable("mCanUseX5=false, available true, reason: " + th);
                    } else {
                        instance = TbsCoreLoadStat.getInstance();
                        i = 410;
                        th2 = new Throwable("mCanUseX5=false, available false, reason: " + th);
                    }
                    instance.a(context, i, th2);
                } else {
                    try {
                        DexLoader b2 = a3.b();
                        if (b2 != null) {
                            obj = b2.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
                        }
                        if (obj instanceof Throwable) {
                            Throwable th5 = (Throwable) obj;
                            sb.append("#" + th5.getMessage() + "; cause: " + th5.getCause() + "; th: " + th5);
                        }
                        if (obj instanceof String) {
                            sb.append("failure detail:" + obj);
                        }
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                    if (sb.toString().contains("isPreloadX5Disabled:-10000")) {
                        instance2 = TbsCoreLoadStat.getInstance();
                        i2 = TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH;
                        th3 = new Throwable("X5CoreEngine::init, mCanUseX5=false, available true, details: " + sb.toString());
                    } else {
                        instance2 = TbsCoreLoadStat.getInstance();
                        i2 = TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5;
                        th3 = new Throwable("X5CoreEngine::init, mCanUseX5=false, available true, details: " + sb.toString());
                    }
                    instance2.a(context, i2, th3);
                }
            } else {
                TbsLog.i("X5CoreEngine", "init  sTbsCoreLoadFileLock is " + e);
                if (e == null) {
                    b(context);
                }
            }
            this.d = true;
        }
        th = null;
        TbsLog.i("X5CoreEngine", "init  mCanUseX5 is " + this.c);
        if (this.c) {
        }
        this.d = true;
    }

    public FileLock b(Context context) {
        String str;
        String str2;
        TbsLog.i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (w.class) {
            if (e == null) {
                e = FileUtil.e(context);
                if (e == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded: " + e;
                }
                TbsLog.i(str, str2);
            }
        }
        return e;
    }

    public boolean b() {
        if (QbSdk.a) {
            return false;
        }
        return this.c;
    }

    public x c() {
        if (QbSdk.a) {
            return null;
        }
        return this.b;
    }

    /* access modifiers changed from: package-private */
    public boolean d() {
        return this.d;
    }
}
