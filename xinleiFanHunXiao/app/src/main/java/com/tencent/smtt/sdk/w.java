package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes12.dex */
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

    /* JADX WARN: Removed duplicated region for block: B:23:0x009a A[Catch: all -> 0x01c5, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:13:0x0045, B:14:0x0060, B:16:0x0063, B:18:0x0067, B:19:0x0076, B:21:0x007e, B:23:0x009a, B:36:0x010d, B:38:0x0119, B:39:0x0139, B:40:0x013e, B:41:0x015f, B:43:0x0165, B:44:0x0181, B:45:0x0185, B:46:0x01a2, B:48:0x01be, B:49:0x01c1, B:27:0x00ab, B:29:0x00b1, B:30:0x00bd, B:32:0x00c1, B:33:0x00f0, B:35:0x00f4, B:9:0x0032, B:11:0x003e), top: B:56:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a2 A[Catch: all -> 0x01c5, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:13:0x0045, B:14:0x0060, B:16:0x0063, B:18:0x0067, B:19:0x0076, B:21:0x007e, B:23:0x009a, B:36:0x010d, B:38:0x0119, B:39:0x0139, B:40:0x013e, B:41:0x015f, B:43:0x0165, B:44:0x0181, B:45:0x0185, B:46:0x01a2, B:48:0x01be, B:49:0x01c1, B:27:0x00ab, B:29:0x00b1, B:30:0x00bd, B:32:0x00c1, B:33:0x00f0, B:35:0x00f4, B:9:0x0032, B:11:0x003e), top: B:56:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void a(Context context) {
        Throwable th;
        TbsCoreLoadStat instance;
        int i;
        Throwable th2;
        TbsCoreLoadStat instance2;
        int i2;
        Throwable th3;
        Throwable th4;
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
            } catch (Throwable th5) {
                th = th5;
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
                        i = 409;
                        th2 = new Throwable("mCanUseX5=false, available true, reason: " + th);
                    } else {
                        instance = TbsCoreLoadStat.getInstance();
                        i = 410;
                        th2 = new Throwable("mCanUseX5=false, available false, reason: " + th);
                    }
                    instance.a(context, i, th2);
                } else {
                    DexLoader b = a3.b();
                    if (b != null) {
                        obj = b.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
                    }
                    if (obj instanceof Throwable) {
                        sb.append("#" + th4.getMessage() + "; cause: " + th4.getCause() + "; th: " + ((Throwable) obj));
                    }
                    if (obj instanceof String) {
                        sb.append("failure detail:" + obj);
                    }
                    if (sb.toString().contains("isPreloadX5Disabled:-10000")) {
                        instance2 = TbsCoreLoadStat.getInstance();
                        i2 = 408;
                        th3 = new Throwable("X5CoreEngine::init, mCanUseX5=false, available true, details: " + sb.toString());
                    } else {
                        instance2 = TbsCoreLoadStat.getInstance();
                        i2 = 407;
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.d;
    }
}
