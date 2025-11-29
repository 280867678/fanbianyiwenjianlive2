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
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p108b.C1446a;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.util.C1498l;
import java.util.Map;

/* renamed from: com.alipay.sdk.util.f */
/* loaded from: classes.dex */
public class C1488f {

    /* renamed from: a */
    public static final String f9992a = "failed";

    /* renamed from: b */
    public static final String f9993b = "scheme_failed";

    /* renamed from: c */
    private Activity f9994c;

    /* renamed from: d */
    private volatile IAlixPay f9995d;

    /* renamed from: f */
    private boolean f9997f;

    /* renamed from: g */
    private AbstractC1492c f9998g;

    /* renamed from: h */
    private final C1473a f9999h;

    /* renamed from: e */
    private final Object f9996e = IAlixPay.class;

    /* renamed from: i */
    private String f10000i = null;

    /* renamed from: com.alipay.sdk.util.f$c */
    /* loaded from: classes.dex */
    public interface AbstractC1492c {
        /* renamed from: a */
        void mo28669a();

        /* renamed from: b */
        void mo28668b();
    }

    public C1488f(Activity activity, C1473a aVar, AbstractC1492c cVar) {
        this.f9994c = activity;
        this.f9999h = aVar;
        this.f9998g = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059 A[Catch: Throwable -> 0x006c, TryCatch #0 {Throwable -> 0x006c, blocks: (B:3:0x0003, B:6:0x0015, B:7:0x0017, B:9:0x0021, B:11:0x0029, B:14:0x0030, B:17:0x003b, B:19:0x003f, B:22:0x004c, B:23:0x0051, B:24:0x0055, B:26:0x0059, B:27:0x005b, B:29:0x0065), top: B:35:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065 A[Catch: Throwable -> 0x006c, TryCatch #0 {Throwable -> 0x006c, blocks: (B:3:0x0003, B:6:0x0015, B:7:0x0017, B:9:0x0021, B:11:0x0029, B:14:0x0030, B:17:0x003b, B:19:0x003f, B:22:0x004c, B:23:0x0051, B:24:0x0055, B:26:0x0059, B:27:0x005b, B:29:0x0065), top: B:35:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m28678a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            r1 = 0
            com.alipay.sdk.b.a r2 = com.alipay.sdk.p108b.C1446a.m28867p()     // Catch: Throwable -> 0x006c
            java.util.List r2 = r2.m28868o()     // Catch: Throwable -> 0x006c
            com.alipay.sdk.b.a r3 = com.alipay.sdk.p108b.C1446a.m28867p()     // Catch: Throwable -> 0x006c
            boolean r3 = r3.f9840a     // Catch: Throwable -> 0x006c
            if (r3 == 0) goto L_0x0015
            if (r2 != 0) goto L_0x0017
        L_0x0015:
            java.util.List<com.alipay.sdk.b.a$a> r2 = com.alipay.sdk.app.C1435a.f9678a     // Catch: Throwable -> 0x006c
        L_0x0017:
            com.alipay.sdk.g.a r3 = r6.f9999h     // Catch: Throwable -> 0x006c
            android.app.Activity r4 = r6.f9994c     // Catch: Throwable -> 0x006c
            com.alipay.sdk.util.l$a r2 = com.alipay.sdk.util.C1498l.m28639a(r3, r4, r2)     // Catch: Throwable -> 0x006c
            if (r2 == 0) goto L_0x0069
            com.alipay.sdk.g.a r3 = r6.f9999h     // Catch: Throwable -> 0x006c
            boolean r3 = r2.m28607a(r3)     // Catch: Throwable -> 0x006c
            if (r3 != 0) goto L_0x0069
            boolean r3 = r2.m28608a()     // Catch: Throwable -> 0x006c
            if (r3 == 0) goto L_0x0030
            goto L_0x0069
        L_0x0030:
            android.content.pm.PackageInfo r3 = r2.f10027a     // Catch: Throwable -> 0x006c
            boolean r3 = com.alipay.sdk.util.C1498l.m28645a(r3)     // Catch: Throwable -> 0x006c
            if (r3 == 0) goto L_0x003b
            java.lang.String r7 = "failed"
            return r7
        L_0x003b:
            android.content.pm.PackageInfo r3 = r2.f10027a     // Catch: Throwable -> 0x006c
            if (r3 == 0) goto L_0x0051
            java.lang.String r3 = "com.eg.android.AlipayGphone"
            android.content.pm.PackageInfo r4 = r2.f10027a     // Catch: Throwable -> 0x006c
            java.lang.String r4 = r4.packageName     // Catch: Throwable -> 0x006c
            boolean r3 = r3.equals(r4)     // Catch: Throwable -> 0x006c
            if (r3 == 0) goto L_0x004c
            goto L_0x0051
        L_0x004c:
            android.content.pm.PackageInfo r3 = r2.f10027a     // Catch: Throwable -> 0x006c
            java.lang.String r0 = r3.packageName     // Catch: Throwable -> 0x006c
            goto L_0x0055
        L_0x0051:
            java.lang.String r0 = com.alipay.sdk.util.C1498l.m28649a()     // Catch: Throwable -> 0x006c
        L_0x0055:
            android.content.pm.PackageInfo r3 = r2.f10027a     // Catch: Throwable -> 0x006c
            if (r3 == 0) goto L_0x005b
            android.content.pm.PackageInfo r1 = r2.f10027a     // Catch: Throwable -> 0x006c
        L_0x005b:
            com.alipay.sdk.b.a r3 = com.alipay.sdk.p108b.C1446a.m28867p()     // Catch: Throwable -> 0x006c
            boolean r3 = r3.m28870m()     // Catch: Throwable -> 0x006c
            if (r3 != 0) goto L_0x0076
            r6.m28679a(r2)     // Catch: Throwable -> 0x006c
            goto L_0x0076
        L_0x0069:
            java.lang.String r7 = "failed"
            return r7
        L_0x006c:
            r2 = move-exception
            com.alipay.sdk.g.a r3 = r6.f9999h
            java.lang.String r4 = "biz"
            java.lang.String r5 = "CheckClientSignEx"
            com.alipay.sdk.app.p107a.C1436a.m28941a(r3, r4, r5, r2)
        L_0x0076:
            java.lang.String r7 = r6.m28675a(r7, r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C1488f.m28678a(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private void m28679a(C1498l.C1500a aVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (aVar != null && (packageInfo = aVar.f10027a) != null) {
            String str = packageInfo.packageName;
            Intent intent = new Intent();
            intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
            try {
                this.f9994c.startActivity(intent);
            } catch (Throwable th) {
                C1436a.m28941a(this.f9999h, C1442b.f9735b, C1442b.f9711X, th);
            }
            Thread.sleep(200L);
        }
    }

    /* renamed from: a */
    private String m28675a(String str, String str2, PackageInfo packageInfo) {
        String str3;
        C1473a aVar;
        int i = packageInfo != null ? packageInfo.versionCode : 0;
        String str4 = packageInfo != null ? packageInfo.versionName : "";
        C1487e.m28688b(C1422a.f9587x, "pay bind or scheme");
        C1473a aVar2 = this.f9999h;
        C1436a.m28937b(aVar2, C1442b.f9735b, C1442b.f9705R, str2 + "|" + str4);
        if (C1498l.m28617e()) {
            C1436a.m28943a(this.f9999h, C1442b.f9735b, "BindSkipByModel");
            str3 = f9992a;
        } else {
            Pair<String, Boolean> a = m28674a(str, str2, this.f9999h);
            String str5 = (String) a.first;
            try {
                if (!f9992a.equals(str5) || !((Boolean) a.second).booleanValue() || !C1446a.m28867p().m28871l()) {
                    str3 = str5;
                } else {
                    C1436a.m28943a(this.f9999h, C1442b.f9735b, "BindRetry");
                    str3 = (String) m28674a(str, str2, this.f9999h).first;
                }
            } catch (Throwable th) {
                C1436a.m28941a(this.f9999h, C1442b.f9735b, "BindRetryEx", th);
                str3 = str5;
            }
        }
        C1487e.m28688b(C1422a.f9587x, "pay bind result: " + str3);
        Activity activity = this.f9994c;
        C1473a aVar3 = this.f9999h;
        C1436a.m28944a(activity, aVar3, str, aVar3.f9923q);
        if (!f9992a.equals(str3)) {
            return str3;
        }
        if (!C1446a.m28867p().m28880c()) {
            C1436a.m28937b(this.f9999h, C1442b.f9735b, "BSPNotStartByConfig", "");
            return str3;
        } else if (!"com.eg.android.AlipayGphone".equals(str2) || i <= 125) {
            C1473a aVar4 = this.f9999h;
            C1436a.m28937b(aVar4, C1442b.f9735b, "BSPNotStartByPkg", str2 + "|" + i);
            return str3;
        } else if (!C1446a.m28867p().m28874i() || (aVar = this.f9999h) == null || C1498l.m28630b(aVar.f9925s) == 0) {
            Activity activity2 = this.f9994c;
            return (activity2 == null || !m28677a(str2, activity2, this.f9999h)) ? f9993b : m28676a(str, str2);
        } else {
            C1436a.m28943a(this.f9999h, C1442b.f9735b, "BSPNotStartByUsr");
            return str3;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:35:0x01e4
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private java.lang.String m28676a(java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C1488f.m28676a(java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private static boolean m28677a(String str, Context context, C1473a aVar) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            C1436a.m28943a(aVar, C1442b.f9735b, "BSPDetectFail");
            return false;
        } catch (Throwable th) {
            C1436a.m28941a(aVar, C1442b.f9735b, "BSPDetectFail", th);
            return false;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:43:0x0142
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: a */
    private android.util.Pair<java.lang.String, java.lang.Boolean> m28674a(java.lang.String r18, java.lang.String r19, com.alipay.sdk.p114g.C1473a r20) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C1488f.m28674a(java.lang.String, java.lang.String, com.alipay.sdk.g.a):android.util.Pair");
    }

    /* renamed from: a */
    public void m28683a() {
        this.f9994c = null;
        this.f9998g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.util.f$b */
    /* loaded from: classes.dex */
    public class ServiceConnectionC1491b implements ServiceConnection {
        private ServiceConnectionC1491b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C1436a.m28943a(C1488f.this.f9999h, C1442b.f9735b, "srvDis");
            C1488f.this.f9995d = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C1436a.m28943a(C1488f.this.f9999h, C1442b.f9735b, "srvCon");
            synchronized (C1488f.this.f9996e) {
                C1488f.this.f9995d = IAlixPay.Stub.asInterface(iBinder);
                C1488f.this.f9996e.notify();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.util.f$a */
    /* loaded from: classes.dex */
    public class BinderC1490a extends IRemoteServiceCallback.Stub {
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

        private BinderC1490a() {
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void r03(String str, String str2, Map map) throws RemoteException {
            C1436a.m28937b(C1488f.this.f9999h, C1442b.f9740g, str, str2);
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
                C1436a.m28941a(C1488f.this.f9999h, C1442b.f9735b, C1442b.f9707T, e);
            }
            intent.setClassName(str, str2);
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    C1473a aVar = C1488f.this.f9999h;
                    C1436a.m28937b(aVar, C1442b.f9735b, "isFg", runningAppProcessInfo.processName + "|" + runningAppProcessInfo.importance + "|");
                }
            } catch (Throwable unused) {
            }
            try {
                if (C1488f.this.f9994c != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    C1488f.this.f9994c.startActivity(intent);
                    C1473a aVar2 = C1488f.this.f9999h;
                    C1436a.m28937b(aVar2, C1442b.f9735b, "stAct2", "" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                } else {
                    C1436a.m28942a(C1488f.this.f9999h, C1442b.f9735b, "ErrActNull", "");
                    Context d = C1488f.this.f9999h.m28775d();
                    if (d != null) {
                        d.startActivity(intent);
                    }
                }
                C1488f.this.f9998g.mo28668b();
            } catch (Throwable th) {
                C1436a.m28941a(C1488f.this.f9999h, C1442b.f9735b, "ErrActNull", th);
                throw th;
            }
        }
    }
}
