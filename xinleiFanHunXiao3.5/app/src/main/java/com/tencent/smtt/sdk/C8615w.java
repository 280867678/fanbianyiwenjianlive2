package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.w */
/* loaded from: classes9.dex */
public class C8615w {

    /* renamed from: a */
    private static C8615w f3945a;

    /* renamed from: e */
    private static FileLock f3946e;

    /* renamed from: b */
    private C8616x f3947b;

    /* renamed from: c */
    private boolean f3948c;

    /* renamed from: d */
    private boolean f3949d;

    private C8615w() {
    }

    /* renamed from: a */
    public static C8615w m526a() {
        if (f3945a == null) {
            synchronized (C8615w.class) {
                if (f3945a == null) {
                    f3945a = new C8615w();
                }
            }
        }
        return f3945a;
    }

    /* renamed from: a */
    public C8616x m524a(boolean z) {
        return z ? this.f3947b : m521c();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009a A[Catch: all -> 0x01c5, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:13:0x0045, B:14:0x0060, B:16:0x0063, B:18:0x0067, B:19:0x0076, B:21:0x007e, B:23:0x009a, B:36:0x010d, B:38:0x0119, B:39:0x0139, B:40:0x013e, B:41:0x015f, B:43:0x0165, B:44:0x0181, B:45:0x0185, B:46:0x01a2, B:48:0x01be, B:49:0x01c1, B:27:0x00ab, B:29:0x00b1, B:30:0x00bd, B:32:0x00c1, B:33:0x00f0, B:35:0x00f4, B:9:0x0032, B:11:0x003e), top: B:56:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a2 A[Catch: all -> 0x01c5, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:13:0x0045, B:14:0x0060, B:16:0x0063, B:18:0x0067, B:19:0x0076, B:21:0x007e, B:23:0x009a, B:36:0x010d, B:38:0x0119, B:39:0x0139, B:40:0x013e, B:41:0x015f, B:43:0x0165, B:44:0x0181, B:45:0x0185, B:46:0x01a2, B:48:0x01be, B:49:0x01c1, B:27:0x00ab, B:29:0x00b1, B:30:0x00bd, B:32:0x00c1, B:33:0x00f0, B:35:0x00f4, B:9:0x0032, B:11:0x003e), top: B:56:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m525a(Context context) {
        Throwable th;
        TbsCoreLoadStat instance;
        int i;
        Throwable th2;
        TbsCoreLoadStat instance2;
        int i2;
        Throwable th3;
        Throwable th4;
        TbsLog.m394i("X5CoreEngine", "init #1");
        C8561f a = C8561f.m822a(true);
        a.m824a(context, false, false);
        StringBuilder sb = new StringBuilder();
        C8600u a2 = a.m826a();
        Object obj = null;
        if (!a.m821b() || a2 == null) {
            this.f3948c = false;
            sb.append("can not use X5 by !tbs available");
        } else if (!this.f3949d) {
            this.f3947b = new C8616x(a2.m594b());
            try {
                this.f3948c = this.f3947b.m519a();
                if (!this.f3948c) {
                    sb.append("can not use X5 by x5corewizard return false");
                }
            } catch (NoSuchMethodException unused) {
                this.f3948c = true;
            } catch (Throwable th5) {
                th = th5;
                this.f3948c = false;
                sb.append("can not use x5 by throwable " + Log.getStackTraceString(th));
            }
            th = null;
            if (this.f3948c) {
                CookieManager.getInstance().m1058a(context, true, true);
                CookieManager.getInstance().m1059a();
            }
            TbsLog.m394i("X5CoreEngine", "init  mCanUseX5 is " + this.f3948c);
            if (this.f3948c) {
                TbsLog.m396e("X5CoreEngine", "mCanUseX5 is false --> report");
                if (!a.m821b() || a2 == null || th != null) {
                    if (a.m821b()) {
                        instance = TbsCoreLoadStat.getInstance();
                        i = 409;
                        th2 = new Throwable("mCanUseX5=false, available true, reason: " + th);
                    } else {
                        instance = TbsCoreLoadStat.getInstance();
                        i = 410;
                        th2 = new Throwable("mCanUseX5=false, available false, reason: " + th);
                    }
                    instance.m1017a(context, i, th2);
                } else {
                    DexLoader b = a2.m594b();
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
                    instance2.m1017a(context, i2, th3);
                }
            } else {
                TbsLog.m394i("X5CoreEngine", "init  sTbsCoreLoadFileLock is " + f3946e);
                if (f3946e == null) {
                    m522b(context);
                }
            }
            this.f3949d = true;
        }
        th = null;
        TbsLog.m394i("X5CoreEngine", "init  mCanUseX5 is " + this.f3948c);
        if (this.f3948c) {
        }
        this.f3949d = true;
    }

    /* renamed from: b */
    public FileLock m522b(Context context) {
        String str;
        String str2;
        TbsLog.m394i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = f3946e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (C8615w.class) {
            if (f3946e == null) {
                f3946e = FileUtil.m404e(context);
                if (f3946e == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded: " + f3946e;
                }
                TbsLog.m394i(str, str2);
            }
        }
        return f3946e;
    }

    /* renamed from: b */
    public boolean m523b() {
        if (QbSdk.f3374a) {
            return false;
        }
        return this.f3948c;
    }

    /* renamed from: c */
    public C8616x m521c() {
        if (QbSdk.f3374a) {
            return null;
        }
        return this.f3947b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m520d() {
        return this.f3949d;
    }
}
