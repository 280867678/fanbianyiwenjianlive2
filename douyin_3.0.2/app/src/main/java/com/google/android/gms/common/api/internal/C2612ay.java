package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.AbstractC2581i;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.gms.common.api.internal.ay */
/* loaded from: classes.dex */
final class C2612ay implements AbstractC2581i.AbstractC2583b {

    /* renamed from: c */
    private final /* synthetic */ AtomicReference f18998c;

    /* renamed from: d */
    private final /* synthetic */ C2719v f18999d;

    /* renamed from: e */
    private final /* synthetic */ C2610aw f19000e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2612ay(C2610aw awVar, AtomicReference atomicReference, C2719v vVar) {
        this.f19000e = awVar;
        this.f18998c = atomicReference;
        this.f18999d = vVar;
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2583b
    /* renamed from: a */
    public final void mo19467a(int i) {
    }

    @Override // com.google.android.gms.common.api.AbstractC2581i.AbstractC2583b
    /* renamed from: a */
    public final void mo19466a(Bundle bundle) {
        this.f19000e.m19700a((AbstractC2581i) this.f18998c.get(), this.f18999d, true);
    }
}
