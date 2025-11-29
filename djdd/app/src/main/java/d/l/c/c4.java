package d.l.c;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import d.l.a.a.a.c;
import d.l.c.b4;

/* loaded from: classes.dex */
class c4 implements b4.a {

    /* renamed from: b  reason: collision with root package name */
    protected Context f10121b;

    /* renamed from: a  reason: collision with root package name */
    private PendingIntent f10120a = null;

    /* renamed from: c  reason: collision with root package name */
    private volatile long f10122c = 0;

    public c4(Context context) {
        this.f10121b = null;
        this.f10121b = context;
    }

    private void a(AlarmManager alarmManager, long j2, PendingIntent pendingIntent) {
        try {
            AlarmManager.class.getMethod("setExact", Integer.TYPE, Long.TYPE, PendingIntent.class).invoke(alarmManager, 0, Long.valueOf(j2), pendingIntent);
        } catch (Exception e2) {
            c.a(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // d.l.c.b4.a
    /* renamed from: a */
    public long mo5679a() {
        return y4.b();
    }

    @Override // d.l.c.b4.a
    /* renamed from: a  reason: collision with other method in class */
    public void mo5679a() {
        if (this.f10120a != null) {
            try {
                ((AlarmManager) this.f10121b.getSystemService("alarm")).cancel(this.f10120a);
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f10120a = null;
                c.c("unregister timer");
                this.f10122c = 0L;
                throw th;
            }
            this.f10120a = null;
            c.c("unregister timer");
            this.f10122c = 0L;
        }
        this.f10122c = 0L;
    }

    public void a(Intent intent, long j2) {
        AlarmManager alarmManager = (AlarmManager) this.f10121b.getSystemService("alarm");
        this.f10120a = PendingIntent.getBroadcast(this.f10121b, 0, intent, 0);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            u.a(alarmManager, "setExactAndAllowWhileIdle", 0, Long.valueOf(j2), this.f10120a);
        } else if (i2 >= 19) {
            a(alarmManager, j2, this.f10120a);
        } else {
            alarmManager.set(0, j2, this.f10120a);
        }
        c.c("register timer " + j2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        if (r7.f10122c < java.lang.System.currentTimeMillis()) goto L_0x0033;
     */
    @Override // d.l.c.b4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(boolean r8) {
        /*
            r7 = this;
            long r0 = r7.mo5679a()
            r2 = 0
            if (r8 != 0) goto L_0x000f
            long r4 = r7.f10122c
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 != 0) goto L_0x000f
            return
        L_0x000f:
            if (r8 == 0) goto L_0x0014
            r7.mo5679a()
        L_0x0014:
            if (r8 != 0) goto L_0x002d
            long r4 = r7.f10122c
            int r8 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r8 != 0) goto L_0x001d
            goto L_0x002d
        L_0x001d:
            long r2 = r7.f10122c
            long r2 = r2 + r0
            r7.f10122c = r2
            long r2 = r7.f10122c
            long r4 = java.lang.System.currentTimeMillis()
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 >= 0) goto L_0x003a
            goto L_0x0033
        L_0x002d:
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r2 = r2 % r0
            long r0 = r0 - r2
        L_0x0033:
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 + r0
            r7.f10122c = r2
        L_0x003a:
            android.content.Intent r8 = new android.content.Intent
            java.lang.String r0 = com.xiaomi.push.service.q.o
            r8.<init>(r0)
            android.content.Context r0 = r7.f10121b
            java.lang.String r0 = r0.getPackageName()
            r8.setPackage(r0)
            long r0 = r7.f10122c
            r7.a(r8, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.c.c4.a(boolean):void");
    }

    @Override // d.l.c.b4.a
    /* renamed from: a */
    public boolean mo5679a() {
        return this.f10122c != 0;
    }
}
