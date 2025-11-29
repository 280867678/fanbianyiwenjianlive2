package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.AbstractC2944i;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.common.api.internal.ay */
/* loaded from: classes.dex */
final class C2975ay implements AbstractC2944i.AbstractC2946b {

    /* renamed from: c */
    private final /* synthetic */ AtomicReference f21024c;

    /* renamed from: d */
    private final /* synthetic */ C3082v f21025d;

    /* renamed from: e */
    private final /* synthetic */ C2973aw f21026e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2975ay(C2973aw awVar, AtomicReference atomicReference, C3082v vVar) {
        this.f21026e = awVar;
        this.f21024c = atomicReference;
        this.f21025d = vVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2946b
    /* renamed from: a */
    public final void mo22052a(int i) {
    }

    @Override // com.google.android.gms.common.api.AbstractC2944i.AbstractC2946b
    /* renamed from: a */
    public final void mo22051a(Bundle bundle) {
        this.f21026e.m22285a((AbstractC2944i) this.f21024c.get(), this.f21025d, true);
    }
}
