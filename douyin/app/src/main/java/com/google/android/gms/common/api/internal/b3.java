package com.google.android.gms.common.api.internal;

import androidx.annotation.Nullable;
import b.b.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.common.api.h;
import com.google.android.gms.tasks.k;
import com.google.android.gms.tasks.l;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class b3 {

    /* renamed from: d  reason: collision with root package name */
    private int f5791d;

    /* renamed from: b  reason: collision with root package name */
    private final a<z2<?>, String> f5789b = new a<>();

    /* renamed from: c  reason: collision with root package name */
    private final l<Map<z2<?>, String>> f5790c = new l<>();
    private boolean e = false;

    /* renamed from: a  reason: collision with root package name */
    private final a<z2<?>, ConnectionResult> f5788a = new a<>();

    public b3(Iterable<? extends h<?>> iterable) {
        Iterator<? extends h<?>> it = iterable.iterator();
        while (it.hasNext()) {
            this.f5788a.put(((h) it.next()).i(), null);
        }
        this.f5791d = this.f5788a.keySet().size();
    }

    public final k<Map<z2<?>, String>> a() {
        return this.f5790c.a();
    }

    public final Set<z2<?>> b() {
        return this.f5788a.keySet();
    }

    public final void a(z2<?> z2Var, ConnectionResult connectionResult, @Nullable String str) {
        this.f5788a.put(z2Var, connectionResult);
        this.f5789b.put(z2Var, str);
        this.f5791d--;
        if (!connectionResult.b0()) {
            this.e = true;
        }
        if (this.f5791d != 0) {
            return;
        }
        if (this.e) {
            this.f5790c.a(new AvailabilityException(this.f5788a));
            return;
        }
        this.f5790c.a((l<Map<z2<?>, String>>) this.f5789b);
    }
}
