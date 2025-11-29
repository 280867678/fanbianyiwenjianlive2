package com.tencent.bugly.crashreport.crash;

import android.content.Context;
import android.os.Process;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.info.C12214b;
import com.tencent.bugly.crashreport.common.strategy.C12216a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.C12296x;
import com.tencent.bugly.proguard.C12297y;
import com.tencent.bugly.proguard.C12300z;
import com.xiaomi.mipush.sdk.C16737c;
import java.lang.Thread;
import java.util.HashMap;

/* renamed from: com.tencent.bugly.crashreport.crash.e */
/* loaded from: classes5.dex */
public final class C12237e implements Thread.UncaughtExceptionHandler {

    /* renamed from: h */
    private static String f41648h;

    /* renamed from: i */
    private static final Object f41649i = new Object();

    /* renamed from: a */
    private Context f41650a;

    /* renamed from: b */
    private C12229b f41651b;

    /* renamed from: c */
    private C12216a f41652c;

    /* renamed from: d */
    private C12213a f41653d;

    /* renamed from: e */
    private Thread.UncaughtExceptionHandler f41654e;

    /* renamed from: f */
    private Thread.UncaughtExceptionHandler f41655f;

    /* renamed from: g */
    private boolean f41656g = false;

    /* renamed from: j */
    private int f41657j;

    public C12237e(Context context, C12229b bVar, C12216a aVar, C12213a aVar2) {
        this.f41650a = context;
        this.f41651b = bVar;
        this.f41652c = aVar;
        this.f41653d = aVar2;
    }

