package androidx.work.impl.p061a.p063b;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.f */
/* loaded from: classes.dex */
public class StorageNotLowTracker extends BroadcastReceiverConstraintTracker<Boolean> {

    /* renamed from: a */
    private static final String f8140a = Logger.m30898a("StorageNotLowTracker");

    public StorageNotLowTracker(Context context) {
        super(context);
    }

    /* renamed from: a */
    public Boolean mo30830c() {
        Intent registerReceiver = this.f8131c.registerReceiver(null, mo30831b());
        if (registerReceiver == null || registerReceiver.getAction() == null) {
            return true;
        }
        String action = registerReceiver.getAction();
        char c = 65535;
        int hashCode = action.hashCode();
        if (hashCode != -1181163412) {
            if (hashCode == -730838620 && action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                c = 0;
            }
        } else if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
            c = 1;
        }
        switch (c) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return null;
        }
    }

    @Override // androidx.work.impl.p061a.p063b.BroadcastReceiverConstraintTracker
    /* renamed from: b */
    public IntentFilter mo30831b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return intentFilter;
    }

    @Override // androidx.work.impl.p061a.p063b.BroadcastReceiverConstraintTracker
    /* renamed from: a */
    public void mo30832a(Context context, @NonNull Intent intent) {
        if (intent.getAction() != null) {
            Logger.m30900a().mo30896b(f8140a, String.format("Received %s", intent.getAction()), new Throwable[0]);
            String action = intent.getAction();
            char c = 65535;
            int hashCode = action.hashCode();
            if (hashCode != -1181163412) {
                if (hashCode == -730838620 && action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                    c = 0;
                }
            } else if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
                c = 1;
            }
            switch (c) {
                case 0:
                    m30841a((StorageNotLowTracker) true);
                    return;
                case 1:
                    m30841a((StorageNotLowTracker) false);
                    return;
                default:
                    return;
            }
        }
    }
}
