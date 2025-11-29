package com.google.android.gms.common.api.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.cr */
/* loaded from: classes.dex */
public final class C3023cr implements AbstractC3025ct {

    /* renamed from: a */
    private final /* synthetic */ C3022cq f21110a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3023cr(C3022cq cqVar) {
        this.f21110a = cqVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3025ct
    /* renamed from: a */
    public final void mo22193a(BasePendingResult<?> basePendingResult) {
        this.f21110a.f21107b.remove(basePendingResult);
    }
}
