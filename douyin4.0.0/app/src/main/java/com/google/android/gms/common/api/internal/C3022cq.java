package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.AbstractC3100q;
import com.google.android.gms.common.api.AbstractC3106w;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C3032d;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* renamed from: com.google.android.gms.common.api.internal.cq */
/* loaded from: classes.dex */
public final class C3022cq {

    /* renamed from: a */
    public static final Status f21105a = new Status(8, "The connection to Google Play services was lost");

    /* renamed from: c */
    private static final BasePendingResult<?>[] f21106c = new BasePendingResult[0];
    @VisibleForTesting

    /* renamed from: b */
    final Set<BasePendingResult<?>> f21107b = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    /* renamed from: d */
    private final AbstractC3025ct f21108d = new C3023cr(this);

    /* renamed from: e */
    private final Map<C2917a.C2920c<?>, C2917a.AbstractC2929f> f21109e;

    public C3022cq(Map<C2917a.C2920c<?>, C2917a.AbstractC2929f> map) {
        this.f21109e = map;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m22196a(BasePendingResult<? extends AbstractC3099p> basePendingResult) {
        this.f21107b.add(basePendingResult);
        basePendingResult.m22357a(this.f21108d);
    }

    /* renamed from: a */
    public final void m22197a() {
        BasePendingResult[] basePendingResultArr;
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f21107b.toArray(f21106c)) {
            AbstractC3106w wVar = null;
            basePendingResult.m22357a((AbstractC3025ct) null);
            if (basePendingResult.mo21918f() != null) {
                basePendingResult.mo21923a((AbstractC3100q) null);
                IBinder i = this.f21109e.get(((C3032d.AbstractC3033a) basePendingResult).m22179b()).m22426i();
                if (basePendingResult.m22350g()) {
                    basePendingResult.m22357a(new C3024cs(basePendingResult, null, i, null));
                } else if (i == null || !i.isBinderAlive()) {
                    basePendingResult.m22357a((AbstractC3025ct) null);
                    basePendingResult.mo21926a();
                    wVar.m21899a(basePendingResult.mo21918f().intValue());
                } else {
                    C3024cs csVar = new C3024cs(basePendingResult, null, i, null);
                    basePendingResult.m22357a(csVar);
                    try {
                        i.linkToDeath(csVar, 0);
                    } catch (RemoteException unused) {
                        basePendingResult.mo21926a();
                        wVar.m21899a(basePendingResult.mo21918f().intValue());
                    }
                }
                this.f21107b.remove(basePendingResult);
            } else if (basePendingResult.m22349h()) {
                this.f21107b.remove(basePendingResult);
            }
        }
    }

    /* renamed from: b */
    public final void m22195b() {
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.f21107b.toArray(f21106c)) {
            basePendingResult.m22352c(f21105a);
        }
    }
}
