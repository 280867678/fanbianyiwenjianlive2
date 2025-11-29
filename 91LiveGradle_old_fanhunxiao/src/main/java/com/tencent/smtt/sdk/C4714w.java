package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* access modifiers changed from: package-private */
/* renamed from: com.tencent.smtt.sdk.w */
public class C4714w {

    /* renamed from: a */
    private static C4714w f2695a;

    /* renamed from: e */
    private static FileLock f2696e;

    /* renamed from: b */
    private C4715x f2697b;

    /* renamed from: c */
    private boolean f2698c;

    /* renamed from: d */
    private boolean f2699d;

    private C4714w() {
    }

    /* renamed from: a */
    public static C4714w m2839a() {
        if (f2695a == null) {
            synchronized (C4714w.class) {
                if (f2695a == null) {
                    f2695a = new C4714w();
                }
            }
        }
        return f2695a;
    }

    /* renamed from: a */
    public C4715x mo52497a(boolean z) {
        return z ? this.f2697b : mo52501c();
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x01b6  */
    /* renamed from: a */
    public synchronized void mo52498a(Context context) {
        Throwable th;
        TbsCoreLoadStat instance;
        int i;
        Throwable th2;
        TbsCoreLoadStat instance2;
        int i2;
        Throwable th3;
        TbsLog.m2975i("X5CoreEngine", "init #1");
        C4660f a = C4660f.m2539a(true);
        a.mo52303a(context, false, false);
        StringBuilder sb = new StringBuilder();
        C4699u a2 = a.mo52302a();
        Object obj = null;
        if (!a.mo52305b() || a2 == null) {
            this.f2698c = false;
            sb.append("can not use X5 by !tbs available");
        } else if (!this.f2699d) {
            this.f2697b = new C4715x(a2.mo52445b());
            try {
                this.f2698c = this.f2697b.mo52514a();
                if (!this.f2698c) {
                    sb.append("can not use X5 by x5corewizard return false");
                }
            } catch (NoSuchMethodException unused) {
                this.f2698c = true;
            } catch (Throwable th4) {
                th = th4;
                this.f2698c = false;
                sb.append("can not use x5 by throwable " + Log.getStackTraceString(th));
            }
            th = null;
            if (this.f2698c) {
                CookieManager.getInstance().mo51567a(context, true, true);
                CookieManager.getInstance().mo51566a();
            }
            TbsLog.m2975i("X5CoreEngine", "init  mCanUseX5 is " + this.f2698c);
            if (this.f2698c) {
                TbsLog.m2973e("X5CoreEngine", "mCanUseX5 is false --> report");
                if (!a.mo52305b() || a2 == null || th != null) {
                    if (a.mo52305b()) {
                        instance = TbsCoreLoadStat.getInstance();
                        i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE;
                        th2 = new Throwable("mCanUseX5=false, available true, reason: " + th);
                    } else {
                        instance = TbsCoreLoadStat.getInstance();
                        i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE;
                        th2 = new Throwable("mCanUseX5=false, available false, reason: " + th);
                    }
                    instance.mo51751a(context, i, th2);
                } else {
                    try {
                        DexLoader b = a2.mo52445b();
                        if (b != null) {
                            obj = b.invokeStaticMethod("com.tencent.tbs.tbsshell.TBSShell", "getLoadFailureDetails", new Class[0], new Object[0]);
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
                    instance2.mo51751a(context, i2, th3);
                }
            } else {
                TbsLog.m2975i("X5CoreEngine", "init  sTbsCoreLoadFileLock is " + f2696e);
                if (f2696e == null) {
                    mo52499b(context);
                }
            }
            this.f2699d = true;
        }
        th = null;
        TbsLog.m2975i("X5CoreEngine", "init  mCanUseX5 is " + this.f2698c);
        if (this.f2698c) {
        }
        this.f2699d = true;
    }

    /* renamed from: b */
    public FileLock mo52499b(Context context) {
        String str;
        String str2;
        TbsLog.m2975i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = f2696e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (C4714w.class) {
            if (f2696e == null) {
                f2696e = FileUtil.m2963e(context);
                if (f2696e == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded: " + f2696e;
                }
                TbsLog.m2975i(str, str2);
            }
        }
        return f2696e;
    }

    /* renamed from: b */
    public boolean mo52500b() {
        if (QbSdk.f2124a) {
            return false;
        }
        return this.f2698c;
    }

    /* renamed from: c */
    public C4715x mo52501c() {
        if (QbSdk.f2124a) {
            return null;
        }
        return this.f2697b;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean mo52502d() {
        return this.f2699d;
    }
}
