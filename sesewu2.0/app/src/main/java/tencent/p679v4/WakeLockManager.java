package tencent.p679v4;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;

/* renamed from: tencent.v4.a2 */
/* loaded from: classes.dex */
public final class WakeLockManager {

    /* renamed from: a */
    public final PowerManager f21702a;

    /* renamed from: b */
    public PowerManager.WakeLock f21703b;

    /* renamed from: c */
    public boolean f21704c;

    /* renamed from: d */
    public boolean f21705d;

    public WakeLockManager(Context context) {
        this.f21702a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @SuppressLint({"WakelockTimeout"})
    /* renamed from: a */
    public final void m2848a() {
        PowerManager.WakeLock wakeLock = this.f21703b;
        if (wakeLock != null) {
            if (!this.f21704c || !this.f21705d) {
                wakeLock.release();
            } else {
                wakeLock.acquire();
            }
        }
    }
}
