package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import androidx.p013b.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.common.api.C2578h;
import com.google.android.gms.tasks.AbstractC3826k;
import com.google.android.gms.tasks.C3827l;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.common.api.internal.db */
/* loaded from: classes.dex */
public final class C2674db {

    /* renamed from: d */
    private int f19110d;

    /* renamed from: b */
    private final ArrayMap<C2668cz<?>, String> f19108b = new ArrayMap<>();

    /* renamed from: c */
    private final C3827l<Map<C2668cz<?>, String>> f19109c = new C3827l<>();

    /* renamed from: e */
    private boolean f19111e = false;

    /* renamed from: a */
    private final ArrayMap<C2668cz<?>, ConnectionResult> f19107a = new ArrayMap<>();

    public C2674db(Iterable<? extends C2578h<?>> iterable) {
        Iterator<? extends C2578h<?>> it = iterable.iterator();
        while (it.hasNext()) {
            this.f19107a.put(((C2578h) it.next()).m19803d(), null);
        }
        this.f19110d = this.f19107a.keySet().size();
    }

    /* renamed from: a */
    public final Set<C2668cz<?>> m19585a() {
        return this.f19107a.keySet();
    }

    /* renamed from: b */
    public final AbstractC3826k<Map<C2668cz<?>, String>> m19583b() {
        return this.f19109c.m15567a();
    }

    /* renamed from: a */
    public final void m19584a(C2668cz<?> czVar, ConnectionResult connectionResult, @Nullable String str) {
        this.f19107a.put(czVar, connectionResult);
        this.f19108b.put(czVar, str);
        this.f19110d--;
        if (!connectionResult.m19899b()) {
            this.f19111e = true;
        }
        if (this.f19110d != 0) {
            return;
        }
        if (this.f19111e) {
            this.f19109c.m15565a(new AvailabilityException(this.f19107a));
            return;
        }
        this.f19109c.m15564a((C3827l<Map<C2668cz<?>, String>>) this.f19108b);
    }
}
