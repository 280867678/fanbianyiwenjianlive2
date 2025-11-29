package p063c.p118i.p119a.p120a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.z1 */
/* loaded from: classes.dex */
final class C2527z1 {

    /* renamed from: a */
    private final PowerManager f10826a;

    /* renamed from: b */
    private PowerManager.WakeLock f10827b;

    /* renamed from: c */
    private boolean f10828c;

    /* renamed from: d */
    private boolean f10829d;

    public C2527z1(Context context) {
        this.f10826a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @SuppressLint({"WakelockTimeout"})
    /* renamed from: c */
    private void m12622c() {
        PowerManager.WakeLock wakeLock = this.f10827b;
        if (wakeLock == null) {
            return;
        }
        if (!this.f10828c || !this.f10829d) {
            wakeLock.release();
        } else {
            wakeLock.acquire();
        }
    }

    /* renamed from: a */
    public void mo9152a(boolean z) {
        if (z && this.f10827b == null) {
            PowerManager powerManager = this.f10826a;
            if (powerManager == null) {
                C2467u.m12054h("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            }
            PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
            this.f10827b = newWakeLock;
            newWakeLock.setReferenceCounted(false);
        }
        this.f10828c = z;
        m12622c();
    }

    /* renamed from: b */
    public void mo9153b(boolean z) {
        this.f10829d = z;
        m12622c();
    }
}
