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
import com.alipay.sdk.app.AlipayResultActivity;
import com.alipay.sdk.util.l;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public class f {
    public static final String h = "failed";
    public static final String i = "scheme_failed";

    /* renamed from: a  reason: collision with root package name */
    private Activity f3185a;

    /* renamed from: b  reason: collision with root package name */
    private volatile IAlixPay f3186b;

    /* renamed from: d  reason: collision with root package name */
    private boolean f3188d;
    private d e;
    private final c.a.b.i.a f;

    /* renamed from: c  reason: collision with root package name */
    private final Object f3187c = IAlixPay.class;
    private String g = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements AlipayResultActivity.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CountDownLatch f3189a;

        a(CountDownLatch countDownLatch) {
            this.f3189a = countDownLatch;
        }

        @Override // com.alipay.sdk.app.AlipayResultActivity.a
        public void a(int i, String str, String str2) {
            f.this.g = com.alipay.sdk.app.b.a(i, str, str2);
            this.f3189a.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b extends IRemoteServiceCallback.Stub {
        private b() {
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
            com.alipay.sdk.app.c.a.b(f.this.f, com.alipay.sdk.app.c.b.q, str, str2);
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
                com.alipay.sdk.app.c.a.a(f.this.f, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.d0, e);
            }
            intent.setClassName(str, str2);
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    c.a.b.i.a aVar = f.this.f;
                    com.alipay.sdk.app.c.a.b(aVar, com.alipay.sdk.app.c.b.l, "isFg", runningAppProcessInfo.processName + "|" + runningAppProcessInfo.importance + "|");
                }
            } catch (Throwable unused) {
            }
            try {
                if (f.this.f3185a != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    f.this.f3185a.startActivity(intent);
                    c.a.b.i.a aVar2 = f.this.f;
                    com.alipay.sdk.app.c.a.b(aVar2, com.alipay.sdk.app.c.b.l, "stAct2", "" + (SystemClock.elapsedRealtime() - elapsedRealtime));
                } else {
                    com.alipay.sdk.app.c.a.a(f.this.f, com.alipay.sdk.app.c.b.l, "ErrActNull", "");
                    Context c2 = f.this.f.c();
                    if (c2 != null) {
                        c2.startActivity(intent);
                    }
                }
                f.this.e.b();
            } catch (Throwable th) {
                com.alipay.sdk.app.c.a.a(f.this.f, com.alipay.sdk.app.c.b.l, "ErrActNull", th);
                throw th;
            }
        }

        /* synthetic */ b(f fVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class c implements ServiceConnection {
        private c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            com.alipay.sdk.app.c.a.a(f.this.f, com.alipay.sdk.app.c.b.l, "srvCon");
            synchronized (f.this.f3187c) {
                f.this.f3186b = IAlixPay.Stub.asInterface(iBinder);
                f.this.f3187c.notify();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            com.alipay.sdk.app.c.a.a(f.this.f, com.alipay.sdk.app.c.b.l, "srvDis");
            f.this.f3186b = null;
        }

        /* synthetic */ c(f fVar, a aVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        void a();

        void b();
    }

    public f(Activity activity, c.a.b.i.a aVar, d dVar) {
        this.f3185a = activity;
        this.f = aVar;
        this.e = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0059 A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:3:0x0003, B:6:0x0015, B:7:0x0017, B:10:0x0023, B:12:0x002b, B:15:0x0032, B:18:0x003b, B:20:0x003f, B:23:0x004c, B:24:0x0051, B:25:0x0055, B:27:0x0059, B:28:0x005b, B:30:0x0065), top: B:36:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065 A[Catch: all -> 0x006a, TRY_LEAVE, TryCatch #0 {all -> 0x006a, blocks: (B:3:0x0003, B:6:0x0015, B:7:0x0017, B:10:0x0023, B:12:0x002b, B:15:0x0032, B:18:0x003b, B:20:0x003f, B:23:0x004c, B:24:0x0051, B:25:0x0055, B:27:0x0059, B:28:0x005b, B:30:0x0065), top: B:36:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ""
            r1 = 0
            c.a.b.d.a r2 = c.a.b.d.a.p()     // Catch: all -> 0x006a
            java.util.List r2 = r2.o()     // Catch: all -> 0x006a
            c.a.b.d.a r3 = c.a.b.d.a.p()     // Catch: all -> 0x006a
            boolean r3 = r3.g     // Catch: all -> 0x006a
            if (r3 == 0) goto L_0x0015
            if (r2 != 0) goto L_0x0017
        L_0x0015:
            java.util.List<c.a.b.d.a$b> r2 = com.alipay.sdk.app.a.f3152d     // Catch: all -> 0x006a
        L_0x0017:
            c.a.b.i.a r3 = r6.f     // Catch: all -> 0x006a
            android.app.Activity r4 = r6.f3185a     // Catch: all -> 0x006a
            com.alipay.sdk.util.l$b r2 = com.alipay.sdk.util.l.a(r3, r4, r2)     // Catch: all -> 0x006a
            java.lang.String r3 = "failed"
            if (r2 == 0) goto L_0x0069
            c.a.b.i.a r4 = r6.f     // Catch: all -> 0x006a
            boolean r4 = r2.a(r4)     // Catch: all -> 0x006a
            if (r4 != 0) goto L_0x0069
            boolean r4 = r2.a()     // Catch: all -> 0x006a
            if (r4 == 0) goto L_0x0032
            goto L_0x0069
        L_0x0032:
            android.content.pm.PackageInfo r4 = r2.f3208a     // Catch: all -> 0x006a
            boolean r4 = com.alipay.sdk.util.l.a(r4)     // Catch: all -> 0x006a
            if (r4 == 0) goto L_0x003b
            return r3
        L_0x003b:
            android.content.pm.PackageInfo r3 = r2.f3208a     // Catch: all -> 0x006a
            if (r3 == 0) goto L_0x0051
            java.lang.String r3 = "com.eg.android.AlipayGphone"
            android.content.pm.PackageInfo r4 = r2.f3208a     // Catch: all -> 0x006a
            java.lang.String r4 = r4.packageName     // Catch: all -> 0x006a
            boolean r3 = r3.equals(r4)     // Catch: all -> 0x006a
            if (r3 == 0) goto L_0x004c
            goto L_0x0051
        L_0x004c:
            android.content.pm.PackageInfo r3 = r2.f3208a     // Catch: all -> 0x006a
            java.lang.String r0 = r3.packageName     // Catch: all -> 0x006a
            goto L_0x0055
        L_0x0051:
            java.lang.String r0 = com.alipay.sdk.util.l.a()     // Catch: all -> 0x006a
        L_0x0055:
            android.content.pm.PackageInfo r3 = r2.f3208a     // Catch: all -> 0x006a
            if (r3 == 0) goto L_0x005b
            android.content.pm.PackageInfo r1 = r2.f3208a     // Catch: all -> 0x006a
        L_0x005b:
            c.a.b.d.a r3 = c.a.b.d.a.p()     // Catch: all -> 0x006a
            boolean r3 = r3.m()     // Catch: all -> 0x006a
            if (r3 != 0) goto L_0x0074
            r6.a(r2)     // Catch: all -> 0x006a
            goto L_0x0074
        L_0x0069:
            return r3
        L_0x006a:
            r2 = move-exception
            c.a.b.i.a r3 = r6.f
            java.lang.String r4 = "biz"
            java.lang.String r5 = "CheckClientSignEx"
            com.alipay.sdk.app.c.a.a(r3, r4, r5, r2)
        L_0x0074:
            java.lang.String r7 = r6.a(r7, r0, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.f.a(java.lang.String):java.lang.String");
    }

    private void a(l.b bVar) throws InterruptedException {
        PackageInfo packageInfo;
        if (bVar != null && (packageInfo = bVar.f3208a) != null) {
            String str = packageInfo.packageName;
            Intent intent = new Intent();
            intent.setClassName(str, "com.alipay.android.app.TransProcessPayActivity");
            try {
                this.f3185a.startActivity(intent);
            } catch (Throwable th) {
                com.alipay.sdk.app.c.a.a(this.f, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.h0, th);
            }
            Thread.sleep(200L);
        }
    }

    private String a(String str, String str2, PackageInfo packageInfo) {
        String str3;
        c.a.b.i.a aVar;
        int i2 = packageInfo != null ? packageInfo.versionCode : 0;
        String str4 = packageInfo != null ? packageInfo.versionName : "";
        e.b(c.a.b.c.a.x, "pay bind or scheme");
        c.a.b.i.a aVar2 = this.f;
        com.alipay.sdk.app.c.a.b(aVar2, com.alipay.sdk.app.c.b.l, com.alipay.sdk.app.c.b.b0, str2 + "|" + str4);
        if (l.e()) {
            com.alipay.sdk.app.c.a.a(this.f, com.alipay.sdk.app.c.b.l, "BindSkipByModel");
            str3 = h;
        } else {
            Pair<String, Boolean> a2 = a(str, str2, this.f);
            String str5 = (String) a2.first;
            try {
                if (h.equals(str5) && ((Boolean) a2.second).booleanValue() && c.a.b.d.a.p().l()) {
                    com.alipay.sdk.app.c.a.a(this.f, com.alipay.sdk.app.c.b.l, "BindRetry");
                    str3 = (String) a(str, str2, this.f).first;
                }
            } catch (Throwable th) {
                com.alipay.sdk.app.c.a.a(this.f, com.alipay.sdk.app.c.b.l, "BindRetryEx", th);
            }
            str3 = str5;
        }
        e.b(c.a.b.c.a.x, "pay bind result: " + str3);
        Activity activity = this.f3185a;
        c.a.b.i.a aVar3 = this.f;
        com.alipay.sdk.app.c.a.a(activity, aVar3, str, aVar3.f2635d);
        if (h.equals(str3)) {
            if (!c.a.b.d.a.p().c()) {
                com.alipay.sdk.app.c.a.b(this.f, com.alipay.sdk.app.c.b.l, "BSPNotStartByConfig", "");
                return str3;
            } else if (!"com.eg.android.AlipayGphone".equals(str2) || i2 <= 125) {
                c.a.b.i.a aVar4 = this.f;
                com.alipay.sdk.app.c.a.b(aVar4, com.alipay.sdk.app.c.b.l, "BSPNotStartByPkg", str2 + "|" + i2);
            } else if (!c.a.b.d.a.p().i() || (aVar = this.f) == null || l.b(aVar.f) == 0) {
                Activity activity2 = this.f3185a;
                return (activity2 == null || !a(str2, activity2, this.f)) ? i : a(str, str2);
            } else {
                com.alipay.sdk.app.c.a.a(this.f, com.alipay.sdk.app.c.b.l, "BSPNotStartByUsr");
                return str3;
            }
        }
        return str3;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:34:0x01e0
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    private java.lang.String a(java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.f.a(java.lang.String, java.lang.String):java.lang.String");
    }

    private static boolean a(String str, Context context, c.a.b.i.a aVar) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.setClassName(str, "com.alipay.android.msp.ui.views.MspContainerActivity");
            if (intent.resolveActivityInfo(context.getPackageManager(), 0) != null) {
                return true;
            }
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, "BSPDetectFail");
            return false;
        } catch (Throwable th) {
            com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.l, "BSPDetectFail", th);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x027c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.util.Pair<java.lang.String, java.lang.Boolean> a(java.lang.String r18, java.lang.String r19, c.a.b.i.a r20) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.util.f.a(java.lang.String, java.lang.String, c.a.b.i.a):android.util.Pair");
    }

    public void a() {
        this.f3185a = null;
        this.e = null;
    }
}
