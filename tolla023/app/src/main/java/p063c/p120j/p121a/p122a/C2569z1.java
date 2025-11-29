package p063c.p120j.p121a.p122a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.z1 */
/* loaded from: classes.dex */
final class C2569z1 {

    /* renamed from: a */
    private final PowerManager f10860a;

    /* renamed from: b */
    private PowerManager.WakeLock f10861b;

    /* renamed from: c */
    private boolean f10862c;

    /* renamed from: d */
    private boolean f10863d;

    public C2569z1(Context context) {
        this.f10860a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @SuppressLint({"WakelockTimeout"})
    /* renamed from: c */
    private void m17794c() {
        PowerManager.WakeLock wakeLock = this.f10861b;
        if (wakeLock == null) {
            return;
        }
        if (!this.f10862c || !this.f10863d) {
            wakeLock.release();
        } else {
            wakeLock.acquire();
        }
    }

    /* renamed from: a */
    public void m17796a(boolean z) {
        if (z && this.f10861b == null) {
            PowerManager powerManager = this.f10860a;
            if (powerManager == null) {
                C2509u.m18303h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            }
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
            this.f10861b = newWakeLock;
            newWakeLock.setReferenceCounted(false);
        }
        this.f10862c = z;
        m17794c();
    }

    /* renamed from: b */
    public void m17795b(boolean z) {
        this.f10863d = z;
        m17794c();
    }
}
