package p063c.p118i.p119a.p120a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.z1 */
/* loaded from: classes.dex */
final class C2545z1 {

    /* renamed from: a */
    private final PowerManager f10832a;

    /* renamed from: b */
    private PowerManager.WakeLock f10833b;

    /* renamed from: c */
    private boolean f10834c;

    /* renamed from: d */
    private boolean f10835d;

    public C2545z1(Context context) {
        this.f10832a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @SuppressLint({"WakelockTimeout"})
    /* renamed from: c */
    private void m16787c() {
        PowerManager.WakeLock wakeLock = this.f10833b;
        if (wakeLock == null) {
            return;
        }
        if (!this.f10834c || !this.f10835d) {
            wakeLock.release();
        } else {
            wakeLock.acquire();
        }
    }

    /* renamed from: a */
    public void m16789a(boolean z) {
        if (z && this.f10833b == null) {
            PowerManager powerManager = this.f10832a;
            if (powerManager == null) {
                C2485u.m17296h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            }
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
            this.f10833b = newWakeLock;
            newWakeLock.setReferenceCounted(false);
        }
        this.f10834c = z;
        m16787c();
    }

    /* renamed from: b */
    public void m16788b(boolean z) {
        this.f10835d = z;
        m16787c();
    }
}
