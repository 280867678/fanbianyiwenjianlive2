package androidx.work.impl.m.g;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.utils.t.a;
import androidx.work.j;
import com.google.firebase.analytics.FirebaseAnalytics;

/* compiled from: BatteryNotLowTracker.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class b extends c<Boolean> {
    private static final String i = j.a("BatteryNotLowTracker");
    static final float j = 0.15f;

    public b(@NonNull Context context, @NonNull a aVar) {
        super(context, aVar);
    }

    @Override // androidx.work.impl.m.g.c
    public IntentFilter d() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        return intentFilter;
    }

    @Override // androidx.work.impl.m.g.d
    public Boolean a() {
        Intent registerReceiver = this.f2263b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver == null) {
            j.a().b(i, "getInitialState - null intent received", new Throwable[0]);
            return null;
        }
        int intExtra = registerReceiver.getIntExtra("status", -1);
        float intExtra2 = registerReceiver.getIntExtra(FirebaseAnalytics.b.q, -1) / registerReceiver.getIntExtra("scale", -1);
        boolean z = true;
        if (intExtra != 1 && intExtra2 <= j) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // androidx.work.impl.m.g.c
    public void a(Context context, @NonNull Intent intent) {
        if (intent.getAction() != null) {
            j.a().a(i, String.format("Received %s", intent.getAction()), new Throwable[0]);
            String action = intent.getAction();
            char c2 = 65535;
            int hashCode = action.hashCode();
            if (hashCode != -1980154005) {
                if (hashCode == 490310653 && action.equals("android.intent.action.BATTERY_LOW")) {
                    c2 = 1;
                }
            } else if (action.equals("android.intent.action.BATTERY_OKAY")) {
                c2 = 0;
            }
            if (c2 == 0) {
                a((b) true);
            } else if (c2 == 1) {
                a((b) false);
            }
        }
    }
}
