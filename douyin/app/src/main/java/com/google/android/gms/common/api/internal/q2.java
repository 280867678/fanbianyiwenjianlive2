package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.api.q;
import com.google.android.gms.common.api.w;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class q2 {

    /* renamed from: d  reason: collision with root package name */
    public static final Status f5875d = new Status(8, "The connection to Google Play services was lost");
    private static final BasePendingResult<?>[] e = new BasePendingResult[0];
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    final Set<BasePendingResult<?>> f5876a = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    /* renamed from: b  reason: collision with root package name */
    private final t2 f5877b = new r2(this);

    /* renamed from: c  reason: collision with root package name */
    private final Map<a.c<?>, a.f> f5878c;

    public q2(Map<a.c<?>, a.f> map) {
        this.f5878c = map;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(BasePendingResult<? extends p> basePendingResult) {
        this.f5876a.add(basePendingResult);
        basePendingResult.a(this.f5877b);
    }

    public final void b() {
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f5876a.toArray(e)) {
            basePendingResult.c(f5875d);
        }
    }

    public final void a() {
        BasePendingResult[] basePendingResultArr;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f5876a.toArray(e)) {
            w wVar = null;
            basePendingResult.a((t2) null);
            if (basePendingResult.d() != null) {
                basePendingResult.a((q) null);
                IBinder l = this.f5878c.get(((d.a) basePendingResult).i()).l();
                if (basePendingResult.e()) {
                    basePendingResult.a(new s2(basePendingResult, null, l, null));
                } else if (l == null || !l.isBinderAlive()) {
                    basePendingResult.a((t2) null);
                    basePendingResult.b();
                    wVar.a(basePendingResult.d().intValue());
                } else {
                    s2 s2Var = new s2(basePendingResult, null, l, null);
                    basePendingResult.a(s2Var);
                    try {
                        l.linkToDeath(s2Var, 0);
                    } catch (RemoteException unused) {
                        basePendingResult.b();
                        wVar.a(basePendingResult.d().intValue());
                    }
                }
                this.f5876a.remove(basePendingResult);
            } else if (basePendingResult.f()) {
                this.f5876a.remove(basePendingResult);
            }
        }
    }
}
