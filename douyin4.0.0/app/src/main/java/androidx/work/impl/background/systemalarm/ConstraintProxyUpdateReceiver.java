package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.Logger;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import androidx.work.impl.utils.PackageManagerHelper;

/* loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    static final String f9675a = Logger.m34417a("ConstrntProxyUpdtRecvr");

    /* renamed from: b */
    static final String f9676b = "androidx.work.impl.background.systemalarm.UpdateProxies";

    /* renamed from: c */
    static final String f9677c = "KEY_BATTERY_NOT_LOW_PROXY_ENABLED";

    /* renamed from: d */
    static final String f9678d = "KEY_BATTERY_CHARGING_PROXY_ENABLED";

    /* renamed from: e */
    static final String f9679e = "KEY_STORAGE_NOT_LOW_PROXY_ENABLED";

    /* renamed from: f */
    static final String f9680f = "KEY_NETWORK_STATE_PROXY_ENABLED";

    /* renamed from: a */
    public static Intent m34683a(Context context, boolean z, boolean z2, boolean z3, boolean z4) {
        Intent intent = new Intent(f9676b);
        intent.setComponent(new ComponentName(context, ConstraintProxyUpdateReceiver.class));
        intent.putExtra(f9677c, z).putExtra(f9678d, z2).putExtra(f9679e, z3).putExtra(f9680f, z4);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NonNull final Context context, @Nullable final Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (!f9676b.equals(action)) {
            Logger.m34419a().mo34415b(f9675a, String.format("Ignoring unknown action %s", action), new Throwable[0]);
            return;
        }
        final BroadcastReceiver.PendingResult goAsync = goAsync();
        WorkManagerImpl.m34569b(context).m34556l().mo34478b(new Runnable() { // from class: androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    boolean booleanExtra = intent.getBooleanExtra(ConstraintProxyUpdateReceiver.f9677c, false);
                    boolean booleanExtra2 = intent.getBooleanExtra(ConstraintProxyUpdateReceiver.f9678d, false);
                    boolean booleanExtra3 = intent.getBooleanExtra(ConstraintProxyUpdateReceiver.f9679e, false);
                    boolean booleanExtra4 = intent.getBooleanExtra(ConstraintProxyUpdateReceiver.f9680f, false);
                    Logger.m34419a().mo34415b(ConstraintProxyUpdateReceiver.f9675a, String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra3), Boolean.valueOf(booleanExtra4)), new Throwable[0]);
                    PackageManagerHelper.m34470a(context, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
                    PackageManagerHelper.m34470a(context, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
                    PackageManagerHelper.m34470a(context, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
                    PackageManagerHelper.m34470a(context, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
                } finally {
                    goAsync.finish();
                }
            }
        });
    }
}
