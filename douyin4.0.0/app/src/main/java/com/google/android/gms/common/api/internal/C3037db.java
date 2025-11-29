package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.common.api.C2941h;
import com.google.android.gms.tasks.AbstractC4189k;
import com.google.android.gms.tasks.C4190l;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.common.api.internal.db */
/* loaded from: classes.dex */
public final class C3037db {

    /* renamed from: d */
    private int f21136d;

    /* renamed from: b */
    private final ArrayMap<C3031cz<?>, String> f21134b = new ArrayMap<>();

    /* renamed from: c */
    private final C4190l<Map<C3031cz<?>, String>> f21135c = new C4190l<>();

    /* renamed from: e */
    private boolean f21137e = false;

    /* renamed from: a */
    private final ArrayMap<C3031cz<?>, ConnectionResult> f21133a = new ArrayMap<>();

    public C3037db(Iterable<? extends C2941h<?>> iterable) {
        Iterator<? extends C2941h<?>> it = iterable.iterator();
        while (it.hasNext()) {
            this.f21133a.put(((C2941h) it.next()).m22388d(), null);
        }
        this.f21136d = this.f21133a.keySet().size();
    }

    /* renamed from: a */
    public final Set<C3031cz<?>> m22170a() {
        return this.f21133a.keySet();
    }

    /* renamed from: b */
    public final AbstractC4189k<Map<C3031cz<?>, String>> m22168b() {
        return this.f21135c.m18152a();
    }

    /* renamed from: a */
    public final void m22169a(C3031cz<?> czVar, ConnectionResult connectionResult, @Nullable String str) {
        this.f21133a.put(czVar, connectionResult);
        this.f21134b.put(czVar, str);
        this.f21136d--;
        if (!connectionResult.m22484b()) {
            this.f21137e = true;
        }
        if (this.f21136d != 0) {
            return;
        }
        if (this.f21137e) {
            this.f21135c.m18150a(new AvailabilityException(this.f21133a));
            return;
        }
        this.f21135c.m18149a((C4190l<Map<C3031cz<?>, String>>) this.f21134b);
    }
}
