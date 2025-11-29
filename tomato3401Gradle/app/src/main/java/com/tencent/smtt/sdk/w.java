package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class w {

    /* renamed from: a  reason: collision with root package name */
    private static w f1894a;
    private static FileLock e;

    /* renamed from: b  reason: collision with root package name */
    private x f1895b;
    private boolean c;
    private boolean d;

    private w() {
    }

    public static w a() {
        if (f1894a == null) {
            synchronized (w.class) {
                if (f1894a == null) {
                    f1894a = new w();
                }
            }
        }
        return f1894a;
    }

    public x a(boolean z) {
        return z ? this.f1895b : c();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1 A[Catch: all -> 0x01db, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:6:0x0025, B:8:0x0029, B:13:0x0048, B:14:0x0064, B:16:0x0067, B:18:0x006b, B:19:0x007a, B:21:0x0083, B:23:0x00a1, B:36:0x011c, B:38:0x0129, B:39:0x014a, B:40:0x014f, B:41:0x0171, B:43:0x0177, B:44:0x0194, B:45:0x0198, B:46:0x01b6, B:48:0x01d4, B:49:0x01d7, B:27:0x00b4, B:29:0x00ba, B:30:0x00c8, B:32:0x00cc, B:33:0x00fe, B:35:0x0102, B:9:0x0034, B:11:0x0040), top: B:54:0x0001, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01b6 A[Catch: all -> 0x01db, TryCatch #2 {, blocks: (B:3:0x0001, B:6:0x0025, B:8:0x0029, B:13:0x0048, B:14:0x0064, B:16:0x0067, B:18:0x006b, B:19:0x007a, B:21:0x0083, B:23:0x00a1, B:36:0x011c, B:38:0x0129, B:39:0x014a, B:40:0x014f, B:41:0x0171, B:43:0x0177, B:44:0x0194, B:45:0x0198, B:46:0x01b6, B:48:0x01d4, B:49:0x01d7, B:27:0x00b4, B:29:0x00ba, B:30:0x00c8, B:32:0x00cc, B:33:0x00fe, B:35:0x0102, B:9:0x0034, B:11:0x0040), top: B:54:0x0001, inners: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void a(Context context) {
        Throwable th;
        TbsCoreLoadStat tbsCoreLoadStat;
        int i;
        Throwable th2;
        TbsCoreLoadStat tbsCoreLoadStat2;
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
            this.f1895b = new x(a3.b());
            try {
                this.c = this.f1895b.a();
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
                        tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                        i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE;
                        th2 = new Throwable("mCanUseX5=false, available true, reason: " + th);
                    } else {
                        tbsCoreLoadStat = TbsCoreLoadStat.getInstance();
                        i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE;
                        th2 = new Throwable("mCanUseX5=false, available false, reason: " + th);
                    }
                    tbsCoreLoadStat.a(context, i, th2);
                } else {
                    DexLoader b2 = a3.b();
                    if (b2 != null) {
                        obj = b2.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
                    }
                    if (obj instanceof Throwable) {
                        sb.append("#" + th4.getMessage() + "; cause: " + th4.getCause() + "; th: " + ((Throwable) obj));
                    }
                    if (obj instanceof String) {
                        sb.append("failure detail:" + obj);
                    }
                    if (sb.toString().contains("isPreloadX5Disabled:-10000")) {
                        tbsCoreLoadStat2 = TbsCoreLoadStat.getInstance();
                        i2 = TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH;
                        th3 = new Throwable("X5CoreEngine::init, mCanUseX5=false, available true, details: " + sb.toString());
                    } else {
                        tbsCoreLoadStat2 = TbsCoreLoadStat.getInstance();
                        i2 = TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5;
                        th3 = new Throwable("X5CoreEngine::init, mCanUseX5=false, available true, details: " + sb.toString());
                    }
                    tbsCoreLoadStat2.a(context, i2, th3);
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
        if (QbSdk.f1637a) {
            return false;
        }
        return this.c;
    }

    public x c() {
        if (QbSdk.f1637a) {
            return null;
        }
        return this.f1895b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d() {
        return this.d;
    }
}
