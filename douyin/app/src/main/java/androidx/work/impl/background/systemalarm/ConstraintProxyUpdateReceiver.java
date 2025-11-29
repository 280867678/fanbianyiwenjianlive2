package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import androidx.work.impl.utils.e;
import androidx.work.j;

/* loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    static final String f2202a = j.a("ConstrntProxyUpdtRecvr");

    /* renamed from: b  reason: collision with root package name */
    static final String f2203b = "androidx.work.impl.background.systemalarm.UpdateProxies";

    /* renamed from: c  reason: collision with root package name */
    static final String f2204c = "KEY_BATTERY_NOT_LOW_PROXY_ENABLED";

    /* renamed from: d  reason: collision with root package name */
    static final String f2205d = "KEY_BATTERY_CHARGING_PROXY_ENABLED";
    static final String e = "KEY_STORAGE_NOT_LOW_PROXY_ENABLED";
    static final String f = "KEY_NETWORK_STATE_PROXY_ENABLED";

    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ Intent o0;
        final /* synthetic */ Context p0;
        final /* synthetic */ BroadcastReceiver.PendingResult q0;

        a(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
            this.o0 = intent;
            this.p0 = context;
            this.q0 = pendingResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                boolean booleanExtra = this.o0.getBooleanExtra(ConstraintProxyUpdateReceiver.f2204c, false);
                boolean booleanExtra2 = this.o0.getBooleanExtra(ConstraintProxyUpdateReceiver.f2205d, false);
                boolean booleanExtra3 = this.o0.getBooleanExtra(ConstraintProxyUpdateReceiver.e, false);
                boolean booleanExtra4 = this.o0.getBooleanExtra(ConstraintProxyUpdateReceiver.f, false);
                j.a().a(ConstraintProxyUpdateReceiver.f2202a, String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra3), Boolean.valueOf(booleanExtra4)), new Throwable[0]);
                e.a(this.p0, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                e.a(this.p0, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                e.a(this.p0, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                e.a(this.p0, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
            } finally {
                this.q0.finish();
            }
        }
    }

    public static Intent a(Context context, boolean z, boolean z2, boolean z3, boolean z4) {
        Intent intent = new Intent(f2203b);
        intent.setComponent(new ComponentName(context, ConstraintProxyUpdateReceiver.class));
        intent.putExtra(f2204c, z).putExtra(f2205d, z2).putExtra(e, z3).putExtra(f, z4);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull Context context, @Nullable Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (!f2203b.equals(action)) {
            j.a().a(f2202a, String.format("Ignoring unknown action %s", action), new Throwable[0]);
        } else {
            androidx.work.impl.j.a(context).l().b(new a(intent, context, goAsync()));
        }
    }
}
