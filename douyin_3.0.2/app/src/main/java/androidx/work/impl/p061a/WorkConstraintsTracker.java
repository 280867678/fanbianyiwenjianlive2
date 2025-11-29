package androidx.work.impl.p061a;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.work.Logger;
import androidx.work.impl.p061a.p062a.BatteryChargingController;
import androidx.work.impl.p061a.p062a.BatteryNotLowController;
import androidx.work.impl.p061a.p062a.ConstraintController;
import androidx.work.impl.p061a.p062a.NetworkConnectedController;
import androidx.work.impl.p061a.p062a.NetworkMeteredController;
import androidx.work.impl.p061a.p062a.NetworkNotRoamingController;
import androidx.work.impl.p061a.p062a.NetworkUnmeteredController;
import androidx.work.impl.p061a.p062a.StorageNotLowController;
import androidx.work.impl.p064b.WorkSpec;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.work.impl.a.d */
/* loaded from: classes.dex */
public class WorkConstraintsTracker implements ConstraintController.AbstractC1127a {

    /* renamed from: a */
    private static final String f8146a = Logger.m30898a("WorkConstraintsTracker");
    @Nullable

    /* renamed from: b */
    private final WorkConstraintsCallback f8147b;

    /* renamed from: c */
    private final ConstraintController[] f8148c;

    /* renamed from: d */
    private final Object f8149d = new Object();

    public WorkConstraintsTracker(Context context, @Nullable WorkConstraintsCallback cVar) {
        Context applicationContext = context.getApplicationContext();
        this.f8147b = cVar;
        this.f8148c = new ConstraintController[]{new BatteryChargingController(applicationContext), new BatteryNotLowController(applicationContext), new StorageNotLowController(applicationContext), new NetworkConnectedController(applicationContext), new NetworkUnmeteredController(applicationContext), new NetworkNotRoamingController(applicationContext), new NetworkMeteredController(applicationContext)};
    }

    @VisibleForTesting
    WorkConstraintsTracker(@Nullable WorkConstraintsCallback cVar, ConstraintController[] cVarArr) {
        this.f8147b = cVar;
        this.f8148c = cVarArr;
    }

    /* renamed from: a */
    public void m30821a(@NonNull List<WorkSpec> list) {
        synchronized (this.f8149d) {
            for (ConstraintController cVar : this.f8148c) {
                cVar.m30861a((ConstraintController.AbstractC1127a) null);
            }
            for (ConstraintController cVar2 : this.f8148c) {
                cVar2.m30858a(list);
            }
            for (ConstraintController cVar3 : this.f8148c) {
                cVar3.m30861a((ConstraintController.AbstractC1127a) this);
            }
        }
    }

    /* renamed from: a */
    public void m30823a() {
        synchronized (this.f8149d) {
            for (ConstraintController cVar : this.f8148c) {
                cVar.m30862a();
            }
        }
    }

    /* renamed from: a */
    public boolean m30822a(@NonNull String str) {
        ConstraintController[] cVarArr;
        synchronized (this.f8149d) {
            for (ConstraintController cVar : this.f8148c) {
                if (cVar.m30859a(str)) {
                    Logger.m30900a().mo30896b(f8146a, String.format("Work %s constrained by %s", str, cVar.getClass().getSimpleName()), new Throwable[0]);
                    return false;
                }
            }
            return true;
        }
    }

    @Override // androidx.work.impl.p061a.p062a.ConstraintController.AbstractC1127a
    /* renamed from: b */
    public void mo30820b(@NonNull List<String> list) {
        synchronized (this.f8149d) {
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (m30822a(str)) {
                    Logger.m30900a().mo30896b(f8146a, String.format("Constraints met for %s", str), new Throwable[0]);
                    arrayList.add(str);
                }
            }
            if (this.f8147b != null) {
                this.f8147b.mo30534a(arrayList);
            }
        }
    }

    @Override // androidx.work.impl.p061a.p062a.ConstraintController.AbstractC1127a
    /* renamed from: c */
    public void mo30819c(@NonNull List<String> list) {
        synchronized (this.f8149d) {
            if (this.f8147b != null) {
                this.f8147b.mo30533b(list);
            }
        }
    }
}
