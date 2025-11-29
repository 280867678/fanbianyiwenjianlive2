package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.je */
/* loaded from: classes.dex */
public final class C4096je extends AbstractC4010g {

    /* renamed from: a */
    private final /* synthetic */ C4093jb f23308a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4096je(C4093jb jbVar, AbstractC4009fz fzVar) {
        super(fzVar);
        this.f23308a = jbVar;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4010g
    @WorkerThread
    /* renamed from: a */
    public final void mo18614a() {
        C4093jb jbVar = this.f23308a;
        jbVar.f23303a.mo18251j();
        jbVar.m18618b(jbVar.f23303a.mo18249l().mo21031a(), false);
    }
}
