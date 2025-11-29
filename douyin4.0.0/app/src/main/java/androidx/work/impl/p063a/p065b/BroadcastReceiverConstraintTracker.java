package androidx.work.impl.p063a.p065b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.impl.utils.p069b.AbstractC1391a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.c */
/* loaded from: classes.dex */
public abstract class BroadcastReceiverConstraintTracker<T> extends ConstraintTracker<T> {

    /* renamed from: a */
    private static final String f9521a = Logger.m34417a("BrdcstRcvrCnstrntTrckr");

    /* renamed from: e */
    private final BroadcastReceiver f9522e = new BroadcastReceiver() { // from class: androidx.work.impl.a.b.c.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                BroadcastReceiverConstraintTracker.this.mo34799a(context, intent);
            }
        }
    };

    /* renamed from: a */
    public abstract void mo34799a(Context context, @NonNull Intent intent);

    /* renamed from: b */
    public abstract IntentFilter mo34798b();

    public BroadcastReceiverConstraintTracker(@NonNull Context context, @NonNull AbstractC1391a aVar) {
        super(context, aVar);
    }

    @Override // androidx.work.impl.p063a.p065b.ConstraintTracker
    /* renamed from: d */
    public void mo34804d() {
        Logger.m34419a().mo34415b(f9521a, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f9526c.registerReceiver(this.f9522e, mo34798b());
    }

    @Override // androidx.work.impl.p063a.p065b.ConstraintTracker
    /* renamed from: e */
    public void mo34803e() {
        Logger.m34419a().mo34415b(f9521a, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f9526c.unregisterReceiver(this.f9522e);
    }
}
