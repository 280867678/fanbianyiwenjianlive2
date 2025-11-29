package androidx.work.impl.p061a.p063b;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.g */
/* loaded from: classes.dex */
public class Trackers {

    /* renamed from: a */
    private static Trackers f8141a;

    /* renamed from: b */
    private BatteryChargingTracker f8142b;

    /* renamed from: c */
    private BatteryNotLowTracker f8143c;

    /* renamed from: d */
    private NetworkStateTracker f8144d;

    /* renamed from: e */
    private StorageNotLowTracker f8145e;

    /* renamed from: a */
    public static synchronized Trackers m30828a(Context context) {
        Trackers gVar;
        synchronized (Trackers.class) {
            if (f8141a == null) {
                f8141a = new Trackers(context);
            }
            gVar = f8141a;
        }
        return gVar;
    }

    @VisibleForTesting
    /* renamed from: a */
    public static synchronized void m30827a(@NonNull Trackers gVar) {
        synchronized (Trackers.class) {
            f8141a = gVar;
        }
    }

    private Trackers(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f8142b = new BatteryChargingTracker(applicationContext);
        this.f8143c = new BatteryNotLowTracker(applicationContext);
        this.f8144d = new NetworkStateTracker(applicationContext);
        this.f8145e = new StorageNotLowTracker(applicationContext);
    }

    /* renamed from: a */
    public BatteryChargingTracker m30829a() {
        return this.f8142b;
    }

    /* renamed from: b */
    public BatteryNotLowTracker m30826b() {
        return this.f8143c;
    }

    /* renamed from: c */
    public NetworkStateTracker m30825c() {
        return this.f8144d;
    }

    /* renamed from: d */
    public StorageNotLowTracker m30824d() {
        return this.f8145e;
    }
}
