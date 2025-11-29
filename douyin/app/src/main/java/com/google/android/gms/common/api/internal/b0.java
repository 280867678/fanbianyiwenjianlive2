package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.p;
import com.google.android.gms.tasks.l;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a  reason: collision with root package name */
    private final Map<BasePendingResult<?>, Boolean> f5781a = Collections.synchronizedMap(new WeakHashMap());

    /* renamed from: b  reason: collision with root package name */
    private final Map<l<?>, Boolean> f5782b = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(BasePendingResult<? extends p> basePendingResult, boolean z) {
        this.f5781a.put(basePendingResult, Boolean.valueOf(z));
        basePendingResult.a((k.a) new c0(this, basePendingResult));
    }

    public final void b() {
        a(false, g.B0);
    }

    public final void c() {
        a(true, q2.f5875d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final <TResult> void a(l<TResult> lVar, boolean z) {
        this.f5782b.put(lVar, Boolean.valueOf(z));
        lVar.a().a(new d0(this, lVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a() {
        return !this.f5781a.isEmpty() || !this.f5782b.isEmpty();
    }

    private final void a(boolean z, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (this.f5781a) {
            hashMap = new HashMap(this.f5781a);
        }
        synchronized (this.f5782b) {
            hashMap2 = new HashMap(this.f5782b);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).c(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((l) entry2.getKey()).b((Exception) new ApiException(status));
            }
        }
    }
}
