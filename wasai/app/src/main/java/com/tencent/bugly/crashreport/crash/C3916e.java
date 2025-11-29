package com.tencent.bugly.crashreport.crash;

import android.content.Context;
import com.p416ut.device.AidConstants;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.info.C3889b;
import com.tencent.bugly.crashreport.common.strategy.C3891a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.C3971x;
import com.tencent.bugly.proguard.C3972y;
import com.tencent.bugly.proguard.C3975z;
import com.tencent.qcloud.core.util.IOUtils;
import java.lang.Thread;
import java.util.HashMap;

/* compiled from: BUGLY */
/* renamed from: com.tencent.bugly.crashreport.crash.e */
/* loaded from: classes.dex */
public final class C3916e implements Thread.UncaughtExceptionHandler {

    /* renamed from: h */
    private static String f18313h;

    /* renamed from: i */
    private static final Object f18314i = new Object();

    /* renamed from: a */
    private Context f18315a;

    /* renamed from: b */
    private C3908b f18316b;

    /* renamed from: c */
    private C3891a f18317c;

    /* renamed from: d */
    private C3888a f18318d;

    /* renamed from: e */
    private Thread.UncaughtExceptionHandler f18319e;

    /* renamed from: f */
    private Thread.UncaughtExceptionHandler f18320f;

    /* renamed from: g */
    private boolean f18321g = false;

    /* renamed from: j */
    private int f18322j;

    public C3916e(Context context, C3908b bVar, C3891a aVar, C3888a aVar2) {
        this.f18315a = context;
        this.f18316b = bVar;
        this.f18317c = aVar;
        this.f18318d = aVar2;
    }

    /* renamed from: a */
    public final synchronized void m6094a() {
        if (this.f18322j >= 10) {
            C3971x.m5871a("java crash handler over %d, no need set.", 10);
            return;
        }
        this.f18321g = true;
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            if (!getClass().getName().equals(defaultUncaughtExceptionHandler.getClass().getName())) {
                if ("com.android.internal.os.RuntimeInit$UncaughtHandler".equals(defaultUncaughtExceptionHandler.getClass().getName())) {
                    C3971x.m5871a("backup system java handler: %s", defaultUncaughtExceptionHandler.toString());
                    this.f18320f = defaultUncaughtExceptionHandler;
                    this.f18319e = defaultUncaughtExceptionHandler;
                } else {
                    C3971x.m5871a("backup java handler: %s", defaultUncaughtExceptionHandler.toString());
                    this.f18319e = defaultUncaughtExceptionHandler;
                }
            } else {
                return;
            }
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.f18322j++;
        C3971x.m5871a("registered java monitor: %s", toString());
    }

    /* renamed from: b */
    public final synchronized void m6088b() {
        this.f18321g = false;
        C3971x.m5871a("close java monitor!", new Object[0]);
        if ("bugly".equals(Thread.getDefaultUncaughtExceptionHandler().getClass().getName())) {
            C3971x.m5871a("Java monitor to unregister: %s", toString());
            Thread.setDefaultUncaughtExceptionHandler(this.f18319e);
            this.f18322j--;
        }
    }

