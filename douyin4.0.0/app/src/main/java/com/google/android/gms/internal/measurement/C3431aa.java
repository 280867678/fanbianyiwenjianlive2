package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.dynamic.BinderC3356f;
import com.google.android.gms.internal.measurement.C3781mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.aa */
/* loaded from: classes.dex */
public final class C3431aa extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ String f21938c;

    /* renamed from: d */
    private final /* synthetic */ String f21939d;

    /* renamed from: e */
    private final /* synthetic */ Object f21940e;

    /* renamed from: f */
    private final /* synthetic */ boolean f21941f;

    /* renamed from: g */
    private final /* synthetic */ C3781mi f21942g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3431aa(C3781mi miVar, String str, String str2, Object obj, boolean z) {
        super(miVar);
        this.f21942g = miVar;
        this.f21938c = str;
        this.f21939d = str2;
        this.f21940e = obj;
        this.f21941f = z;
    }

    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    final void mo19829a() throws RemoteException {
        AbstractC3744kz kzVar;
        kzVar = this.f21942g.f22503r;
        kzVar.setUserProperty(this.f21938c, this.f21939d, BinderC3356f.m20922a(this.f21940e), this.f21941f, this.f22504a);
    }
}
