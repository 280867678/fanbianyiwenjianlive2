package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.AbstractC3090k;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.C4190l;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: com.google.android.gms.common.api.internal.ab */
/* loaded from: classes.dex */
public final class C2952ab {

    /* renamed from: a */
    private final Map<BasePendingResult<?>, Boolean> f20945a = Collections.synchronizedMap(new WeakHashMap());

    /* renamed from: b */
    private final Map<C4190l<?>, Boolean> f20946b = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m22339a(BasePendingResult<? extends AbstractC3099p> basePendingResult, boolean z) {
        this.f20945a.put(basePendingResult, Boolean.valueOf(z));
        basePendingResult.mo21924a((AbstractC3090k.AbstractC3091a) new C2953ac(this, basePendingResult));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final <TResult> void m22337a(C4190l<TResult> lVar, boolean z) {
        this.f20946b.put(lVar, Boolean.valueOf(z));
        lVar.m18152a().mo18169a(new C2954ad(this, lVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m22340a() {
        return !this.f20945a.isEmpty() || !this.f20946b.isEmpty();
    }

    /* renamed from: b */
    public final void m22335b() {
        m22336a(false, C3058g.f21204a);
    }

    /* renamed from: c */
    public final void m22333c() {
        m22336a(true, C3022cq.f21105a);
    }

    /* renamed from: a */
    private final void m22336a(boolean z, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (this.f20945a) {
            hashMap = new HashMap(this.f20945a);
        }
        synchronized (this.f20946b) {
            hashMap2 = new HashMap(this.f20946b);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).m22352c(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C4190l) entry2.getKey()).m18148b((Exception) new ApiException(status));
            }
        }
    }
}
