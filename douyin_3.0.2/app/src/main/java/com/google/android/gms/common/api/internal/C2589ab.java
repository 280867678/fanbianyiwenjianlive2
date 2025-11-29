package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.AbstractC2727k;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.C3827l;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.google.android.gms.common.api.internal.ab */
/* loaded from: classes.dex */
public final class C2589ab {

    /* renamed from: a */
    private final Map<BasePendingResult<?>, Boolean> f18919a = Collections.synchronizedMap(new WeakHashMap());

    /* renamed from: b */
    private final Map<C3827l<?>, Boolean> f18920b = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m19754a(BasePendingResult<? extends AbstractC2736p> basePendingResult, boolean z) {
        this.f18919a.put(basePendingResult, Boolean.valueOf(z));
        basePendingResult.mo19339a((AbstractC2727k.AbstractC2728a) new C2590ac(this, basePendingResult));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final <TResult> void m19752a(C3827l<TResult> lVar, boolean z) {
        this.f18920b.put(lVar, Boolean.valueOf(z));
        lVar.m15567a().mo15584a(new C2591ad(this, lVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m19755a() {
        return !this.f18919a.isEmpty() || !this.f18920b.isEmpty();
    }

    /* renamed from: b */
    public final void m19750b() {
        m19751a(false, C2695g.f19178a);
    }

    /* renamed from: c */
    public final void m19748c() {
        m19751a(true, C2659cq.f19079a);
    }

    /* renamed from: a */
    private final void m19751a(boolean z, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (this.f18919a) {
            hashMap = new HashMap(this.f18919a);
        }
        synchronized (this.f18920b) {
            hashMap2 = new HashMap(this.f18920b);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).m19767c(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C3827l) entry2.getKey()).m15563b((Exception) new ApiException(status));
            }
        }
    }
}
