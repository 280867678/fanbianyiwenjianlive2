package androidx.work.impl.m.g;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.j;

/* compiled from: BroadcastReceiverConstraintTracker.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public abstract class c<T> extends d<T> {
    private static final String h = j.a("BrdcstRcvrCnstrntTrckr");
    private final BroadcastReceiver g = new a();

    /* compiled from: BroadcastReceiverConstraintTracker.java */
    /* loaded from: classes.dex */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                c.this.a(context, intent);
            }
        }
    }

    public c(@NonNull Context context, @NonNull androidx.work.impl.utils.t.a aVar) {
        super(context, aVar);
    }

    public abstract void a(Context context, @NonNull Intent intent);

    @Override // androidx.work.impl.m.g.d
    public void b() {
        j.a().a(h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f2263b.registerReceiver(this.g, d());
    }

    @Override // androidx.work.impl.m.g.d
    public void c() {
        j.a().a(h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f2263b.unregisterReceiver(this.g);
    }

    public abstract IntentFilter d();
}
