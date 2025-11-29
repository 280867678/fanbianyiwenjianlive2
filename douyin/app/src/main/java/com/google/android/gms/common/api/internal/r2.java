package com.google.android.gms.common.api.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class r2 implements t2 {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ q2 f5881a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r2(q2 q2Var) {
        this.f5881a = q2Var;
    }

    @Override // com.google.android.gms.common.api.internal.t2
    public final void a(BasePendingResult<?> basePendingResult) {
        this.f5881a.f5876a.remove(basePendingResult);
    }
}
