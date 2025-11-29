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
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p115b.C1658a;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.util.C1710l;
import java.util.Map;

/* renamed from: com.alipay.sdk.util.f */
/* loaded from: classes.dex */
public class C1700f {

    /* renamed from: a */
    public static final String f11522a = "failed";

    /* renamed from: b */
    public static final String f11523b = "scheme_failed";

    /* renamed from: c */
    private Activity f11524c;

    /* renamed from: d */
    private volatile IAlixPay f11525d;

    /* renamed from: f */
    private boolean f11527f;

    /* renamed from: g */
    private AbstractC1704c f11528g;

    /* renamed from: h */
    private final C1685a f11529h;

    /* renamed from: e */
    private final Object f11526e = IAlixPay.class;

    /* renamed from: i */
    private String f11530i = null;

    /* renamed from: com.alipay.sdk.util.f$c */
    /* loaded from: classes.dex */
    public interface AbstractC1704c {
        /* renamed from: a */
        void mo32513a();

        /* renamed from: b */
        void mo32512b();
    }

    public C1700f(Activity activity, C1685a aVar, AbstractC1704c cVar) {
        this.f11524c = activity;
        this.f11529h = aVar;
        this.f11528g = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059 A[Catch: Throwable -> 0x006c, TryCatch #0 {Throwable -> 0x006c, blocks: (B:3:0x0003, B:6:0x0015, B:7:0x0017, B:9:0x0021, B:11:0x0029, B:14:0x0030, B:17:0x003b, B:19:0x003f, B:22:0x004c, B:23:0x0051, B:24:0x0055, B:26:0x0059, B:27:0x005b, B:29:0x0065), top: B:35:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065 A[Catch: Throwable -> 0x006c, TryCatch #0 {Throwable -> 0x006c, blocks: (B:3:0x0003, B:6:0x0015, B:7:0x0017, B:9:0x0021, B:11:0x0029, B:14:0x0030, B:17:0x003b, B:19:0x003f, B:22:0x004c, B:23:0x0051, B:24:0x0055, B:26:0x0059, B:27:0x005b, B:29:0x0065), top: B:35:0x0003 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m32522a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            r1 = 0
            com.alipay.sdk.b.a r2 = com.alipay.sdk.p115b.C1658a.m32711p()     // Catch: Throwable -> 0x006c
            java.util.List r2 = r2.m32712o()     // Catch: Throwable -> 0x006c
            com.alipay.sdk.b.a r3 = com.alipay.sdk.p115b.C1658a.m32711p()     // Catch: Throwable -> 0x006c
            boolean r3 = r3.f11370a     // Catch: Throwable -> 0x006c
            if (r3 == 0) goto L_0x0015
            if (r2 != 0) goto L_0x0017
        L_0x0015:
            java.util.List<com.alipay.sdk.b.a$a> r2 = com.alipay.sdk.app.C1647a.f11208a     // Catch: Throwable -> 0x006c
        L_0x0017:
            com.alipay.sdk.g.a r3 = r6.f11529h     // Catch: Throwable -> 0x006c
            android.app.Activity r4 = r6.f11524c     // Catch: Throwable -> 0x006c
            com.alipay.sdk.util.l$a r2 = com.alipay.sdk.util.C1710l.m32483a(r3, r4, r2)     // Catch: Throwable -> 0x006c
            if (r2 == 0) goto L_0x0069
            com.alipay.sdk.g.a r3 = r6.f11529h     // Catch: Throwable -> 0x006c
            boolean r3 = r2.m32451a(r3)     // Catch: Throwable -> 0x006c
            if (r3 != 0) goto L_0x0069
            boolean r3 = r2.m32452a()     // Catch: Throwable -> 0x006c
            if (r3 == 0) goto L_0x0030
            goto L_0x0069
        L_0x0030:
            android.content.pm.PackageInfo r3 = r2.f11557a     // Catch: Throwable -> 0x006c
            boolean r3 = com.alipay.sdk.util.C1710l.m32489a(r3)     // Catch: Throwable -> 0x006c
            if (r3 == 0) goto L_0x003b
            java.lang.String r7 = "failed"
            return r7
        L_0x003b:
            android.content.pm.PackageInfo r3 = r2.f11557a     // Catch: Throwable -> 0x006c
            if (r3 == 0) goto L_0x0051
            java.lang.String r3 = "com.eg.android.AlipayGphone"
            android.content.pm.PackageInfo r4 = r2.f11557a     // Catch: Throwable -> 0x006c
            java.lang.String r4 = r4.packageName     // Catch: Throwable -> 0x006c
            boolean r3 = r3.equals(r4)     // Catch: Throwable -> 0x006c
            if (r3 == 0) goto L_0x004c
            goto L_0x0051
        L_0x004c:
            android.content.pm.PackageInfo r3 = r2.f11557a     // Catch: Throwable -> 0x006c
            java.lang.String r0 = r3.packageName     // Catch: Throwable -> 0x006c
            goto L_0x0055
        L_0x0051:
            java.lang.String r0 = com.alipay.sdk.util.C1710l.m32493a()     // Catch: Throwable -> 0x006c
        L_0x0055:
            android.content.pm.PackageInfo r3 = r2.f11557a     // Catch: Throwable -> 0x006c
            if (r3 == 0) goto L_0x005b
            android.content.pm.PackageInfo r1 = r2.f11557a     // Catch: Throwable -> 0x006c
        L_0x005b:
            com.alipay.sdk.b.a r3 = com.alipay.sdk.p115b.C1658a.m32711p()     // Catch: Throwable -> 0x006c
            boolean r3 = r3.m32714m()     // Catch: Throwable -> 0x006c
            if (r3 != 0) goto L_0x0076
            r6.m32523a(r2)     // Catch: Throwable -> 0x006c
            goto L_0x0076
        L_0x0069:
            java.lang.String r7 = "failed"
            return r7
        L_0x006c:
            r2 = move-exception
            com.alipay.sdk.g.a r3 = r6.f11529h
            java.lang.String r4 = "biz"
            java.lang.String r5 = "CheckClientSignEx"
            com.alipay.sdk.app.p114a.C1648a.m32785a(r3, r4, r5, r2)
        L_0x0076:
            java.lang.String r7 = r6.m32519a(r7, r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C1700f.m32522a(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private void m32523a(C1710l.C1712a aVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (aVar != null && (packageInfo = aVar.f11557a) != null) {
            String str = packageInfo.packageName;
            Intent intent = new Intent();
            intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
            try {
                this.f11524c.startActivity(intent);
            } catch (Throwable th) {
                C1648a.m32785a(this.f11529h, C1654b.f11265b, C1654b.f11241X, th);
            }
            Thread.sleep(200L);
        }
    }

    /* renamed from: a */
    private String m32519a(String str, String str2, PackageInfo packageInfo) {
        String str3;
        C1685a aVar;
        int i = packageInfo != null ? packageInfo.versionCode : 0;
        String str4 = packageInfo != null ? packageInfo.versionName : "";
        C1699e.m32532b(C1634a.f11117x, "pay bind or scheme");
        C1685a aVar2 = this.f11529h;
        C1648a.m32781b(aVar2, C1654b.f11265b, C1654b.f11235R, str2 + "|" + str4);
        if (C1710l.m32461e()) {
            C1648a.m32787a(this.f11529h, C1654b.f11265b, "BindSkipByModel");
            str3 = f11522a;
        } else {
            Pair<String, Boolean> a = m32518a(str, str2, this.f11529h);
            String str5 = (String) a.first;
            try {
                if (!f11522a.equals(str5) || !((Boolean) a.second).booleanValue() || !C1658a.m32711p().m32715l()) {
                    str3 = str5;
                } else {
                    C1648a.m32787a(this.f11529h, C1654b.f11265b, "BindRetry");
                    str3 = (String) m32518a(str, str2, this.f11529h).first;
                }
            } catch (Throwable th) {
                C1648a.m32785a(this.f11529h, C1654b.f11265b, "BindRetryEx", th);
                str3 = str5;
            }
        }
        C1699e.m32532b(C1634a.f11117x, "pay bind result: " + str3);
        Activity activity = this.f11524c;
        C1685a aVar3 = this.f11529h;
        C1648a.m32788a(activity, aVar3, str, aVar3.f11453q);
        if (!f11522a.equals(str3)) {
            return str3;
        }
        if (!C1658a.m32711p().m32724c()) {
            C1648a.m32781b(this.f11529h, C1654b.f11265b, "BSPNotStartByConfig", "");
            return str3;
        } else if (!"com.eg.android.AlipayGphone".equals(str2) || i <= 125) {
            C1685a aVar4 = this.f11529h;
            C1648a.m32781b(aVar4, C1654b.f11265b, "BSPNotStartByPkg", str2 + "|" + i);
            return str3;
        } else if (!C1658a.m32711p().m32718i() || (aVar = this.f11529h) == null || C1710l.m32474b(aVar.f11455s) == 0) {
            Activity activity2 = this.f11524c;
            return (activity2 == null || !m32521a(str2, activity2, this.f11529h)) ? f11523b : m32520a(str, str2);
        } else {
            C1648a.m32787a(this.f11529h, C1654b.f11265b, "BSPNotStartByUsr");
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
    private java.lang.String m32520a(java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C1700f.m32520a(java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    private static boolean m32521a(String str, Context context, C1685a aVar) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            C1648a.m32787a(aVar, C1654b.f11265b, "BSPDetectFail");
            return false;
        } catch (Throwable th) {
            C1648a.m32785a(aVar, C1654b.f11265b, "BSPDetectFail", th);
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
    private android.util.Pair<java.lang.String, java.lang.Boolean> m32518a(java.lang.String r18, java.lang.String r19, com.alipay.sdk.p121g.C1685a r20) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.C1700f.m32518a(java.lang.String, java.lang.String, com.alipay.sdk.g.a):android.util.Pair");
    }

    /* renamed from: a */
    public void m32527a() {
        this.f11524c = null;
        this.f11528g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.util.f$b */
    /* loaded from: classes.dex */
    public class ServiceConnectionC1703b implements ServiceConnection {
        private ServiceConnectionC1703b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            C1648a.m32787a(C1700f.this.f11529h, C1654b.f11265b, "srvDis");
            C1700f.this.f11525d = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            C1648a.m32787a(C1700f.this.f11529h, C1654b.f11265b, "srvCon");
            synchronized (C1700f.this.f11526e) {
                C1700f.this.f11525d = IAlixPay.Stub.asInterface(iBinder);
                C1700f.this.f11526e.notify();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.util.f$a */
    /* loaded from: classes.dex */
    public class BinderC1702a extends IRemoteServiceCallback.Stub {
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

        private BinderC1702a() {
        }

        @Override // com.alipay.android.app.IRemoteServiceCallback
        public void r03(String str, String str2, Map map) throws RemoteException {
            C1648a.m32781b(C1700f.this.f11529h, C1654b.f11270g, str, str2);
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
                C1648a.m32785a(C1700f.this.f11529h, C1654b.f11265b, C1654b.f11237T, e);
            }
            intent.setClassName(str, str2);
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    C1685a aVar = C1700f.this.f11529h;
                    C1648a.m32781b(aVar, C1654b.f11265b, "isFg", runningAppProcessInfo.processName + "|" + runningAppProcessInfo.importance + "|");
                }
            } catch (Throwable unused) {
            }
            try {
                if (C1700f.this.f11524c != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    C1700f.this.f11524c.startActivity(intent);
                    C1685a aVar2 = C1700f.this.f11529h;
                    C1648a.m32781b(aVar2, C1654b.f11265b, "stAct2", "" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                } else {
                    C1648a.m32786a(C1700f.this.f11529h, C1654b.f11265b, "ErrActNull", "");
                    Context d = C1700f.this.f11529h.m32619d();
                    if (d != null) {
                        d.startActivity(intent);
                    }
                }
                C1700f.this.f11528g.mo32512b();
            } catch (Throwable th) {
                C1648a.m32785a(C1700f.this.f11529h, C1654b.f11265b, "ErrActNull", th);
                throw th;
            }
        }
    }
}
