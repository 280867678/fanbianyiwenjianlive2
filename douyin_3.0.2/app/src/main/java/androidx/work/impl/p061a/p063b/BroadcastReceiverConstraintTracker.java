package androidx.work.impl.p061a.p063b;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.a.b.c */
/* loaded from: classes.dex */
public abstract class BroadcastReceiverConstraintTracker<T> extends ConstraintTracker<T> {

    /* renamed from: a */
    private static final String f8126a = Logger.m30898a("BrdcstRcvrCnstrntTrckr");

    /* renamed from: b */
    private final BroadcastReceiver f8127b = new BroadcastReceiver() { // from class: androidx.work.impl.a.b.c.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                BroadcastReceiverConstraintTracker.this.mo30832a(context, intent);
            }
        }
    };

    /* renamed from: a */
    public abstract void mo30832a(Context context, @NonNull Intent intent);

    /* renamed from: b */
    public abstract IntentFilter mo30831b();

    public BroadcastReceiverConstraintTracker(Context context) {
        super(context);
    }

    @Override // androidx.work.impl.p061a.p063b.ConstraintTracker
    /* renamed from: d */
    public void mo30837d() {
        Logger.m30900a().mo30896b(f8126a, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f8131c.registerReceiver(this.f8127b, mo30831b());
    }

    @Override // androidx.work.impl.p061a.p063b.ConstraintTracker
    /* renamed from: e */
    public void mo30836e() {
        Logger.m30900a().mo30896b(f8126a, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f8131c.unregisterReceiver(this.f8127b);
    }
}
