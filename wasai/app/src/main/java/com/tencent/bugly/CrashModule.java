package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.info.C3888a;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.C3910c;
import com.tencent.bugly.proguard.C3971x;

/* compiled from: BUGLY */
/* loaded from: classes.dex */
public class CrashModule extends AbstractC3873a {
    public static final int MODULE_ID = 1004;

    /* renamed from: c */
    private static int f17993c;

    /* renamed from: e */
    private static CrashModule f17994e = new CrashModule();

    /* renamed from: a */
    private long f17995a;

    /* renamed from: b */
    private BuglyStrategy.C3872a f17996b;

    /* renamed from: d */
    private boolean f17997d = false;

    public static CrashModule getInstance() {
        CrashModule crashModule = f17994e;
        crashModule.f17998id = 1004;
        return crashModule;
    }

    public synchronized boolean hasInitialized() {
        return this.f17997d;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008b A[Catch: all -> 0x00bd, TryCatch #0 {, blocks: (B:4:0x0003, B:7:0x0009, B:9:0x0039, B:11:0x004f, B:13:0x0055, B:14:0x0058, B:16:0x005d, B:19:0x0064, B:20:0x006f, B:22:0x0074, B:25:0x007b, B:26:0x0086, B:28:0x008b, B:30:0x0093, B:32:0x009a), top: B:39:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0093 A[Catch: all -> 0x00bd, TryCatch #0 {, blocks: (B:4:0x0003, B:7:0x0009, B:9:0x0039, B:11:0x004f, B:13:0x0055, B:14:0x0058, B:16:0x005d, B:19:0x0064, B:20:0x006f, B:22:0x0074, B:25:0x007b, B:26:0x0086, B:28:0x008b, B:30:0x0093, B:32:0x009a), top: B:39:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    @Override // com.tencent.bugly.AbstractC3873a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void init(android.content.Context r12, boolean r13, com.tencent.bugly.BuglyStrategy r14) {
        /*
            r11 = this;
            monitor-enter(r11)
            if (r12 == 0) goto L_0x00c0
            boolean r0 = r11.f17997d     // Catch: all -> 0x00bd
            if (r0 == 0) goto L_0x0009
            goto L_0x00c0
        L_0x0009:
            java.lang.String r0 = "Initializing crash module."
            r1 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: all -> 0x00bd
            com.tencent.bugly.proguard.C3971x.m5871a(r0, r2)     // Catch: all -> 0x00bd
            com.tencent.bugly.proguard.n r0 = com.tencent.bugly.proguard.C3954n.m5953a()     // Catch: all -> 0x00bd
            int r2 = com.tencent.bugly.CrashModule.f17993c     // Catch: all -> 0x00bd
            r3 = 1
            int r2 = r2 + r3
            com.tencent.bugly.CrashModule.f17993c = r2     // Catch: all -> 0x00bd
            r4 = 1004(0x3ec, float:1.407E-42)
            r0.m5951a(r4, r2)     // Catch: all -> 0x00bd
            r11.f17997d = r3     // Catch: all -> 0x00bd
            com.tencent.bugly.crashreport.CrashReport.setContext(r12)     // Catch: all -> 0x00bd
            r11.m6322a(r12, r14)     // Catch: all -> 0x00bd
            r5 = 1004(0x3ec, float:1.407E-42)
            com.tencent.bugly.BuglyStrategy$a r8 = r11.f17996b     // Catch: all -> 0x00bd
            r9 = 0
            r10 = 0
            r6 = r12
            r7 = r13
            com.tencent.bugly.crashreport.crash.c r13 = com.tencent.bugly.crashreport.crash.C3910c.m6128a(r5, r6, r7, r8, r9, r10)     // Catch: all -> 0x00bd
            r13.m6115f()     // Catch: all -> 0x00bd
            if (r14 == 0) goto L_0x004d
            int r0 = r14.getCallBackType()     // Catch: all -> 0x00bd
            r13.m6129a(r0)     // Catch: all -> 0x00bd
            boolean r0 = r14.getCloseErrorCallback()     // Catch: all -> 0x00bd
            r13.m6122a(r0)     // Catch: all -> 0x00bd
            boolean r0 = r14.isUploadSpotCrash()     // Catch: all -> 0x00bd
            com.tencent.bugly.crashreport.crash.C3910c.f18278l = r0     // Catch: all -> 0x00bd
        L_0x004d:
            if (r14 == 0) goto L_0x0058
            boolean r0 = r14.isEnableCatchAnrTrace()     // Catch: all -> 0x00bd
            if (r0 == 0) goto L_0x0058
            r13.m6110k()     // Catch: all -> 0x00bd
        L_0x0058:
            r13.m6106o()     // Catch: all -> 0x00bd
            if (r14 == 0) goto L_0x006f
            boolean r0 = r14.isEnableNativeCrashMonitor()     // Catch: all -> 0x00bd
            if (r0 == 0) goto L_0x0064
            goto L_0x006f
        L_0x0064:
            java.lang.String r0 = "[crash] Closed native crash monitor!"
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch: all -> 0x00bd
            com.tencent.bugly.proguard.C3971x.m5871a(r0, r2)     // Catch: all -> 0x00bd
            r13.m6114g()     // Catch: all -> 0x00bd
            goto L_0x0072
        L_0x006f:
            r13.m6113h()     // Catch: all -> 0x00bd
        L_0x0072:
            if (r14 == 0) goto L_0x0086
            boolean r0 = r14.isEnableANRCrashMonitor()     // Catch: all -> 0x00bd
            if (r0 == 0) goto L_0x007b
            goto L_0x0086
        L_0x007b:
            java.lang.String r0 = "[crash] Closed ANR monitor!"
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch: all -> 0x00bd
            com.tencent.bugly.proguard.C3971x.m5871a(r0, r1)     // Catch: all -> 0x00bd
            r13.m6111j()     // Catch: all -> 0x00bd
            goto L_0x0089
        L_0x0086:
            r13.m6112i()     // Catch: all -> 0x00bd
        L_0x0089:
            if (r14 == 0) goto L_0x0091
            boolean r0 = r14.isMerged()     // Catch: all -> 0x00bd
            com.tencent.bugly.crashreport.crash.C3910c.f18270d = r0     // Catch: all -> 0x00bd
        L_0x0091:
            if (r14 == 0) goto L_0x0098
            long r0 = r14.getAppReportDelay()     // Catch: all -> 0x00bd
            goto L_0x009a
        L_0x0098:
            r0 = 0
        L_0x009a:
            r13.m6127a(r0)     // Catch: all -> 0x00bd
            r13.m6107n()     // Catch: all -> 0x00bd
            com.tencent.bugly.crashreport.crash.C3913d.m6098a(r12)     // Catch: all -> 0x00bd
            com.tencent.bugly.crashreport.crash.BuglyBroadcastReceiver r13 = com.tencent.bugly.crashreport.crash.BuglyBroadcastReceiver.getInstance()     // Catch: all -> 0x00bd
            java.lang.String r14 = "android.net.conn.CONNECTIVITY_CHANGE"
            r13.addFilter(r14)     // Catch: all -> 0x00bd
            r13.register(r12)     // Catch: all -> 0x00bd
            com.tencent.bugly.proguard.n r12 = com.tencent.bugly.proguard.C3954n.m5953a()     // Catch: all -> 0x00bd
            int r13 = com.tencent.bugly.CrashModule.f17993c     // Catch: all -> 0x00bd
            int r13 = r13 - r3
            com.tencent.bugly.CrashModule.f17993c = r13     // Catch: all -> 0x00bd
            r12.m5951a(r4, r13)     // Catch: all -> 0x00bd
            monitor-exit(r11)
            return
        L_0x00bd:
            r12 = move-exception
            monitor-exit(r11)
            throw r12
        L_0x00c0:
            monitor-exit(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.bugly.CrashModule.init(android.content.Context, boolean, com.tencent.bugly.BuglyStrategy):void");
    }

    /* renamed from: a */
    private synchronized void m6322a(Context context, BuglyStrategy buglyStrategy) {
        if (buglyStrategy != null) {
            String libBuglySOFilePath = buglyStrategy.getLibBuglySOFilePath();
            if (!TextUtils.isEmpty(libBuglySOFilePath)) {
                C3888a.m6262a(context).f18111m = libBuglySOFilePath;
                C3971x.m5871a("setted libBugly.so file path :%s", libBuglySOFilePath);
            }
            if (buglyStrategy.getCrashHandleCallback() != null) {
                this.f17996b = buglyStrategy.getCrashHandleCallback();
                C3971x.m5871a("setted CrashHanldeCallback", new Object[0]);
            }
            if (buglyStrategy.getAppReportDelay() > 0) {
                this.f17995a = buglyStrategy.getAppReportDelay();
                C3971x.m5871a("setted delay: %d", Long.valueOf(this.f17995a));
            }
        }
    }

    @Override // com.tencent.bugly.AbstractC3873a
    public void onServerStrategyChanged(StrategyBean strategyBean) {
        C3910c a;
        if (strategyBean != null && (a = C3910c.m6130a()) != null) {
            a.m6126a(strategyBean);
        }
    }

    @Override // com.tencent.bugly.AbstractC3873a
    public String[] getTables() {
        return new String[]{"t_cr"};
    }
}
