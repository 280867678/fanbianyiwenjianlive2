package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.C2793aa;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.common.api.c */
/* loaded from: classes.dex */
public final class C2573c implements AbstractC2736p {

    /* renamed from: a */
    private final Status f18839a;

    /* renamed from: b */
    private final AbstractC2727k<?>[] f18840b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2573c(Status status, AbstractC2727k<?>[] kVarArr) {
        this.f18839a = status;
        this.f18840b = kVarArr;
    }

    @Override // com.google.android.gms.common.api.AbstractC2736p
    /* renamed from: a */
    public final Status mo15624a() {
        return this.f18839a;
    }

    /* renamed from: a */
    public final <R extends AbstractC2736p> R m19821a(C2574d<R> dVar) {
        C2793aa.m19041b(dVar.f18841a < this.f18840b.length, "The result token does not belong to this batch");
        return (R) this.f18840b[dVar.f18841a].mo19340a(0L, TimeUnit.MILLISECONDS);
    }
}
