package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.AbstractC3090k;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.ac */
/* loaded from: classes.dex */
public final class C2953ac implements AbstractC3090k.AbstractC3091a {

    /* renamed from: a */
    private final /* synthetic */ BasePendingResult f20947a;

    /* renamed from: b */
    private final /* synthetic */ C2952ab f20948b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2953ac(C2952ab abVar, BasePendingResult basePendingResult) {
        this.f20948b = abVar;
        this.f20947a = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.AbstractC3090k.AbstractC3091a
    /* renamed from: a */
    public final void mo21617a(Status status) {
        Map map;
        map = this.f20948b.f20945a;
        map.remove(this.f20947a);
    }
}
