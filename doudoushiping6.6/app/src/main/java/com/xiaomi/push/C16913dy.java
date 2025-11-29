package com.xiaomi.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.support.p019v4.app.NotificationCompat;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16911dx;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.dy */
/* loaded from: classes5.dex */
public class C16913dy implements C16911dx.AbstractC16912a {

    /* renamed from: a */
    protected Context f53115a;

    /* renamed from: b */
    private PendingIntent f53116b = null;

    /* renamed from: c */
    private volatile long f53117c = 0;

    public C16913dy(Context context) {
        this.f53115a = null;
        this.f53115a = context;
    }

    /* renamed from: a */
    private void m20743a(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        try {
            AlarmManager.class.getMethod("setExact", Integer.TYPE, Long.TYPE, PendingIntent.class).invoke(alarmManager, 0, Long.valueOf(j), pendingIntent);
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
        }
    }

    @Override // com.xiaomi.push.C16911dx.AbstractC16912a
    /* renamed from: a */
    public void mo20741a() {
        if (this.f53116b != null) {
            try {
                ((AlarmManager) this.f53115a.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(this.f53116b);
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f53116b = null;
                AbstractC16662c.m22015c("unregister timer");
                this.f53117c = 0L;
                throw th;
            }
            this.f53116b = null;
            AbstractC16662c.m22015c("unregister timer");
            this.f53117c = 0L;
        }
        this.f53117c = 0L;
    }

    /* renamed from: a */
    public void m20742a(Intent intent, long j) {
        AlarmManager alarmManager = (AlarmManager) this.f53115a.getSystemService(NotificationCompat.CATEGORY_ALARM);
        this.f53116b = PendingIntent.getBroadcast(this.f53115a, 0, intent, 0);
        if (Build.VERSION.SDK_INT >= 23) {
            C16793an.m21382a((Object) alarmManager, "setExactAndAllowWhileIdle", 0, Long.valueOf(j), this.f53116b);
        } else if (Build.VERSION.SDK_INT >= 19) {
            m20743a(alarmManager, j, this.f53116b);
        } else {
            alarmManager.set(0, j, this.f53116b);
        }
        AbstractC16662c.m22015c("register timer " + j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        if (r7.f53117c < java.lang.System.currentTimeMillis()) goto L15;
     */
    @Override // com.xiaomi.push.C16911dx.AbstractC16912a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo20739a(boolean r8) {
        /*
            r7 = this;
            long r0 = r7.mo20733c()
            r2 = 0
            if (r8 != 0) goto Lf
            long r4 = r7.f53117c
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 != 0) goto Lf
            return
        Lf:
            if (r8 == 0) goto L14
            r7.mo20741a()
        L14:
            if (r8 != 0) goto L2d
            long r4 = r7.f53117c
            int r8 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r8 != 0) goto L1d
            goto L2d
        L1d:
            long r2 = r7.f53117c
            long r2 = r2 + r0
            r7.f53117c = r2
            long r2 = r7.f53117c
            long r4 = java.lang.System.currentTimeMillis()
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 >= 0) goto L3a
            goto L33
        L2d:
            long r2 = android.os.SystemClock.elapsedRealtime()
            long r2 = r2 % r0
            long r0 = r0 - r2
        L33:
            long r2 = java.lang.System.currentTimeMillis()
            long r2 = r2 + r0
            r7.f53117c = r2
        L3a:
            android.content.Intent r8 = new android.content.Intent
            java.lang.String r0 = com.xiaomi.push.service.AbstractC17120aa.f54550o
            r8.<init>(r0)
            android.content.Context r0 = r7.f53115a
            java.lang.String r0 = r0.getPackageName()
            r8.setPackage(r0)
            long r0 = r7.f53117c
            r7.m20742a(r8, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C16913dy.mo20739a(boolean):void");
    }

    @Override // com.xiaomi.push.C16911dx.AbstractC16912a
    /* renamed from: b */
    public boolean mo20738b() {
        return this.f53117c != 0;
    }

    /* renamed from: c */
    long mo20733c() {
        return C16947ez.m20589c();
    }
}
