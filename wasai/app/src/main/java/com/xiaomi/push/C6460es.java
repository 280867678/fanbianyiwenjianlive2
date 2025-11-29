package com.xiaomi.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6458er;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.es */
/* loaded from: classes2.dex */
public class C6460es implements C6458er.AbstractC6459a {

    /* renamed from: a */
    protected Context f24462a;

    /* renamed from: a */
    private PendingIntent f24461a = null;

    /* renamed from: a */
    private volatile long f24460a = 0;

    public C6460es(Context context) {
        this.f24462a = null;
        this.f24462a = context;
    }

    /* renamed from: a */
    private void m1987a(AlarmManager alarmManager, long j, PendingIntent pendingIntent) {
        try {
            AlarmManager.class.getMethod("setExact", Integer.TYPE, Long.TYPE, PendingIntent.class).invoke(alarmManager, 0, Long.valueOf(j), pendingIntent);
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xiaomi.push.C6458er.AbstractC6459a
    /* renamed from: a */
    public long mo26335a() {
        return C6492fr.m1841b();
    }

    @Override // com.xiaomi.push.C6458er.AbstractC6459a
    /* renamed from: a  reason: collision with other method in class */
    public void mo26335a() {
        if (this.f24461a != null) {
            try {
                ((AlarmManager) this.f24462a.getSystemService("alarm")).cancel(this.f24461a);
            } catch (Exception unused) {
            } catch (Throwable th) {
                this.f24461a = null;
                AbstractC6188c.m3165c("unregister timer");
                this.f24460a = 0L;
                throw th;
            }
            this.f24461a = null;
            AbstractC6188c.m3165c("unregister timer");
            this.f24460a = 0L;
        }
        this.f24460a = 0L;
    }

    /* renamed from: a */
    public void m1986a(Intent intent, long j) {
        AlarmManager alarmManager = (AlarmManager) this.f24462a.getSystemService("alarm");
        this.f24461a = PendingIntent.getBroadcast(this.f24462a, 0, intent, 0);
        if (Build.VERSION.SDK_INT >= 23) {
            C6340bh.m2549a((Object) alarmManager, "setExactAndAllowWhileIdle", 0, Long.valueOf(j), this.f24461a);
        } else if (Build.VERSION.SDK_INT >= 19) {
            m1987a(alarmManager, j, this.f24461a);
        } else {
            alarmManager.set(0, j, this.f24461a);
        }
        AbstractC6188c.m3165c("register timer " + j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
        if (r7.f24460a < java.lang.System.currentTimeMillis()) goto L_0x0033;
     */
    @Override // com.xiaomi.push.C6458er.AbstractC6459a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1984a(boolean r8) {
        /*
            r7 = this;
            long r0 = r7.mo26335a()
            r2 = 0
            if (r8 != 0) goto L_0x000f
            long r4 = r7.f24460a
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 != 0) goto L_0x000f
            return
        L_0x000f:
            if (r8 == 0) goto L_0x0014
            r7.mo26335a()
        L_0x0014:
            if (r8 != 0) goto L_0x002d
            long r4 = r7.f24460a
            int r8 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r8 != 0) goto L_0x001d
            goto L_0x002d
        L_0x001d:
            long r2 = r7.f24460a
            long r2 = r2 + r0
            r7.f24460a = r2
            long r2 = r7.f24460a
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
            r7.f24460a = r2
        L_0x003a:
            android.content.Intent r8 = new android.content.Intent
            java.lang.String r0 = com.xiaomi.push.service.AbstractC6681az.f25951o
            r8.<init>(r0)
            android.content.Context r0 = r7.f24462a
            java.lang.String r0 = r0.getPackageName()
            r8.setPackage(r0)
            long r0 = r7.f24460a
            r7.m1986a(r8, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C6460es.mo1984a(boolean):void");
    }

    @Override // com.xiaomi.push.C6458er.AbstractC6459a
    /* renamed from: a */
    public boolean mo26335a() {
        return this.f24460a != 0;
    }
}
