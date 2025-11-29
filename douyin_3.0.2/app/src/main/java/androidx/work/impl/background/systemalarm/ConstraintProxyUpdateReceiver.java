package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.Logger;
import androidx.work.impl.background.systemalarm.ConstraintProxy;
import androidx.work.impl.utils.PackageManagerHelper;

/* loaded from: classes.dex */
public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    static final String f8254a = "androidx.work.impl.background.systemalarm.UpdateProxies";

    /* renamed from: b */
    static final String f8255b = "KEY_BATTERY_NOT_LOW_PROXY_ENABLED";

    /* renamed from: c */
    static final String f8256c = "KEY_BATTERY_CHARGING_PROXY_ENABLED";

    /* renamed from: d */
    static final String f8257d = "KEY_STORAGE_NOT_LOW_PROXY_ENABLED";

    /* renamed from: e */
    static final String f8258e = "KEY_NETWORK_STATE_PROXY_ENABLED";

    /* renamed from: f */
    private static final String f8259f = Logger.m30898a("ConstrntProxyUpdtRecvr");

    /* renamed from: a */
    public static Intent m30742a(Context context, boolean z, boolean z2, boolean z3, boolean z4) {
        Intent intent = new Intent(f8254a);
        intent.setComponent(new ComponentName(context, ConstraintProxyUpdateReceiver.class));
        intent.putExtra(f8255b, z).putExtra(f8256c, z2).putExtra(f8257d, z3).putExtra(f8258e, z4);
        return intent;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        if (!f8254a.equals(action)) {
            Logger.m30900a().mo30896b(f8259f, String.format("Ignoring unknown action %s", action), new Throwable[0]);
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra(f8255b, false);
        boolean booleanExtra2 = intent.getBooleanExtra(f8256c, false);
        boolean booleanExtra3 = intent.getBooleanExtra(f8257d, false);
        boolean booleanExtra4 = intent.getBooleanExtra(f8258e, false);
        Logger.m30900a().mo30896b(f8259f, String.format("Updating proxies: BatteryNotLowProxy enabled (%s), BatteryChargingProxy enabled (%s), StorageNotLowProxy (%s), NetworkStateProxy enabled (%s)", Boolean.valueOf(booleanExtra), Boolean.valueOf(booleanExtra2), Boolean.valueOf(booleanExtra3), Boolean.valueOf(booleanExtra4)), new Throwable[0]);
        PackageManagerHelper.m30557a(context, ConstraintProxy.BatteryNotLowProxy.class, booleanExtra);
        PackageManagerHelper.m30557a(context, ConstraintProxy.BatteryChargingProxy.class, booleanExtra2);
        PackageManagerHelper.m30557a(context, ConstraintProxy.StorageNotLowProxy.class, booleanExtra3);
        PackageManagerHelper.m30557a(context, ConstraintProxy.NetworkStateProxy.class, booleanExtra4);
    }
}
