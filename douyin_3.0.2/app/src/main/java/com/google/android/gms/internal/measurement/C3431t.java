package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.dynamic.BinderC2993f;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.t */
/* loaded from: classes.dex */
public final class C3431t extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: d */
    private final /* synthetic */ String f20506d;

    /* renamed from: e */
    private final /* synthetic */ Object f20507e;

    /* renamed from: h */
    private final /* synthetic */ C3418mi f20510h;

    /* renamed from: c */
    private final /* synthetic */ int f20505c = 5;

    /* renamed from: f */
    private final /* synthetic */ Object f20508f = null;

    /* renamed from: g */
    private final /* synthetic */ Object f20509g = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3431t(C3418mi miVar, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(false);
        this.f20510h = miVar;
        this.f20506d = str;
        this.f20507e = obj;
    }

    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    final void mo17244a() throws RemoteException {
        AbstractC3381kz kzVar;
        kzVar = this.f20510h.f20477r;
        kzVar.logHealthData(this.f20505c, this.f20506d, BinderC2993f.m18337a(this.f20507e), BinderC2993f.m18337a(this.f20508f), BinderC2993f.m18337a(this.f20509g));
    }
}
