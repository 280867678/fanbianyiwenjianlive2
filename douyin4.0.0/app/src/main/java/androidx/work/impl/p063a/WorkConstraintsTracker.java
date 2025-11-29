package androidx.work.impl.p063a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.work.Logger;
import androidx.work.impl.p063a.p064a.BatteryChargingController;
import androidx.work.impl.p063a.p064a.BatteryNotLowController;
import androidx.work.impl.p063a.p064a.ConstraintController;
import androidx.work.impl.p063a.p064a.NetworkConnectedController;
import androidx.work.impl.p063a.p064a.NetworkMeteredController;
import androidx.work.impl.p063a.p064a.NetworkNotRoamingController;
import androidx.work.impl.p063a.p064a.NetworkUnmeteredController;
import androidx.work.impl.p063a.p064a.StorageNotLowController;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.impl.a.d */
/* loaded from: classes.dex */
public class WorkConstraintsTracker implements ConstraintController.AbstractC1305a {

    /* renamed from: a */
    private static final String f9544a = Logger.m34417a("WorkConstraintsTracker");
    @Nullable

    /* renamed from: b */
    private final WorkConstraintsCallback f9545b;

    /* renamed from: c */
    private final ConstraintController<?>[] f9546c;

    /* renamed from: d */
    private final Object f9547d = new Object();

    public WorkConstraintsTracker(@NonNull Context context, @NonNull AbstractC1391a aVar, @Nullable WorkConstraintsCallback cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f9545b = cVar;
        this.f9546c = new ConstraintController[]{new BatteryChargingController(applicationContext, aVar), new BatteryNotLowController(applicationContext, aVar), new StorageNotLowController(applicationContext, aVar), new NetworkConnectedController(applicationContext, aVar), new NetworkUnmeteredController(applicationContext, aVar), new NetworkNotRoamingController(applicationContext, aVar), new NetworkMeteredController(applicationContext, aVar)};
    }

    @VisibleForTesting
    WorkConstraintsTracker(@Nullable WorkConstraintsCallback cVar, ConstraintController<?>[] cVarArr) {
        this.f9545b = cVar;
        this.f9546c = cVarArr;
    }

    /* renamed from: a */
    public void m34789a(@NonNull Iterable<WorkSpec> iterable) {
        synchronized (this.f9547d) {
            for (ConstraintController<?> cVar : this.f9546c) {
                cVar.m34828a((ConstraintController.AbstractC1305a) null);
            }
            for (ConstraintController<?> cVar2 : this.f9546c) {
                cVar2.m34826a(iterable);
            }
            for (ConstraintController<?> cVar3 : this.f9546c) {
                cVar3.m34828a((ConstraintController.AbstractC1305a) this);
            }
        }
    }

    /* renamed from: a */
    public void m34790a() {
        synchronized (this.f9547d) {
            for (ConstraintController<?> cVar : this.f9546c) {
                cVar.m34829a();
            }
        }
    }

    /* renamed from: a */
    public boolean m34788a(@NonNull String str) {
        ConstraintController<?>[] cVarArr;
        synchronized (this.f9547d) {
            for (ConstraintController<?> cVar : this.f9546c) {
                if (cVar.m34824a(str)) {
                    Logger.m34419a().mo34415b(f9544a, String.format("Work %s constrained by %s", str, cVar.getClass().getSimpleName()), new Throwable[0]);
                    return false;
                }
            }
            return true;
        }
    }

    @Override // androidx.work.impl.p063a.p064a.ConstraintController.AbstractC1305a
    /* renamed from: a */
    public void mo34787a(@NonNull List<String> list) {
        synchronized (this.f9547d) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (m34788a(str)) {
                    Logger.m34419a().mo34415b(f9544a, String.format("Constraints met for %s", str), new Throwable[0]);
                    arrayList.add(str);
                }
            }
            if (this.f9545b != null) {
                this.f9545b.mo34432a(arrayList);
            }
        }
    }

    @Override // androidx.work.impl.p063a.p064a.ConstraintController.AbstractC1305a
    /* renamed from: b */
    public void mo34786b(@NonNull List<String> list) {
        synchronized (this.f9547d) {
            if (this.f9545b != null) {
                this.f9545b.mo34431b(list);
            }
        }
    }
}
