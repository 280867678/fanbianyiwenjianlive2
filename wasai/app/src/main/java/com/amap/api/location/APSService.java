package com.amap.api.location;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.p232b.C2607cm;
import com.p232b.C2609cp;
import com.p232b.C2613cu;

/* loaded from: classes.dex */
public class APSService extends Service {

    /* renamed from: a */
    APSServiceBase f11876a;

    /* renamed from: b */
    int f11877b = 0;

    /* renamed from: c */
    boolean f11878c = false;

    /* renamed from: a */
    private boolean m12772a() {
        if (C2613cu.m11953j(getApplicationContext())) {
            int i = -1;
            try {
                i = C2609cp.m12063b(getApplication().getBaseContext(), "checkSelfPermission", "android.permission.FOREGROUND_SERVICE");
            } catch (Throwable unused) {
            }
            if (i != 0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        try {
            return this.f11876a.onBind(intent);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "APSService", "onBind");
            return null;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        onCreate(this);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:18|2|(1:4)(8:6|(1:8)|20|9|(1:11)|12|15|16)|5|20|9|(0)|12|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
        com.p232b.C2607cm.m12093a(r8, "APSService", "onCreate");
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0037 A[Catch: Throwable -> 0x0044, TryCatch #1 {Throwable -> 0x0044, blocks: (B:9:0x0033, B:11:0x0037, B:12:0x003e), top: B:20:0x0033 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.content.Context r8) {
        /*
            r7 = this;
            boolean r0 = com.p232b.RollBackDynamic.m12024d(r8)     // Catch: Throwable -> 0x0033
            if (r0 == 0) goto L_0x0029
            com.b.dn r2 = com.p232b.C2607cm.m12092b()     // Catch: Throwable -> 0x0033
            java.lang.String r0 = "AY29tLmFtYXAuYXBpLmxvY2F0aW9uLkFQU1NlcnZpY2VXcmFwcGVy"
            java.lang.String r3 = com.p232b.C2653do.m11714c(r0)     // Catch: Throwable -> 0x0033
            java.lang.Class<com.b.cx> r4 = com.p232b.ApsServiceCore.class
            r0 = 1
            java.lang.Class[] r5 = new java.lang.Class[r0]     // Catch: Throwable -> 0x0033
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            r6 = 0
            r5[r6] = r1     // Catch: Throwable -> 0x0033
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: Throwable -> 0x0033
            r0[r6] = r8     // Catch: Throwable -> 0x0033
            r1 = r8
            r6 = r0
            java.lang.Object r0 = com.p232b.C2684x.m11592a(r1, r2, r3, r4, r5, r6)     // Catch: Throwable -> 0x0033
            com.amap.api.location.APSServiceBase r0 = (com.amap.api.location.APSServiceBase) r0     // Catch: Throwable -> 0x0033
        L_0x0026:
            r7.f11876a = r0     // Catch: Throwable -> 0x0033
            goto L_0x0033
        L_0x0029:
            com.amap.api.location.APSServiceBase r0 = r7.f11876a     // Catch: Throwable -> 0x0033
            if (r0 != 0) goto L_0x0033
            com.b.cx r0 = new com.b.cx     // Catch: Throwable -> 0x0033
            r0.<init>(r8)     // Catch: Throwable -> 0x0033
            goto L_0x0026
        L_0x0033:
            com.amap.api.location.APSServiceBase r0 = r7.f11876a     // Catch: Throwable -> 0x0044
            if (r0 != 0) goto L_0x003e
            com.b.cx r0 = new com.b.cx     // Catch: Throwable -> 0x0044
            r0.<init>(r8)     // Catch: Throwable -> 0x0044
            r7.f11876a = r0     // Catch: Throwable -> 0x0044
        L_0x003e:
            com.amap.api.location.APSServiceBase r8 = r7.f11876a     // Catch: Throwable -> 0x0044
            r8.onCreate()     // Catch: Throwable -> 0x0044
            goto L_0x004c
        L_0x0044:
            r8 = move-exception
            java.lang.String r0 = "APSService"
            java.lang.String r1 = "onCreate"
            com.p232b.C2607cm.m12093a(r8, r0, r1)
        L_0x004c:
            super.onCreate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.location.APSService.onCreate(android.content.Context):void");
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            this.f11876a.onDestroy();
            if (this.f11878c) {
                stopForeground(true);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "APSService", "onDestroy");
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            try {
                if (m12772a()) {
                    int intExtra = intent.getIntExtra("g", 0);
                    if (intExtra == 1) {
                        int intExtra2 = intent.getIntExtra("i", 0);
                        Notification notification = (Notification) intent.getParcelableExtra("h");
                        if (!(intExtra2 == 0 || notification == null)) {
                            startForeground(intExtra2, notification);
                            this.f11878c = true;
                            this.f11877b++;
                        }
                    } else if (intExtra == 2) {
                        if (intent.getBooleanExtra("j", true) && this.f11877b > 0) {
                            this.f11877b--;
                        }
                        if (this.f11877b <= 0) {
                            stopForeground(true);
                            this.f11878c = false;
                        } else {
                            stopForeground(false);
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        try {
            return this.f11876a.onStartCommand(intent, i, i2);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "APSService", "onStartCommand");
            return super.onStartCommand(intent, i, i2);
        }
    }
}
