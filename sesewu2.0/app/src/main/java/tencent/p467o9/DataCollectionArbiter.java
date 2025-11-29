package tencent.p467o9;

import android.content.SharedPreferences;
import tencent.p188f9.FirebaseApp;
import tencent.p374l9.Logger;
import tencent.p620t7.C5416i;

/* renamed from: tencent.o9.g0 */
/* loaded from: classes.dex */
public class DataCollectionArbiter {

    /* renamed from: a */
    public final SharedPreferences f16240a;

    /* renamed from: b */
    public final FirebaseApp f16241b;

    /* renamed from: e */
    public boolean f16244e;

    /* renamed from: f */
    public Boolean f16245f;

    /* renamed from: c */
    public final Object f16242c = new Object();

    /* renamed from: d */
    public C5416i<Void> f16243d = new C5416i<>();

    /* renamed from: g */
    public final C5416i<Void> f16246g = new C5416i<>();

    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public DataCollectionArbiter(tencent.p188f9.FirebaseApp r7) {
        /*
            r6 = this;
            r6.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r6.f16242c = r0
            tencent.t7.i r0 = new tencent.t7.i
            r0.<init>()
            r6.f16243d = r0
            r0 = 0
            r6.f16244e = r0
            tencent.t7.i r1 = new tencent.t7.i
            r1.<init>()
            r6.f16246g = r1
            r7.m8608a()
            android.content.Context r1 = r7.f9151a
            r6.f16241b = r7
            android.content.SharedPreferences r7 = tencent.p467o9.C4069l.m5401g(r1)
            r6.f16240a = r7
            java.lang.String r2 = "firebase_crashlytics_collection_enabled"
            boolean r3 = r7.contains(r2)
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L3d
            r6.f16244e = r0
            boolean r7 = r7.getBoolean(r2, r4)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            goto L3e
        L3d:
            r7 = r5
        L3e:
            if (r7 != 0) goto L8d
            java.lang.String r7 = "firebase_crashlytics_collection_enabled"
            android.content.pm.PackageManager r2 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L69
            if (r2 == 0) goto L7a
            java.lang.String r1 = r1.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L69
            r3 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r1 = r2.getApplicationInfo(r1, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L69
            if (r1 == 0) goto L7a
            android.os.Bundle r2 = r1.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L69
            if (r2 == 0) goto L7a
            boolean r2 = r2.containsKey(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L69
            if (r2 == 0) goto L7a
            android.os.Bundle r1 = r1.metaData     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L69
            boolean r7 = r1.getBoolean(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L69
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L69
            goto L7b
        L69:
            r7 = move-exception
            tencent.l9.f r1 = tencent.p374l9.Logger.f13258a
            r2 = 6
            boolean r1 = r1.m7188a(r2)
            if (r1 == 0) goto L7a
            java.lang.String r1 = "FirebaseCrashlytics"
            java.lang.String r2 = "Could not read data collection permission from manifest"
            android.util.Log.e(r1, r2, r7)
        L7a:
            r7 = r5
        L7b:
            if (r7 != 0) goto L81
            r6.f16244e = r0
            r7 = r5
            goto L8d
        L81:
            r6.f16244e = r4
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r7 = r0.equals(r7)
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
        L8d:
            r6.f16245f = r7
            java.lang.Object r7 = r6.f16242c
            monitor-enter(r7)
            boolean r0 = r6.m5419a()     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto L9d
            tencent.t7.i<java.lang.Void> r0 = r6.f16243d     // Catch: java.lang.Throwable -> L9f
            r0.m3367b(r5)     // Catch: java.lang.Throwable -> L9f
        L9d:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L9f
            return
        L9f:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L9f
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p467o9.DataCollectionArbiter.<init>(tencent.f9.h):void");
    }

    /* renamed from: a */
    public synchronized boolean m5419a() {
        boolean z;
        String str;
        Boolean bool = this.f16245f;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = this.f16241b.m8603f();
        }
        String str2 = z ? "ENABLED" : "DISABLED";
        if (this.f16245f == null) {
            str = "global Firebase setting";
        } else {
            str = this.f16244e ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        Logger.f13258a.m7187b(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
        return z;
    }
}