    /* renamed from: b */
    private CrashDetailBean m6087b(Thread thread, Throwable th, boolean z, String str, byte[] bArr) {
        String str2;
        if (th == null) {
            C3971x.m5865d("We can do nothing with a null throwable.", new Object[0]);
            return null;
        }
        boolean m = C3910c.m6130a().m6108m();
        String str3 = (!m || !z) ? "" : " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]";
        if (m && z) {
            C3971x.m5864e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        crashDetailBean.f18168C = C3889b.m6209g();
        crashDetailBean.f18169D = C3889b.m6213e();
        crashDetailBean.f18170E = C3889b.m6205i();
        crashDetailBean.f18171F = this.f18318d.m6237l();
        crashDetailBean.f18172G = this.f18318d.m6238k();
        crashDetailBean.f18173H = this.f18318d.m6236m();
        crashDetailBean.f18212w = C3975z.m5842a(this.f18315a, C3910c.f18271e, (String) null);
        crashDetailBean.f18214y = C3972y.m5863a();
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(crashDetailBean.f18214y == null ? 0 : crashDetailBean.f18214y.length);
        C3971x.m5871a("user log size:%d", objArr);
        crashDetailBean.f18191b = z ? 0 : 2;
        crashDetailBean.f18194e = this.f18318d.m6242h();
        crashDetailBean.f18195f = this.f18318d.f18108j;
        crashDetailBean.f18196g = this.f18318d.m6231r();
        crashDetailBean.f18202m = this.f18318d.m6244g();
        String name = th.getClass().getName();
        String b = m6086b(th, AidConstants.EVENT_REQUEST_STARTED);
        if (b == null) {
            b = "";
        }
        Object[] objArr2 = new Object[2];
        objArr2[0] = Integer.valueOf(th.getStackTrace().length);
        objArr2[1] = Boolean.valueOf(th.getCause() != null);
        C3971x.m5864e("stack frame :%d, has cause %b", objArr2);
        String str4 = "";
        if (th.getStackTrace().length > 0) {
            str4 = th.getStackTrace()[0].toString();
        }
        Throwable th2 = th;
        while (th2 != null && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        if (th2 == null || th2 == th) {
            crashDetailBean.f18203n = name;
            crashDetailBean.f18204o = b + str3;
            if (crashDetailBean.f18204o == null) {
                crashDetailBean.f18204o = "";
            }
            crashDetailBean.f18205p = str4;
            str2 = m6089a(th, C3910c.f18272f);
            crashDetailBean.f18206q = str2;
        } else {
            crashDetailBean.f18203n = th2.getClass().getName();
            crashDetailBean.f18204o = m6086b(th2, AidConstants.EVENT_REQUEST_STARTED);
            if (crashDetailBean.f18204o == null) {
                crashDetailBean.f18204o = "";
            }
            if (th2.getStackTrace().length > 0) {
                crashDetailBean.f18205p = th2.getStackTrace()[0].toString();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(name);
            sb.append(":");
            sb.append(b);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            sb.append(str4);
            sb.append("\n......");
            sb.append("\nCaused by:\n");
            sb.append(crashDetailBean.f18203n);
            sb.append(":");
            sb.append(crashDetailBean.f18204o);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            str2 = m6089a(th2, C3910c.f18272f);
            sb.append(str2);
            crashDetailBean.f18206q = sb.toString();
        }
        crashDetailBean.f18207r = System.currentTimeMillis();
        crashDetailBean.f18210u = C3975z.m5822a(crashDetailBean.f18206q.getBytes());
        try {
            crashDetailBean.f18215z = C3975z.m5845a(C3910c.f18272f, false);
            crashDetailBean.f18166A = this.f18318d.f18102d;
            crashDetailBean.f18167B = thread.getName() + "(" + thread.getId() + ")";
            crashDetailBean.f18215z.put(crashDetailBean.f18167B, str2);
            crashDetailBean.f18174I = this.f18318d.m6229t();
            crashDetailBean.f18197h = this.f18318d.m6232q();
            crashDetailBean.f18198i = this.f18318d.m6268C();
            crashDetailBean.f18178M = this.f18318d.f18084a;
            crashDetailBean.f18179N = this.f18318d.m6264a();
            if (z) {
                this.f18316b.m6134d(crashDetailBean);
            } else {
                boolean z2 = str != null && str.length() > 0;
                boolean z3 = bArr != null && bArr.length > 0;
                if (z2) {
                    crashDetailBean.f18180O = new HashMap(1);
                    crashDetailBean.f18180O.put("UserData", str);
                }
                if (z3) {
                    crashDetailBean.f18186U = bArr;
                }
            }
            crashDetailBean.f18182Q = this.f18318d.m6270A();
            crashDetailBean.f18183R = this.f18318d.m6269B();
            crashDetailBean.f18184S = this.f18318d.m6228u();
            crashDetailBean.f18185T = this.f18318d.m6223z();
        } catch (Throwable th3) {
            C3971x.m5864e("handle crash error %s", th3.toString());
        }
        return crashDetailBean;
    }

    /* renamed from: a */
    private static boolean m6091a(Thread thread) {
        synchronized (f18314i) {
            if (f18313h != null && thread.getName().equals(f18313h)) {
                return true;
            }
            f18313h = thread.getName();
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b1, code lost:
        if (r8.f18320f != null) goto L_0x0082;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01b5, code lost:
        com.tencent.bugly.proguard.C3971x.m5864e("crashreport last handle start!", new java.lang.Object[0]);
        com.tencent.bugly.proguard.C3971x.m5864e("current process die", new java.lang.Object[0]);
        android.os.Process.killProcess(android.os.Process.myPid());
        java.lang.System.exit(1);
        com.tencent.bugly.proguard.C3971x.m5864e("crashreport last handle end!", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d4, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01f1, code lost:
        if (r8.f18320f != null) goto L_0x0082;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6090a(java.lang.Thread r9, java.lang.Throwable r10, boolean r11, java.lang.String r12, byte[] r13) {
        /*
            Method dump skipped, instructions count: 591
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.crashreport.crash.C3916e.m6090a(java.lang.Thread, java.lang.Throwable, boolean, java.lang.String, byte[]):void");
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        synchronized (f18314i) {
            m6090a(thread, th, true, null, null);
        }
    }

    /* renamed from: a */
    private static boolean m6092a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        StackTraceElement[] stackTrace;
        if (uncaughtExceptionHandler == null) {
            return true;
        }
        String name = uncaughtExceptionHandler.getClass().getName();
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            String className = stackTraceElement.getClassName();
            String methodName = stackTraceElement.getMethodName();
            if (name.equals(className) && "uncaughtException".equals(methodName)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public final synchronized void m6093a(StrategyBean strategyBean) {
        if (strategyBean != null) {
            if (strategyBean.f18132e != this.f18321g) {
                C3971x.m5871a("java changed to %b", Boolean.valueOf(strategyBean.f18132e));
                if (strategyBean.f18132e) {
                    m6094a();
                    return;
                }
                m6088b();
            }
        }
    }

    /* renamed from: a */
    private static String m6089a(Throwable th, int i) {
        StackTraceElement[] stackTrace;
        if (th == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            if (th.getStackTrace() != null) {
                for (StackTraceElement stackTraceElement : th.getStackTrace()) {
                    if (i <= 0 || sb.length() < i) {
                        sb.append(stackTraceElement.toString());
                        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
                    } else {
                        sb.append("\n[Stack over limit size :" + i + " , has been cutted !]");
                        return sb.toString();
                    }
                }
            }
        } catch (Throwable th2) {
            C3971x.m5864e("gen stack error %s", th2.toString());
        }
        return sb.toString();
    }

    /* renamed from: b */
    private static String m6086b(Throwable th, int i) {
        if (th.getMessage() == null) {
            return "";
        }
        if (th.getMessage().length() <= 1000) {
            return th.getMessage();
        }
        return th.getMessage().substring(0, AidConstants.EVENT_REQUEST_STARTED) + "\n[Message over limit size:1000, has been cutted!]";
    }
}
