package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.api.i;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
final class y0 implements i.b {

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ AtomicReference f5909c;

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ v f5910d;
    private final /* synthetic */ w0 e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public y0(w0 w0Var, AtomicReference atomicReference, v vVar) {
        this.e = w0Var;
        this.f5909c = atomicReference;
        this.f5910d = vVar;
    }

    @Override // com.google.android.gms.common.api.i.b
    public final void a(Bundle bundle) {
        this.e.a((i) this.f5909c.get(), this.f5910d, true);
    }

    @Override // com.google.android.gms.common.api.i.b
    public final void g(int i) {
    }
}
