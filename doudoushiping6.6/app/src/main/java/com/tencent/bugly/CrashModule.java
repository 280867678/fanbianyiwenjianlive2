package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.info.C12213a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.C12231c;
import com.tencent.bugly.proguard.C12296x;

/* loaded from: classes5.dex */
public class CrashModule extends AbstractC12197a {
    public static final int MODULE_ID = 1004;

    /* renamed from: c */
    private static int f41315c;

    /* renamed from: e */
    private static CrashModule f41316e = new CrashModule();

    /* renamed from: a */
    private long f41317a;

    /* renamed from: b */
    private BuglyStrategy.C12196a f41318b;

    /* renamed from: d */
    private boolean f41319d = false;

    public static CrashModule getInstance() {
        CrashModule crashModule = f41316e;
        crashModule.f41320id = 1004;
        return crashModule;
    }

    public synchronized boolean hasInitialized() {
        return this.f41319d;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007a A[Catch: all -> 0x00a4, TryCatch #0 {, blocks: (B:4:0x0003, B:7:0x0009, B:9:0x0039, B:10:0x0047, B:12:0x004c, B:15:0x0053, B:16:0x005e, B:18:0x0063, B:21:0x006a, B:22:0x0075, B:24:0x007a, B:26:0x0081), top: B:33:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    @Override // com.tencent.bugly.AbstractC12197a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void init(android.content.Context r12, boolean r13, com.tencent.bugly.BuglyStrategy r14) {
        /*
            r11 = this;
            monitor-enter(r11)
            if (r12 == 0) goto La7
            boolean r0 = r11.f41319d     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L9
            goto La7
        L9:
            java.lang.String r0 = "Initializing crash module."
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> La4
            com.tencent.bugly.proguard.C12296x.m30576a(r0, r2)     // Catch: java.lang.Throwable -> La4
            com.tencent.bugly.proguard.n r0 = com.tencent.bugly.proguard.C12279n.m30677a()     // Catch: java.lang.Throwable -> La4
            int r2 = com.tencent.bugly.CrashModule.f41315c     // Catch: java.lang.Throwable -> La4
            r3 = 1
            int r2 = r2 + r3
            com.tencent.bugly.CrashModule.f41315c = r2     // Catch: java.lang.Throwable -> La4
            r4 = 1004(0x3ec, float:1.407E-42)
            r0.m30675a(r4, r2)     // Catch: java.lang.Throwable -> La4
            r11.f41319d = r3     // Catch: java.lang.Throwable -> La4
            com.tencent.bugly.crashreport.CrashReport.setContext(r12)     // Catch: java.lang.Throwable -> La4
            r11.m31072a(r12, r14)     // Catch: java.lang.Throwable -> La4
            r5 = 1004(0x3ec, float:1.407E-42)
            com.tencent.bugly.BuglyStrategy$a r8 = r11.f41318b     // Catch: java.lang.Throwable -> La4
            r9 = 0
            r10 = 0
            r6 = r12
            r7 = r13
            com.tencent.bugly.crashreport.crash.c r13 = com.tencent.bugly.crashreport.crash.C12231c.m30854a(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> La4
            r13.m30842e()     // Catch: java.lang.Throwable -> La4
            if (r14 == 0) goto L47
            int r0 = r14.getCallBackType()     // Catch: java.lang.Throwable -> La4
            r13.m30855a(r0)     // Catch: java.lang.Throwable -> La4
            boolean r0 = r14.getCloseErrorCallback()     // Catch: java.lang.Throwable -> La4
            r13.m30848a(r0)     // Catch: java.lang.Throwable -> La4
        L47:
            r13.m30834m()     // Catch: java.lang.Throwable -> La4
            if (r14 == 0) goto L5e
            boolean r0 = r14.isEnableNativeCrashMonitor()     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L53
            goto L5e
        L53:
            java.lang.String r0 = "[crash] Closed native crash monitor!"
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> La4
            com.tencent.bugly.proguard.C12296x.m30576a(r0, r2)     // Catch: java.lang.Throwable -> La4
            r13.m30841f()     // Catch: java.lang.Throwable -> La4
            goto L61
        L5e:
            r13.m30840g()     // Catch: java.lang.Throwable -> La4
        L61:
            if (r14 == 0) goto L75
            boolean r0 = r14.isEnableANRCrashMonitor()     // Catch: java.lang.Throwable -> La4
            if (r0 == 0) goto L6a
            goto L75
        L6a:
            java.lang.String r0 = "[crash] Closed ANR monitor!"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> La4
            com.tencent.bugly.proguard.C12296x.m30576a(r0, r1)     // Catch: java.lang.Throwable -> La4
            r13.m30838i()     // Catch: java.lang.Throwable -> La4
            goto L78
        L75:
            r13.m30839h()     // Catch: java.lang.Throwable -> La4
        L78:
            if (r14 == 0) goto L7f
            long r0 = r14.getAppReportDelay()     // Catch: java.lang.Throwable -> La4
            goto L81
        L7f:
            r0 = 0
        L81:
            r13.m30853a(r0)     // Catch: java.lang.Throwable -> La4
            r13.m30835l()     // Catch: java.lang.Throwable -> La4
            com.tencent.bugly.crashreport.crash.C12234d.m30826a(r12)     // Catch: java.lang.Throwable -> La4
            com.tencent.bugly.crashreport.crash.BuglyBroadcastReceiver r13 = com.tencent.bugly.crashreport.crash.BuglyBroadcastReceiver.getInstance()     // Catch: java.lang.Throwable -> La4
            java.lang.String r14 = "android.net.conn.CONNECTIVITY_CHANGE"
            r13.addFilter(r14)     // Catch: java.lang.Throwable -> La4
            r13.register(r12)     // Catch: java.lang.Throwable -> La4
            com.tencent.bugly.proguard.n r12 = com.tencent.bugly.proguard.C12279n.m30677a()     // Catch: java.lang.Throwable -> La4
            int r13 = com.tencent.bugly.CrashModule.f41315c     // Catch: java.lang.Throwable -> La4
            int r13 = r13 - r3
            com.tencent.bugly.CrashModule.f41315c = r13     // Catch: java.lang.Throwable -> La4
            r12.m30675a(r4, r13)     // Catch: java.lang.Throwable -> La4
            monitor-exit(r11)
            return
        La4:
            r12 = move-exception
            monitor-exit(r11)
            throw r12
        La7:
            monitor-exit(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.CrashModule.init(android.content.Context, boolean, com.tencent.bugly.BuglyStrategy):void");
    }

    /* renamed from: a */
    private synchronized void m31072a(Context context, BuglyStrategy buglyStrategy) {
        if (buglyStrategy != null) {
            String libBuglySOFilePath = buglyStrategy.getLibBuglySOFilePath();
            if (!TextUtils.isEmpty(libBuglySOFilePath)) {
                C12213a.m30993a(context).f41447n = libBuglySOFilePath;
                C12296x.m30576a("setted libBugly.so file path :%s", libBuglySOFilePath);
            }
            if (buglyStrategy.getCrashHandleCallback() != null) {
                this.f41318b = buglyStrategy.getCrashHandleCallback();
                C12296x.m30576a("setted CrashHanldeCallback", new Object[0]);
            }
            if (buglyStrategy.getAppReportDelay() > 0) {
                this.f41317a = buglyStrategy.getAppReportDelay();
                C12296x.m30576a("setted delay: %d", Long.valueOf(this.f41317a));
            }
        }
    }

    @Override // com.tencent.bugly.AbstractC12197a
    public void onServerStrategyChanged(StrategyBean strategyBean) {
        C12231c a;
        if (strategyBean != null && (a = C12231c.m30856a()) != null) {
            a.m30852a(strategyBean);
        }
    }

    @Override // com.tencent.bugly.AbstractC12197a
    public String[] getTables() {
        return new String[]{"t_cr"};
    }
}
