package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.C3156aa;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.common.api.c */
/* loaded from: classes.dex */
public final class C2936c implements AbstractC3099p {

    /* renamed from: a */
    private final Status f20865a;

    /* renamed from: b */
    private final AbstractC3090k<?>[] f20866b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2936c(Status status, AbstractC3090k<?>[] kVarArr) {
        this.f20865a = status;
        this.f20866b = kVarArr;
    }

    @Override // com.google.android.gms.common.api.AbstractC3099p
    /* renamed from: a */
    public final Status mo18209a() {
        return this.f20865a;
    }

    /* renamed from: a */
    public final <R extends AbstractC3099p> R m22406a(C2937d<R> dVar) {
        C3156aa.m21626b(dVar.f20867a < this.f20866b.length, "The result token does not belong to this batch");
        return (R) this.f20866b[dVar.f20867a].mo21925a(0L, TimeUnit.MILLISECONDS);
    }
}
