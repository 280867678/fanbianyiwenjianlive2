package com.google.android.gms.common.api.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.cr */
/* loaded from: classes.dex */
public final class C2660cr implements AbstractC2662ct {

    /* renamed from: a */
    private final /* synthetic */ C2659cq f19084a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2660cr(C2659cq cqVar) {
        this.f19084a = cqVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2662ct
    /* renamed from: a */
    public final void mo19608a(BasePendingResult<?> basePendingResult) {
        this.f19084a.f19081b.remove(basePendingResult);
    }
}
