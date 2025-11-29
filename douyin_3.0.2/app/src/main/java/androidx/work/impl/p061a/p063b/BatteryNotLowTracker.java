package androidx.work.impl.p061a.p063b;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import com.google.firebase.analytics.FirebaseAnalytics;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.b */
/* loaded from: classes.dex */
public class BatteryNotLowTracker extends BroadcastReceiverConstraintTracker<Boolean> {

    /* renamed from: a */
    static final int f8123a = 0;

    /* renamed from: b */
    static final float f8124b = 0.15f;

    /* renamed from: d */
    private static final String f8125d = Logger.m30898a("BatteryNotLowTracker");

    public BatteryNotLowTracker(Context context) {
        super(context);
    }

    /* renamed from: a */
    public Boolean mo30830c() {
        Intent registerReceiver = this.f8131c.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            Logger.m30900a().mo30893e(f8125d, "getInitialState - null intent received", new Throwable[0]);
            return null;
        }
        int intExtra = registerReceiver.getIntExtra("plugged", 0);
        int intExtra2 = registerReceiver.getIntExtra("status", -1);
        float intExtra3 = registerReceiver.getIntExtra(FirebaseAnalytics.C4012b.f22928q, -1) / registerReceiver.getIntExtra("scale", -1);
        boolean z = true;
        if (intExtra == 0 && intExtra2 != 1 && intExtra3 <= f8124b) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // androidx.work.impl.p061a.p063b.BroadcastReceiverConstraintTracker
    /* renamed from: b */
    public IntentFilter mo30831b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    @Override // androidx.work.impl.p061a.p063b.BroadcastReceiverConstraintTracker
    /* renamed from: a */
    public void mo30832a(Context context, @NonNull Intent intent) {
        if (intent.getAction() != null) {
            Logger.m30900a().mo30896b(f8125d, String.format("Received %s", intent.getAction()), new Throwable[0]);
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
                    m30841a((BatteryNotLowTracker) true);
                    return;
                case 1:
                    m30841a((BatteryNotLowTracker) false);
                    return;
                default:
                    return;
            }
        }
    }
}
