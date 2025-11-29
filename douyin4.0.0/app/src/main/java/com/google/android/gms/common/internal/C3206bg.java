package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.p217b.C3393a;
import com.google.android.gms.internal.p217b.C3395c;

/* renamed from: com.google.android.gms.common.internal.bg */
/* loaded from: classes.dex */
public final class C3206bg extends C3393a implements AbstractC3248r {
    /* JADX INFO: Access modifiers changed from: package-private */
    public C3206bg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.common.internal.AbstractC3248r
    /* renamed from: a */
    public final void mo21417a(int i, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel s = m20848s();
        s.writeInt(i);
        s.writeStrongBinder(iBinder);
        C3395c.m20843a(s, bundle);
        m20850b(1, s);
    }

    @Override // com.google.android.gms.common.internal.AbstractC3248r
    /* renamed from: a */
    public final void mo21418a(int i, Bundle bundle) throws RemoteException {
        Parcel s = m20848s();
        s.writeInt(i);
        C3395c.m20843a(s, bundle);
        m20850b(2, s);
    }

    @Override // com.google.android.gms.common.internal.AbstractC3248r
    /* renamed from: a */
    public final void mo21416a(int i, IBinder iBinder, zzb zzbVar) throws RemoteException {
        Parcel s = m20848s();
        s.writeInt(i);
        s.writeStrongBinder(iBinder);
        C3395c.m20843a(s, zzbVar);
        m20850b(3, s);
    }
}
