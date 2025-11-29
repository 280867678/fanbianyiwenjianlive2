package androidx.work.impl.p063a.p065b;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import com.google.firebase.analytics.FirebaseAnalytics;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.b */
/* loaded from: classes.dex */
public class BatteryNotLowTracker extends BroadcastReceiverConstraintTracker<Boolean> {

    /* renamed from: a */
    static final float f9519a = 0.15f;

    /* renamed from: e */
    private static final String f9520e = Logger.m34417a("BatteryNotLowTracker");

    public BatteryNotLowTracker(@NonNull Context context, @NonNull AbstractC1391a aVar) {
        super(context, aVar);
    }

    /* renamed from: a */
    public Boolean mo34797c() {
        Intent registerReceiver = this.f9526c.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            Logger.m34419a().mo34412e(f9520e, "getInitialState - null intent received", new Throwable[0]);
            return null;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        float intExtra2 = registerReceiver.getIntExtra(FirebaseAnalytics.C4375b.f24954q, -1) / registerReceiver.getIntExtra("scale", -1);
        boolean z = true;
        if (intExtra != 1 && intExtra2 <= f9519a) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // androidx.work.impl.p063a.p065b.BroadcastReceiverConstraintTracker
    /* renamed from: b */
    public IntentFilter mo34798b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    @Override // androidx.work.impl.p063a.p065b.BroadcastReceiverConstraintTracker
    /* renamed from: a */
    public void mo34799a(Context context, @NonNull Intent intent) {
        if (intent.getAction() != null) {
            Logger.m34419a().mo34415b(f9520e, String.format("Received %s", intent.getAction()), new Throwable[0]);
            String action = intent.getAction();
            char c = 65535;
            int hashCode = action.hashCode();
            if (hashCode != -1980154005) {
                if (hashCode == 490310653 && action.equals("android.intent.action.BATTERY_LOW")) {
                    c = 1;
                }
            } else if (action.equals("android.intent.action.BATTERY_OKAY")) {
                c = 0;
            }
            switch (c) {
                case 0:
                    m34808a((BatteryNotLowTracker) true);
                    return;
                case 1:
                    m34808a((BatteryNotLowTracker) false);
                    return;
                default:
                    return;
            }
        }
    }
}
