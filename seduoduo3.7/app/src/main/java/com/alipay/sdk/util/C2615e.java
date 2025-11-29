package com.alipay.sdk.util;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Pair;
import com.alipay.android.app.IAlixPay;
import com.alipay.android.app.IRemoteServiceCallback;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.data.C2578a;
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.util.C2625k;
import java.util.Map;

/* renamed from: com.alipay.sdk.util.e */
/* loaded from: classes.dex */
public class C2615e {

    /* renamed from: a */
    public Activity f8959a;

    /* renamed from: b */
    public volatile IAlixPay f8960b;

    /* renamed from: d */
    public boolean f8962d;

    /* renamed from: e */
    public AbstractC2619c f8963e;

    /* renamed from: f */
    public final C2605a f8964f;

    /* renamed from: c */
    public final Object f8961c = IAlixPay.class;

    /* renamed from: g */
    public String f8965g = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.util.e$a */
    /* loaded from: classes.dex */
    public class BinderC2617a extends IRemoteServiceCallback.Stub {
        public BinderC2617a() {
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public int getVersion() throws RemoteException {
            return 3;
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public boolean isHideLoadingScreen() throws RemoteException {
            return false;
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void payEnd(boolean z, String str) throws RemoteException {
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void r03(String str, String str2, Map map) throws RemoteException {
            C2568a.m35660b(C2615e.this.f8964f, "wlt", str, str2);
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void startActivity(String str, String str2, int i, Bundle bundle) throws RemoteException {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            if (bundle == null) {
                bundle = new Bundle();
            }
            try {
                bundle.putInt("CallingPid", i);
                intent.putExtras(bundle);
            } catch (Exception e) {
                C2568a.m35664a(C2615e.this.f8964f, "biz", "ErrIntentEx", e);
            }
            intent.setClassName(str, str2);
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    C2605a aVar = C2615e.this.f8964f;
                    C2568a.m35660b(aVar, "biz", "isFg", runningAppProcessInfo.processName + "|" + runningAppProcessInfo.importance + "|");
                }
            } catch (Throwable unused) {
            }
            try {
                if (C2615e.this.f8959a != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    C2615e.this.f8959a.startActivity(intent);
                    C2605a aVar2 = C2615e.this.f8964f;
                    C2568a.m35660b(aVar2, "biz", "stAct2", "" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                } else {
                    C2568a.m35665a(C2615e.this.f8964f, "biz", "ErrActNull", "");
                    Context d = C2615e.this.f8964f.m35510d();
                    if (d != null) {
                        d.startActivity(intent);
                    }
                }
                C2615e.this.f8963e.mo35442b();
            } catch (Throwable th) {
                C2568a.m35664a(C2615e.this.f8964f, "biz", "ErrActNull", th);
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.util.e$b */
    /* loaded from: classes.dex */
    public class ServiceConnectionC2618b implements ServiceConnection {
        public ServiceConnectionC2618b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C2568a.m35666a(C2615e.this.f8964f, "biz", "srvCon");
            synchronized (C2615e.this.f8961c) {
                C2615e.this.f8960b = IAlixPay.Stub.asInterface(iBinder);
                C2615e.this.f8961c.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C2568a.m35666a(C2615e.this.f8964f, "biz", "srvDis");
            C2615e.this.f8960b = null;
        }
    }

    /* renamed from: com.alipay.sdk.util.e$c */
    /* loaded from: classes.dex */
    public interface AbstractC2619c {
        /* renamed from: a */
        void mo35443a();

        /* renamed from: b */
        void mo35442b();
    }

    public C2615e(Activity activity, C2605a aVar, AbstractC2619c cVar) {
        this.f8959a = activity;
        this.f8964f = aVar;
        this.f8963e = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0059 A[Catch: Throwable -> 0x006a, TryCatch #0 {Throwable -> 0x006a, blocks: (B:3:0x0003, B:6:0x0015, B:7:0x0017, B:10:0x0023, B:12:0x002b, B:15:0x0032, B:18:0x003b, B:20:0x003f, B:23:0x004c, B:24:0x0051, B:25:0x0055, B:27:0x0059, B:28:0x005b, B:30:0x0065), top: B:36:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065 A[Catch: Throwable -> 0x006a, TRY_LEAVE, TryCatch #0 {Throwable -> 0x006a, blocks: (B:3:0x0003, B:6:0x0015, B:7:0x0017, B:10:0x0023, B:12:0x002b, B:15:0x0032, B:18:0x003b, B:20:0x003f, B:23:0x004c, B:24:0x0051, B:25:0x0055, B:27:0x0059, B:28:0x005b, B:30:0x0065), top: B:36:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m35452a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            r1 = 0
            com.alipay.sdk.data.a r2 = com.alipay.sdk.data.C2578a.m35606p()     // Catch: java.lang.Throwable -> L6a
            java.util.List r2 = r2.m35607o()     // Catch: java.lang.Throwable -> L6a
            com.alipay.sdk.data.a r3 = com.alipay.sdk.data.C2578a.m35606p()     // Catch: java.lang.Throwable -> L6a
            boolean r3 = r3.f8851h     // Catch: java.lang.Throwable -> L6a
            if (r3 == 0) goto L15
            if (r2 != 0) goto L17
        L15:
            java.util.List<com.alipay.sdk.data.a$a> r2 = com.alipay.sdk.app.C2565a.f8815d     // Catch: java.lang.Throwable -> L6a
        L17:
            com.alipay.sdk.sys.a r3 = r6.f8964f     // Catch: java.lang.Throwable -> L6a
            android.app.Activity r4 = r6.f8959a     // Catch: java.lang.Throwable -> L6a
            com.alipay.sdk.util.k$a r2 = com.alipay.sdk.util.C2625k.m35418a(r3, r4, r2)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r3 = "failed"
            if (r2 == 0) goto L69
            com.alipay.sdk.sys.a r4 = r6.f8964f     // Catch: java.lang.Throwable -> L6a
            boolean r4 = r2.m35386a(r4)     // Catch: java.lang.Throwable -> L6a
            if (r4 != 0) goto L69
            boolean r4 = r2.m35387a()     // Catch: java.lang.Throwable -> L6a
            if (r4 == 0) goto L32
            goto L69
        L32:
            android.content.pm.PackageInfo r4 = r2.f8973a     // Catch: java.lang.Throwable -> L6a
            boolean r4 = com.alipay.sdk.util.C2625k.m35422a(r4)     // Catch: java.lang.Throwable -> L6a
            if (r4 == 0) goto L3b
            return r3
        L3b:
            android.content.pm.PackageInfo r3 = r2.f8973a     // Catch: java.lang.Throwable -> L6a
            if (r3 == 0) goto L51
            java.lang.String r3 = "com.eg.android.AlipayGphone"
            android.content.pm.PackageInfo r4 = r2.f8973a     // Catch: java.lang.Throwable -> L6a
            java.lang.String r4 = r4.packageName     // Catch: java.lang.Throwable -> L6a
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L6a
            if (r3 == 0) goto L4c
            goto L51
        L4c:
            android.content.pm.PackageInfo r3 = r2.f8973a     // Catch: java.lang.Throwable -> L6a
            java.lang.String r0 = r3.packageName     // Catch: java.lang.Throwable -> L6a
            goto L55
        L51:
            java.lang.String r0 = com.alipay.sdk.util.C2625k.m35426a()     // Catch: java.lang.Throwable -> L6a
        L55:
            android.content.pm.PackageInfo r3 = r2.f8973a     // Catch: java.lang.Throwable -> L6a
            if (r3 == 0) goto L5b
            android.content.pm.PackageInfo r1 = r2.f8973a     // Catch: java.lang.Throwable -> L6a
        L5b:
            com.alipay.sdk.data.a r3 = com.alipay.sdk.data.C2578a.m35606p()     // Catch: java.lang.Throwable -> L6a
            boolean r3 = r3.m35609m()     // Catch: java.lang.Throwable -> L6a
            if (r3 != 0) goto L74
            r6.m35453a(r2)     // Catch: java.lang.Throwable -> L6a
            goto L74
        L69:
            return r3
        L6a:
            r2 = move-exception
            com.alipay.sdk.sys.a r3 = r6.f8964f
            java.lang.String r4 = "biz"
            java.lang.String r5 = "CheckClientSignEx"
            com.alipay.sdk.app.statistic.C2568a.m35664a(r3, r4, r5, r2)
        L74:
            java.lang.String r7 = r6.m35449a(r7, r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C2615e.m35452a(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public final void m35453a(C2625k.C2627a aVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (aVar != null && (packageInfo = aVar.f8973a) != null) {
            String str = packageInfo.packageName;
            Intent intent = new Intent();
            intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
            try {
                this.f8959a.startActivity(intent);
            } catch (Throwable th) {
                C2568a.m35664a(this.f8964f, "biz", "StartLaunchAppTransEx", th);
            }
            Thread.sleep(200L);
        }
    }

    /* renamed from: a */
    public final String m35449a(String str, String str2, PackageInfo packageInfo) {
        String str3;
        C2605a aVar;
        int i = packageInfo != null ? packageInfo.versionCode : 0;
        String str4 = packageInfo != null ? packageInfo.versionName : "";
        C2613c.m35465b("mspl", "pay bind or scheme");
        C2605a aVar2 = this.f8964f;
        C2568a.m35660b(aVar2, "biz", "PgWltVer", str2 + "|" + str4);
        if (C2625k.m35396e()) {
            C2568a.m35666a(this.f8964f, "biz", "BindSkipByModel");
            str3 = "failed";
        } else {
            Pair<String, Boolean> a = m35448a(str, str2, this.f8964f);
            String str5 = (String) a.first;
            try {
                if ("failed".equals(str5) && ((Boolean) a.second).booleanValue() && C2578a.m35606p().m35610l()) {
                    C2568a.m35666a(this.f8964f, "biz", "BindRetry");
                    str3 = (String) m35448a(str, str2, this.f8964f).first;
                }
            } catch (Throwable th) {
                C2568a.m35664a(this.f8964f, "biz", "BindRetryEx", th);
            }
            str3 = str5;
        }
        C2613c.m35465b("mspl", "pay bind result: " + str3);
        Activity activity = this.f8959a;
        C2605a aVar3 = this.f8964f;
        C2568a.m35667a(activity, aVar3, str, aVar3.f8917d);
        if ("failed".equals(str3)) {
            if (!C2578a.m35606p().m35619c()) {
                C2568a.m35660b(this.f8964f, "biz", "BSPNotStartByConfig", "");
                return str3;
            } else if (!"com.eg.android.AlipayGphone".equals(str2) || i <= 125) {
                C2605a aVar4 = this.f8964f;
                C2568a.m35660b(aVar4, "biz", "BSPNotStartByPkg", str2 + "|" + i);
            } else if (!C2578a.m35606p().m35613i() || (aVar = this.f8964f) == null || C2625k.m35409b(aVar.f8919f) == 0) {
                Activity activity2 = this.f8959a;
                return (activity2 == null || !m35451a(str2, activity2, this.f8964f)) ? "scheme_failed" : m35450a(str, str2);
            } else {
                C2568a.m35666a(this.f8964f, "biz", "BSPNotStartByUsr");
                return str3;
            }
        }
        return str3;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:34:0x01e0
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public final java.lang.String m35450a(java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C2615e.m35450a(java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static boolean m35451a(String str, Context context, C2605a aVar) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            C2568a.m35666a(aVar, "biz", "BSPDetectFail");
            return false;
        } catch (Throwable th) {
            C2568a.m35664a(aVar, "biz", "BSPDetectFail", th);
            return false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:43:0x0142
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:92)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    public final android.util.Pair<java.lang.String, java.lang.Boolean> m35448a(java.lang.String r18, java.lang.String r19, com.alipay.sdk.sys.C2605a r20) {
        /*
            Method dump skipped, instructions count: 854
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C2615e.m35448a(java.lang.String, java.lang.String, com.alipay.sdk.sys.a):android.util.Pair");
    }

    /* renamed from: a */
    public void m35457a() {
        this.f8959a = null;
        this.f8963e = null;
    }
}
