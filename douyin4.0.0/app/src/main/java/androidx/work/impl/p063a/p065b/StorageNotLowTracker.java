package androidx.work.impl.p063a.p065b;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.utils.p069b.AbstractC1391a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.f */
/* loaded from: classes.dex */
public class StorageNotLowTracker extends BroadcastReceiverConstraintTracker<Boolean> {

    /* renamed from: a */
    private static final String f9538a = Logger.m34417a("StorageNotLowTracker");

    public StorageNotLowTracker(@NonNull Context context, @NonNull AbstractC1391a aVar) {
        super(context, aVar);
    }

    /* renamed from: a */
    public Boolean mo34797c() {
        Intent registerReceiver = this.f9526c.registerReceiver(null, mo34798b());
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

    @Override // androidx.work.impl.p063a.p065b.BroadcastReceiverConstraintTracker
    /* renamed from: b */
    public IntentFilter mo34798b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return intentFilter;
    }

    @Override // androidx.work.impl.p063a.p065b.BroadcastReceiverConstraintTracker
    /* renamed from: a */
    public void mo34799a(Context context, @NonNull Intent intent) {
        if (intent.getAction() != null) {
            Logger.m34419a().mo34415b(f9538a, String.format("Received %s", intent.getAction()), new Throwable[0]);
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
                    m34808a((StorageNotLowTracker) true);
                    return;
                case 1:
                    m34808a((StorageNotLowTracker) false);
                    return;
                default:
                    return;
            }
        }
    }
}
