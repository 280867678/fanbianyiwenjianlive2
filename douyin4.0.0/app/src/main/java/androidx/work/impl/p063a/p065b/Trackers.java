package androidx.work.impl.p063a.p065b;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.impl.utils.p069b.AbstractC1391a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.g */
/* loaded from: classes.dex */
public class Trackers {

    /* renamed from: a */
    private static Trackers f9539a;

    /* renamed from: b */
    private BatteryChargingTracker f9540b;

    /* renamed from: c */
    private BatteryNotLowTracker f9541c;

    /* renamed from: d */
    private NetworkStateTracker f9542d;

    /* renamed from: e */
    private StorageNotLowTracker f9543e;

    @NonNull
    /* renamed from: a */
    public static synchronized Trackers m34795a(Context context, AbstractC1391a aVar) {
        Trackers gVar;
        synchronized (Trackers.class) {
            if (f9539a == null) {
                f9539a = new Trackers(context, aVar);
            }
            gVar = f9539a;
        }
        return gVar;
    }

    @VisibleForTesting
    /* renamed from: a */
    public static synchronized void m34794a(@NonNull Trackers gVar) {
        synchronized (Trackers.class) {
            f9539a = gVar;
        }
    }

    private Trackers(@NonNull Context context, @NonNull AbstractC1391a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.f9540b = new BatteryChargingTracker(applicationContext, aVar);
        this.f9541c = new BatteryNotLowTracker(applicationContext, aVar);
        this.f9542d = new NetworkStateTracker(applicationContext, aVar);
        this.f9543e = new StorageNotLowTracker(applicationContext, aVar);
    }

    @NonNull
    /* renamed from: a */
    public BatteryChargingTracker m34796a() {
        return this.f9540b;
    }

    @NonNull
    /* renamed from: b */
    public BatteryNotLowTracker m34793b() {
        return this.f9541c;
    }

    @NonNull
    /* renamed from: c */
    public NetworkStateTracker m34792c() {
        return this.f9542d;
    }

    @NonNull
    /* renamed from: d */
    public StorageNotLowTracker m34791d() {
        return this.f9543e;
    }
}
