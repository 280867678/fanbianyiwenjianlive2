package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.je */
/* loaded from: classes.dex */
public final class C3733je extends AbstractC3647g {

    /* renamed from: a */
    private final /* synthetic */ C3730jb f21282a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3733je(C3730jb jbVar, AbstractC3646fz fzVar) {
        super(fzVar);
        this.f21282a = jbVar;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3647g
    @WorkerThread
    /* renamed from: a */
    public final void mo16029a() {
        C3730jb jbVar = this.f21282a;
        jbVar.f21277a.mo15665j();
        jbVar.m16033b(jbVar.f21277a.mo15663l().mo18446a(), false);
    }
}
