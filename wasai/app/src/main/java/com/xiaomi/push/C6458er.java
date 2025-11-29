package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.XMJobService;

/* renamed from: com.xiaomi.push.er */
/* loaded from: classes2.dex */
public final class C6458er {

    /* renamed from: a */
    private static AbstractC6459a f24458a;

    /* renamed from: a */
    private static final String f24459a = XMJobService.class.getCanonicalName();

    /* renamed from: a */
    private static int f24457a = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.er$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6459a {
        /* renamed from: a */
        void mo26335a();

        /* renamed from: a */
        void mo1984a(boolean z);

        /* renamed from: a */
        boolean m1988a();
    }

    /* renamed from: a */
    public static synchronized void m1993a() {
        synchronized (C6458er.class) {
            if (f24458a != null) {
                AbstractC6188c.m3165c("stop alarm.");
                f24458a.mo26335a();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
        if (com.xiaomi.push.C6458er.f24459a.equals(com.xiaomi.push.C6749t.m417a(r8, r5.name).getSuperclass().getCanonicalName()) != false) goto L_0x0048;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m1991a(android.content.Context r8) {
        /*
            android.content.Context r8 = r8.getApplicationContext()
            java.lang.String r0 = "com.xiaomi.xmsf"
            java.lang.String r1 = r8.getPackageName()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0019
            com.xiaomi.push.es r0 = new com.xiaomi.push.es
            r0.<init>(r8)
        L_0x0015:
            com.xiaomi.push.C6458er.f24458a = r0
            goto L_0x00d8
        L_0x0019:
            android.content.pm.PackageManager r0 = r8.getPackageManager()
            r1 = 0
            java.lang.String r2 = r8.getPackageName()     // Catch: Exception -> 0x0082
            r3 = 4
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r2, r3)     // Catch: Exception -> 0x0082
            android.content.pm.ServiceInfo[] r2 = r0.services     // Catch: Exception -> 0x0082
            r3 = 1
            if (r2 == 0) goto L_0x0080
            android.content.pm.ServiceInfo[] r0 = r0.services     // Catch: Exception -> 0x0082
            int r2 = r0.length     // Catch: Exception -> 0x0082
            r4 = 0
        L_0x0030:
            if (r1 >= r2) goto L_0x009c
            r5 = r0[r1]     // Catch: Exception -> 0x007e
            java.lang.String r6 = "android.permission.BIND_JOB_SERVICE"
            java.lang.String r7 = r5.permission     // Catch: Exception -> 0x007e
            boolean r6 = r6.equals(r7)     // Catch: Exception -> 0x007e
            if (r6 == 0) goto L_0x0065
            java.lang.String r6 = com.xiaomi.push.C6458er.f24459a     // Catch: Exception -> 0x007e
            java.lang.String r7 = r5.name     // Catch: Exception -> 0x007e
            boolean r6 = r6.equals(r7)     // Catch: Exception -> 0x007e
            if (r6 == 0) goto L_0x004a
        L_0x0048:
            r4 = 1
            goto L_0x0062
        L_0x004a:
            java.lang.String r6 = r5.name     // Catch: Exception -> 0x0061
            java.lang.Class r6 = com.xiaomi.push.C6749t.m417a(r8, r6)     // Catch: Exception -> 0x0061
            java.lang.String r7 = com.xiaomi.push.C6458er.f24459a     // Catch: Exception -> 0x0061
            java.lang.Class r6 = r6.getSuperclass()     // Catch: Exception -> 0x0061
            java.lang.String r6 = r6.getCanonicalName()     // Catch: Exception -> 0x0061
            boolean r6 = r7.equals(r6)     // Catch: Exception -> 0x0061
            if (r6 == 0) goto L_0x0062
            goto L_0x0048
        L_0x0061:
        L_0x0062:
            if (r4 != r3) goto L_0x0065
            goto L_0x009c
        L_0x0065:
            java.lang.String r6 = com.xiaomi.push.C6458er.f24459a     // Catch: Exception -> 0x007e
            java.lang.String r7 = r5.name     // Catch: Exception -> 0x007e
            boolean r6 = r6.equals(r7)     // Catch: Exception -> 0x007e
            if (r6 == 0) goto L_0x007b
            java.lang.String r6 = "android.permission.BIND_JOB_SERVICE"
            java.lang.String r5 = r5.permission     // Catch: Exception -> 0x007e
            boolean r5 = r6.equals(r5)     // Catch: Exception -> 0x007e
            if (r5 == 0) goto L_0x007b
            r4 = 1
            goto L_0x009c
        L_0x007b:
            int r1 = r1 + 1
            goto L_0x0030
        L_0x007e:
            r0 = move-exception
            goto L_0x0084
        L_0x0080:
            r4 = 0
            goto L_0x009c
        L_0x0082:
            r0 = move-exception
            r4 = 0
        L_0x0084:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "check service err : "
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.xiaomi.p446a.p447a.p448a.AbstractC6188c.m3173a(r0)
        L_0x009c:
            if (r4 != 0) goto L_0x00cd
            boolean r0 = com.xiaomi.push.C6749t.m418a(r8)
            if (r0 != 0) goto L_0x00a5
            goto L_0x00cd
        L_0x00a5:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Should export service: "
            r0.append(r1)
            java.lang.String r1 = com.xiaomi.push.C6458er.f24459a
            r0.append(r1)
            java.lang.String r1 = " with permission "
            r0.append(r1)
            java.lang.String r1 = "android.permission.BIND_JOB_SERVICE"
            r0.append(r1)
            java.lang.String r1 = " in AndroidManifest.xml file"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L_0x00cd:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 21
            com.xiaomi.push.es r0 = new com.xiaomi.push.es
            r0.<init>(r8)
            goto L_0x0015
        L_0x00d8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C6458er.m1991a(android.content.Context):void");
    }

    /* renamed from: a */
    public static synchronized void m1990a(Context context, int i) {
        synchronized (C6458er.class) {
            int i2 = f24457a;
            if (!"com.xiaomi.xmsf".equals(context.getPackageName())) {
                if (i == 2) {
                    f24457a = 2;
                } else {
                    f24457a = 0;
                }
            }
            if (i2 != f24457a && f24457a == 2) {
                m1993a();
                f24458a = new C6462eu(context);
            }
        }
    }

    /* renamed from: a */
    public static synchronized void m1989a(boolean z) {
        synchronized (C6458er.class) {
            if (f24458a == null) {
                AbstractC6188c.m3173a("timer is not initialized");
                return;
            }
            AbstractC6188c.m3165c("register alarm. (" + z + ")");
            f24458a.mo1984a(z);
        }
    }

    /* renamed from: a */
    public static synchronized boolean m1992a() {
        synchronized (C6458er.class) {
            if (f24458a == null) {
                return false;
            }
            return f24458a.m1988a();
        }
    }
}
