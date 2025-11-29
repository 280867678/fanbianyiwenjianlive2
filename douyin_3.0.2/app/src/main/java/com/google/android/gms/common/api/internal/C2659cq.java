package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.AbstractC2737q;
import com.google.android.gms.common.api.AbstractC2743w;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C2669d;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.google.android.gms.common.api.internal.cq */
/* loaded from: classes.dex */
public final class C2659cq {

    /* renamed from: a */
    public static final Status f19079a = new Status(8, "The connection to Google Play services was lost");

    /* renamed from: c */
    private static final BasePendingResult<?>[] f19080c = new BasePendingResult[0];
    @VisibleForTesting

    /* renamed from: b */
    final Set<BasePendingResult<?>> f19081b = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    /* renamed from: d */
    private final AbstractC2662ct f19082d = new C2660cr(this);

    /* renamed from: e */
    private final Map<C2554a.C2557c<?>, C2554a.AbstractC2566f> f19083e;

    public C2659cq(Map<C2554a.C2557c<?>, C2554a.AbstractC2566f> map) {
        this.f19083e = map;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m19611a(BasePendingResult<? extends AbstractC2736p> basePendingResult) {
        this.f19081b.add(basePendingResult);
        basePendingResult.m19772a(this.f19082d);
    }

    /* renamed from: a */
    public final void m19612a() {
        BasePendingResult[] basePendingResultArr;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f19081b.toArray(f19080c)) {
            AbstractC2743w wVar = null;
            basePendingResult.m19772a((AbstractC2662ct) null);
            if (basePendingResult.mo19333f() != null) {
                basePendingResult.mo19338a((AbstractC2737q) null);
                IBinder i = this.f19083e.get(((C2669d.AbstractC2670a) basePendingResult).m19594b()).m19841i();
                if (basePendingResult.m19765g()) {
                    basePendingResult.m19772a(new C2661cs(basePendingResult, null, i, null));
                } else if (i == null || !i.isBinderAlive()) {
                    basePendingResult.m19772a((AbstractC2662ct) null);
                    basePendingResult.mo19341a();
                    wVar.m19314a(basePendingResult.mo19333f().intValue());
                } else {
                    C2661cs csVar = new C2661cs(basePendingResult, null, i, null);
                    basePendingResult.m19772a(csVar);
                    try {
                        i.linkToDeath(csVar, 0);
                    } catch (RemoteException unused) {
                        basePendingResult.mo19341a();
                        wVar.m19314a(basePendingResult.mo19333f().intValue());
                    }
                }
                this.f19081b.remove(basePendingResult);
            } else if (basePendingResult.m19764h()) {
                this.f19081b.remove(basePendingResult);
            }
        }
    }

    /* renamed from: b */
    public final void m19610b() {
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f19081b.toArray(f19080c)) {
            basePendingResult.m19767c(f19079a);
        }
    }
}
