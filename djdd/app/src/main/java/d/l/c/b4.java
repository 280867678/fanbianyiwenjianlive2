package d.l.c;

import android.content.Context;
import com.xiaomi.push.service.XMJobService;
import d.l.a.a.a.c;

/* loaded from: classes.dex */
public final class b4 {

    /* renamed from: a  reason: collision with root package name */
    private static a f10080a;

    /* renamed from: b  reason: collision with root package name */
    private static final String f10081b = XMJobService.class.getCanonicalName();

    /* renamed from: c  reason: collision with root package name */
    private static int f10082c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: a */
        void mo5679a();

        void a(boolean z);

        /* renamed from: a  reason: collision with other method in class */
        boolean m5635a();
    }

    public static synchronized void a() {
        synchronized (b4.class) {
            if (f10080a != null) {
                f10080a.mo5679a();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
        if (d.l.c.b4.f10081b.equals(java.lang.Class.forName(r6.name).getSuperclass().getCanonicalName()) != false) goto L_0x004c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.content.Context r9) {
        /*
            java.lang.String r0 = "android.permission.BIND_JOB_SERVICE"
            android.content.Context r9 = r9.getApplicationContext()
            android.content.Context r9 = com.stub.StubApp.getOrigApplicationContext(r9)
            java.lang.String r1 = r9.getPackageName()
            java.lang.String r2 = "com.xiaomi.xmsf"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L_0x001f
            d.l.c.c4 r0 = new d.l.c.c4
            r0.<init>(r9)
        L_0x001b:
            d.l.c.b4.f10080a = r0
            goto L_0x00d8
        L_0x001f:
            android.content.pm.PackageManager r1 = r9.getPackageManager()
            r2 = 0
            java.lang.String r3 = r9.getPackageName()     // Catch: Exception -> 0x0084
            r4 = 4
            android.content.pm.PackageInfo r1 = r1.getPackageInfo(r3, r4)     // Catch: Exception -> 0x0084
            android.content.pm.ServiceInfo[] r3 = r1.services     // Catch: Exception -> 0x0084
            r4 = 1
            if (r3 == 0) goto L_0x0082
            android.content.pm.ServiceInfo[] r1 = r1.services     // Catch: Exception -> 0x0084
            int r3 = r1.length     // Catch: Exception -> 0x0084
            r5 = 0
        L_0x0036:
            if (r2 >= r3) goto L_0x009e
            r6 = r1[r2]     // Catch: Exception -> 0x0080
            java.lang.String r7 = r6.permission     // Catch: Exception -> 0x0080
            boolean r7 = r0.equals(r7)     // Catch: Exception -> 0x0080
            if (r7 == 0) goto L_0x0069
            java.lang.String r7 = d.l.c.b4.f10081b     // Catch: Exception -> 0x0080
            java.lang.String r8 = r6.name     // Catch: Exception -> 0x0080
            boolean r7 = r7.equals(r8)     // Catch: Exception -> 0x0080
            if (r7 == 0) goto L_0x004e
        L_0x004c:
            r5 = 1
            goto L_0x0066
        L_0x004e:
            java.lang.String r7 = r6.name     // Catch: Exception -> 0x0065
            java.lang.Class r7 = java.lang.Class.forName(r7)     // Catch: Exception -> 0x0065
            java.lang.String r8 = d.l.c.b4.f10081b     // Catch: Exception -> 0x0065
            java.lang.Class r7 = r7.getSuperclass()     // Catch: Exception -> 0x0065
            java.lang.String r7 = r7.getCanonicalName()     // Catch: Exception -> 0x0065
            boolean r7 = r8.equals(r7)     // Catch: Exception -> 0x0065
            if (r7 == 0) goto L_0x0066
            goto L_0x004c
        L_0x0065:
        L_0x0066:
            if (r5 != r4) goto L_0x0069
            goto L_0x009e
        L_0x0069:
            java.lang.String r7 = d.l.c.b4.f10081b     // Catch: Exception -> 0x0080
            java.lang.String r8 = r6.name     // Catch: Exception -> 0x0080
            boolean r7 = r7.equals(r8)     // Catch: Exception -> 0x0080
            if (r7 == 0) goto L_0x007d
            java.lang.String r6 = r6.permission     // Catch: Exception -> 0x0080
            boolean r6 = r0.equals(r6)     // Catch: Exception -> 0x0080
            if (r6 == 0) goto L_0x007d
            r5 = 1
            goto L_0x009e
        L_0x007d:
            int r2 = r2 + 1
            goto L_0x0036
        L_0x0080:
            r1 = move-exception
            goto L_0x0086
        L_0x0082:
            r5 = 0
            goto L_0x009e
        L_0x0084:
            r1 = move-exception
            r5 = 0
        L_0x0086:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "check service err : "
            r2.append(r3)
            java.lang.String r1 = r1.getMessage()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            d.l.a.a.a.c.m5604a(r1)
        L_0x009e:
            if (r5 != 0) goto L_0x00cd
            boolean r1 = d.l.c.h9.m5734a(r9)
            if (r1 != 0) goto L_0x00a7
            goto L_0x00cd
        L_0x00a7:
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Should export service: "
            r1.append(r2)
            java.lang.String r2 = d.l.c.b4.f10081b
            r1.append(r2)
            java.lang.String r2 = " with permission "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = " in AndroidManifest.xml file"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r9.<init>(r0)
            throw r9
        L_0x00cd:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 21
            d.l.c.c4 r0 = new d.l.c.c4
            r0.<init>(r9)
            goto L_0x001b
        L_0x00d8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.c.b4.a(android.content.Context):void");
    }

    public static synchronized void a(Context context, int i2) {
        synchronized (b4.class) {
            int i3 = f10082c;
            if (!"com.xiaomi.xmsf".equals(context.getPackageName())) {
                if (i2 == 2) {
                    f10082c = 2;
                } else {
                    f10082c = 0;
                }
            }
            if (i3 != f10082c && f10082c == 2) {
                a();
                f10080a = new e4(context);
            }
        }
    }

    public static synchronized void a(boolean z) {
        synchronized (b4.class) {
            if (f10080a == null) {
                c.m5604a("timer is not initialized");
            } else {
                f10080a.a(z);
            }
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static synchronized boolean m5634a() {
        synchronized (b4.class) {
            if (f10080a == null) {
                return false;
            }
            return f10080a.m5635a();
        }
    }
}