    /* renamed from: a */
    public final synchronized void m30822a() {
        if (this.f41657j >= 10) {
            C12296x.m30576a("java crash handler over %d, no need set.", 10);
            return;
        }
        this.f41656g = true;
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (defaultUncaughtExceptionHandler != null) {
            if (!getClass().getName().equals(defaultUncaughtExceptionHandler.getClass().getName())) {
                if ("com.android.internal.os.RuntimeInit$UncaughtHandler".equals(defaultUncaughtExceptionHandler.getClass().getName())) {
                    C12296x.m30576a("backup system java handler: %s", defaultUncaughtExceptionHandler.toString());
                    this.f41655f = defaultUncaughtExceptionHandler;
                    this.f41654e = defaultUncaughtExceptionHandler;
                } else {
                    C12296x.m30576a("backup java handler: %s", defaultUncaughtExceptionHandler.toString());
                    this.f41654e = defaultUncaughtExceptionHandler;
                }
            } else {
                return;
            }
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.f41657j++;
        C12296x.m30576a("registered java monitor: %s", toString());
    }

    /* renamed from: b */
    public final synchronized void m30816b() {
        this.f41656g = false;
        C12296x.m30576a("close java monitor!", new Object[0]);
        if (Thread.getDefaultUncaughtExceptionHandler().getClass().getName().contains("bugly")) {
            C12296x.m30576a("Java monitor to unregister: %s", toString());
            Thread.setDefaultUncaughtExceptionHandler(this.f41654e);
            this.f41657j--;
        }
    }

    /* renamed from: b */
    private CrashDetailBean m30815b(Thread thread, Throwable th, boolean z, String str, byte[] bArr) {
        String str2;
        boolean z2 = false;
        if (th == null) {
            C12296x.m30570d("We can do nothing with a null throwable.", new Object[0]);
            return null;
        }
        boolean k = C12231c.m30856a().m30836k();
        String str3 = (!k || !z) ? "" : " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]";
        if (k && z) {
            C12296x.m30569e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        crashDetailBean.f41508C = C12214b.m30933k();
        crashDetailBean.f41509D = C12214b.m30937i();
        crashDetailBean.f41510E = C12214b.m30929m();
        crashDetailBean.f41511F = this.f41653d.m30965p();
        crashDetailBean.f41512G = this.f41653d.m30966o();
        crashDetailBean.f41513H = this.f41653d.m30964q();
        crashDetailBean.f41552w = C12300z.m30545a(this.f41650a, C12231c.f41606e, (String) null);
        crashDetailBean.f41554y = C12297y.m30568a();
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(crashDetailBean.f41554y == null ? 0 : crashDetailBean.f41554y.length);
        C12296x.m30576a("user log size:%d", objArr);
        crashDetailBean.f41531b = z ? 0 : 2;
        crashDetailBean.f41534e = this.f41653d.m30973h();
        crashDetailBean.f41535f = this.f41653d.f41444k;
        crashDetailBean.f41536g = this.f41653d.m30958w();
        crashDetailBean.f41542m = this.f41653d.m30975g();
        String name = th.getClass().getName();
        String b = m30814b(th, 1000);
        if (b == null) {
            b = "";
        }
        Object[] objArr2 = new Object[2];
        objArr2[0] = Integer.valueOf(th.getStackTrace().length);
        objArr2[1] = Boolean.valueOf(th.getCause() != null);
        C12296x.m30569e("stack frame :%d, has cause %b", objArr2);
        String stackTraceElement = th.getStackTrace().length > 0 ? th.getStackTrace()[0].toString() : "";
        Throwable th2 = th;
        while (th2 != null && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        if (th2 == null || th2 == th) {
            crashDetailBean.f41543n = name;
            crashDetailBean.f41544o = b + str3;
            if (crashDetailBean.f41544o == null) {
                crashDetailBean.f41544o = "";
            }
            crashDetailBean.f41545p = stackTraceElement;
            str2 = m30817a(th, C12231c.f41607f);
            crashDetailBean.f41546q = str2;
        } else {
            crashDetailBean.f41543n = th2.getClass().getName();
            crashDetailBean.f41544o = m30814b(th2, 1000);
            if (crashDetailBean.f41544o == null) {
                crashDetailBean.f41544o = "";
            }
            if (th2.getStackTrace().length > 0) {
                crashDetailBean.f41545p = th2.getStackTrace()[0].toString();
            }
            StringBuilder sb = new StringBuilder();
            sb.append(name);
            sb.append(C16737c.f52579I);
            sb.append(b);
            sb.append("\n");
            sb.append(stackTraceElement);
            sb.append("\n......");
            sb.append("\nCaused by:\n");
            sb.append(crashDetailBean.f41543n);
            sb.append(C16737c.f52579I);
            sb.append(crashDetailBean.f41544o);
            sb.append("\n");
            str2 = m30817a(th2, C12231c.f41607f);
            sb.append(str2);
            crashDetailBean.f41546q = sb.toString();
        }
        crashDetailBean.f41547r = System.currentTimeMillis();
        crashDetailBean.f41550u = C12300z.m30512b(crashDetailBean.f41546q.getBytes());
        try {
            crashDetailBean.f41555z = C12300z.m30549a(C12231c.f41607f, false);
            crashDetailBean.f41506A = this.f41653d.f41437d;
            crashDetailBean.f41507B = thread.getName() + "(" + thread.getId() + ")";
            crashDetailBean.f41555z.put(crashDetailBean.f41507B, str2);
            crashDetailBean.f41514I = this.f41653d.m30956y();
            crashDetailBean.f41537h = this.f41653d.m30959v();
            crashDetailBean.f41538i = this.f41653d.m31006J();
            crashDetailBean.f41518M = this.f41653d.f41407a;
            crashDetailBean.f41519N = this.f41653d.m30995a();
            crashDetailBean.f41522Q = this.f41653d.m31008H();
            crashDetailBean.f41523R = this.f41653d.m31007I();
            crashDetailBean.f41524S = this.f41653d.m31014B();
            crashDetailBean.f41525T = this.f41653d.m31009G();
        } catch (Throwable th3) {
            C12296x.m30569e("handle crash error %s", th3.toString());
        }
        if (z) {
            this.f41651b.m30860d(crashDetailBean);
        } else {
            boolean z3 = str != null && str.length() > 0;
            if (bArr != null && bArr.length > 0) {
                z2 = true;
            }
            if (z3) {
                crashDetailBean.f41520O = new HashMap(1);
                crashDetailBean.f41520O.put("UserData", str);
            }
            if (z2) {
                crashDetailBean.f41526U = bArr;
            }
        }
        return crashDetailBean;
    }

    /* renamed from: a */
    private static boolean m30819a(Thread thread) {
        synchronized (f41649i) {
            if (f41648h != null && thread.getName().equals(f41648h)) {
                return true;
            }
            f41648h = thread.getName();
            return false;
        }
    }

    /* renamed from: a */
    public final void m30818a(Thread thread, Throwable th, boolean z, String str, byte[] bArr) {
        if (z) {
            C12296x.m30569e("Java Crash Happen cause by %s(%d)", thread.getName(), Long.valueOf(thread.getId()));
            if (m30819a(thread)) {
                C12296x.m30576a("this class has handled this exception", new Object[0]);
                if (this.f41655f != null) {
                    C12296x.m30576a("call system handler", new Object[0]);
                    this.f41655f.uncaughtException(thread, th);
                } else {
                    C12296x.m30569e("current process die", new Object[0]);
                    Process.killProcess(Process.myPid());
                    System.exit(1);
                }
            }
        } else {
            C12296x.m30569e("Java Catch Happen", new Object[0]);
        }
        try {
            if (!this.f41656g) {
                C12296x.m30571c("Java crash handler is disable. Just return.", new Object[0]);
                if (z) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f41654e;
                    if (uncaughtExceptionHandler != null && m30820a(uncaughtExceptionHandler)) {
                        C12296x.m30569e("sys default last handle start!", new Object[0]);
                        this.f41654e.uncaughtException(thread, th);
                        C12296x.m30569e("sys default last handle end!", new Object[0]);
                    } else if (this.f41655f != null) {
                        C12296x.m30569e("system handle start!", new Object[0]);
                        this.f41655f.uncaughtException(thread, th);
                        C12296x.m30569e("system handle end!", new Object[0]);
                    } else {
                        C12296x.m30569e("crashreport last handle start!", new Object[0]);
                        C12296x.m30569e("current process die", new Object[0]);
                        Process.killProcess(Process.myPid());
                        System.exit(1);
                        C12296x.m30569e("crashreport last handle end!", new Object[0]);
                    }
                }
            } else {
                if (!this.f41652c.m30909b()) {
                    C12296x.m30570d("no remote but still store!", new Object[0]);
                }
                if (this.f41652c.m30907c().f41471g || !this.f41652c.m30909b()) {
                    CrashDetailBean b = m30815b(thread, th, z, str, bArr);
                    if (b == null) {
                        C12296x.m30569e("pkg crash datas fail!", new Object[0]);
                        if (z) {
                            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f41654e;
                            if (uncaughtExceptionHandler2 != null && m30820a(uncaughtExceptionHandler2)) {
                                C12296x.m30569e("sys default last handle start!", new Object[0]);
                                this.f41654e.uncaughtException(thread, th);
                                C12296x.m30569e("sys default last handle end!", new Object[0]);
                            } else if (this.f41655f != null) {
                                C12296x.m30569e("system handle start!", new Object[0]);
                                this.f41655f.uncaughtException(thread, th);
                                C12296x.m30569e("system handle end!", new Object[0]);
                            } else {
                                C12296x.m30569e("crashreport last handle start!", new Object[0]);
                                C12296x.m30569e("current process die", new Object[0]);
                                Process.killProcess(Process.myPid());
                                System.exit(1);
                                C12296x.m30569e("crashreport last handle end!", new Object[0]);
                            }
                        }
                    } else {
                        C12229b.m30871a(z ? "JAVA_CRASH" : "JAVA_CATCH", C12300z.m30551a(), this.f41653d.f41437d, thread.getName(), C12300z.m30528a(th), b);
                        if (!this.f41651b.m30874a(b)) {
                            this.f41651b.m30873a(b, 3000L, z);
                        }
                        if (z) {
                            this.f41651b.m30862c(b);
                        }
                        if (z) {
                            Thread.UncaughtExceptionHandler uncaughtExceptionHandler3 = this.f41654e;
                            if (uncaughtExceptionHandler3 != null && m30820a(uncaughtExceptionHandler3)) {
                                C12296x.m30569e("sys default last handle start!", new Object[0]);
                                this.f41654e.uncaughtException(thread, th);
                                C12296x.m30569e("sys default last handle end!", new Object[0]);
                            } else if (this.f41655f != null) {
                                C12296x.m30569e("system handle start!", new Object[0]);
                                this.f41655f.uncaughtException(thread, th);
                                C12296x.m30569e("system handle end!", new Object[0]);
                            } else {
                                C12296x.m30569e("crashreport last handle start!", new Object[0]);
                                C12296x.m30569e("current process die", new Object[0]);
                                Process.killProcess(Process.myPid());
                                System.exit(1);
                                C12296x.m30569e("crashreport last handle end!", new Object[0]);
                            }
                        }
                    }
                } else {
                    C12296x.m30569e("crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
                    C12229b.m30871a(z ? "JAVA_CRASH" : "JAVA_CATCH", C12300z.m30551a(), this.f41653d.f41437d, thread.getName(), C12300z.m30528a(th), null);
                    if (z) {
                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler4 = this.f41654e;
                        if (uncaughtExceptionHandler4 != null && m30820a(uncaughtExceptionHandler4)) {
                            C12296x.m30569e("sys default last handle start!", new Object[0]);
                            this.f41654e.uncaughtException(thread, th);
                            C12296x.m30569e("sys default last handle end!", new Object[0]);
                        } else if (this.f41655f != null) {
                            C12296x.m30569e("system handle start!", new Object[0]);
                            this.f41655f.uncaughtException(thread, th);
                            C12296x.m30569e("system handle end!", new Object[0]);
                        } else {
                            C12296x.m30569e("crashreport last handle start!", new Object[0]);
                            C12296x.m30569e("current process die", new Object[0]);
                            Process.killProcess(Process.myPid());
                            System.exit(1);
                            C12296x.m30569e("crashreport last handle end!", new Object[0]);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                if (!C12296x.m30575a(th2)) {
                    th2.printStackTrace();
                }
                if (z) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler5 = this.f41654e;
                    if (uncaughtExceptionHandler5 != null && m30820a(uncaughtExceptionHandler5)) {
                        C12296x.m30569e("sys default last handle start!", new Object[0]);
                        this.f41654e.uncaughtException(thread, th);
                        C12296x.m30569e("sys default last handle end!", new Object[0]);
                    } else if (this.f41655f != null) {
                        C12296x.m30569e("system handle start!", new Object[0]);
                        this.f41655f.uncaughtException(thread, th);
                        C12296x.m30569e("system handle end!", new Object[0]);
                    } else {
                        C12296x.m30569e("crashreport last handle start!", new Object[0]);
                        C12296x.m30569e("current process die", new Object[0]);
                        Process.killProcess(Process.myPid());
                        System.exit(1);
                        C12296x.m30569e("crashreport last handle end!", new Object[0]);
                    }
                }
            } catch (Throwable th3) {
                if (z) {
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler6 = this.f41654e;
                    if (uncaughtExceptionHandler6 != null && m30820a(uncaughtExceptionHandler6)) {
                        C12296x.m30569e("sys default last handle start!", new Object[0]);
                        this.f41654e.uncaughtException(thread, th);
                        C12296x.m30569e("sys default last handle end!", new Object[0]);
                    } else if (this.f41655f != null) {
                        C12296x.m30569e("system handle start!", new Object[0]);
                        this.f41655f.uncaughtException(thread, th);
                        C12296x.m30569e("system handle end!", new Object[0]);
                    } else {
                        C12296x.m30569e("crashreport last handle start!", new Object[0]);
                        C12296x.m30569e("current process die", new Object[0]);
                        Process.killProcess(Process.myPid());
                        System.exit(1);
                        C12296x.m30569e("crashreport last handle end!", new Object[0]);
                    }
                }
                throw th3;
            }
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        synchronized (f41649i) {
            m30818a(thread, th, true, null, null);
        }
    }

    /* renamed from: a */
    private static boolean m30820a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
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
    public final synchronized void m30821a(StrategyBean strategyBean) {
        if (strategyBean != null) {
            if (strategyBean.f41471g != this.f41656g) {
                C12296x.m30576a("java changed to %b", Boolean.valueOf(strategyBean.f41471g));
                if (strategyBean.f41471g) {
                    m30822a();
                    return;
                }
                m30816b();
            }
        }
    }

    /* renamed from: a */
    private static String m30817a(Throwable th, int i) {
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
                        sb.append("\n");
                    } else {
                        sb.append("\n[Stack over limit size :" + i + " , has been cutted !]");
                        return sb.toString();
                    }
                }
            }
        } catch (Throwable th2) {
            C12296x.m30569e("gen stack error %s", th2.toString());
        }
        return sb.toString();
    }

    /* renamed from: b */
    private static String m30814b(Throwable th, int i) {
        if (th.getMessage() == null) {
            return "";
        }
        if (th.getMessage().length() <= 1000) {
            return th.getMessage();
        }
        return th.getMessage().substring(0, 1000) + "\n[Message over limit size:1000, has been cutted!]";
    }
}
