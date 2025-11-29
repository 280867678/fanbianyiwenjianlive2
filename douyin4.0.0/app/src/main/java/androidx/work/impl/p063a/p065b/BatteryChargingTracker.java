package androidx.work.impl.p063a.p065b;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.utils.p069b.AbstractC1391a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.a */
/* loaded from: classes.dex */
public class BatteryChargingTracker extends BroadcastReceiverConstraintTracker<Boolean> {

    /* renamed from: a */
    private static final String f9518a = Logger.m34417a("BatteryChrgTracker");

    public BatteryChargingTracker(@NonNull Context context, @NonNull AbstractC1391a aVar) {
        super(context, aVar);
    }

    /* renamed from: a */
    public Boolean mo34797c() {
        Intent registerReceiver = this.f9526c.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (registerReceiver != null) {
            return Boolean.valueOf(m34811a(registerReceiver));
        }
        Logger.m34419a().mo34412e(f9518a, "getInitialState - null intent received", new Throwable[0]);
        return null;
    }

    @Override // androidx.work.impl.p063a.p065b.BroadcastReceiverConstraintTracker
    /* renamed from: b */
    public IntentFilter mo34798b() {
        IntentFilter intentFilter = new IntentFilter();
        if (Build.VERSION.SDK_INT >= 23) {
            intentFilter.addAction("android.os.action.CHARGING");
            intentFilter.addAction("android.os.action.DISCHARGING");
        } else {
            intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
            intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        }
        return intentFilter;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // androidx.work.impl.p063a.p065b.BroadcastReceiverConstraintTracker
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo34799a(android.content.Context r6, @androidx.annotation.NonNull android.content.Intent r7) {
        /*
            r5 = this;
            java.lang.String r6 = r7.getAction()
            if (r6 != 0) goto L_0x0007
            return
        L_0x0007:
            androidx.work.j r7 = androidx.work.Logger.m34419a()
            java.lang.String r0 = androidx.work.impl.p063a.p065b.BatteryChargingTracker.f9518a
            java.lang.String r1 = "Received %s"
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r4 = 0
            r3[r4] = r6
            java.lang.String r1 = java.lang.String.format(r1, r3)
            java.lang.Throwable[] r3 = new java.lang.Throwable[r4]
            r7.mo34415b(r0, r1, r3)
            r7 = -1
            int r0 = r6.hashCode()
            r1 = -1886648615(0xffffffff8f8c06d9, float:-1.3807703E-29)
            if (r0 == r1) goto L_0x0056
            r1 = -54942926(0xfffffffffcb9a332, float:-7.711079E36)
            if (r0 == r1) goto L_0x004c
            r1 = 948344062(0x388694fe, float:6.41737E-5)
            if (r0 == r1) goto L_0x0042
            r1 = 1019184907(0x3cbf870b, float:0.023379823)
            if (r0 == r1) goto L_0x0038
            goto L_0x0060
        L_0x0038:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_CONNECTED"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0060
            r6 = 2
            goto L_0x0061
        L_0x0042:
            java.lang.String r0 = "android.os.action.CHARGING"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0060
            r6 = 0
            goto L_0x0061
        L_0x004c:
            java.lang.String r0 = "android.os.action.DISCHARGING"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0060
            r6 = 1
            goto L_0x0061
        L_0x0056:
            java.lang.String r0 = "android.intent.action.ACTION_POWER_DISCONNECTED"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x0060
            r6 = 3
            goto L_0x0061
        L_0x0060:
            r6 = -1
        L_0x0061:
            switch(r6) {
                case 0: goto L_0x007d;
                case 1: goto L_0x0075;
                case 2: goto L_0x006d;
                case 3: goto L_0x0065;
                default: goto L_0x0064;
            }
        L_0x0064:
            goto L_0x0084
        L_0x0065:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r4)
            r5.m34808a(r6)
            goto L_0x0084
        L_0x006d:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r2)
            r5.m34808a(r6)
            goto L_0x0084
        L_0x0075:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r4)
            r5.m34808a(r6)
            goto L_0x0084
        L_0x007d:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r2)
            r5.m34808a(r6)
        L_0x0084:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.p063a.p065b.BatteryChargingTracker.mo34799a(android.content.Context, android.content.Intent):void");
    }

    /* renamed from: a */
    private boolean m34811a(Intent intent) {
        if (Build.VERSION.SDK_INT < 23) {
            return intent.getIntExtra("plugged", 0) != 0;
        }
        int intExtra = intent.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }
}
