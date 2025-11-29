package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.dynamic.BinderC3356f;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.t */
/* loaded from: classes.dex */
public final class C3794t extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: d */
    private final /* synthetic */ String f22532d;

    /* renamed from: e */
    private final /* synthetic */ Object f22533e;

    /* renamed from: h */
    private final /* synthetic */ C3781mi f22536h;

    /* renamed from: c */
    private final /* synthetic */ int f22531c = 5;

    /* renamed from: f */
    private final /* synthetic */ Object f22534f = null;

    /* renamed from: g */
    private final /* synthetic */ Object f22535g = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3794t(C3781mi miVar, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(false);
        this.f22536h = miVar;
        this.f22532d = str;
        this.f22533e = obj;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f22536h.f22503r;
        kzVar.logHealthData(this.f22531c, this.f22532d, BinderC3356f.m20922a(this.f22533e), BinderC3356f.m20922a(this.f22534f), BinderC3356f.m20922a(this.f22535g));
    }
}
