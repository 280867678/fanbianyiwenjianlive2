package com.tencent.smtt.sdk;

import android.content.Context;
import android.util.Log;
import com.tencent.smtt.export.external.DexLoader;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import java.nio.channels.FileLock;

/* renamed from: com.tencent.smtt.sdk.w */
/* loaded from: classes2.dex */
public class C3777w {

    /* renamed from: a */
    public static C3777w f11350a;

    /* renamed from: e */
    public static FileLock f11351e;

    /* renamed from: b */
    public C3778x f11352b;

    /* renamed from: c */
    public boolean f11353c;

    /* renamed from: d */
    public boolean f11354d;

    /* renamed from: a */
    public static C3777w m11466a() {
        if (f11350a == null) {
            synchronized (C3777w.class) {
                if (f11350a == null) {
                    f11350a = new C3777w();
                }
            }
        }
        return f11350a;
    }

    /* renamed from: a */
    public C3778x m11464a(boolean z) {
        return z ? this.f11352b : m11461c();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x009a A[Catch: all -> 0x01c5, TRY_LEAVE, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:13:0x0045, B:14:0x0060, B:16:0x0063, B:18:0x0067, B:19:0x0076, B:21:0x007e, B:23:0x009a, B:36:0x010d, B:38:0x0119, B:39:0x0139, B:40:0x013e, B:41:0x015f, B:43:0x0165, B:44:0x0181, B:45:0x0185, B:46:0x01a2, B:48:0x01be, B:49:0x01c1, B:27:0x00ab, B:29:0x00b1, B:30:0x00bd, B:32:0x00c1, B:33:0x00f0, B:35:0x00f4, B:9:0x0032, B:11:0x003e), top: B:56:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a2 A[Catch: all -> 0x01c5, TryCatch #3 {, blocks: (B:3:0x0001, B:6:0x0023, B:8:0x0027, B:13:0x0045, B:14:0x0060, B:16:0x0063, B:18:0x0067, B:19:0x0076, B:21:0x007e, B:23:0x009a, B:36:0x010d, B:38:0x0119, B:39:0x0139, B:40:0x013e, B:41:0x015f, B:43:0x0165, B:44:0x0181, B:45:0x0185, B:46:0x01a2, B:48:0x01be, B:49:0x01c1, B:27:0x00ab, B:29:0x00b1, B:30:0x00bd, B:32:0x00c1, B:33:0x00f0, B:35:0x00f4, B:9:0x0032, B:11:0x003e), top: B:56:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m11465a(Context context) {
        Throwable th;
        TbsCoreLoadStat instance;
        int i;
        Throwable th2;
        TbsCoreLoadStat instance2;
        int i2;
        Throwable th3;
        Throwable th4;
        TbsLog.m11334i("X5CoreEngine", "init #1");
        C3723f a = C3723f.m11762a(true);
        a.m11764a(context, false, false);
        StringBuilder sb = new StringBuilder();
        C3762u a2 = a.m11766a();
        Object obj = null;
        if (!a.m11761b() || a2 == null) {
            this.f11353c = false;
            sb.append("can not use X5 by !tbs available");
        } else if (!this.f11354d) {
            this.f11352b = new C3778x(a2.m11534b());
            try {
                this.f11353c = this.f11352b.m11459a();
                if (!this.f11353c) {
                    sb.append("can not use X5 by x5corewizard return false");
                }
            } catch (NoSuchMethodException unused) {
                this.f11353c = true;
            } catch (Throwable th5) {
                th = th5;
                this.f11353c = false;
                sb.append("can not use x5 by throwable " + Log.getStackTraceString(th));
            }
            th = null;
            if (this.f11353c) {
                CookieManager.getInstance().m11998a(context, true, true);
                CookieManager.getInstance().m11999a();
            }
            TbsLog.m11334i("X5CoreEngine", "init  mCanUseX5 is " + this.f11353c);
            if (this.f11353c) {
                TbsLog.m11336e("X5CoreEngine", "mCanUseX5 is false --> report");
                if (!a.m11761b() || a2 == null || th != null) {
                    if (a.m11761b()) {
                        instance = TbsCoreLoadStat.getInstance();
                        i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE;
                        th2 = new Throwable("mCanUseX5=false, available true, reason: " + th);
                    } else {
                        instance = TbsCoreLoadStat.getInstance();
                        i = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE;
                        th2 = new Throwable("mCanUseX5=false, available false, reason: " + th);
                    }
                    instance.m11957a(context, i, th2);
                } else {
                    DexLoader b = a2.m11534b();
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
                        i2 = TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH;
                        th3 = new Throwable("X5CoreEngine::init, mCanUseX5=false, available true, details: " + sb.toString());
                    } else {
                        instance2 = TbsCoreLoadStat.getInstance();
                        i2 = TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5;
                        th3 = new Throwable("X5CoreEngine::init, mCanUseX5=false, available true, details: " + sb.toString());
                    }
                    instance2.m11957a(context, i2, th3);
                }
            } else {
                TbsLog.m11334i("X5CoreEngine", "init  sTbsCoreLoadFileLock is " + f11351e);
                if (f11351e == null) {
                    m11462b(context);
                }
            }
            this.f11354d = true;
        }
        th = null;
        TbsLog.m11334i("X5CoreEngine", "init  mCanUseX5 is " + this.f11353c);
        if (this.f11353c) {
        }
        this.f11354d = true;
    }

    /* renamed from: b */
    public FileLock m11462b(Context context) {
        String str;
        String str2;
        TbsLog.m11334i("X5CoreEngine", "tryTbsCoreLoadFileLock ##");
        FileLock fileLock = f11351e;
        if (fileLock != null) {
            return fileLock;
        }
        synchronized (C3777w.class) {
            if (f11351e == null) {
                f11351e = FileUtil.m11344e(context);
                if (f11351e == null) {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock failed!";
                } else {
                    str = "X5CoreEngine";
                    str2 = "init -- sTbsCoreLoadFileLock succeeded: " + f11351e;
                }
                TbsLog.m11334i(str, str2);
            }
        }
        return f11351e;
    }

    /* renamed from: b */
    public boolean m11463b() {
        if (QbSdk.f10779a) {
            return false;
        }
        return this.f11353c;
    }

    /* renamed from: c */
    public C3778x m11461c() {
        if (QbSdk.f10779a) {
            return null;
        }
        return this.f11352b;
    }

    /* renamed from: d */
    public boolean m11460d() {
        return this.f11354d;
    }
}
