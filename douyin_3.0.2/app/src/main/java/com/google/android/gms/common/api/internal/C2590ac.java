package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.AbstractC2727k;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.ac */
/* loaded from: classes.dex */
public final class C2590ac implements AbstractC2727k.AbstractC2728a {

    /* renamed from: a */
    private final /* synthetic */ BasePendingResult f18921a;

    /* renamed from: b */
    private final /* synthetic */ C2589ab f18922b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2590ac(C2589ab abVar, BasePendingResult basePendingResult) {
        this.f18922b = abVar;
        this.f18921a = basePendingResult;
    }

    @Override // com.google.android.gms.common.api.AbstractC2727k.AbstractC2728a
    /* renamed from: a */
    public final void mo19032a(Status status) {
        Map map;
        map = this.f18922b.f18919a;
        map.remove(this.f18921a);
    }
}
